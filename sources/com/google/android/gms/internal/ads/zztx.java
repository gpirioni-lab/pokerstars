package com.google.android.gms.internal.ads;

import java.io.IOException;

public final /* synthetic */ class zztx implements Runnable {
    public final /* synthetic */ zzub zza;
    public final /* synthetic */ zzuc zzb;
    public final /* synthetic */ zztj zzc;
    public final /* synthetic */ zzto zzd;
    public final /* synthetic */ IOException zze;
    public final /* synthetic */ boolean zzf;

    public /* synthetic */ zztx(zzub zzub, zzuc zzuc, zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        this.zza = zzub;
        this.zzb = zzuc;
        this.zzc = zztj;
        this.zzd = zzto;
        this.zze = iOException;
        this.zzf = z10;
    }

    public final void run() {
        zzub zzub = this.zza;
        this.zzb.zzaf(0, zzub.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
