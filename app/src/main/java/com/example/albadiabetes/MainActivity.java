package com.example.albadiabetes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);



        // BOTÓN CONSEJOS
        Button btnConsejos = findViewById(R.id.btnConsejos);
        if (btnConsejos != null) {
            btnConsejos.setOnClickListener(v -> {
                startActivity(new Intent(this, ConsejosActivity.class));
            });
        }

        // BOTÓN ALIMENTACIÓN
        Button btnAlimentacion = findViewById(R.id.btnAlimentacion);
        if (btnAlimentacion != null) {
            btnAlimentacion.setOnClickListener(v -> {
                startActivity(new Intent(this, AlimentacionActivity.class));
            });
        }
        // BOTÓN MEDICAMENTOS
        Button btnMedicamentos = findViewById(R.id.btnMedicamentos);
        if (btnMedicamentos != null) {
            btnMedicamentos.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, MedicamentosActivity.class));
            });
        }

        Button btnEmergencias = findViewById(R.id.btnEmergencia);
        if (btnEmergencias != null) {
            btnEmergencias.setOnClickListener(v -> {
                startActivity(new Intent(MainActivity.this, EmergenciasActivity.class));
            });
        }

        Button btnGlucosa = findViewById(R.id.btnGlucosa);

        btnGlucosa.setOnClickListener(v -> {
            startActivity(new Intent(this, RegistroActivity.class));
        });
        }
    }

