package com.fittrack.app.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.fittrack.app.model.User;
import com.fittrack.app.repository.UserRepository;

public class PerfilViewModel extends AndroidViewModel {

    private final UserRepository userRepository;
    private final LiveData<User> user;

    public PerfilViewModel(@NonNull Application application) {
        super(application);
        userRepository = new UserRepository(application);
        user = userRepository.getUser();
    }

    public LiveData<User> getUser() {
        return user;
    }

    public void atualizarPerfil(User user) {
        userRepository.update(user);
    }
}
