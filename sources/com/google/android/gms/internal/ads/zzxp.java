package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzxp implements Runnable {
    public final /* synthetic */ zzxq zza;
    public final /* synthetic */ int zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzxp(zzxq zzxq, int i10, long j10, long j11) {
        this.zza = zzxq;
        this.zzb = i10;
        this.zzc = j10;
        this.zzd = j11;
    }

    public final void run() {
        zzxq zzxq = this.zza;
        zzxq.zzb.zzV(this.zzb, this.zzc, this.zzd);
    }
}
