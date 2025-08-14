package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzzn implements Runnable {
    public final /* synthetic */ zzzv zza;
    public final /* synthetic */ Exception zzb;

    public /* synthetic */ zzzn(zzzv zzzv, Exception exc) {
        this.zza = zzzv;
        this.zzb = exc;
    }

    public final void run() {
        this.zza.zzo(this.zzb);
    }
}
