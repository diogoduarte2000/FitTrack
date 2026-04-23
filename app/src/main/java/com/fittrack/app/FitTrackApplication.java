package com.fittrack.app;

import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;

public class FitTrackApplication extends Application {

    public static final String CHANNEL_AGUA = "channel_agua";
    public static final String CHANNEL_PESO = "channel_peso";
    public static final String CHANNEL_MOTIVACAO = "channel_motivacao";
    public static final String CHANNEL_METAS = "channel_metas";

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannels();
    }

    private void createNotificationChannels() {
        NotificationChannel aguaChannel = new NotificationChannel(
            CHANNEL_AGUA,
            getString(com.fittrack.app.R.string.notif_canal_agua),
            NotificationManager.IMPORTANCE_DEFAULT
        );
        aguaChannel.setDescription("Lembretes periódicos para beber água");

        NotificationChannel pesoChannel = new NotificationChannel(
            CHANNEL_PESO,
            getString(com.fittrack.app.R.string.notif_canal_peso),
            NotificationManager.IMPORTANCE_DEFAULT
        );
        pesoChannel.setDescription("Lembrete diário para registar o peso");

        NotificationChannel motivacaoChannel = new NotificationChannel(
            CHANNEL_MOTIVACAO,
            getString(com.fittrack.app.R.string.notif_canal_motivacao),
            NotificationManager.IMPORTANCE_LOW
        );
        motivacaoChannel.setDescription("Mensagens de motivação diárias");

        NotificationChannel metasChannel = new NotificationChannel(
            CHANNEL_METAS,
            getString(com.fittrack.app.R.string.notif_canal_metas),
            NotificationManager.IMPORTANCE_HIGH
        );
        metasChannel.setDescription("Alertas quando uma meta é atingida");

        NotificationManager manager = getSystemService(NotificationManager.class);
        manager.createNotificationChannel(aguaChannel);
        manager.createNotificationChannel(pesoChannel);
        manager.createNotificationChannel(motivacaoChannel);
        manager.createNotificationChannel(metasChannel);
    }
}
