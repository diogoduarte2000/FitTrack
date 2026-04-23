package com.fittrack.app.notifications;

import android.app.NotificationManager;
import android.content.Context;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import com.fittrack.app.FitTrackApplication;
import com.fittrack.app.R;
import com.fittrack.app.dao.MetaDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.Meta;

import java.util.List;

public class MetaAlertWorker extends Worker {

    public MetaAlertWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        FitTrackDatabase db = FitTrackDatabase.getInstance(getApplicationContext());
        MetaDao metaDao = db.metaDao();

        // Verificar metas do userId 1 (single-user app)
        // Em produção, buscar userId dos SharedPreferences
        String[] tipos = {"Peso", "Calorias", "Treinos", "Hidratação"};
        for (String tipo : tipos) {
            Meta meta = metaDao.getByTipoSync(1, tipo);
            if (meta != null && meta.isAtingida()) {
                showGoalAchievedNotification(tipo);
            }
        }

        return Result.success();
    }

    private void showGoalAchievedNotification(String tipo) {
        String texto = String.format(
            getApplicationContext().getString(R.string.notif_meta_texto), tipo);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(
                getApplicationContext(), FitTrackApplication.CHANNEL_METAS)
            .setSmallIcon(R.drawable.ic_metas)
            .setContentTitle(getApplicationContext().getString(R.string.notif_meta_titulo))
            .setContentText(texto)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true);

        NotificationManager manager = (NotificationManager) getApplicationContext()
                .getSystemService(Context.NOTIFICATION_SERVICE);
        manager.notify(1004 + tipo.hashCode(), builder.build());
    }
}
