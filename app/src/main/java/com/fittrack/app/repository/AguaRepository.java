package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.AguaDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.AguaRegisto;
import com.fittrack.app.utils.DateUtils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AguaRepository {

    private final AguaDao aguaDao;
    private final ExecutorService executor;

    public AguaRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        aguaDao = db.aguaDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<AguaRegisto> getHoje(int userId) {
        long hoje = DateUtils.getInicioDodia();
        return aguaDao.getByDia(userId, hoje);
    }

    public LiveData<Integer> getCoposHoje(int userId) {
        long hoje = DateUtils.getInicioDodia();
        return aguaDao.getCoposHoje(userId, hoje);
    }

    /**
     * Adiciona um copo. Cria registo do dia se não existir, ou incrementa.
     */
    public void adicionarCopo(int userId) {
        executor.execute(() -> {
            long hoje = DateUtils.getInicioDodia();
            AguaRegisto registo = aguaDao.getByDiaSync(userId, hoje);
            if (registo == null) {
                registo = new AguaRegisto(userId, 1, hoje);
                aguaDao.insert(registo);
            } else {
                registo.setCopos(registo.getCopos() + 1);
                aguaDao.update(registo);
            }
        });
    }

    /**
     * Remove um copo (mínimo 0).
     */
    public void removerCopo(int userId) {
        executor.execute(() -> {
            long hoje = DateUtils.getInicioDodia();
            AguaRegisto registo = aguaDao.getByDiaSync(userId, hoje);
            if (registo != null && registo.getCopos() > 0) {
                registo.setCopos(registo.getCopos() - 1);
                aguaDao.update(registo);
            }
        });
    }
}
