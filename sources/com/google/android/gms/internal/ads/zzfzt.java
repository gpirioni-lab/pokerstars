package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

final class zzfzt {
    private static final Logger zza = Logger.getLogger(zzfzt.class.getName());
    private final ConcurrentMap zzb;

    zzfzt() {
        this.zzb = new ConcurrentHashMap();
    }

    private final synchronized zzfzs zze(String str) throws GeneralSecurityException {
        if (this.zzb.containsKey(str)) {
        } else {
            throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(str)));
        }
        return (zzfzs) this.zzb.get(str);
    }

    private final synchronized void zzf(zzfzs zzfzs, boolean z10) throws GeneralSecurityException {
        String zzc = zzfzs.zza().zzc();
        zzfzs zzfzs2 = (zzfzs) this.zzb.get(zzc);
        if (zzfzs2 != null) {
            if (!zzfzs2.zza.getClass().equals(zzfzs.zza.getClass())) {
                zza.logp(Level.WARNING, "com.google.crypto.tink.KeyManagerRegistry", "registerKeyManagerContainer", "Attempted overwrite of a registered key manager for key type ".concat(zzc));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", new Object[]{zzc, zzfzs2.zza.getClass().getName(), zzfzs.zza.getClass().getName()}));
            }
        }
        this.zzb.putIfAbsent(zzc, zzfzs);
    }

    /* access modifiers changed from: package-private */
    public final zzfzq zza(String str, Class cls) throws GeneralSecurityException {
        zzfzs zze = zze(str);
        if (zze.zza.zzl().contains(cls)) {
            try {
                return new zzfzr(zze.zza, cls);
            } catch (IllegalArgumentException e10) {
                throw new GeneralSecurityException("Primitive type not supported", e10);
            }
        } else {
            String name = cls.getName();
            String valueOf = String.valueOf(zze.zza.getClass());
            Set<Class> zzl = zze.zza.zzl();
            StringBuilder sb2 = new StringBuilder();
            boolean z10 = true;
            for (Class cls2 : zzl) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(cls2.getCanonicalName());
                z10 = false;
            }
            String sb3 = sb2.toString();
            throw new GeneralSecurityException("Primitive type " + name + " not supported by key manager of type " + valueOf + ", supported primitives: " + sb3);
        }
    }

    /* access modifiers changed from: package-private */
    public final zzfzq zzb(String str) throws GeneralSecurityException {
        return zze(str).zza();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzc(zzgfw zzgfw) throws GeneralSecurityException {
        if (zzgfj.zza(zzgfw.zzf())) {
            zzf(new zzfzs(zzgfw), false);
        } else {
            String valueOf = String.valueOf(zzgfw.getClass());
            throw new GeneralSecurityException("failed to register key manager " + valueOf + " as it is not FIPS compatible.");
        }
    }

    /* access modifiers changed from: package-private */
    public final boolean zzd(String str) {
        return this.zzb.containsKey(str);
    }

    zzfzt(zzfzt zzfzt) {
        this.zzb = new ConcurrentHashMap(zzfzt.zzb);
    }
}
