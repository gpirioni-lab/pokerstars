package h6;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import androidx.annotation.NonNull;
import h6.c;
import n6.j;

final class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Context f11570a;

    /* renamed from: b  reason: collision with root package name */
    final c.a f11571b;

    /* renamed from: c  reason: collision with root package name */
    boolean f11572c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f11573d;

    /* renamed from: e  reason: collision with root package name */
    private final BroadcastReceiver f11574e = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        public void onReceive(@NonNull Context context, Intent intent) {
            e eVar = e.this;
            boolean z10 = eVar.f11572c;
            eVar.f11572c = eVar.h(context);
            if (z10 != e.this.f11572c) {
                if (Log.isLoggable("ConnectivityMonitor", 3)) {
                    Log.d("ConnectivityMonitor", "connectivity changed, isConnected: " + e.this.f11572c);
                }
                e eVar2 = e.this;
                eVar2.f11571b.a(eVar2.f11572c);
            }
        }
    }

    e(@NonNull Context context, @NonNull c.a aVar) {
        this.f11570a = context.getApplicationContext();
        this.f11571b = aVar;
    }

    private void i() {
        if (!this.f11573d) {
            this.f11572c = h(this.f11570a);
            try {
                this.f11570a.registerReceiver(this.f11574e, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                this.f11573d = true;
            } catch (SecurityException e10) {
                if (Log.isLoggable("ConnectivityMonitor", 5)) {
                    Log.w("ConnectivityMonitor", "Failed to register", e10);
                }
            }
        }
    }

    private void j() {
        if (this.f11573d) {
            this.f11570a.unregisterReceiver(this.f11574e);
            this.f11573d = false;
        }
    }

    /* access modifiers changed from: package-private */
    @SuppressLint({"MissingPermission"})
    public boolean h(@NonNull Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) j.d((ConnectivityManager) context.getSystemService("connectivity"))).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return false;
            }
            return true;
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to determine connectivity status when connectivity changed", e10);
            }
            return true;
        }
    }

    public void onDestroy() {
    }

    public void onStart() {
        i();
    }

    public void onStop() {
        j();
    }
}
