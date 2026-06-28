package com.benediktus.endemikdb.models;

import com.google.gson.annotations.SerializedName;

public class Endemik {

    @SerializedName("id")
    private String id;

    @SerializedName("tipe")
    private String tipe;

    @SerializedName("nama")
    private String nama;

    @SerializedName("nama_latin")
    private String namaLatin;

    @SerializedName("famili")
    private String famili;

    @SerializedName("genus")
    private String genus;

    @SerializedName("deskripsi")
    private String deskripsi;

    @SerializedName("asal")
    private String asal;

    @SerializedName("sebaran")
    private String sebaran;

    @SerializedName("foto")
    private String foto;

    @SerializedName("status")
    private String status;


    public String getId() {
        return id;
    }

    public String getTipe() {
        return tipe;
    }

    public String getNama() {
        return nama;
    }

    public String getNamaLatin() {
        return namaLatin;
    }

    public String getFamili() {
        return famili;
    }

    public String getGenus() {
        return genus;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getAsal() {
        return asal;
    }

    public String getSebaran() {
        return sebaran;
    }

    public String getFoto() {
        return foto;
    }

    public String getStatus() {
        return status;
    }
}