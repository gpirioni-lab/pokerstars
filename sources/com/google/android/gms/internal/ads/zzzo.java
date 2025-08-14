package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzzo implements Runnable {
    public final /* synthetic */ zzzv zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ int zzc;

    public /* synthetic */ zzzo(zzzv zzzv, long j10, int i10) {
        this.zza = zzzv;
        this.zzb = j10;
        this.zzc = i10;
    }

    public final void run() {
        this.zza.zzn(this.zzb, this.zzc);
    }
}
