package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

public abstract class zzggq {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzggq(Class cls, Class cls2, zzggp zzggp) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public static zzggq zzb(zzggo zzggo, Class cls, Class cls2) {
        return new zzggn(cls, cls2, zzggo);
    }

    public abstract zzghh zza(zzgah zzgah) throws GeneralSecurityException;

    public final Class zzc() {
        return this.zza;
    }

    public final Class zzd() {
        return this.zzb;
    }
}
