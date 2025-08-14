package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzesk implements Runnable {
    public final /* synthetic */ zzesm zza;
    public final /* synthetic */ long zzb;
    public final /* synthetic */ zzesj zzc;

    public /* synthetic */ zzesk(zzesm zzesm, long j10, zzesj zzesj) {
        this.zza = zzesm;
        this.zzb = j10;
        this.zzc = zzesj;
    }

    public final void run() {
        this.zza.zzb(this.zzb, this.zzc);
    }
}
