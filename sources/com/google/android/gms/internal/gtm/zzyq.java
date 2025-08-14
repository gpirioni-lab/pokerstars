package com.google.android.gms.internal.gtm;

final class zzyq {
    private static final zzyp zza;
    private static final zzyp zzb = new zzyp();

    static {
        zzyp zzyp;
        try {
            zzyp = (zzyp) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            zzyp = null;
        }
        zza = zzyp;
    }

    static zzyp zza() {
        return zza;
    }

    static zzyp zzb() {
        return zzb;
    }
}
