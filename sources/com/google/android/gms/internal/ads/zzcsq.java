package com.google.android.gms.internal.ads;

final class zzcsq implements zzfya {
    final /* synthetic */ zzfya zza;
    final /* synthetic */ zzcss zzb;

    zzcsq(zzcss zzcss, zzfya zzfya) {
        this.zzb = zzcss;
        this.zza = zzfya;
    }

    public final void zza(Throwable th2) {
        this.zza.zza(th2);
        zzcan.zze.execute(new zzcsp(this.zzb));
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcss.zzb(this.zzb, ((zzcsl) obj).zza, this.zza);
    }
}
