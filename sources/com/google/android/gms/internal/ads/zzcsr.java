package com.google.android.gms.internal.ads;

final class zzcsr implements zzfya {
    final /* synthetic */ zzfya zza;
    final /* synthetic */ zzcss zzb;

    zzcsr(zzcss zzcss, zzfya zzfya) {
        this.zzb = zzcss;
        this.zza = zzfya;
    }

    public final void zza(Throwable th2) {
        zzcan.zze.execute(new zzcsp(this.zzb));
        this.zza.zza(th2);
    }

    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcan.zze.execute(new zzcsp(this.zzb));
        this.zza.zzb((zzcse) obj);
    }
}
