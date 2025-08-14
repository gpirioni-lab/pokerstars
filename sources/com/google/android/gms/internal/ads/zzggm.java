package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class zzggm {
    private final zzgpo zza;
    private final Class zzb;

    /* synthetic */ zzggm(zzgpo zzgpo, Class cls, zzggl zzggl) {
        this.zza = zzgpo;
        this.zzb = cls;
    }

    public static zzggm zzb(zzggk zzggk, zzgpo zzgpo, Class cls) {
        return new zzggj(zzgpo, cls, zzggk);
    }

    public abstract zzgah zza(zzghh zzghh) throws GeneralSecurityException;

    public final zzgpo zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
