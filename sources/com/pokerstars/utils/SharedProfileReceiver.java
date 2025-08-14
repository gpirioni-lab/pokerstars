package com.pokerstars.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class SharedProfileReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        SharedProfile.processBroadcast(context, intent);
    }
}
