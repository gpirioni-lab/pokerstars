package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzdtg implements Runnable {
    public final /* synthetic */ zzdth zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzdtg(zzdth zzdth, String str) {
        this.zza = zzdth;
        this.zzb = str;
    }

    public final void run() {
        zzdth zzdth = this.zza;
        zzdtj.zzj(zzdth.zza, this.zzb);
    }
}
