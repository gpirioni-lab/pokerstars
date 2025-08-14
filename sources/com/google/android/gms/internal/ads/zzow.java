package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzow implements Runnable {
    public final /* synthetic */ zzox zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzow(zzox zzox, int i10, long j10, long j11) {
        this.zza = zzox;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    public final void run() {
        this.zza.zzq(this.zzb, this.zzc, this.zzd);
    }
}
