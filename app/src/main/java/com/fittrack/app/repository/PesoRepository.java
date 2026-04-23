package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.PesoDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.PesoRegisto;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PesoRepository {

    private final PesoDao pesoDao;
    private final ExecutorService executor;

    public PesoRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        pesoDao = db.pesoDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(PesoRegisto registo) {
        executor.execute(() -> pesoDao.insert(registo));
    }

    public void delete(PesoRegisto registo) {
        executor.execute(() -> pesoDao.delete(registo));
    }

    public LiveData<List<PesoRegisto>> getAllByUser(int userId) {
        return pesoDao.getAllByUser(userId);
    }

    public LiveData<PesoRegisto> getLatest(int userId) {
        return pesoDao.getLatest(userId);
    }

    public LiveData<List<PesoRegisto>> getDesde(int userId, long desde) {
        return pesoDao.getDesde(userId, desde);
    }

    public void getVariacao(int userId, OnVariacaoCallback callback) {
        executor.execute(() -> {
            List<PesoRegisto> ultimos = pesoDao.getUltimosDois(userId);
            if (ultimos != null && ultimos.size() >= 2) {
                float variacao = ultimos.get(0).getPeso() - ultimos.get(1).getPeso();
                callback.onResult(variacao);
            } else {
                callback.onResult(0f);
            }
        });
    }

    public interface OnVariacaoCallback {
        void onResult(float variacao);
    }
}
