package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.Meta;
import com.fittrack.app.repository.MetaRepository;

import java.util.List;

public class MetaViewModel extends AndroidViewModel {

    private final MetaRepository metaRepository;

    public MetaViewModel(@NonNull Application application) {
        super(application);
        metaRepository = new MetaRepository(application);
    }

    public void adicionarMeta(Meta meta) {
        metaRepository.insert(meta);
    }

    public void atualizarMeta(Meta meta) {
        metaRepository.update(meta);
    }

    public void eliminarMeta(Meta meta) {
        metaRepository.delete(meta);
    }

    public LiveData<List<Meta>> getMetas(int userId) {
        return metaRepository.getAllByUser(userId);
    }

    public LiveData<Meta> getMetaPorTipo(int userId, String tipo) {
        return metaRepository.getByTipo(userId, tipo);
    }
}
