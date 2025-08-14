package com.google.android.gms.internal.gtm;

final class zzww {
    private static final zzwu zza = new zzwv();
    private static final zzwu zzb;

    static {
        zzwu zzwu;
        try {
            zzwu = (zzwu) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzwu = null;
        }
        zzb = zzwu;
    }

    static zzwu zza() {
        zzwu zzwu = zzb;
        if (zzwu != null) {
            return zzwu;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzwu zzb() {
        return zza;
    }
}
