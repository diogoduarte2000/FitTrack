package com.fittrack.app.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.fittrack.app.model.AguaRegisto;

@Dao
public interface AguaDao {

    @Insert
    void insert(AguaRegisto registo);

    @Update
    void update(AguaRegisto registo);

    @Query("SELECT * FROM agua_registos WHERE userId = :userId AND data = :data LIMIT 1")
    LiveData<AguaRegisto> getByDia(int userId, long data);

    @Query("SELECT * FROM agua_registos WHERE userId = :userId AND data = :data LIMIT 1")
    AguaRegisto getByDiaSync(int userId, long data);

    @Query("SELECT COALESCE(copos, 0) FROM agua_registos WHERE userId = :userId AND data = :data LIMIT 1")
    LiveData<Integer> getCoposHoje(int userId, long data);

    @Query("SELECT COALESCE(copos, 0) FROM agua_registos WHERE userId = :userId AND data = :data LIMIT 1")
    int getCoposHojeSync(int userId, long data);
}
