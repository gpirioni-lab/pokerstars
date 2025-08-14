package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzzl implements Runnable {
    public final /* synthetic */ zzzv zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzzl(zzzv zzzv, int i10, long j10) {
        this.zza = zzzv;
        this.zzb = i10;
        this.zzc = j10;
    }

    public final void run() {
        this.zza.zzj(this.zzb, this.zzc);
    }
}
