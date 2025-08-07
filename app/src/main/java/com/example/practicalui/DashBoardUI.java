package com.example.practicalui;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DashBoardUI extends AppCompatActivity {
    private CardView homeCard;
    private CardView settingCard;
    private CardView phoneCard;
    private CardView cloudCard;
    private CardView searchCard;
    private CardView logoutCard;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dash_board_ui);

        homeCard = findViewById(R.id.homeCard);
        settingCard = findViewById(R.id.settingCard);
        phoneCard = findViewById(R.id.phoneCard);
        cloudCard = findViewById(R.id.cloudCard);
        searchCard = findViewById(R.id.searchCard);
        logoutCard = findViewById(R.id.logoutCard);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        homeCard.setOnClickListener(v -> {

            Intent intent = new Intent(this, HomeActivity.class);
            startActivity(intent);

        });
        settingCard.setOnClickListener(v -> {

            Intent intent = new Intent(this, SettingsActivity.class);
            startActivity(intent);
        });
        phoneCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, PhoneActivity.class);
            startActivity(intent);
        });
        cloudCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, CloudActivity.class);
            startActivity(intent);
        });
        searchCard.setOnClickListener(v -> {
            Intent intent = new Intent(this, SearchActivity.class);
            startActivity(intent);
        });
        logoutCard.setOnClickListener(v -> {
            finish();
        });

    }
}