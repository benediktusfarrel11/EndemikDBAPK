package com.benediktus.endemikdb.activities;

import android.os.Bundle;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

import com.benediktus.endemikdb.R;

public class ProfileActivity extends AppCompatActivity {

    ImageButton btnBackProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        btnBackProfile =
                findViewById(R.id.btnBackProfile);

        btnBackProfile.setOnClickListener(v ->
                finish()
        );
    }
}