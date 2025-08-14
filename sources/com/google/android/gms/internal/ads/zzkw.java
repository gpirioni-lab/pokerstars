package com.google.android.gms.internal.ads;

import android.util.Pair;
import java.io.IOException;

public final /* synthetic */ class zzkw implements Runnable {
    public final /* synthetic */ zzlb zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zztj zzc;
    public final /* synthetic */ zzto zzd;
    public final /* synthetic */ IOException zze;
    public final /* synthetic */ boolean zzf;

    public /* synthetic */ zzkw(zzlb zzlb, Pair pair, zztj zztj, zzto zzto, IOException iOException, boolean z10) {
        this.zza = zzlb;
        this.zzb = pair;
        this.zzc = zztj;
        this.zzd = zzto;
        this.zze = iOException;
        this.zzf = z10;
    }

    public final void run() {
        zzlb zzlb = this.zza;
        Pair pair = this.zzb;
        zzlb.zza.zzh.zzaf(((Integer) pair.first).intValue(), (zzts) pair.second, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
