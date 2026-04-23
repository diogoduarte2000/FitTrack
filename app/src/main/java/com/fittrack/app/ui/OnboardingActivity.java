package com.fittrack.app.ui;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fittrack.app.R;
import com.fittrack.app.model.User;
import com.fittrack.app.repository.UserRepository;
import com.fittrack.app.utils.Constants;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

public class OnboardingActivity extends AppCompatActivity {

    private int currentStep = 1;
    private View step1Indicator, step2Indicator, step3Indicator;

    // Step 1
    private TextInputEditText editNome, editIdade;
    private ChipGroup chipGroupGenero;

    // Step 2
    private View inputAltura;
    private TextInputEditText editAltura;
    private View labelAtividade;
    private ChipGroup chipGroupAtividade;

    // Step 3
    private View labelObjetivo;
    private ChipGroup chipGroupObjetivo;

    private MaterialButton btnProximo;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_onboarding);

        userRepository = new UserRepository(getApplication());
        initViews();
    }

    private void initViews() {
        step1Indicator = findViewById(R.id.step1);
        step2Indicator = findViewById(R.id.step2);
        step3Indicator = findViewById(R.id.step3);

        editNome = findViewById(R.id.editNome);
        editIdade = findViewById(R.id.editIdade);
        chipGroupGenero = findViewById(R.id.chipGroupGenero);

        inputAltura = findViewById(R.id.inputAltura);
        editAltura = findViewById(R.id.editAltura);
        labelAtividade = findViewById(R.id.labelAtividade);
        chipGroupAtividade = findViewById(R.id.chipGroupAtividade);

        labelObjetivo = findViewById(R.id.labelObjetivo);
        chipGroupObjetivo = findViewById(R.id.chipGroupObjetivo);

        btnProximo = findViewById(R.id.btnProximo);
        btnProximo.setOnClickListener(v -> onNextStep());
    }

    private void onNextStep() {
        switch (currentStep) {
            case 1:
                if (validateStep1()) {
                    currentStep = 2;
                    showStep2();
                }
                break;
            case 2:
                if (validateStep2()) {
                    currentStep = 3;
                    showStep3();
                }
                break;
            case 3:
                if (validateStep3()) {
                    saveProfile();
                }
                break;
        }
    }

    private boolean validateStep1() {
        String nome = editNome.getText().toString().trim();
        String idade = editIdade.getText().toString().trim();
        if (nome.isEmpty()) {
            editNome.setError("Introduz o teu nome");
            return false;
        }
        if (idade.isEmpty()) {
            editIdade.setError("Introduz a tua idade");
            return false;
        }
        if (chipGroupGenero.getCheckedChipId() == View.NO_ID) {
            Toast.makeText(this, "Seleciona o teu género", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private boolean validateStep2() {
        String altura = editAltura.getText().toString().trim();
        if (altura.isEmpty()) {
            editAltura.setError("Introduz a tua altura");
            return false;
        }
        if (chipGroupAtividade.getCheckedChipId() == View.NO_ID) {
            Toast.makeText(this, "Seleciona o teu nível de atividade", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private boolean validateStep3() {
        if (chipGroupObjetivo.getCheckedChipId() == View.NO_ID) {
            Toast.makeText(this, "Seleciona o teu objetivo", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    private void showStep2() {
        TextView title = findViewById(R.id.onboardingTitle);
        title.setText(R.string.onboarding_passo2);
        step2Indicator.setBackgroundColor(getColor(R.color.nothing_red));
        inputAltura.setVisibility(View.VISIBLE);
        labelAtividade.setVisibility(View.VISIBLE);
        chipGroupAtividade.setVisibility(View.VISIBLE);
        btnProximo.setText(R.string.onboarding_proximo);
    }

    private void showStep3() {
        TextView title = findViewById(R.id.onboardingTitle);
        title.setText(R.string.onboarding_passo3);
        step3Indicator.setBackgroundColor(getColor(R.color.nothing_red));
        labelObjetivo.setVisibility(View.VISIBLE);
        chipGroupObjetivo.setVisibility(View.VISIBLE);
        btnProximo.setText(R.string.onboarding_concluir);
    }

    private String getSelectedChipText(ChipGroup group) {
        int id = group.getCheckedChipId();
        if (id == View.NO_ID) return "";
        Chip chip = group.findViewById(id);
        return chip != null ? chip.getText().toString() : "";
    }

    private void saveProfile() {
        User user = new User();
        user.setNome(editNome.getText().toString().trim());
        user.setIdade(Integer.parseInt(editIdade.getText().toString().trim()));
        user.setGenero(getSelectedChipText(chipGroupGenero));
        user.setAltura(Float.parseFloat(editAltura.getText().toString().trim()));
        user.setNivelAtividade(getSelectedChipText(chipGroupAtividade));
        user.setObjetivo(getSelectedChipText(chipGroupObjetivo));

        userRepository.insert(user, userId -> {
            SharedPreferences prefs = getSharedPreferences(Constants.PREFS_NAME, MODE_PRIVATE);
            prefs.edit()
                .putBoolean(Constants.KEY_ONBOARDED, true)
                .putInt(Constants.KEY_USER_ID, userId)
                .apply();

            runOnUiThread(() -> {
                Intent intent = new Intent(this, MainActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                finish();
            });
        });
    }
}
