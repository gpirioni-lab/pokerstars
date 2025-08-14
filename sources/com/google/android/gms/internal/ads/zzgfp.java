package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class zzgfp {
    private final zzgpo zza;
    private final Class zzb;

    /* synthetic */ zzgfp(zzgpo zzgpo, Class cls, zzgfo zzgfo) {
        this.zza = zzgpo;
        this.zzb = cls;
    }

    public static zzgfp zzb(zzgfn zzgfn, zzgpo zzgpo, Class cls) {
        return new zzgfm(zzgpo, cls, zzgfn);
    }

    public abstract zzfzp zza(zzghh zzghh, zzgas zzgas) throws GeneralSecurityException;

    public final zzgpo zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
