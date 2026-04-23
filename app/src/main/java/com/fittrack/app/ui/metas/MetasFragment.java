package com.fittrack.app.ui.metas;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.fittrack.app.R;
import com.fittrack.app.model.Meta;
import com.fittrack.app.ui.adapters.MetaAdapter;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.viewmodel.MetaViewModel;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

public class MetasFragment extends Fragment {

    private MetaViewModel viewModel;
    private int userId;
    private MetaAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_metas, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(MetaViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        setupRecyclerView(view);
        setupListeners(view);
        observeData();
    }

    private void setupRecyclerView(View view) {
        RecyclerView recyclerView = view.findViewById(R.id.metasRecyclerView);
        adapter = new MetaAdapter(meta -> viewModel.eliminarMeta(meta));
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        recyclerView.setAdapter(adapter);
    }

    private void setupListeners(View view) {
        view.findViewById(R.id.btnAddMeta).setOnClickListener(v -> showAddMetaDialog());
    }

    private void observeData() {
        viewModel.getMetas(userId).observe(getViewLifecycleOwner(), metas -> {
            if (metas != null) {
                adapter.setMetas(metas);
            }
        });
    }

    private void showAddMetaDialog() {
        LinearLayout layout = new LinearLayout(requireContext());
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(64, 32, 64, 0);

        // Type spinner
        Spinner spinner = new Spinner(requireContext());
        String[] tipos = {Constants.META_PESO, Constants.META_CALORIAS, Constants.META_TREINOS, Constants.META_HIDRATACAO};
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, tipos);
        spinner.setAdapter(spinnerAdapter);
        layout.addView(spinner);

        EditText editObjetivo = new EditText(requireContext());
        editObjetivo.setHint("Valor objetivo");
        editObjetivo.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        layout.addView(editObjetivo);

        new MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.metas_adicionar))
            .setView(layout)
            .setPositiveButton(getString(R.string.guardar), (dialog, which) -> {
                String objStr = editObjetivo.getText().toString().trim();
                if (!objStr.isEmpty()) {
                    String tipo = spinner.getSelectedItem().toString();
                    float objetivo = Float.parseFloat(objStr);
                    Meta meta = new Meta(userId, tipo, 0, objetivo, null);
                    viewModel.adicionarMeta(meta);
                }
            })
            .setNegativeButton(getString(R.string.cancelar), null)
            .show();
    }
}
