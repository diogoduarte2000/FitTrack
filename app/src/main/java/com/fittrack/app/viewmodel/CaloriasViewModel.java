package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.CaloriasRegisto;
import com.fittrack.app.model.User;
import com.fittrack.app.repository.CaloriasRepository;
import com.fittrack.app.repository.TreinoRepository;
import com.fittrack.app.repository.UserRepository;
import com.fittrack.app.utils.DateUtils;

import java.util.List;

public class CaloriasViewModel extends AndroidViewModel {

    private final CaloriasRepository caloriasRepository;
    private final TreinoRepository treinoRepository;
    private final UserRepository userRepository;

    public CaloriasViewModel(@NonNull Application application) {
        super(application);
        caloriasRepository = new CaloriasRepository(application);
        treinoRepository = new TreinoRepository(application);
        userRepository = new UserRepository(application);
    }

    public LiveData<User> getUser() {
        return userRepository.getUser();
    }

    public void adicionarRefeicao(int userId, String nome, int calorias, String tipo) {
        CaloriasRegisto registo = new CaloriasRegisto(userId, nome, calorias, tipo, System.currentTimeMillis());
        caloriasRepository.insert(registo);
    }

    public void eliminarRefeicao(CaloriasRegisto registo) {
        caloriasRepository.delete(registo);
    }

    public LiveData<List<CaloriasRegisto>> getRefeicoesDia(int userId) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return caloriasRepository.getByDia(userId, inicio, fim);
    }

    public LiveData<List<CaloriasRegisto>> getRefeicoesPorTipo(int userId, String tipo) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return caloriasRepository.getByDiaETipo(userId, tipo, inicio, fim);
    }

    public LiveData<Integer> getTotalCaloriasHoje(int userId) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return caloriasRepository.getTotalDia(userId, inicio, fim);
    }

    public LiveData<Integer> getCaloriasQueimadas(int userId) {
        long inicio = DateUtils.getInicioDodia();
        long fim = DateUtils.getFimDoDia();
        return treinoRepository.getCaloriasQueimadas(userId, inicio, fim);
    }

    public LiveData<List<CaloriasRegisto>> getHistorico7Dias(int userId) {
        long desde = DateUtils.getDiasAtras(7);
        return caloriasRepository.getDesde(userId, desde);
    }
}
