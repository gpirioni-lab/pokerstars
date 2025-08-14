package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzceb implements Runnable {
    public final /* synthetic */ zzccj zza;
    public final /* synthetic */ boolean zzb;
    public final /* synthetic */ long zzc;

    public /* synthetic */ zzceb(zzccj zzccj, boolean z10, long j10) {
        this.zza = zzccj;
        this.zzb = z10;
        this.zzc = j10;
    }

    public final void run() {
        this.zza.zzv(this.zzb, this.zzc);
    }
}
