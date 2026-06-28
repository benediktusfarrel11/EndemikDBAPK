package com.benediktus.endemikdb.activities;

import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.benediktus.endemikdb.R;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    ImageView imgDetail;
    TextView txtDetailNama;
    TextView txtDetailLatin;
    TextView txtAsal;
    TextView txtSebaran;
    TextView txtStatus;
    TextView txtDeskripsi;
    ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // CONNECT XML

        imgDetail =
                findViewById(R.id.imgDetail);

        txtDetailNama =
                findViewById(R.id.txtDetailNama);

        txtDetailLatin =
                findViewById(R.id.txtDetailLatin);

        txtAsal =
                findViewById(R.id.txtAsal);

        txtSebaran =
                findViewById(R.id.txtSebaran);

        txtStatus =
                findViewById(R.id.txtStatus);

        txtDeskripsi =
                findViewById(R.id.txtDeskripsi);

        btnBack =
                findViewById(R.id.btnBack);


        // GET INTENT DATA

        String nama =
                getIntent().getStringExtra("nama");

        String latin =
                getIntent().getStringExtra("latin");

        String asal =
                getIntent().getStringExtra("asal");

        String sebaran =
                getIntent().getStringExtra("sebaran");

        String status =
                getIntent().getStringExtra("status");

        String deskripsi =
                getIntent().getStringExtra("deskripsi");

        String foto =
                getIntent().getStringExtra("foto");


        // SET DATA

        txtDetailNama.setText(nama);

        txtDetailLatin.setText(latin);

        txtAsal.setText(asal);

        txtSebaran.setText(sebaran);

        txtStatus.setText(status);

        txtDeskripsi.setText(deskripsi);


        Glide.with(this)
                .load(foto)
                .into(imgDetail);


        // BACK BUTTON

        btnBack.setOnClickListener(v -> finish());
    }
}