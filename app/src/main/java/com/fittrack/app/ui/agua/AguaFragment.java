package com.fittrack.app.ui.agua;

import android.animation.ObjectAnimator;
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

import com.fittrack.app.R;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.AguaViewModel;
import com.google.android.material.progressindicator.CircularProgressIndicator;

public class AguaFragment extends Fragment {

    private AguaViewModel viewModel;
    private int userId;
    private int objetivoAgua = Constants.DEFAULT_OBJETIVO_AGUA;

    private CircularProgressIndicator circularProgress;
    private TextView aguaValor, aguaLitros;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_agua, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(AguaViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupListeners(view);
        observeData();
    }

    private void initViews(View view) {
        circularProgress = view.findViewById(R.id.aguaCircularProgress);
        aguaValor = view.findViewById(R.id.aguaValor);
        aguaLitros = view.findViewById(R.id.aguaLitros);

        circularProgress.setMax(100);
    }

    private void setupListeners(View view) {
        // Add glass
        view.findViewById(R.id.btnAdicionarCopo).setOnClickListener(v -> {
            viewModel.adicionarCopo(userId);
            // Scale animation on button press
            v.animate().scaleX(1.1f).scaleY(1.1f).setDuration(100)
                .withEndAction(() -> v.animate().scaleX(1f).scaleY(1f).setDuration(100));
        });

        // Remove glass
        view.findViewById(R.id.btnRemoverCopo).setOnClickListener(v -> {
            viewModel.removerCopo(userId);
        });
    }

    private void observeData() {
        // User objetivo
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                objetivoAgua = user.getObjetivoAguaDiario();
            }
        });

        // Water today
        viewModel.getHoje(userId).observe(getViewLifecycleOwner(), registo -> {
            int copos = registo != null ? registo.getCopos() : 0;
            aguaValor.setText(copos + "/" + objetivoAgua);
            float litros = copos * Constants.DEFAULT_LITROS_POR_COPO;
            aguaLitros.setText(String.format("≈ %.1f L", litros));

            // Animate circular progress
            int progresso = objetivoAgua > 0 ? (copos * 100 / objetivoAgua) : 0;
            ObjectAnimator animator = ObjectAnimator.ofInt(circularProgress, "progress", Math.min(progresso, 100));
            animator.setDuration(300);
            animator.start();
        });
    }
}
