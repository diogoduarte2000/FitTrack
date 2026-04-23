package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.PesoRegisto;
import com.fittrack.app.model.User;
import com.fittrack.app.repository.PesoRepository;
import com.fittrack.app.repository.UserRepository;
import com.fittrack.app.utils.IMCCalculator;

import java.util.List;

public class PesoViewModel extends AndroidViewModel {

    private final PesoRepository pesoRepository;
    private final UserRepository userRepository;

    public PesoViewModel(@NonNull Application application) {
        super(application);
        pesoRepository = new PesoRepository(application);
        userRepository = new UserRepository(application);
    }

    public LiveData<User> getUser() {
        return userRepository.getUser();
    }

    public void adicionarPeso(int userId, float peso, float alturaCm) {
        float imc = IMCCalculator.calcular(peso, alturaCm);
        PesoRegisto registo = new PesoRegisto(userId, peso, System.currentTimeMillis(), imc);
        pesoRepository.insert(registo);
    }

    public void eliminarPeso(PesoRegisto registo) {
        pesoRepository.delete(registo);
    }

    public LiveData<PesoRegisto> getUltimoPeso(int userId) {
        return pesoRepository.getLatest(userId);
    }

    public LiveData<List<PesoRegisto>> getHistorico(int userId) {
        return pesoRepository.getAllByUser(userId);
    }

    public LiveData<List<PesoRegisto>> getDesde(int userId, long desde) {
        return pesoRepository.getDesde(userId, desde);
    }
}
