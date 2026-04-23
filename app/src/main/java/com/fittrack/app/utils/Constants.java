package com.fittrack.app.utils;

public class Constants {

    // SharedPreferences
    public static final String PREFS_NAME = "fittrack_prefs";
    public static final String KEY_ONBOARDED = "is_onboarded";
    public static final String KEY_USER_ID = "user_id";
    public static final String KEY_DARK_MODE = "dark_mode";

    // Valores padrão
    public static final int DEFAULT_OBJETIVO_CALORICO = 2000;
    public static final int DEFAULT_OBJETIVO_AGUA = 8;
    public static final int DEFAULT_OBJETIVO_TREINOS = 3;
    public static final float DEFAULT_LITROS_POR_COPO = 0.25f; // 250ml

    // WorkManager Tags
    public static final String WORK_TAG_AGUA = "work_agua_reminder";
    public static final String WORK_TAG_PESO = "work_peso_reminder";
    public static final String WORK_TAG_MOTIVACAO = "work_motivacao";
    public static final String WORK_TAG_METAS = "work_metas_check";

    // Intervalos de notificação (em horas)
    public static final int DEFAULT_AGUA_INTERVALO = 2;

    // Tipos de treino
    public static final String TIPO_CARDIO = "Cardio";
    public static final String TIPO_MUSCULACAO = "Musculação";
    public static final String TIPO_FLEXIBILIDADE = "Flexibilidade";

    // Tipos de refeição
    public static final String REFEICAO_PEQUENO_ALMOCO = "Pequeno-almoço";
    public static final String REFEICAO_ALMOCO = "Almoço";
    public static final String REFEICAO_JANTAR = "Jantar";
    public static final String REFEICAO_SNACKS = "Snacks";

    // Tipos de meta
    public static final String META_PESO = "Peso";
    public static final String META_CALORIAS = "Calorias";
    public static final String META_TREINOS = "Treinos";
    public static final String META_HIDRATACAO = "Hidratação";
}
