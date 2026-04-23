package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.MetaDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.Meta;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MetaRepository {

    private final MetaDao metaDao;
    private final ExecutorService executor;

    public MetaRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        metaDao = db.metaDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public void insert(Meta meta) {
        executor.execute(() -> metaDao.insert(meta));
    }

    public void update(Meta meta) {
        executor.execute(() -> metaDao.update(meta));
    }

    public void delete(Meta meta) {
        executor.execute(() -> metaDao.delete(meta));
    }

    public LiveData<List<Meta>> getAllByUser(int userId) {
        return metaDao.getAllByUser(userId);
    }

    public LiveData<Meta> getByTipo(int userId, String tipo) {
        return metaDao.getByTipo(userId, tipo);
    }
}
