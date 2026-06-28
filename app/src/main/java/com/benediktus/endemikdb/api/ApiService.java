package com.benediktus.endemikdb.api;

import com.benediktus.endemikdb.models.Endemik;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    @GET("endemik.json")
    Call<List<Endemik>> getEndemikData();

}