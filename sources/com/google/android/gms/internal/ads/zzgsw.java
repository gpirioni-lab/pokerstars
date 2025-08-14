package com.google.android.gms.internal.ads;

final class zzgsw {
    private static final zzgsv zza;
    private static final zzgsv zzb = new zzgsv();

    static {
        zzgsv zzgsv;
        try {
            zzgsv = (zzgsv) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzgsv = null;
        }
        zza = zzgsv;
    }

    static zzgsv zza() {
        return zza;
    }

    static zzgsv zzb() {
        return zzb;
    }
}
