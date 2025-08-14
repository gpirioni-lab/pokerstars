package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class zzggu {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzggu(Class cls, Class cls2, zzggt zzggt) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzggu zzb(zzggs zzggs, Class cls, Class cls2) {
        return new zzggr(cls, cls2, zzggs);
    }

    public abstract Object zza(zzfzp zzfzp) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
