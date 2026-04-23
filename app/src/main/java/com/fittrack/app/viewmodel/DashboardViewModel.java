package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;

import com.fittrack.app.model.*;
import com.fittrack.app.repository.*;
import com.fittrack.app.utils.DateUtils;

public class DashboardViewModel extends AndroidViewModel {

    private final UserRepository userRepository;
    private final PesoRepository pesoRepository;
    private final CaloriasRepository caloriasRepository;
    private final AguaRepository aguaRepository;
    private final TreinoRepository treinoRepository;

    private LiveData<User> user;

    public DashboardViewModel(@NonNull Application application) {
        super(application);
        userRepository = new UserRepository(application);
        pesoRepository = new PesoRepository(application);
        caloriasRepository = new CaloriasRepository(application);
        aguaRepository = new AguaRepository(application);
        treinoRepository = new TreinoRepository(application);
        user = userRepository.getUser();
    }

    public LiveData<User> getUser() {
        return user;
    }

    public LiveData<PesoRegisto> getUltimoPeso(int userId) {
        return pesoRepository.getLatest(userId);
    }

    public LiveData<Integer> getCaloriasHoje(int userId) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return caloriasRepository.getTotalDia(userId, inicio, fim);
    }

    public LiveData<Integer> getCoposHoje(int userId) {
        return aguaRepository.getCoposHoje(userId);
    }

    public LiveData<TreinoRegisto> getUltimoTreino(int userId) {
        return treinoRepository.getUltimo(userId);
    }

    public LiveData<Integer> getCaloriasQueimadas(int userId) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return treinoRepository.getCaloriasQueimadas(userId, inicio, fim);
    }

    public void getVariacaoPeso(int userId, PesoRepository.OnVariacaoCallback callback) {
        pesoRepository.getVariacao(userId, callback);
    }
}
