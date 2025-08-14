package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

final class zzara extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzarb zza;

    zzara(zzarb zzarb) {
        this.zza = zzarb;
    }

    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        synchronized (zzarb.class) {
            this.zza.zza = networkCapabilities;
        }
    }

    public final void onLost(Network network) {
        synchronized (zzarb.class) {
            this.zza.zza = null;
        }
    }
}
