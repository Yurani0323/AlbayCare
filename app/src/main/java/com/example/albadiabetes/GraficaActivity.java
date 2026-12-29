package com.example.albadiabetes;

import android.graphics.Color;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.room.Room;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;

import java.util.ArrayList;
import java.util.List;

public class GraficaActivity extends AppCompatActivity {

    LineChart lineChart;
    AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grafica);

        lineChart = findViewById(R.id.lineChart);

        db = Room.databaseBuilder(getApplicationContext(),
                        AppDatabase.class, "db_glucosa")
                .allowMainThreadQueries()
                .build();

        cargarGrafica();
    }

    private void cargarGrafica() {

        List<Glucosa> lista = db.glucosaDao().obtenerTodos();

        List<Entry> entries = new ArrayList<>();
        List<Integer> colors = new ArrayList<>();

        for (int i = 0; i < lista.size(); i++) {

            int nivel = lista.get(i).nivel;

            entries.add(new Entry(i, nivel));

            // 🎨 COLORES SEGÚN NIVEL
            if (nivel < 100) {
                colors.add(Color.BLUE); // Normal
            } else if (nivel <= 125) {
                colors.add(Color.YELLOW); // Riesgo
            } else {
                colors.add(Color.RED); // Alto
            }
        }

        LineDataSet dataSet = new LineDataSet(entries, "Niveles de glucosa");

        // 🔥 CONFIGURACIÓN VISUAL
        dataSet.setLineWidth(3f);
        dataSet.setCircleRadius(6f);
        dataSet.setValueTextSize(12f);

        // 👉 COLORES EN LOS PUNTOS
        dataSet.setCircleColors(colors);

        // 👉 COLOR DE LA LÍNEA
        dataSet.setColor(Color.parseColor("#03A9F4"));
        dataSet.setLineWidth(4f);

        LineData lineData = new LineData(dataSet);

        lineChart.setData(lineData);

        // 📊 DESCRIPCIÓN
        Description description = new Description();
        description.setText("Historial de glucosa");
        description.setTextColor(Color.WHITE);
        lineChart.setDescription(description);

        // 🎨 COLORES GENERALES (para tu fondo azul)
        lineChart.setBackgroundColor(Color.TRANSPARENT);
        lineChart.getAxisLeft().setTextColor(Color.WHITE);
        lineChart.getXAxis().setTextColor(Color.WHITE);
        lineChart.getLegend().setTextColor(Color.WHITE);

        // 🚀 ANIMACIÓN
        lineChart.animateX(1000);

        lineChart.invalidate();
    }
}