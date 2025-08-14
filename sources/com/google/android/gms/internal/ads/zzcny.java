package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzcny implements Runnable {
    public final /* synthetic */ zzcoa zza;
    public final /* synthetic */ Throwable zzb;
    public final /* synthetic */ zzfik zzc;
    public final /* synthetic */ String zzd;

    public /* synthetic */ zzcny(zzcoa zzcoa, Throwable th2, zzfik zzfik, String str) {
        this.zza = zzcoa;
        this.zzb = th2;
        this.zzc = zzfik;
        this.zzd = str;
    }

    public final void run() {
        zzcoa zzcoa = this.zza;
        Throwable th2 = this.zzb;
        zzfik zzfik = this.zzc;
        String str = this.zzd;
        zzcob zzcob = zzcoa.zzc;
        zzcob.zzh = zzbtf.zza(zzcob.zza);
        zzcoa.zzc.zzh.zzf(th2, "AttributionReporting.registerSourceAndPingClickUrl");
        zzfik.zzc(str, (zzfhr) null);
    }
}
