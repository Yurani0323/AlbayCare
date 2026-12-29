package com.example.albadiabetes;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class EmergenciasActivity extends AppCompatActivity {

    Button btnAmbulancia;
    Button btnFamiliar;
    Button btnMedico;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergencias);

        btnAmbulancia = findViewById(R.id.btnAmbulancia);
        btnFamiliar = findViewById(R.id.btnFamiliar);
        btnMedico = findViewById(R.id.btnMedico);

        // Llamar ambulancia
        btnAmbulancia.setOnClickListener(v -> {
            llamar("123");
        });

        // Llamar familiar
        btnFamiliar.setOnClickListener(v -> {
            llamar("3235309737");
        });

        // Llamar médico
        btnMedico.setOnClickListener(v -> {
            llamar("6063687001");
        });
    }

    private void llamar(String numero) {

        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + numero));
        startActivity(intent);

        Toast.makeText(this,
                "Llamando a emergencia",
                Toast.LENGTH_SHORT).show();
    }
}