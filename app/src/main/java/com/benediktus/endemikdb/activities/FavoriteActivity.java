package com.benediktus.endemikdb.activities;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.benediktus.endemikdb.R;
import com.benediktus.endemikdb.adapters.FavoriteAdapter;
import com.benediktus.endemikdb.database.FavoriteEntity;
import com.benediktus.endemikdb.utils.DatabaseClient;

import java.util.List;

public class FavoriteActivity extends AppCompatActivity {

    RecyclerView recyclerFavorite;
    ImageButton btnBackFavorite;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorite);

        recyclerFavorite =
                findViewById(R.id.recyclerFavorite);

        btnBackFavorite =
                findViewById(R.id.btnBackFavorite);

        loadFavoriteData();

        btnBackFavorite.setOnClickListener(v -> finish());
    }

    private void loadFavoriteData() {

        List<FavoriteEntity> data =
                DatabaseClient
                        .getInstance(this)
                        .favoriteDao()
                        .getAllFavorite();

        FavoriteAdapter adapter =
                new FavoriteAdapter(data);

        recyclerFavorite.setLayoutManager(
                new LinearLayoutManager(this)
        );

        recyclerFavorite.setAdapter(adapter);
    }
}