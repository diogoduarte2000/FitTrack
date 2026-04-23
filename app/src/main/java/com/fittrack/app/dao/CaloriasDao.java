package com.fittrack.app.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.fittrack.app.model.CaloriasRegisto;

import java.util.List;

@Dao
public interface CaloriasDao {

    @Insert
    void insert(CaloriasRegisto registo);

    @Delete
    void delete(CaloriasRegisto registo);

    @Query("SELECT * FROM calorias_registos WHERE userId = :userId AND data >= :inicio AND data < :fim ORDER BY data DESC")
    LiveData<List<CaloriasRegisto>> getByDia(int userId, long inicio, long fim);

    @Query("SELECT * FROM calorias_registos WHERE userId = :userId AND tipo = :tipo AND data >= :inicio AND data < :fim ORDER BY data DESC")
    LiveData<List<CaloriasRegisto>> getByDiaETipo(int userId, String tipo, long inicio, long fim);

    @Query("SELECT COALESCE(SUM(calorias), 0) FROM calorias_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    LiveData<Integer> getTotalDia(int userId, long inicio, long fim);

    @Query("SELECT COALESCE(SUM(calorias), 0) FROM calorias_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    int getTotalDiaSync(int userId, long inicio, long fim);

    @Query("SELECT * FROM calorias_registos WHERE userId = :userId AND data >= :desde ORDER BY data DESC")
    LiveData<List<CaloriasRegisto>> getDesde(int userId, long desde);
}
