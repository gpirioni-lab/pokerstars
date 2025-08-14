package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzzr implements Runnable {
    public final /* synthetic */ zzzv zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzzr(zzzv zzzv, String str, long j10, long j11) {
        this.zza = zzzv;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = j11;
    }

    public final void run() {
        this.zza.zzg(this.zzb, this.zzc, this.zzd);
    }
}
