package com.fittrack.app.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.fittrack.app.model.PesoRegisto;

import java.util.List;

@Dao
public interface PesoDao {

    @Insert
    void insert(PesoRegisto registo);

    @Delete
    void delete(PesoRegisto registo);

    @Query("SELECT * FROM peso_registos WHERE userId = :userId ORDER BY data DESC")
    LiveData<List<PesoRegisto>> getAllByUser(int userId);

    @Query("SELECT * FROM peso_registos WHERE userId = :userId ORDER BY data DESC LIMIT 1")
    LiveData<PesoRegisto> getLatest(int userId);

    @Query("SELECT * FROM peso_registos WHERE userId = :userId ORDER BY data DESC LIMIT 1")
    PesoRegisto getLatestSync(int userId);

    @Query("SELECT * FROM peso_registos WHERE userId = :userId AND data >= :desde ORDER BY data ASC")
    LiveData<List<PesoRegisto>> getDesde(int userId, long desde);

    @Query("SELECT * FROM peso_registos WHERE userId = :userId ORDER BY data DESC LIMIT 2")
    List<PesoRegisto> getUltimosDois(int userId);
}
