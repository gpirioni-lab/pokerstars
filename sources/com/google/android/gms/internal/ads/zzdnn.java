package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzdnn implements zzbjh {
    private final zzcxp zza;
    @Nullable
    private final zzbvp zzb;
    private final String zzc;
    private final String zzd;

    public zzdnn(zzcxp zzcxp, zzfbe zzfbe) {
        this.zza = zzcxp;
        this.zzb = zzfbe.zzm;
        this.zzc = zzfbe.zzk;
        this.zzd = zzfbe.zzl;
    }

    public final void zza(zzbvp zzbvp) {
        int i10;
        String str;
        zzbvp zzbvp2 = this.zzb;
        if (zzbvp2 != null) {
            zzbvp = zzbvp2;
        }
        if (zzbvp != null) {
            str = zzbvp.zza;
            i10 = zzbvp.zzb;
        } else {
            i10 = 1;
            str = "";
        }
        this.zza.zzd(new zzbva(str, i10), this.zzc, this.zzd);
    }

    public final void zzb() {
        this.zza.zze();
    }

    public final void zzc() {
        this.zza.zzf();
    }
}
