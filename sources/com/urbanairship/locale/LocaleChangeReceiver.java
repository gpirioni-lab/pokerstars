package com.urbanairship.locale;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;

public class LocaleChangeReceiver extends BroadcastReceiver {
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        if (intent != null && "android.intent.action.LOCALE_CHANGED".equals(intent.getAction())) {
            if (UAirship.isTakingOff() || UAirship.isFlying()) {
                Autopilot.automaticTakeOff(context);
                UAirship.shared().getLocaleManager().c();
                return;
            }
            UALog.e("LocaleChangedReceiver - unable to receive intent, takeOff not called.", new Object[0]);
        }
    }
}
