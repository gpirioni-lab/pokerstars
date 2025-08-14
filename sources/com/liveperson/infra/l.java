package com.liveperson.infra;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import s9.a0;
import u7.c;

public class l {

    /* renamed from: a  reason: collision with root package name */
    private a f10773a;

    private class a extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private final IntentFilter f10774a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f10775b;

        public a() {
            IntentFilter intentFilter = new IntentFilter();
            this.f10774a = intentFilter;
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }

        private void b(boolean z10) {
            a0.a(z10 ? "CONNECTION_CONNECTED" : "CONNECTION_DISCONNECTED");
        }

        public void a(Context context) {
            Intent registerReceiver = context.registerReceiver(this, this.f10774a);
            this.f10775b = l.a();
            onReceive(context, registerReceiver);
            c cVar = c.f17176a;
            cVar.a("InternetConnectionService", "RegisteredReceiver, currentStatus = " + registerReceiver);
            cVar.a("InternetConnectionService", "RegisteredReceiver, lastConnectionState = " + this.f10775b);
        }

        public void onReceive(Context context, Intent intent) {
            if (intent != null && "android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                boolean a10 = l.a();
                c cVar = c.f17176a;
                cVar.a("InternetConnectionService", "isConnected " + a10);
                cVar.a("InternetConnectionService", "lastConnectionState " + this.f10775b);
                if (this.f10775b != a10) {
                    this.f10775b = a10;
                    b(a10);
                    cVar.i("InternetConnectionService", "Getting broadcast with action " + intent.getAction() + ", connected = " + this.f10775b);
                }
            }
        }
    }

    l() {
        b();
    }

    public static boolean a() {
        Context applicationContext = i.instance.getApplicationContext();
        boolean z10 = false;
        if (applicationContext != null) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) applicationContext.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting()) {
                z10 = true;
            }
            c cVar = c.f17176a;
            cVar.a("InternetConnectionService", "isNetworkAvailable: isConnected = " + z10);
            cVar.a("InternetConnectionService", "isNetworkAvailable: networkInfo = " + activeNetworkInfo);
            return z10;
        }
        c.f17176a.a("InternetConnectionService", "isNetworkAvailable: app context is null!");
        return false;
    }

    public void b() {
        if (this.f10773a == null) {
            this.f10773a = new a();
            c.f17176a.a("InternetConnectionService", "creating new receiver");
        }
        this.f10773a.a(i.instance.getApplicationContext());
    }

    public void c() {
        d();
    }

    public void d() {
        if (this.f10773a != null) {
            c.f17176a.a("InternetConnectionService", "un-registering the receiver");
            try {
                i.instance.getApplicationContext().unregisterReceiver(this.f10773a);
            } catch (IllegalArgumentException e10) {
                c.f17176a.e("InternetConnectionService", r7.a.ERR_00000010, "Failed to un-register connection receiver. Reason: ", e10);
            }
            this.f10773a = null;
        }
    }
}
