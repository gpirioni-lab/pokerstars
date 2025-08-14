package com.google.android.gms.tagmanager;

final class zzca implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcb zzc;
    final /* synthetic */ zzcb zzd;

    zzca(zzcb zzcb, zzcb zzcb2, long j10, String str) {
        this.zzc = zzcb;
        this.zzd = zzcb2;
        this.zza = j10;
        this.zzb = str;
    }

    public final void run() {
        if (this.zzc.zze == null) {
            zzfe zzg = zzfe.zzg();
            zzg.zzl(this.zzc.zzf, this.zzd);
            this.zzc.zze = zzg.zzf();
        }
        this.zzc.zze.zzb(this.zza, this.zzb);
    }
}
