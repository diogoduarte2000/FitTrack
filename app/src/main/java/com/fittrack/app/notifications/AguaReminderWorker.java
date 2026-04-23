package com.fittrack.app.notifications;

import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.fittrack.app.FitTrackApplication;
import com.fittrack.app.R;

public class AguaReminderWorker extends Worker {

    public AguaReminderWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        NotificationCompat.Builder builder = new NotificationCompat.Builder(
                getApplicationContext(), FitTrackApplication.CHANNEL_AGUA)
            .setSmallIcon(R.drawable.ic_agua)
            .setContentTitle(getApplicationContext().getString(R.string.notif_agua_titulo))
            .setContentText(getApplicationContext().getString(R.string.notif_agua_texto))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getApplicationContext()
                .getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(1001, builder.build());

        return Result.success();
    }
}
