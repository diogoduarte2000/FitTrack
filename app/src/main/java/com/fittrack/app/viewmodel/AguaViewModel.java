package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.AguaRegisto;
import com.fittrack.app.model.User;
import com.fittrack.app.repository.AguaRepository;
import com.fittrack.app.repository.UserRepository;

public class AguaViewModel extends AndroidViewModel {

    private final AguaRepository aguaRepository;
    private final UserRepository userRepository;

    public AguaViewModel(@NonNull Application application) {
        super(application);
        aguaRepository = new AguaRepository(application);
        userRepository = new UserRepository(application);
    }

    public LiveData<User> getUser() {
        return userRepository.getUser();
    }

    public LiveData<AguaRegisto> getHoje(int userId) {
        return aguaRepository.getHoje(userId);
    }

    public LiveData<Integer> getCoposHoje(int userId) {
        return aguaRepository.getCoposHoje(userId);
    }

    public void adicionarCopo(int userId) {
        aguaRepository.adicionarCopo(userId);
    }

    public void removerCopo(int userId) {
        aguaRepository.removerCopo(userId);
    }
}
