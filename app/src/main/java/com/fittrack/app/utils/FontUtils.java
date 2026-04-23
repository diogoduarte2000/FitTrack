package com.fittrack.app.utils;

import android.content.Context;
import android.graphics.Typeface;

/**
 * Utility para carregar a fonte dot-matrix estilo Nothing OS.
 * Carrega de assets/fonts/dotmatrix.ttf se disponível,
 * caso contrário usa Typeface.MONOSPACE como fallback.
 */
public class FontUtils {

    private static Typeface dotMatrixFont;

    public static Typeface getDotMatrixFont(Context context) {
        if (dotMatrixFont == null) {
            try {
                dotMatrixFont = Typeface.createFromAsset(
                    context.getAssets(), "fonts/dotmatrix.ttf"
                );
            } catch (Exception e) {
                // Fallback para monospace se o ficheiro não existir
                dotMatrixFont = Typeface.MONOSPACE;
            }
        }
        return dotMatrixFont;
    }
}
