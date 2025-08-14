package com.google.android.gms.internal.ads;

final class zzlk extends zztg {
    private final zzcv zzd = new zzcv();

    zzlk(zzll zzll, zzcw zzcw) {
        super(zzcw);
    }

    public final zzct zzd(int i10, zzct zzct, boolean z10) {
        zzct zzd2 = this.zzc.zzd(i10, zzct, z10);
        if (this.zzc.zze(zzd2.zzd, this.zzd, 0).zzb()) {
            zzd2.zzl(zzct.zzb, zzct.zzc, zzct.zzd, zzct.zze, 0, zzd.zza, true);
        } else {
            zzd2.zzg = true;
        }
        return zzd2;
    }
}
