package com.google.android.gms.internal.measurement;

public final class zzch {
    private static final zzci zza;
    private static volatile zzci zzb;

    static {
        zzck zzck = new zzck();
        zza = zzck;
        zzb = zzck;
    }

    public static zzci zza() {
        return zzb;
    }
}
