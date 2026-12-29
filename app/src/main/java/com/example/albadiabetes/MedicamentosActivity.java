package com.example.albadiabetes;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import java.util.Calendar;

public class MedicamentosActivity extends AppCompatActivity {

    private CheckBox chkManana, chkMediodia, chkNoche;
    private Button btnRecordatorio, btnDesactivar;

    private static final String CHANNEL_ID = "MedicamentosChannel";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_medicamentos);

        chkManana = findViewById(R.id.chkManana);
        chkMediodia = findViewById(R.id.chkMediodia);
        chkNoche = findViewById(R.id.chkNoche);
        btnRecordatorio = findViewById(R.id.btnRecordatorio);
        btnDesactivar = findViewById(R.id.btnDesactivar);

        createNotificationChannel();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(
                    new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                    1
            );
        }

        // 🔔 ACTIVAR
        btnRecordatorio.setOnClickListener(v -> {

            if (chkManana.isChecked()) {
                programarAlarma(7, 0);
            }

            if (chkMediodia.isChecked()) {
                programarAlarma(12, 0);
            }

            if (chkNoche.isChecked()) {
                programarAlarma(19, 0);
            }

            Toast.makeText(this, "Recordatorios activados", Toast.LENGTH_LONG).show();
        });

        // ❌ DESACTIVAR
        btnDesactivar.setOnClickListener(v -> {

            if (chkManana.isChecked()) {
                cancelarAlarma(7);
            }

            if (chkMediodia.isChecked()) {
                cancelarAlarma(12);
            }

            if (chkNoche.isChecked()) {
                cancelarAlarma(19);
            }

            Toast.makeText(this, "Recordatorios desactivados", Toast.LENGTH_LONG).show();
        });
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel = new NotificationChannel(
                    CHANNEL_ID,
                    "Recordatorio Medicamentos",
                    NotificationManager.IMPORTANCE_HIGH
            );

            channel.setDescription("Canal para alarmas de medicamentos");

            NotificationManager manager = getSystemService(NotificationManager.class);
            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }

    // ✅ PROGRAMAR (LO DEJAMOS SIMPLE Y SIN ERRORES)
    private void programarAlarma(int hora, int minuto) {

        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        Intent intent = new Intent(this, AlarmReceiver.class);
        intent.putExtra("hora", hora);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                hora,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, hora);
        calendar.set(Calendar.MINUTE, minuto);
        calendar.set(Calendar.SECOND, 0);

        if (calendar.getTimeInMillis() <= System.currentTimeMillis()) {
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }

        if (alarmManager != null) {
            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    pendingIntent
            );
        }
    }

    // ❌ CANCELAR
    private void cancelarAlarma(int hora) {

        AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);

        Intent intent = new Intent(this, AlarmReceiver.class);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                this,
                hora,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
        }
    }
}