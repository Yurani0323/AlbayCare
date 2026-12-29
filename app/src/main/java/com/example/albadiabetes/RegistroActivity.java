package com.example.albadiabetes;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.room.Room;

import java.text.SimpleDateFormat;
import java.util.Date;

public class RegistroActivity extends AppCompatActivity {

    EditText editNivel;
    Button btnGuardar, btnVerGrafica;
    Button btnEliminar;
    AppDatabase db;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        editNivel = findViewById(R.id.editNivel);
        btnGuardar = findViewById(R.id.btnGuardar);
        btnVerGrafica = findViewById(R.id.btnVerGrafica);



        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "db_glucosa")
                .allowMainThreadQueries()
                .build();

        // 🔥 BOTÓN GUARDAR
        btnGuardar.setOnClickListener(v -> {

            String texto = editNivel.getText().toString();

            // ❌ VALIDACIÓN
            if (texto.isEmpty()) {
                editNivel.setError("Ingresa un valor");
                return;
            }

            int nivel = Integer.parseInt(texto);

            // 🎨 MENSAJE SEGÚN NIVEL
            String mensaje;

            if (nivel < 100) {
                mensaje = "Nivel normal ✅";
            } else if (nivel <= 125) {
                mensaje = "Nivel en riesgo ⚠️";
            } else {
                mensaje = "Nivel alto 🚨";
            }

            // 💾 GUARDAR EN BASE DE DATOS
            Glucosa g = new Glucosa();
            g.nivel = nivel;
            g.fecha = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
            g.momento = "Ayunas";

            db.glucosaDao().insertar(g);

            // 🧹 LIMPIAR CAMPO
            editNivel.setText("");

            // 📢 MOSTRAR RESULTADO
            Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show();
        });

        // 📊 IR A GRÁFICA
        btnVerGrafica.setOnClickListener(v -> {
            startActivity(new Intent(RegistroActivity.this, GraficaActivity.class));
        });

        btnEliminar = findViewById(R.id.btnEliminar);
        btnEliminar.setOnClickListener(v -> {

            db.glucosaDao().eliminarTodo();

            Toast.makeText(this, "Registros eliminados 🗑", Toast.LENGTH_LONG).show();
        });
    }
}