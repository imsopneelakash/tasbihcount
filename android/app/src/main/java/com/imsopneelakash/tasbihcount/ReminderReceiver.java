package com.imsopneelakash.tasbihcount;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import android.app.Notification;

public class ReminderReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        SharedPreferences prefs =
                context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE);
        if (!prefs.getBoolean("reminder_enabled", false)) {
            return;
        }
        String title = prefs.getString("reminder_title", "জিকিরের সময়");
        String body = prefs.getString("reminder_body", "আজকের জিকির সম্পূর্ণ করুন");

        NotificationManager manager =
                (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    "tasbih_reminder", "জিকির রিমাইন্ডার",
                    NotificationManager.IMPORTANCE_DEFAULT);
            manager.createNotificationChannel(channel);
        }

        Intent open = new Intent(context, MainActivity.class);
        PendingIntent pending = PendingIntent.getActivity(
                context, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Notification.Builder builder = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? new Notification.Builder(context, "tasbih_reminder")
                : new Notification.Builder(context);
        builder.setSmallIcon(R.drawable.ic_stat_tasbih)
                        .setContentTitle(title)
                        .setContentText(body)
                        .setAutoCancel(true)
                        .setContentIntent(pending);
        manager.notify(1001, builder.build());

        // Schedule tomorrow's reminder.
        MainActivity.scheduleReminder(context,
                prefs.getInt("reminder_hour", 6),
                prefs.getInt("reminder_minute", 0),
                title, body);
    }
}
