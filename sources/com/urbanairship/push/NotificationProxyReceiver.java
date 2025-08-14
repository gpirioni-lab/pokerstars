package com.urbanairship.push;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.AirshipExecutors;
import com.urbanairship.Autopilot;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class NotificationProxyReceiver extends BroadcastReceiver {

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Future f37507a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ BroadcastReceiver.PendingResult f37508b;

        a(Future future, BroadcastReceiver.PendingResult pendingResult) {
            this.f37507a = future;
            this.f37508b = pendingResult;
        }

        public void run() {
            try {
                UALog.v("Finished processing notification intent with result %s.", (Boolean) this.f37507a.get(9, TimeUnit.SECONDS));
            } catch (InterruptedException | ExecutionException e10) {
                UALog.e(e10, "NotificationProxyReceiver - Exception when processing notification intent.", new Object[0]);
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused) {
                UALog.e("NotificationProxyReceiver - Application took too long to process notification intent.", new Object[0]);
            }
            this.f37508b.finish();
        }
    }

    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        Autopilot.automaticTakeOff(context);
        if (!UAirship.isTakingOff() && !UAirship.isFlying()) {
            UALog.e("NotificationProxyReceiver - unable to receive intent, takeOff not called.", new Object[0]);
        } else if (intent != null && intent.getAction() != null) {
            UALog.v("Received intent: %s", intent.getAction());
            BroadcastReceiver.PendingResult goAsync = goAsync();
            AirshipExecutors.threadPoolExecutor().execute(new a(new d(context, intent).e(), goAsync));
        }
    }
}
