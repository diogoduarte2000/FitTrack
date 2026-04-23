package com.fittrack.app.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.fittrack.app.model.TreinoRegisto;

import java.util.List;

@Dao
public interface TreinoDao {

    @Insert
    void insert(TreinoRegisto registo);

    @Delete
    void delete(TreinoRegisto registo);

    @Query("SELECT * FROM treino_registos WHERE userId = :userId ORDER BY data DESC")
    LiveData<List<TreinoRegisto>> getAllByUser(int userId);

    @Query("SELECT * FROM treino_registos WHERE userId = :userId AND tipo = :tipo ORDER BY data DESC")
    LiveData<List<TreinoRegisto>> getByTipo(int userId, String tipo);

    @Query("SELECT * FROM treino_registos WHERE userId = :userId ORDER BY data DESC LIMIT 1")
    LiveData<TreinoRegisto> getUltimo(int userId);

    @Query("SELECT * FROM treino_registos WHERE userId = :userId AND data >= :inicio AND data < :fim ORDER BY data DESC")
    LiveData<List<TreinoRegisto>> getBySemana(int userId, long inicio, long fim);

    @Query("SELECT COALESCE(SUM(calorias), 0) FROM treino_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    LiveData<Integer> getCaloriasQueimadas(int userId, long inicio, long fim);

    @Query("SELECT COALESCE(SUM(calorias), 0) FROM treino_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    int getCaloriasQueimadasSync(int userId, long inicio, long fim);

    @Query("SELECT COUNT(*) FROM treino_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    LiveData<Integer> getCountSemana(int userId, long inicio, long fim);

    @Query("SELECT COALESCE(SUM(duracao), 0) FROM treino_registos WHERE userId = :userId AND data >= :inicio AND data < :fim")
    LiveData<Integer> getTotalMinutos(int userId, long inicio, long fim);
}
