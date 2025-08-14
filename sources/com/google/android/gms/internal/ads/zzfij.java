package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzfij implements Runnable {
    public final /* synthetic */ zzfik zza;
    public final /* synthetic */ String zzb;
    public final /* synthetic */ zzfhr zzc;

    public /* synthetic */ zzfij(zzfik zzfik, String str, zzfhr zzfhr) {
        this.zza = zzfik;
        this.zzb = str;
        this.zzc = zzfhr;
    }

    public final void run() {
        this.zza.zzb(this.zzb, this.zzc);
    }
}
