package com.google.android.gms.internal.ads;

public final /* synthetic */ class zztv implements Runnable {
    public final /* synthetic */ zzub zza;
    public final /* synthetic */ zzuc zzb;
    public final /* synthetic */ zzto zzc;

    public /* synthetic */ zztv(zzub zzub, zzuc zzuc, zzto zzto) {
        this.zza = zzub;
        this.zzb = zzuc;
        this.zzc = zzto;
    }

    public final void run() {
        zzub zzub = this.zza;
        this.zzb.zzac(0, zzub.zzb, this.zzc);
    }
}
