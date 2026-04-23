package com.fittrack.app.notifications;

import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.fittrack.app.FitTrackApplication;
import com.fittrack.app.R;

public class MotivacaoWorker extends Worker {

    public MotivacaoWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        // Selecionar mensagem aleatória
        String[] mensagens = getApplicationContext().getResources()
                .getStringArray(R.array.mensagens_motivacao);
        int index = (int) (Math.random() * mensagens.length);
        String mensagem = mensagens[index];

        NotificationCompat.Builder builder = new NotificationCompat.Builder(
                getApplicationContext(), FitTrackApplication.CHANNEL_MOTIVACAO)
            .setSmallIcon(R.drawable.ic_metas)
            .setContentTitle("💪 Motivação do dia")
            .setContentText(mensagem)
            .setStyle(new NotificationCompat.BigTextStyle().bigText(mensagem))
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getApplicationContext()
                .getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(1003, builder.build());

        return Result.success();
    }
}
