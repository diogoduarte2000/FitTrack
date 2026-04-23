package com.fittrack.app.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.fittrack.app.dao.*;
import com.fittrack.app.model.*;

@Database(
    entities = {
        User.class,
        PesoRegisto.class,
        CaloriasRegisto.class,
        AguaRegisto.class,
        TreinoRegisto.class,
        Meta.class
    },
    version = 1,
    exportSchema = false
)
public abstract class FitTrackDatabase extends RoomDatabase {

    private static volatile FitTrackDatabase INSTANCE;

    // DAOs
    public abstract UserDao userDao();
    public abstract PesoDao pesoDao();
    public abstract CaloriasDao caloriasDao();
    public abstract AguaDao aguaDao();
    public abstract TreinoDao treinoDao();
    public abstract MetaDao metaDao();

    public static FitTrackDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (FitTrackDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        FitTrackDatabase.class,
                        "fittrack_database"
                    )
                    .fallbackToDestructiveMigration()
                    .build();
                }
            }
        }
        return INSTANCE;
    }
}
