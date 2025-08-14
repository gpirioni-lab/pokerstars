package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

public final class zzggx {
    /* access modifiers changed from: private */
    public final Map zza;
    /* access modifiers changed from: private */
    public final Map zzb;

    private zzggx() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public final zzggx zza(zzggu zzggu) throws GeneralSecurityException {
        zzggz zzggz = new zzggz(zzggu.zzc(), zzggu.zzd(), (zzggy) null);
        if (this.zza.containsKey(zzggz)) {
            zzggu zzggu2 = (zzggu) this.zza.get(zzggz);
            if (!zzggu2.equals(zzggu) || !zzggu.equals(zzggu2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zzggz.toString()));
            }
        } else {
            this.zza.put(zzggz, zzggu);
        }
        return this;
    }

    public final zzggx zzb(zzgap zzgap) throws GeneralSecurityException {
        if (zzgap != null) {
            Map map = this.zzb;
            Class zzb2 = zzgap.zzb();
            if (map.containsKey(zzb2)) {
                zzgap zzgap2 = (zzgap) this.zzb.get(zzb2);
                if (!zzgap2.equals(zzgap) || !zzgap.equals(zzgap2)) {
                    throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(zzb2.toString()));
                }
            } else {
                this.zzb.put(zzb2, zzgap);
            }
            return this;
        }
        throw new NullPointerException("wrapper must be non-null");
    }

    /* synthetic */ zzggx(zzggw zzggw) {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    /* synthetic */ zzggx(zzghb zzghb, zzggw zzggw) {
        this.zza = new HashMap(zzghb.zza);
        this.zzb = new HashMap(zzghb.zzb);
    }
}
