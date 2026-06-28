package com.benediktus.endemikdb.utils;

import android.content.Context;

import androidx.room.Room;

import com.benediktus.endemikdb.database.AppDatabase;

public class DatabaseClient {

    private static AppDatabase database;

    public static AppDatabase getInstance(Context context) {

        if (database == null) {

            database = Room.databaseBuilder(
                            context,
                            AppDatabase.class,
                            "endemik_database"
                    )
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries()
                    .build();
        }

        return database;
    }
}