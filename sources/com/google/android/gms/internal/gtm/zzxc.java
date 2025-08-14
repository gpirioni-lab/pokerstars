package com.google.android.gms.internal.gtm;

final class zzxc implements zzys {
    private static final zzxc zza = new zzxc();

    private zzxc() {
    }

    public static zzxc zza() {
        return zza;
    }

    public final zzyr zzb(Class cls) {
        Class<zzxj> cls2 = zzxj.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zzyr) zzxj.zzac(cls.asSubclass(cls2)).zzb(3, (Object) null, (Object) null);
            } catch (Exception e10) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zzc(Class cls) {
        return zzxj.class.isAssignableFrom(cls);
    }
}
