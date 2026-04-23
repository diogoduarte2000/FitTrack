package com.fittrack.app.ui.calorias;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.ui.adapters.RefeicaoAdapter;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.CaloriasViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.tabs.TabLayout;

public class CaloriasFragment extends Fragment {

    private CaloriasViewModel viewModel;
    private int userId;
    private int objetivoCalorico = Constants.DEFAULT_OBJETIVO_CALORICO;

    private TextView calTotalValor, calObjetivoLabel, calRestantes, calQueimadas;
    private ProgressBar calProgress;
    private RecyclerView calRecyclerView;
    private RefeicaoAdapter adapter;

    private String[] mealTypes = {
        Constants.REFEICAO_PEQUENO_ALMOCO,
        Constants.REFEICAO_ALMOCO,
        Constants.REFEICAO_JANTAR,
        Constants.REFEICAO_SNACKS
    };
    private int currentTab = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_calorias, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(CaloriasViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupRecyclerView();
        setupListeners(view);
        observeData();
    }

    private void initViews(View view) {
        calTotalValor = view.findViewById(R.id.calTotalValor);
        calObjetivoLabel = view.findViewById(R.id.calObjetivoLabel);
        calRestantes = view.findViewById(R.id.calRestantes);
        calQueimadas = view.findViewById(R.id.calQueimadas);
        calProgress = view.findViewById(R.id.calProgress);
        calRecyclerView = view.findViewById(R.id.calRecyclerView);
    }

    private void setupRecyclerView() {
        adapter = new RefeicaoAdapter(registo -> viewModel.eliminarRefeicao(registo));
        calRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        calRecyclerView.setAdapter(adapter);
    }

    private void setupListeners(View view) {
        // Tabs
        TabLayout tabLayout = view.findViewById(R.id.calTabLayout);
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                loadMeals();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Add meal
        view.findViewById(R.id.btnAddRefeicao).setOnClickListener(v -> showAddRefeicaoDialog());
    }

    private void observeData() {
        // User objective
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                objetivoCalorico = user.getObjetivoCaloricodiario();
                calObjetivoLabel.setText("/ " + objetivoCalorico + " kcal");
            }
        });

        // Total today
        viewModel.getTotalCaloriasHoje(userId).observe(getViewLifecycleOwner(), total -> {
            int cal = total != null ? total : 0;
            calTotalValor.setText(String.valueOf(cal));
            int restantes = Math.max(objetivoCalorico - cal, 0);
            calRestantes.setText(restantes + " restantes");
            int progresso = objetivoCalorico > 0 ? (cal * 100 / objetivoCalorico) : 0;
            calProgress.setProgress(Math.min(progresso, 100));
        });

        // Burned calories
        viewModel.getCaloriasQueimadas(userId).observe(getViewLifecycleOwner(), burned -> {
            int b = burned != null ? burned : 0;
            calQueimadas.setText("🔥 " + b + " kcal gastas no treino");
        });

        // Load initial meals
        loadMeals();
    }

    private void loadMeals() {
        String tipo = mealTypes[currentTab];
        viewModel.getRefeicoesPorTipo(userId, tipo).observe(getViewLifecycleOwner(), refeicoes -> {
            if (refeicoes != null) {
                adapter.setRefeicoes(refeicoes);
            }
        });
    }

    private void showAddRefeicaoDialog() {
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(64, 32, 64, 0);

        EditText editNome = new EditText(requireContext());
        editNome.setHint("Nome da refeição");
        layout.addView(editNome);

        EditText editCal = new EditText(requireContext());
        editCal.setHint("Calorias (kcal)");
        editCal.setInputType(android.text.InputType.TYPE_CLASS_NUMBER);
        layout.addView(editCal);

        new MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.calorias_adicionar))
            .setView(layout)
            .setPositiveButton(getString(R.string.guardar), (dialog, which) -> {
                String nome = editNome.getText().toString().trim();
                String calStr = editCal.getText().toString().trim();
                if (!nome.isEmpty() && !calStr.isEmpty()) {
                    int calorias = Integer.parseInt(calStr);
                    String tipo = mealTypes[currentTab];
                    viewModel.adicionarRefeicao(userId, nome, calorias, tipo);
                }
            })
            .setNegativeButton(getString(R.string.cancelar), null)
            .show();
    }
}
