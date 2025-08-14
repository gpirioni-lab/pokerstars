package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;

final class zzbzg extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ zzbzj zza;

    zzbzg(zzbzj zzbzj) {
        this.zza = zzbzj;
    }

    public final void onAvailable(Network network) {
        this.zza.zzn.set(true);
    }

    public final void onLost(Network network) {
        this.zza.zzn.set(false);
    }
}
