package com.google.android.gms.internal.gtm;

final class zzzb {
    private static final zzza zza;
    private static final zzza zzb = new zzza();

    static {
        zzza zzza;
        try {
            zzza = (zzza) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzza = null;
        }
        zza = zzza;
    }

    static zzza zza() {
        return zza;
    }

    static zzza zzb() {
        return zzb;
    }
}
