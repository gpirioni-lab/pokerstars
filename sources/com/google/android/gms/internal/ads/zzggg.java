package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

public final class zzggg {
    private static final zzggg zza = new zzggg();
    private final AtomicReference zzb = new AtomicReference(new zzghb(new zzggx((zzggw) null), (zzgha) null));

    zzggg() {
    }

    public static zzggg zza() {
        return zza;
    }

    public final Class zzb(Class cls) throws GeneralSecurityException {
        return ((zzghb) this.zzb.get()).zza(cls);
    }

    public final Object zzc(zzfzp zzfzp, Class cls) throws GeneralSecurityException {
        return ((zzghb) this.zzb.get()).zzb(zzfzp, cls);
    }

    public final Object zzd(zzgao zzgao, Class cls) throws GeneralSecurityException {
        return ((zzghb) this.zzb.get()).zzc(zzgao, cls);
    }

    public final synchronized void zze(zzggu zzggu) throws GeneralSecurityException {
        zzggx zzggx = new zzggx((zzghb) this.zzb.get(), (zzggw) null);
        zzggx.zza(zzggu);
        this.zzb.set(new zzghb(zzggx, (zzgha) null));
    }

    public final synchronized void zzf(zzgap zzgap) throws GeneralSecurityException {
        zzggx zzggx = new zzggx((zzghb) this.zzb.get(), (zzggw) null);
        zzggx.zzb(zzgap);
        this.zzb.set(new zzghb(zzggx, (zzgha) null));
    }
}
