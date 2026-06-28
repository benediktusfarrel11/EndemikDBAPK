package com.benediktus.endemikdb.database;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "endemik_table")
public class EndemikEntity {

    @PrimaryKey
    @NonNull
    public String id;

    public String tipe;
    public String nama;
    public String namaLatin;
    public String famili;
    public String genus;
    public String deskripsi;
    public String asal;
    public String sebaran;
    public String foto;
    public String status;
}