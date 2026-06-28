package com.benediktus.endemikdb.activities;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.benediktus.endemikdb.R;
import com.benediktus.endemikdb.adapters.BannerAdapter;
import com.benediktus.endemikdb.adapters.EndemikAdapter;
import com.benediktus.endemikdb.database.EndemikEntity;
import com.benediktus.endemikdb.utils.DatabaseClient;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.List;

public class HomeActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    BottomNavigationView bottomNav;
    ImageView iconFavorite;
    ImageView iconTheme;
    ImageView iconProfile;
    SearchView searchView;
    ViewPager2 bannerSlider;

    Button btnSemua, btnPapua, btnJawa, btnSumatra,
            btnKalimantan, btnSulawesi, btnMaluku, btnNusra;

    String currentType = "Hewan";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        SharedPreferences prefs =
                getSharedPreferences("theme", MODE_PRIVATE);

        boolean darkMode =
                prefs.getBoolean("dark_mode", false);

        if (darkMode) {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_YES
            );
        } else {
            AppCompatDelegate.setDefaultNightMode(
                    AppCompatDelegate.MODE_NIGHT_NO
            );
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        recyclerView = findViewById(R.id.recyclerEndemik);
        bottomNav = findViewById(R.id.bottomNav);
        iconFavorite = findViewById(R.id.iconFavorite);
        iconTheme = findViewById(R.id.iconTheme);
        iconProfile = findViewById(R.id.iconProfile);
        searchView = findViewById(R.id.searchView);
        bannerSlider = findViewById(R.id.bannerSlider);

        btnSemua = findViewById(R.id.btnSemua);
        btnPapua = findViewById(R.id.btnPapua);
        btnJawa = findViewById(R.id.btnJawa);
        btnSumatra = findViewById(R.id.btnSumatra);
        btnKalimantan = findViewById(R.id.btnKalimantan);
        btnSulawesi = findViewById(R.id.btnSulawesi);
        btnMaluku = findViewById(R.id.btnMaluku);
        btnNusra = findViewById(R.id.btnNusra);

        // BANNER SLIDER
        BannerAdapter bannerAdapter =
                new BannerAdapter();

        bannerSlider.setAdapter(
                bannerAdapter
        );

        searchView.setIconified(false);
        searchView.clearFocus();

        android.widget.EditText searchText =
                searchView.findViewById(
                        androidx.appcompat.R.id.search_src_text
                );

        searchText.setTextColor(
                getResources().getColor(android.R.color.black)
        );

        searchText.setHintTextColor(
                getResources().getColor(android.R.color.darker_gray)
        );

        recyclerView.setLayoutManager(
                new GridLayoutManager(this, 2)
        );

        loadHewan();

        // FAVORITE PAGE
        iconFavorite.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            FavoriteActivity.class
                    );
            startActivity(intent);
        });

        // PROFILE PAGE
        iconProfile.setOnClickListener(v -> {
            Intent intent =
                    new Intent(
                            HomeActivity.this,
                            ProfileActivity.class
                    );
            startActivity(intent);
        });

        // THEME TOGGLE
        iconTheme.setOnClickListener(v -> {

            boolean currentMode =
                    prefs.getBoolean("dark_mode", false);

            SharedPreferences.Editor editor =
                    prefs.edit();

            if (currentMode) {
                editor.putBoolean("dark_mode", false);
                editor.apply();

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_NO
                );

            } else {
                editor.putBoolean("dark_mode", true);
                editor.apply();

                AppCompatDelegate.setDefaultNightMode(
                        AppCompatDelegate.MODE_NIGHT_YES
                );
            }

            recreate();
        });

        // SEARCH
        searchView.setOnQueryTextListener(
                new SearchView.OnQueryTextListener() {

                    @Override
                    public boolean onQueryTextSubmit(String query) {
                        searchData(query);
                        return true;
                    }

                    @Override
                    public boolean onQueryTextChange(String newText) {

                        if (newText.isEmpty()) {

                            if (currentType.equals("Hewan")) {
                                loadHewan();
                            } else {
                                loadTumbuhan();
                            }
                        }

                        return false;
                    }
                }
        );

        // FILTER
        btnSemua.setOnClickListener(v -> {
            if (currentType.equals("Hewan")) {
                loadHewan();
            } else {
                loadTumbuhan();
            }
        });

        btnPapua.setOnClickListener(v ->
                filterByType("Papua"));

        btnJawa.setOnClickListener(v ->
                filterByType("Jawa"));

        btnSumatra.setOnClickListener(v ->
                filterByType("Sumatra"));

        btnKalimantan.setOnClickListener(v ->
                filterByType("Kalimantan"));

        btnSulawesi.setOnClickListener(v ->
                filterByType("Sulawesi"));

        btnMaluku.setOnClickListener(v ->
                filterByType("Maluku"));

        btnNusra.setOnClickListener(v ->
                filterByType("Nusa Tenggara"));

        // BOTTOM NAV
        bottomNav.setOnItemSelectedListener(item -> {

            if (item.getItemId() == R.id.nav_hewan) {
                currentType = "Hewan";
                loadHewan();
                return true;
            }

            if (item.getItemId() == R.id.nav_tumbuhan) {
                currentType = "Tumbuhan";
                loadTumbuhan();
                return true;
            }

            return false;
        });
    }

    private void loadHewan() {

        List<EndemikEntity> data =
                DatabaseClient
                        .getInstance(this)
                        .endemikDao()
                        .getHewan();

        EndemikAdapter adapter =
                new EndemikAdapter(data);

        recyclerView.setAdapter(adapter);
    }

    private void loadTumbuhan() {

        List<EndemikEntity> data =
                DatabaseClient
                        .getInstance(this)
                        .endemikDao()
                        .getTumbuhan();

        EndemikAdapter adapter =
                new EndemikAdapter(data);

        recyclerView.setAdapter(adapter);
    }

    private void searchData(String keyword) {

        List<EndemikEntity> data =
                DatabaseClient
                        .getInstance(this)
                        .endemikDao()
                        .searchData(keyword);

        EndemikAdapter adapter =
                new EndemikAdapter(data);

        recyclerView.setAdapter(adapter);
    }

    private void filterByType(String wilayah) {

        List<EndemikEntity> data =
                DatabaseClient
                        .getInstance(this)
                        .endemikDao()
                        .filterByTypeAndWilayah(
                                currentType,
                                wilayah
                        );

        EndemikAdapter adapter =
                new EndemikAdapter(data);

        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (currentType.equals("Hewan")) {
            loadHewan();
        } else {
            loadTumbuhan();
        }
    }
}