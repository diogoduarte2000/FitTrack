package com.fittrack.app.ui.peso;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.fittrack.app.R;
import com.fittrack.app.model.PesoRegisto;
import com.fittrack.app.utils.Constants;
import com.fittrack.app.utils.DateUtils;
import com.fittrack.app.utils.IMCCalculator;
import com.fittrack.app.viewmodel.PesoViewModel;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

public class PesoFragment extends Fragment {

    private PesoViewModel viewModel;
    private int userId;
    private float userAltura;

    private TextView pesoPesoAtual, pesoIMCValor, pesoIMCClassif;
    private LineChart pesoChart;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_peso, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(PesoViewModel.class);

        SharedPreferences prefs = requireContext().getSharedPreferences(Constants.PREFS_NAME, 0);
        userId = prefs.getInt(Constants.KEY_USER_ID, 1);

        initViews(view);
        setupChart();
        setupListeners(view);
        observeData();
    }

    private void initViews(View view) {
        pesoPesoAtual = view.findViewById(R.id.pesoPesoAtual);
        pesoIMCValor = view.findViewById(R.id.pesoIMCValor);
        pesoIMCClassif = view.findViewById(R.id.pesoIMCClassif);
        pesoChart = view.findViewById(R.id.pesoChart);
    }

    private void setupChart() {
        pesoChart.setTouchEnabled(true);
        pesoChart.setDragEnabled(true);
        pesoChart.setScaleEnabled(false);
        pesoChart.setPinchZoom(false);
        pesoChart.setDrawGridBackground(false);
        pesoChart.getDescription().setEnabled(false);
        pesoChart.getLegend().setEnabled(false);
        pesoChart.setExtraBottomOffset(8f);

        // Nothing style: minimal, monochrome
        int textColor = ContextCompat.getColor(requireContext(), R.color.on_surface_variant);
        int gridColor = ContextCompat.getColor(requireContext(), R.color.outline);

        XAxis xAxis = pesoChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setTextColor(textColor);
        xAxis.setDrawGridLines(false);
        xAxis.setDrawAxisLine(true);
        xAxis.setAxisLineColor(gridColor);
        xAxis.setGranularity(1f);

        pesoChart.getAxisLeft().setTextColor(textColor);
        pesoChart.getAxisLeft().setDrawGridLines(true);
        pesoChart.getAxisLeft().setGridColor(gridColor);
        pesoChart.getAxisLeft().setAxisLineColor(gridColor);
        pesoChart.getAxisRight().setEnabled(false);
    }

    private void setupListeners(View view) {
        // Add weight button
        view.findViewById(R.id.btnAddPeso).setOnClickListener(v -> showAddPesoDialog());

        // Period chips
        ChipGroup chipGroup = view.findViewById(R.id.chipGroupPeriodo);
        chipGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.contains(R.id.chip30dias)) {
                loadChart(30);
            } else if (checkedIds.contains(R.id.chip90dias)) {
                loadChart(90);
            }
        });
    }

    private void observeData() {
        // User height for IMC
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                userAltura = user.getAltura();
            }
        });

        // Latest weight
        viewModel.getUltimoPeso(userId).observe(getViewLifecycleOwner(), peso -> {
            if (peso != null) {
                pesoPesoAtual.setText(String.format("%.1f", peso.getPeso()));
                pesoIMCValor.setText(String.format("%.1f", peso.getImc()));
                pesoIMCClassif.setText(IMCCalculator.classificar(peso.getImc()));

                // Color-code IMC
                int[] imcColors = {
                    R.color.imc_underweight, R.color.imc_normal,
                    R.color.imc_overweight, R.color.imc_obese
                };
                int idx = IMCCalculator.getCorIndex(peso.getImc());
                pesoIMCClassif.setTextColor(ContextCompat.getColor(requireContext(), imcColors[idx]));
            }
        });

        // Default chart: 30 days
        loadChart(30);
    }

    private void loadChart(int dias) {
        long desde = DateUtils.getDiasAtras(dias);
        viewModel.getDesde(userId, desde).observe(getViewLifecycleOwner(), registos -> {
            if (registos != null && !registos.isEmpty()) {
                updateChart(registos);
            }
        });
    }

    private void updateChart(List<PesoRegisto> registos) {
        List<Entry> entries = new ArrayList<>();
        for (int i = 0; i < registos.size(); i++) {
            entries.add(new Entry(i, registos.get(i).getPeso()));
        }

        int lineColor = ContextCompat.getColor(requireContext(), R.color.chart_line);
        int accentColor = ContextCompat.getColor(requireContext(), R.color.nothing_red);

        LineDataSet dataSet = new LineDataSet(entries, "Peso");
        dataSet.setColor(lineColor);
        dataSet.setLineWidth(2f);
        dataSet.setCircleColor(lineColor);
        dataSet.setCircleRadius(3f);
        dataSet.setDrawCircleHole(false);
        dataSet.setDrawValues(false);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        dataSet.setDrawFilled(false);
        dataSet.setHighLightColor(accentColor);

        // Highlight last point with red
        if (!entries.isEmpty()) {
            dataSet.setCircleColors(new ArrayList<Integer>() {{
                for (int i = 0; i < entries.size() - 1; i++) add(lineColor);
                add(accentColor);
            }});
        }

        LineData data = new LineData(dataSet);
        pesoChart.setData(data);
        pesoChart.animateX(500);
        pesoChart.invalidate();
    }

    private void showAddPesoDialog() {
        View dialogView = LayoutInflater.from(requireContext()).inflate(
            android.R.layout.simple_list_item_1, null);
        // Simple dialog with edit text
        EditText editText = new EditText(requireContext());
        editText.setHint("Peso (kg)");
        editText.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        editText.setPadding(64, 32, 64, 32);

        new MaterialAlertDialogBuilder(requireContext())
            .setTitle(getString(R.string.peso_adicionar))
            .setView(editText)
            .setPositiveButton(getString(R.string.guardar), (dialog, which) -> {
                String text = editText.getText().toString().trim();
                if (!text.isEmpty()) {
                    float peso = Float.parseFloat(text);
                    viewModel.adicionarPeso(userId, peso, userAltura);
                }
            })
            .setNegativeButton(getString(R.string.cancelar), null)
            .show();
    }
}
