package com.example.albadiabetes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class IntroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // 🔥 BLOQUEA EL MODO OSCURO EN TODA LA APP
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        // 🎯 REFERENCIA AL BOTÓN
        Button btnEmpezar = findViewById(R.id.btnEmpezar);

        // 🚀 ACCIÓN DEL BOTÓN
        btnEmpezar.setOnClickListener(v -> {
            startActivity(new Intent(IntroActivity.this, MainActivity.class));
            finish(); // evita volver a la pantalla de intro
        });
    }
}