package com.google.android.gms.internal.ads;

final class zzcoa implements zzfya {
    final /* synthetic */ zzfik zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzcob zzc;

    zzcoa(zzcob zzcob, zzfik zzfik, String str) {
        this.zzc = zzcob;
        this.zza = zzfik;
        this.zzb = str;
    }

    public final void zza(Throwable th2) {
        this.zzc.zze.zza(new zzcny(this, th2, this.zza, this.zzb));
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        this.zzc.zze.zza(new zzcnz(this.zza, (String) obj));
    }
}
