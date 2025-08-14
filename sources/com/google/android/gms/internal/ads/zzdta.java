package com.google.android.gms.internal.ads;

public final /* synthetic */ class zzdta implements Runnable {
    public final /* synthetic */ zzdtj zza;
    public final /* synthetic */ Object zzb;
    public final /* synthetic */ zzcas zzc;
    public final /* synthetic */ String zzd;
    public final /* synthetic */ long zze;
    public final /* synthetic */ zzfhg zzf;

    public /* synthetic */ zzdta(zzdtj zzdtj, Object obj, zzcas zzcas, String str, long j10, zzfhg zzfhg) {
        this.zza = zzdtj;
        this.zzb = obj;
        this.zzc = zzcas;
        this.zzd = str;
        this.zze = j10;
        this.zzf = zzfhg;
    }

    public final void run() {
        this.zza.zzq(this.zzb, this.zzc, this.zzd, this.zze, this.zzf);
    }
}
