package com.google.android.gms.internal.ads;

final class zzgrf {
    private static final zzgrd zza = new zzgre();
    private static final zzgrd zzb;

    static {
        zzgrd zzgrd;
        try {
            zzgrd = (zzgrd) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzgrd = null;
        }
        zzb = zzgrd;
    }

    static zzgrd zza() {
        zzgrd zzgrd = zzb;
        if (zzgrd != null) {
            return zzgrd;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    static zzgrd zzb() {
        return zza;
    }
}
