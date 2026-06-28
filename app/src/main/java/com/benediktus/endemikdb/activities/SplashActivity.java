package com.benediktus.endemikdb.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import com.benediktus.endemikdb.R;
import com.benediktus.endemikdb.api.ApiService;
import com.benediktus.endemikdb.api.RetrofitClient;
import com.benediktus.endemikdb.database.EndemikEntity;
import com.benediktus.endemikdb.models.Endemik;
import com.benediktus.endemikdb.utils.DatabaseClient;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class SplashActivity extends AppCompatActivity {

    private static final String TAG = "API_TEST";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        testApi();
    }

    private void moveToHome() {

        new Handler().postDelayed(() -> {

            Intent intent =
                    new Intent(
                            SplashActivity.this,
                            HomeActivity.class
                    );

            startActivity(intent);

            finish();

        }, 2000);
    }

    private void testApi() {

        ApiService apiService =
                RetrofitClient
                        .getClient()
                        .create(ApiService.class);

        Call<List<Endemik>> call =
                apiService.getEndemikData();

        call.enqueue(new Callback<List<Endemik>>() {

            @Override
            public void onResponse(
                    Call<List<Endemik>> call,
                    Response<List<Endemik>> response) {

                if (response.isSuccessful()
                        && response.body() != null) {

                    List<Endemik> data =
                            response.body();

                    List<EndemikEntity> entities =
                            new ArrayList<>();

                    for (Endemik item : data) {

                        EndemikEntity entity =
                                new EndemikEntity();

                        entity.id = item.getId();
                        entity.tipe = item.getTipe();
                        entity.nama = item.getNama();
                        entity.namaLatin = item.getNamaLatin();
                        entity.famili = item.getFamili();
                        entity.genus = item.getGenus();
                        entity.deskripsi = item.getDeskripsi();
                        entity.asal = item.getAsal();
                        entity.sebaran = item.getSebaran();
                        entity.foto = item.getFoto();
                        entity.status = item.getStatus();

                        entities.add(entity);
                    }

                    DatabaseClient
                            .getInstance(
                                    SplashActivity.this
                            )
                            .endemikDao()
                            .insertAll(entities);

                    moveToHome();

                } else {

                    moveToHome();
                }
            }

            @Override
            public void onFailure(
                    Call<List<Endemik>> call,
                    Throwable t) {

                Log.e(
                        TAG,
                        t.getMessage()
                );

                moveToHome();
            }
        });
    }
}