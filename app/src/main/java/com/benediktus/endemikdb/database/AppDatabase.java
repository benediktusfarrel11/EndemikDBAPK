package com.benediktus.endemikdb.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(
        entities = {
                EndemikEntity.class,
                FavoriteEntity.class
        },
        version = 2,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    public abstract EndemikDao endemikDao();

    public abstract FavoriteDao favoriteDao();
}