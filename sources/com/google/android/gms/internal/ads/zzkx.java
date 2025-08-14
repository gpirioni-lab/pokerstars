package com.google.android.gms.internal.ads;

import android.util.Pair;

public final /* synthetic */ class zzkx implements Runnable {
    public final /* synthetic */ zzlb zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zztj zzc;
    public final /* synthetic */ zzto zzd;

    public /* synthetic */ zzkx(zzlb zzlb, Pair pair, zztj zztj, zzto zzto) {
        this.zza = zzlb;
        this.zzb = pair;
        this.zzc = zztj;
        this.zzd = zzto;
    }

    public final void run() {
        zzlb zzlb = this.zza;
        Pair pair = this.zzb;
        zzlb.zza.zzh.zzae(((Integer) pair.first).intValue(), (zzts) pair.second, this.zzc, this.zzd);
    }
}
