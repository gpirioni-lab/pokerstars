package com.urbanairship.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.util.UAStringUtil;

public class InstallReceiver extends BroadcastReceiver {
    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        Autopilot.automaticTakeOff(context);
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("InstallReceiver - unable to track install referrer, takeOff not called.", new Object[0]);
        } else if (intent != null) {
            String stringExtra = intent.getStringExtra("referrer");
            if (UAStringUtil.isEmpty(stringExtra) || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
                UALog.d("missing referrer or invalid action.", new Object[0]);
                return;
            }
            UAirship.shared().getAnalytics().addEvent(new d(stringExtra));
        }
    }
}
