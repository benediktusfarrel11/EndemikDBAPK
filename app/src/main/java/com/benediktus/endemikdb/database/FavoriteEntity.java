package com.benediktus.endemikdb.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "favorite_table")
public class FavoriteEntity {

    @PrimaryKey
    @NonNull
    public String id;

    public String tipe;
    public String nama;
    public String namaLatin;
    public String foto;
}