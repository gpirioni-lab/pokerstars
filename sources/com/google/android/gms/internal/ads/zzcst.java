package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzcst {
    private final zzfbr zza;
    private final zzfbe zzb;
    private final String zzc;

    public zzcst(zzfbr zzfbr, zzfbe zzfbe, @Nullable String str) {
        this.zza = zzfbr;
        this.zzb = zzfbe;
        this.zzc = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public final zzfbe zza() {
        return this.zzb;
    }

    public final zzfbi zzb() {
        return this.zza.zzb.zzb;
    }

    public final zzfbr zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzc;
    }
}
