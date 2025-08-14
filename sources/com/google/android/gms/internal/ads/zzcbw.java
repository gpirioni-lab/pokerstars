package com.google.android.gms.internal.ads;

final class zzcbw implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcbx zzb;

    zzcbw(zzcbx zzcbx, boolean z10) {
        this.zzb = zzcbx;
        this.zza = z10;
    }

    public final void run() {
        this.zzb.zzK("windowVisibilityChanged", "isVisible", String.valueOf(this.zza));
    }
}
