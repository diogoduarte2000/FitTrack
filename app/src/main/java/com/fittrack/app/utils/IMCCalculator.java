package com.fittrack.app.utils;

public class IMCCalculator {

    /**
     * Calcula o IMC (Índice de Massa Corporal)
     * @param peso em kg
     * @param alturaCm em centímetros
     * @return valor do IMC
     */
    public static float calcular(float peso, float alturaCm) {
        if (alturaCm <= 0 || peso <= 0) return 0;
        float alturaM = alturaCm / 100f;
        return peso / (alturaM * alturaM);
    }

    /**
     * Retorna a classificação do IMC em português
     */
    public static String classificar(float imc) {
        if (imc <= 0) return "";
        if (imc < 18.5f) return "Abaixo do peso";
        if (imc < 25.0f) return "Normal";
        if (imc < 30.0f) return "Sobrepeso";
        return "Obesidade";
    }

    /**
     * Retorna um índice de cor para a classificação do IMC
     * 0 = Abaixo, 1 = Normal, 2 = Sobrepeso, 3 = Obesidade
     */
    public static int getCorIndex(float imc) {
        if (imc < 18.5f) return 0;
        if (imc < 25.0f) return 1;
        if (imc < 30.0f) return 2;
        return 3;
    }
}
