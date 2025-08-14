package com.google.android.gms.internal.ads;

final class zzgrl implements zzgsy {
    private static final zzgrl zza = new zzgrl();

    private zzgrl() {
    }

    public static zzgrl zza() {
        return zza;
    }

    public final zzgsx zzb(Class cls) {
        Class<zzgrq> cls2 = zzgrq.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zzgsx) zzgrq.zzaC(cls.asSubclass(cls2)).zzb(3, (Object) null, (Object) null);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zzc(Class cls) {
        return zzgrq.class.isAssignableFrom(cls);
    }
}
