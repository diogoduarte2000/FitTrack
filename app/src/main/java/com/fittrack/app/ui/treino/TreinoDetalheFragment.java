package com.fittrack.app.ui.treino;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;

import com.fittrack.app.R;
import com.fittrack.app.model.TreinoRegisto;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.TreinoViewModel;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

public class TreinoDetalheFragment extends Fragment {

    private TreinoViewModel viewModel;
    private int userId;

    private ChipGroup chipTipo;
    private TextInputEditText editNome, editDuracao, editCalorias;
    private TextInputEditText editSeries, editReps, editPesoUsado, editDistancia;
    private View containerMusculacao, inputDistancia;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_treino_detalhe, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(TreinoViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupListeners(view);
    }

    private void initViews(View view) {
        chipTipo = view.findViewById(R.id.detalheChipTipo);
        editNome = view.findViewById(R.id.editNomeExercicio);
        editDuracao = view.findViewById(R.id.editDuracao);
        editCalorias = view.findViewById(R.id.editCaloriasTreino);
        editSeries = view.findViewById(R.id.editSeries);
        editReps = view.findViewById(R.id.editReps);
        editPesoUsado = view.findViewById(R.id.editPesoUsado);
        editDistancia = view.findViewById(R.id.editDistancia);
        containerMusculacao = view.findViewById(R.id.containerMusculacao);
        inputDistancia = view.findViewById(R.id.inputDistancia);
    }

    private void setupListeners(View view) {
        // Toggle fields based on type
        chipTipo.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chipDetalheCardio)) {
                containerMusculacao.setVisibility(View.GONE);
                inputDistancia.setVisibility(View.VISIBLE);
            } else if (checkedIds.contains(R.id.chipDetalheMusculacao)) {
                containerMusculacao.setVisibility(View.VISIBLE);
                inputDistancia.setVisibility(View.GONE);
            } else {
                containerMusculacao.setVisibility(View.GONE);
                inputDistancia.setVisibility(View.GONE);
            }
        });

        // Save
        view.findViewById(R.id.btnSalvarTreino).setOnClickListener(v -> saveTreino(v));
    }

    private String getSelectedType() {
        int checkedId = chipTipo.getCheckedChipId();
        if (checkedId == R.id.chipDetalheCardio) return Constants.TIPO_CARDIO;
        if (checkedId == R.id.chipDetalheMusculacao) return Constants.TIPO_MUSCULACAO;
        return Constants.TIPO_FLEXIBILIDADE;
    }

    private void saveTreino(View view) {
        String nome = editNome.getText().toString().trim();
        String duracaoStr = editDuracao.getText().toString().trim();
        String caloriasStr = editCalorias.getText().toString().trim();

        if (nome.isEmpty() || duracaoStr.isEmpty()) {
            Toast.makeText(requireContext(), "Preenche o nome e duração", Toast.LENGTH_SHORT).show();
            return;
        }

        String tipo = getSelectedType();
        int duracao = Integer.parseInt(duracaoStr);
        int calorias = caloriasStr.isEmpty() ? 0 : Integer.parseInt(caloriasStr);

        TreinoRegisto registo = new TreinoRegisto(userId, tipo, nome, duracao, calorias, System.currentTimeMillis());

        // Strength fields
        if (tipo.equals(Constants.TIPO_MUSCULACAO)) {
            String seriesStr = editSeries.getText().toString().trim();
            String repsStr = editReps.getText().toString().trim();
            String pesoStr = editPesoUsado.getText().toString().trim();
            if (!seriesStr.isEmpty()) registo.setSeries(Integer.parseInt(seriesStr));
            if (!repsStr.isEmpty()) registo.setReps(Integer.parseInt(repsStr));
            if (!pesoStr.isEmpty()) registo.setPesoUsado(Float.parseFloat(pesoStr));
        }

        // Cardio fields
        if (tipo.equals(Constants.TIPO_CARDIO)) {
            String distStr = editDistancia.getText().toString().trim();
            if (!distStr.isEmpty()) registo.setDistancia(Float.parseFloat(distStr));
        }

        viewModel.adicionarTreino(registo);
        Navigation.findNavController(view).popBackStack();
    }
}
