package com.fittrack.app.ui.treino;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.ui.adapters.TreinoAdapter;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.TreinoViewModel;
import com.google.android.material.chip.ChipGroup;

public class TreinoFragment extends Fragment {

    private TreinoViewModel viewModel;
    private int userId;
    private TreinoAdapter adapter;
    private TextView treinoCountSemana, treinoMinutosSemana, treinoCaloriasSemana;
    private TextView treinoEmptyState;
    private RecyclerView treinoRecyclerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_treino, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(TreinoViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupRecyclerView();
        setupListeners(view);
        observeData();
    }

    private void initViews(View view) {
        treinoCountSemana = view.findViewById(R.id.treinoCountSemana);
        treinoMinutosSemana = view.findViewById(R.id.treinoMinutosSemana);
        treinoCaloriasSemana = view.findViewById(R.id.treinoCaloriasSemana);
        treinoEmptyState = view.findViewById(R.id.treinoEmptyState);
        treinoRecyclerView = view.findViewById(R.id.treinoRecyclerView);
    }

    private void setupRecyclerView() {
        adapter = new TreinoAdapter(registo -> viewModel.eliminarTreino(registo));
        treinoRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        treinoRecyclerView.setAdapter(adapter);
    }

    private void setupListeners(View view) {
        // Add workout
        view.findViewById(R.id.btnAddTreino).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_treino_to_detalhe));

        // Filter chips
        ChipGroup filterChips = view.findViewById(R.id.treinoFilterChips);
        filterChips.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipTodos)) {
                loadAllWorkouts();
            } else if (checkedIds.contains(R.id.chipCardio)) {
                loadByType(Constants.TIPO_CARDIO);
            } else if (checkedIds.contains(R.id.chipMusculacao)) {
                loadByType(Constants.TIPO_MUSCULACAO);
            } else if (checkedIds.contains(R.id.chipFlexibilidade)) {
                loadByType(Constants.TIPO_FLEXIBILIDADE);
            }
        });
    }

    private void observeData() {
        // Weekly stats
        viewModel.getCountSemana(userId).observe(getViewLifecycleOwner(), count -> {
            treinoCountSemana.setText(String.valueOf(count != null ? count : 0));
        });
        viewModel.getTotalMinutos(userId).observe(getViewLifecycleOwner(), min -> {
            treinoMinutosSemana.setText(String.valueOf(min != null ? min : 0));
        });
        viewModel.getCaloriasQueimadas(userId).observe(getViewLifecycleOwner(), cal -> {
            treinoCaloriasSemana.setText(String.valueOf(cal != null ? cal : 0));
        });

        loadAllWorkouts();
    }

    private void loadAllWorkouts() {
        viewModel.getTodos(userId).observe(getViewLifecycleOwner(), treinos -> {
            if (treinos != null) {
                adapter.setTreinos(treinos);
                treinoEmptyState.setVisibility(treinos.isEmpty() ? View.VISIBLE : View.GONE);
                treinoRecyclerView.setVisibility(treinos.isEmpty() ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void loadByType(String tipo) {
        viewModel.getByTipo(userId, tipo).observe(getViewLifecycleOwner(), treinos -> {
            if (treinos != null) {
                adapter.setTreinos(treinos);
                treinoEmptyState.setVisibility(treinos.isEmpty() ? View.VISIBLE : View.GONE);
                treinoRecyclerView.setVisibility(treinos.isEmpty() ? View.GONE : View.VISIBLE);
            }
        });
    }
}
