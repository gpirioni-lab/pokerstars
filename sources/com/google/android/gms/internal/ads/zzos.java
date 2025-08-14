package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzos implements Runnable {
    public final /* synthetic */ zzox zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ long zzc;
    public final /* synthetic */ long zzd;

    public /* synthetic */ zzos(zzox zzox, String str, long j10, long j11) {
        this.zza = zzox;
        this.zzb = str;
        this.zzc = j10;
        this.zzd = j11;
    }

    public final void run() {
        this.zza.zzj(this.zzb, this.zzc, this.zzd);
    }
}
