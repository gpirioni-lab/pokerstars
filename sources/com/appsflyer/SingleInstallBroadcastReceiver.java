package com.appsflyer;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.appsflyer.internal.AFa1bSDK;
import com.google.android.exoplayer2.ExoPlayer;

public class SingleInstallBroadcastReceiver extends BroadcastReceiver {
    public void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            try {
                str = intent.getStringExtra("referrer");
            } catch (Throwable th2) {
                AFLogger.afErrorLog("error in BroadcastReceiver ", th2);
                str = null;
            }
            if (str == null || AFa1bSDK.valueOf(context).getString("referrer", (String) null) == null) {
                String string = AppsFlyerProperties.getInstance().getString("referrer_timestamp");
                long currentTimeMillis = System.currentTimeMillis();
                if (string == null || currentTimeMillis - Long.parseLong(string) >= ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    AFLogger.afInfoLog("SingleInstallBroadcastReceiver called");
                    AFa1bSDK.values().valueOf(context, intent);
                    AppsFlyerProperties.getInstance().set("referrer_timestamp", String.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            AFa1bSDK.values().valueOf(context, str);
        }
    }
}
