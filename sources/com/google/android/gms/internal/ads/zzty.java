package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzty implements Runnable {
    public final /* synthetic */ zzub zza;
    public final /* synthetic */ zzuc zzb;
    public final /* synthetic */ zztj zzc;
    public final /* synthetic */ zzto zzd;

    public /* synthetic */ zzty(zzub zzub, zzuc zzuc, zztj zztj, zzto zzto) {
        this.zza = zzub;
        this.zzb = zzuc;
        this.zzc = zztj;
        this.zzd = zzto;
    }

    public final void run() {
        zzub zzub = this.zza;
        this.zzb.zzag(0, zzub.zzb, this.zzc, this.zzd);
    }
}
