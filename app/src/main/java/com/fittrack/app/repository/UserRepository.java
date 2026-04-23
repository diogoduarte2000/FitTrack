package com.fittrack.app.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.fittrack.app.dao.UserDao;
import com.fittrack.app.database.FitTrackDatabase;
import com.fittrack.app.model.User;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UserRepository {

    private final UserDao userDao;
    private final ExecutorService executor;

    public UserRepository(Application application) {
        FitTrackDatabase db = FitTrackDatabase.getInstance(application);
        userDao = db.userDao();
        executor = Executors.newSingleThreadExecutor();
    }

    public LiveData<User> getUser() {
        return userDao.getUser();
    }

    public void insert(User user, OnUserInsertedCallback callback) {
        executor.execute(() -> {
            long id = userDao.insert(user);
            if (callback != null) {
                callback.onInserted((int) id);
            }
        });
    }

    public void update(User user) {
        executor.execute(() -> userDao.update(user));
    }

    public void getUserCount(OnCountCallback callback) {
        executor.execute(() -> {
            int count = userDao.getUserCount();
            if (callback != null) {
                callback.onCount(count);
            }
        });
    }

    public interface OnUserInsertedCallback {
        void onInserted(int userId);
    }

    public interface OnCountCallback {
        void onCount(int count);
    }
}
