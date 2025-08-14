package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzon implements Runnable {
    public final /* synthetic */ zzox zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzon(zzox zzox, Exception exc) {
        this.zza = zzox;
        this.zzb = exc;
    }

    public final void run() {
        this.zza.zzh(this.zzb);
    }
}
