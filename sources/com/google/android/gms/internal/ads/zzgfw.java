package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public abstract class zzgfw {
    private final Class zza;
    private final Map zzb;
    private final Class zzc;

    @SafeVarargs
    protected zzgfw(Class cls, zzggv... zzggvArr) {
        this.zza = cls;
        HashMap hashMap = new HashMap();
        int i10 = 0;
        while (i10 <= 0) {
            zzggv zzggv = zzggvArr[i10];
            if (!hashMap.containsKey(zzggv.zzb())) {
                hashMap.put(zzggv.zzb(), zzggv);
                i10++;
            } else {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive ".concat(String.valueOf(zzggv.zzb().getCanonicalName())));
            }
        }
        this.zzc = zzggvArr[0].zzb();
        this.zzb = Collections.unmodifiableMap(hashMap);
    }

    public zzgfv zza() {
        throw null;
    }

    public abstract zzgmp zzb();

    public abstract zzgta zzc(zzgqi zzgqi) throws zzgsc;

    public abstract String zzd();

    public abstract void zze(zzgta zzgta) throws GeneralSecurityException;

    public int zzf() {
        return 1;
    }

    public final Class zzi() {
        return this.zzc;
    }

    public final Class zzj() {
        return this.zza;
    }

    public final Object zzk(zzgta zzgta, Class cls) throws GeneralSecurityException {
        zzggv zzggv = (zzggv) this.zzb.get(cls);
        if (zzggv != null) {
            return zzggv.zza(zzgta);
        }
        String canonicalName = cls.getCanonicalName();
        throw new IllegalArgumentException("Requested primitive class " + canonicalName + " not supported.");
    }

    public final Set zzl() {
        return this.zzb.keySet();
    }
}
