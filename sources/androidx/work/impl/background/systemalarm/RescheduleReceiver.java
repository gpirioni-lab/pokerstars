package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.e0;
import androidx.work.p;

public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7423a = p.i("RescheduleReceiver");

    public void onReceive(Context context, Intent intent) {
        p e10 = p.e();
        String str = f7423a;
        e10.a(str, "Received intent " + intent);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                e0.m(context).w(goAsync());
            } catch (IllegalStateException e11) {
                p.e().d(f7423a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e11);
            }
        } else {
            context.startService(b.e(context));
        }
    }
}
