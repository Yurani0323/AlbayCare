package com.example.albadiabetes;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.net.Uri;

import androidx.core.app.NotificationCompat;

import java.util.Calendar;

public class AlarmReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {

        // 🔔 SONIDO
        Uri soundUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);

        // 🔔 NOTIFICACIÓN
        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "MedicamentosChannel")
                .setSmallIcon(R.mipmap.ic_launcher)
                .setContentTitle("🔔 Recordatorio de Metformina")
                .setContentText("Es hora de tomar tu dosis de 800 mg.")
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setCategory(NotificationCompat.CATEGORY_REMINDER)
                .setSound(soundUri)
                .setVibrate(new long[]{1000, 1000, 1000, 1000})
                .setAutoCancel(true);

        NotificationManager notificationManager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);

        if (notificationManager != null) {
            int id = (int) System.currentTimeMillis();
            notificationManager.notify(id, builder.build());
        }

        // 🔁 REPROGRAMAR PARA EL SIGUIENTE DÍA

        int hora = intent.getIntExtra("hora", 7); // por defecto 7 AM

        AlarmManager alarmManager = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);

        Intent newIntent = new Intent(context, AlarmReceiver.class);
        newIntent.putExtra("hora", hora);

        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                context,
                hora,
                newIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.HOUR_OF_DAY, hora);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);

        if (alarmManager != null) {
            alarmManager.set(
                    AlarmManager.RTC_WAKEUP,
                    calendar.getTimeInMillis(),
                    pendingIntent
            );
        }
    }
}