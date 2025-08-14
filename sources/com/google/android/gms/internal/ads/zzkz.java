package com.google.android.gms.internal.ads;

import android.util.Pair;

public final /* synthetic */ class zzkz implements Runnable {
    public final /* synthetic */ zzlb zza;
    public final /* synthetic */ Pair zzb;
    public final /* synthetic */ zzto zzc;

    public /* synthetic */ zzkz(zzlb zzlb, Pair pair, zzto zzto) {
        this.zza = zzlb;
        this.zzb = pair;
        this.zzc = zzto;
    }

    public final void run() {
        zzlb zzlb = this.zza;
        Pair pair = this.zzb;
        zzlb.zza.zzh.zzac(((Integer) pair.first).intValue(), (zzts) pair.second, this.zzc);
    }
}
