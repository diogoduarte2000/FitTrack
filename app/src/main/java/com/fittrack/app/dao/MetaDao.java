package com.fittrack.app.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;
import androidx.room.Query;

import com.fittrack.app.model.Meta;

import java.util.List;

@Dao
public interface MetaDao {

    @Insert
    void insert(Meta meta);

    @Update
    void update(Meta meta);

    @Delete
    void delete(Meta meta);

    @Query("SELECT * FROM metas WHERE userId = :userId ORDER BY id DESC")
    LiveData<List<Meta>> getAllByUser(int userId);

    @Query("SELECT * FROM metas WHERE userId = :userId AND tipo = :tipo LIMIT 1")
    LiveData<Meta> getByTipo(int userId, String tipo);

    @Query("SELECT * FROM metas WHERE userId = :userId AND tipo = :tipo LIMIT 1")
    Meta getByTipoSync(int userId, String tipo);
}
