package com.urbanairship.push;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.urbanairship.Autopilot;
import com.urbanairship.ResultCallback;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;

public class NotificationProxyActivity extends Activity {

    class a implements ResultCallback<Boolean> {
        a() {
        }

        /* renamed from: a */
        public void onResult(@Nullable Boolean bool) {
            UALog.v("Finished processing notification intent with result %s.", bool);
        }
    }

    /* access modifiers changed from: protected */
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Autopilot.automaticTakeOff((Context) this);
        if (UAirship.isTakingOff() || UAirship.isFlying()) {
            Intent intent = getIntent();
            if (intent == null || intent.getAction() == null) {
                finish();
                return;
            }
            UALog.v("Received intent: %s", intent.getAction());
            new d(this, intent).e().addResultCallback(new a());
            finish();
            return;
        }
        UALog.e("NotificationProxyActivity - unable to receive intent, takeOff not called.", new Object[0]);
        finish();
    }
}
