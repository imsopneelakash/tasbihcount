package com.imsopneelakash.tasbihcount;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.RemoteViews;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class TasbihWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        updateAll(context, manager, ids);
    }

    public static void updateAll(Context context, AppWidgetManager manager, int[] ids) {
        SharedPreferences prefs =
                context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE);
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.US)
                .format(Calendar.getInstance().getTime());
        boolean isToday = today.equals(prefs.getString("today_date", ""));
        int total = isToday ? prefs.getInt("today_total", 0) : 0;
        int streak = prefs.getInt("streak", 0);
        String name = prefs.getString("tasbih_name", "");

        for (int id : ids) {
            RemoteViews views = new RemoteViews(
                    context.getPackageName(), R.layout.widget_tasbih);
            views.setTextViewText(R.id.widget_total, toBengali(total));
            views.setTextViewText(R.id.widget_label,
                    name == null || name.isEmpty() ? "আজকের জিকির" : name);
            views.setTextViewText(R.id.widget_streak,
                    streak > 0 ? "টানা " + toBengali(streak) + " দিন" : "তসবিহ খুলুন");

            Intent intent = new Intent(context, MainActivity.class);
            PendingIntent pending = PendingIntent.getActivity(
                    context, 0, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            views.setOnClickPendingIntent(R.id.widget_root, pending);
            manager.updateAppWidget(id, views);
        }
    }

    static String toBengali(int value) {
        String digits = "০১২৩৪৫৬৭৮৯";
        String raw = String.valueOf(value);
        StringBuilder out = new StringBuilder();
        for (char c : raw.toCharArray()) {
            out.append(c >= '0' && c <= '9' ? digits.charAt(c - '0') : c);
        }
        return out.toString();
    }
}
