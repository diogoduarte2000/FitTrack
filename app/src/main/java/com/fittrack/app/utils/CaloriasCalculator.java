package com.fittrack.app.utils;

/**
 * Calculadora de necessidades calóricas diárias
 * baseada na fórmula de Harris-Benedict revisada.
 */
public class CaloriasCalculator {

    /**
     * Calcula a Taxa Metabólica Basal (TMB)
     * @param peso em kg
     * @param alturaCm em cm
     * @param idade em anos
     * @param genero "Masculino" ou "Feminino"
     * @return TMB em kcal
     */
    public static double calcularTMB(float peso, float alturaCm, int idade, String genero) {
        if ("Masculino".equals(genero)) {
            return 88.362 + (13.397 * peso) + (4.799 * alturaCm) - (5.677 * idade);
        } else {
            return 447.593 + (9.247 * peso) + (3.098 * alturaCm) - (4.330 * idade);
        }
    }

    /**
     * Calcula as necessidades calóricas diárias totais
     * @param tmb Taxa Metabólica Basal
     * @param nivelAtividade "Sedentário", "Moderado", "Ativo"
     * @return calorias diárias recomendadas
     */
    public static int calcularNecessidades(double tmb, String nivelAtividade) {
        double multiplicador;
        switch (nivelAtividade) {
            case "Moderado":
                multiplicador = 1.55;
                break;
            case "Ativo":
                multiplicador = 1.725;
                break;
            default: // Sedentário
                multiplicador = 1.2;
                break;
        }
        return (int) Math.round(tmb * multiplicador);
    }

    /**
     * Ajusta calorias com base no objetivo
     * @param necessidades calorias diárias base
     * @param objetivo "Perder peso", "Ganhar músculo", "Manter"
     * @return calorias ajustadas
     */
    public static int ajustarParaObjetivo(int necessidades, String objetivo) {
        switch (objetivo) {
            case "Perder peso":
                return necessidades - 500; // Déficit de ~500 kcal
            case "Ganhar músculo":
                return necessidades + 300; // Superávit de ~300 kcal
            default: // Manter
                return necessidades;
        }
    }
}
