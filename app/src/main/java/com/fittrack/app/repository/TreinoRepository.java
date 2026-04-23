package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.TreinoDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.TreinoRegisto;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TreinoRepository {

    private final TreinoDao treinoDao;
    private final ExecutorService executor;

    public TreinoRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        treinoDao = db.treinoDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(TreinoRegisto registo) {
        executor.execute(() -> treinoDao.insert(registo));
    }

    public void delete(TreinoRegisto registo) {
        executor.execute(() -> treinoDao.delete(registo));
    }

    public LiveData<List<TreinoRegisto>> getAllByUser(int userId) {
        return treinoDao.getAllByUser(userId);
    }

    public LiveData<List<TreinoRegisto>> getByTipo(int userId, String tipo) {
        return treinoDao.getByTipo(userId, tipo);
    }

    public LiveData<TreinoRegisto> getUltimo(int userId) {
        return treinoDao.getUltimo(userId);
    }

    public LiveData<List<TreinoRegisto>> getBySemana(int userId, long inicio, long fim) {
        return treinoDao.getBySemana(userId, inicio, fim);
    }

    public LiveData<Integer> getCaloriasQueimadas(int userId, long inicio, long fim) {
        return treinoDao.getCaloriasQueimadas(userId, inicio, fim);
    }

    public LiveData<Integer> getCountSemana(int userId, long inicio, long fim) {
        return treinoDao.getCountSemana(userId, inicio, fim);
    }

    public LiveData<Integer> getTotalMinutos(int userId, long inicio, long fim) {
        return treinoDao.getTotalMinutos(userId, inicio, fim);
    }
}
