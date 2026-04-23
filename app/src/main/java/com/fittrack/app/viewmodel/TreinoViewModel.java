package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.TreinoRegisto;
import com.fittrack.app.repository.TreinoRepository;
import com.fittrack.app.utils.DateUtils;

import java.util.List;

public class TreinoViewModel extends AndroidViewModel {

    private final TreinoRepository treinoRepository;

    public TreinoViewModel(@NonNull Application application) {
        super(application);
        treinoRepository = new TreinoRepository(application);
    }

    public void adicionarTreino(TreinoRegisto registo) {
        treinoRepository.insert(registo);
    }

    public void eliminarTreino(TreinoRegisto registo) {
        treinoRepository.delete(registo);
    }

    public LiveData<List<TreinoRegisto>> getTodos(int userId) {
        return treinoRepository.getAllByUser(userId);
    }

    public LiveData<List<TreinoRegisto>> getByTipo(int userId, String tipo) {
        return treinoRepository.getByTipo(userId, tipo);
    }

    public LiveData<TreinoRegisto> getUltimo(int userId) {
        return treinoRepository.getUltimo(userId);
    }

    public LiveData<List<TreinoRegisto>> getTreinosSemana(int userId) {
        long inicio = DateUtils.getInicioSemana();
        long fim = DateUtils.getFimSemana();
        return treinoRepository.getBySemana(userId, inicio, fim);
    }

    public LiveData<Integer> getCaloriasQueimadas(int userId) {
        long inicio = DateUtils.getInicioSemana();
        long fim = DateUtils.getFimSemana();
        return treinoRepository.getCaloriasQueimadas(userId, inicio, fim);
    }

    public LiveData<Integer> getCountSemana(int userId) {
        long inicio = DateUtils.getInicioSemana();
        long fim = DateUtils.getFimSemana();
        return treinoRepository.getCountSemana(userId, inicio, fim);
    }

    public LiveData<Integer> getTotalMinutos(int userId) {
        long inicio = DateUtils.getInicioSemana();
        long fim = DateUtils.getFimSemana();
        return treinoRepository.getTotalMinutos(userId, inicio, fim);
    }
}
