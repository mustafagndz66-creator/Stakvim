package com.foldtakvim.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Telefon yeniden başladığında, saat değiştiğinde veya uygulama güncellendiğinde alarmları yeniden kurar. */
public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context c, Intent in) {
        Alarms.restore(c);
    }
}
