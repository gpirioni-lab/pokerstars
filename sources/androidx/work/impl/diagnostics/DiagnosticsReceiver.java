package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.p;
import androidx.work.r;
import androidx.work.z;

public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private static final String f7491a = p.i("DiagnosticsRcvr");

    public void onReceive(@NonNull Context context, @Nullable Intent intent) {
        if (intent != null) {
            p.e().a(f7491a, "Requesting diagnostics");
            try {
                z.f(context).b(r.e(DiagnosticsWorker.class));
            } catch (IllegalStateException e10) {
                p.e().d(f7491a, "WorkManager is not initialized", e10);
            }
        }
    }
}
