package com.example.albadiabetes;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Glucosa.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract GlucosaDao glucosaDao();
}