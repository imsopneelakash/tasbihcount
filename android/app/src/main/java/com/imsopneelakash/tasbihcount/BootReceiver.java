package com.imsopneelakash.tasbihcount;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (!Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            return;
        }
        SharedPreferences prefs =
                context.getSharedPreferences(MainActivity.PREFS, Context.MODE_PRIVATE);
        if (prefs.getBoolean("reminder_enabled", false)) {
            MainActivity.scheduleReminder(context,
                    prefs.getInt("reminder_hour", 6),
                    prefs.getInt("reminder_minute", 0),
                    prefs.getString("reminder_title", "জিকিরের সময়"),
                    prefs.getString("reminder_body", "আজকের জিকির সম্পূর্ণ করুন"));
        }
    }
}
