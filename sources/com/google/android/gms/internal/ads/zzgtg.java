package com.google.android.gms.internal.ads;

final class zzgtg {
    private static final zzgtf zza;
    private static final zzgtf zzb = new zzgtf();

    static {
        zzgtf zzgtf;
        try {
            zzgtf = (zzgtf) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzgtf = null;
        }
        zza = zzgtf;
    }

    static zzgtf zza() {
        return zza;
    }

    static zzgtf zzb() {
        return zzb;
    }
}
