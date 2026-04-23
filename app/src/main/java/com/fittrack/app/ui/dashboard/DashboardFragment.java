package com.fittrack.app.ui.dashboard;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.fittrack.app.R;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.utils.DateUtils;
import com.fittrack.app.viewmodel.DashboardViewModel;
import com.google.android.material.card.MaterialCardView;

public class DashboardFragment extends Fragment {

    private DashboardViewModel viewModel;
    private int userId;

    private TextView dashGreeting, dashPesoValor, dashPesoVariacao;
    private TextView dashCaloriasValor, dashCaloriasLabel;
    private ProgressBar dashCaloriasProgress;
    private TextView dashAguaValor;
    private TextView dashTreinoNome, dashTreinoData;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_dashboard, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(DashboardViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupClickListeners(view);
        observeData();
    }

    private void initViews(View view) {
        dashGreeting = view.findViewById(R.id.dashGreeting);
        dashPesoValor = view.findViewById(R.id.dashPesoValor);
        dashPesoVariacao = view.findViewById(R.id.dashPesoVariacao);
        dashCaloriasValor = view.findViewById(R.id.dashCaloriasValor);
        dashCaloriasLabel = view.findViewById(R.id.dashCaloriasLabel);
        dashCaloriasProgress = view.findViewById(R.id.dashCaloriasProgress);
        dashAguaValor = view.findViewById(R.id.dashAguaValor);
        dashTreinoNome = view.findViewById(R.id.dashTreinoNome);
        dashTreinoData = view.findViewById(R.id.dashTreinoData);
    }

    private void setupClickListeners(View view) {
        // Navigate to Água
        view.findViewById(R.id.cardAgua).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_dashboard_to_agua));
        view.findViewById(R.id.btnAtalhoAgua).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_dashboard_to_agua));

        // Navigate to Metas
        view.findViewById(R.id.btnAtalhoMetas).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.action_dashboard_to_metas));

        // Navigate to Peso (via bottom nav)
        view.findViewById(R.id.cardPeso).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.nav_peso));

        // Navigate to Calorias (via bottom nav)
        view.findViewById(R.id.cardCalorias).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.nav_calorias));

        // Navigate to Treino (via bottom nav)
        view.findViewById(R.id.cardTreino).setOnClickListener(v ->
            Navigation.findNavController(v).navigate(R.id.nav_treino));
    }

    private void observeData() {
        // User greeting
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                dashGreeting.setText("Olá, " + user.getNome());
            }
        });

        // Peso
        viewModel.getUltimoPeso(userId).observe(getViewLifecycleOwner(), peso -> {
            if (peso != null) {
                dashPesoValor.setText(String.format("%.1f", peso.getPeso()));
            } else {
                dashPesoValor.setText("--.-");
            }
        });

        // Variação peso
        viewModel.getVariacaoPeso(userId, variacao -> {
            if (getActivity() != null) {
                getActivity().runOnUiThread(() -> {
                    if (variacao != 0) {
                        dashPesoVariacao.setText(String.format("%+.1f kg", variacao));
                        dashPesoVariacao.setTextColor(getResources().getColor(
                            variacao > 0 ? R.color.nothing_red : R.color.success, null));
                    } else {
                        dashPesoVariacao.setText("±0.0 kg");
                    }
                });
            }
        });

        // Calorias
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                int objetivo = user.getObjetivoCaloricodiario();
                dashCaloriasLabel.setText("/ " + objetivo + " kcal");

                viewModel.getCaloriasHoje(userId).observe(getViewLifecycleOwner(), calorias -> {
                    int cal = calorias != null ? calorias : 0;
                    dashCaloriasValor.setText(String.valueOf(cal));
                    int progresso = objetivo > 0 ? (cal * 100 / objetivo) : 0;
                    dashCaloriasProgress.setProgress(Math.min(progresso, 100));
                });
            }
        });

        // Água
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                int objetivo = user.getObjetivoAguaDiario();
                viewModel.getCoposHoje(userId).observe(getViewLifecycleOwner(), copos -> {
                    int c = copos != null ? copos : 0;
                    dashAguaValor.setText(c + "/" + objetivo);
                });
            }
        });

        // Último treino
        viewModel.getUltimoTreino(userId).observe(getViewLifecycleOwner(), treino -> {
            if (treino != null) {
                dashTreinoNome.setText(treino.getNome());
                dashTreinoData.setText(DateUtils.formatarData(treino.getData()));
            } else {
                dashTreinoNome.setText(getString(R.string.dashboard_sem_dados));
                dashTreinoData.setText("--");
            }
        });
    }
}
