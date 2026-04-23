package com.fittrack.app.notifications;

import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.fittrack.app.FitTrackApplication;
import com.fittrack.app.R;

public class PesoReminderWorker extends Worker {

    public PesoReminderWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(
                getApplicationContext(), FitTrackApplication.CHANNEL_PESO)
            .setSmallIcon(R.drawable.ic_peso)
            .setContentTitle(getApplicationContext().getString(R.string.notif_peso_titulo))
            .setContentText(getApplicationContext().getString(R.string.notif_peso_texto))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getApplicationContext()
                .getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(1002, builder.build());

        return Result.success();
    }
}
