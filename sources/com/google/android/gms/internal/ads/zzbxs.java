package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzbxs implements Runnable {
    public final /* synthetic */ zzbyf zza;
    public final /* synthetic */ zzbye zzb;
    public final /* synthetic */ String zzc;

    public /* synthetic */ zzbxs(zzbyf zzbyf, zzbye zzbye, String str) {
        this.zza = zzbyf;
        this.zzb = zzbye;
        this.zzc = str;
    }

    public final void run() {
        this.zza.zzj(this.zzb, this.zzc);
    }
}
