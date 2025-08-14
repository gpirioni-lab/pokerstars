package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class zzghb {
    /* access modifiers changed from: private */
    public final Map zza;
    /* access modifiers changed from: private */
    public final Map zzb;

    /* synthetic */ zzghb(zzggx zzggx, zzgha zzgha) {
        this.zza = new HashMap(zzggx.zza);
        this.zzb = new HashMap(zzggx.zzb);
    }

    public final Class zza(Class cls) throws GeneralSecurityException {
        if (this.zzb.containsKey(cls)) {
            return ((zzgap) this.zzb.get(cls)).zza();
        }
        String obj = cls.toString();
        throw new GeneralSecurityException("No input primitive class for " + obj + " available");
    }

    public final Object zzb(zzfzp zzfzp, Class cls) throws GeneralSecurityException {
        zzggz zzggz = new zzggz(zzfzp.getClass(), cls, (zzggy) null);
        if (this.zza.containsKey(zzggz)) {
            return ((zzggu) this.zza.get(zzggz)).zza(zzfzp);
        }
        String obj = zzggz.toString();
        throw new GeneralSecurityException("No PrimitiveConstructor for " + obj + " available");
    }

    public final Object zzc(zzgao zzgao, Class cls) throws GeneralSecurityException {
        if (this.zzb.containsKey(cls)) {
            zzgap zzgap = (zzgap) this.zzb.get(cls);
            if (zzgao.zzc().equals(zzgap.zza()) && zzgap.zza().equals(zzgao.zzc())) {
                return zzgap.zzc(zzgao);
            }
            throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
        }
        throw new GeneralSecurityException("No wrapper found for ".concat(cls.toString()));
    }
}
