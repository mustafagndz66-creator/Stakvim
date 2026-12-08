package com.foldtakvim.app;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/** Hatırlatmaları sistem alarmı olarak kurar; telefon yeniden başlasa da korunur. */
final class Alarms {

    static final String CHANNEL = "hatirlatma";
    private static final String PREFS = "alarms";
    private static final String KEY = "list";

    private Alarms() {
    }

    static void createChannel(Context c) {
        NotificationChannel ch = new NotificationChannel(
                CHANNEL, "Hatırlatmalar", NotificationManager.IMPORTANCE_HIGH);
        ch.setDescription("Etkinlik hatırlatmaları");
        ch.enableVibration(true);
        NotificationManager nm = c.getSystemService(NotificationManager.class);
        if (nm != null) nm.createNotificationChannel(ch);
    }

    static synchronized void sync(Context c, String json) {
        SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        cancelAll(c, p.getString(KEY, "[]"));
        p.edit().putString(KEY, json).apply();
        scheduleAll(c, json);
    }

    static synchronized void restore(Context c) {
        SharedPreferences p = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        scheduleAll(c, p.getString(KEY, "[]"));
    }

    private static void cancelAll(Context c, String json) {
        AlarmManager am = c.getSystemService(AlarmManager.class);
        if (am == null) return;
        try {
            JSONArray a = new JSONArray(json);
            for (int i = 0; i < a.length(); i++) {
                am.cancel(pending(c, a.getJSONObject(i)));
            }
        } catch (JSONException ignored) {
        }
    }

    private static void scheduleAll(Context c, String json) {
        AlarmManager am = c.getSystemService(AlarmManager.class);
        if (am == null) return;
        long now = System.currentTimeMillis();
        boolean exact = Build.VERSION.SDK_INT < 31 || am.canScheduleExactAlarms();
        try {
            JSONArray a = new JSONArray(json);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                long at = o.optLong("at", 0);
                if (at <= now) continue;
                PendingIntent pi = pending(c, o);
                try {
                    if (exact) {
                        am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                    } else {
                        am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                    }
                } catch (SecurityException e) {
                    am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pi);
                }
            }
        } catch (JSONException ignored) {
        }
    }

    private static PendingIntent pending(Context c, JSONObject o) {
        String id = o.optString("id");
        Intent i = new Intent(c, ReminderReceiver.class)
                .setAction("com.foldtakvim.app.REMIND." + id)
                .putExtra("title", o.optString("title"))
                .putExtra("body", o.optString("body"))
                .putExtra("nid", id.hashCode());
        return PendingIntent.getBroadcast(c, id.hashCode(), i,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }
}
