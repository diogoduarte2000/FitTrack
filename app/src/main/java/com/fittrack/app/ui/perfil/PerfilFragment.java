package com.fittrack.app.ui.perfil;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.fittrack.app.R;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.PerfilViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class PerfilFragment extends Fragment {

    private PerfilViewModel viewModel;
    private TextView perfilInitial, perfilNomeDisplay;
    private TextInputEditText editNome, editIdade, editAltura, editCalObj;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_perfil, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(PerfilViewModel.class);

        initViews(view);
        setupListeners(view);
        observeData();
    }

    private void initViews(View view) {
        perfilInitial = view.findViewById(R.id.perfilInitial);
        perfilNomeDisplay = view.findViewById(R.id.perfilNomeDisplay);
        editNome = view.findViewById(R.id.perfilEditNome);
        editIdade = view.findViewById(R.id.perfilEditIdade);
        editAltura = view.findViewById(R.id.perfilEditAltura);
        editCalObj = view.findViewById(R.id.perfilEditCalObjDiario);
    }

    private void setupListeners(View view) {
        view.findViewById(R.id.btnSalvarPerfil).setOnClickListener(v -> saveProfile());
    }

    private void observeData() {
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                editNome.setText(user.getNome());
                editIdade.setText(String.valueOf(user.getIdade()));
                editAltura.setText(String.valueOf(user.getAltura()));
                editCalObj.setText(String.valueOf(user.getObjetivoCaloricodiario()));

                // Display
                perfilNomeDisplay.setText(user.getNome());
                if (!user.getNome().isEmpty()) {
                    perfilInitial.setText(String.valueOf(user.getNome().charAt(0)).toUpperCase());
                }
            }
        });
    }

    private void saveProfile() {
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                String nome = editNome.getText().toString().trim();
                String idadeStr = editIdade.getText().toString().trim();
                String alturaStr = editAltura.getText().toString().trim();
                String calObjStr = editCalObj.getText().toString().trim();

                if (!nome.isEmpty()) user.setNome(nome);
                if (!idadeStr.isEmpty()) user.setIdade(Integer.parseInt(idadeStr));
                if (!alturaStr.isEmpty()) user.setAltura(Float.parseFloat(alturaStr));
                if (!calObjStr.isEmpty()) user.setObjetivoCaloricodiario(Integer.parseInt(calObjStr));

                viewModel.atualizarPerfil(user);
                Toast.makeText(requireContext(), "Perfil atualizado", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
