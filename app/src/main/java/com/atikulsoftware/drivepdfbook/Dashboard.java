package com.atikulsoftware.drivepdfbook;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class Dashboard extends AppCompatActivity {

    Button pdf1, pdf2, pdf3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        pdf1 = findViewById(R.id.pdf1);
        pdf2 = findViewById(R.id.pdf2);
        pdf3 = findViewById(R.id.pdf3);


        pdf1.setOnClickListener(v -> {
            MainActivity.PDF_URL = "https://drive.google.com/file/d/10w4xJOQOeLkPR5fP8OuxFoQowwTusq8g/preview";
            startActivity(new Intent(Dashboard.this, MainActivity.class));
        });

        pdf2.setOnClickListener(v -> {
            MainActivity.PDF_URL = "https://drive.google.com/file/d/10w4xJOQOeLkPR5fP8OuxFoQowwTusq8g/preview";
            startActivity(new Intent(Dashboard.this, MainActivity.class));
        });

        pdf3.setOnClickListener(v -> {
            MainActivity.PDF_URL = "https://drive.google.com/file/d/10w4xJOQOeLkPR5fP8OuxFoQowwTusq8g/view?usp=sharing";
            startActivity(new Intent(Dashboard.this, MainActivity.class));
        });


    }
}