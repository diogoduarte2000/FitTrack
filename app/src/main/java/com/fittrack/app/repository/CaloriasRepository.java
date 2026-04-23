package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.CaloriasDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.CaloriasRegisto;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CaloriasRepository {

    private final CaloriasDao caloriasDao;
    private final ExecutorService executor;

    public CaloriasRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        caloriasDao = db.caloriasDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(CaloriasRegisto registo) {
        executor.execute(() -> caloriasDao.insert(registo));
    }

    public void delete(CaloriasRegisto registo) {
        executor.execute(() -> caloriasDao.delete(registo));
    }

    public LiveData<List<CaloriasRegisto>> getByDia(int userId, long inicio, long fim) {
        return caloriasDao.getByDia(userId, inicio, fim);
    }

    public LiveData<List<CaloriasRegisto>> getByDiaETipo(int userId, String tipo, long inicio, long fim) {
        return caloriasDao.getByDiaETipo(userId, tipo, inicio, fim);
    }

    public LiveData<Integer> getTotalDia(int userId, long inicio, long fim) {
        return caloriasDao.getTotalDia(userId, inicio, fim);
    }

    public LiveData<List<CaloriasRegisto>> getDesde(int userId, long desde) {
        return caloriasDao.getDesde(userId, desde);
    }
}
