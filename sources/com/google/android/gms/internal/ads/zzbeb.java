package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class zzbeb {
    static final AtomicBoolean zza = new AtomicBoolean();
    private static final AtomicReference zzb = new AtomicReference();
    private static final AtomicReference zzc = new AtomicReference();

    static zzbdz zza() {
        return (zzbdz) zzb.get();
    }

    static zzbea zzb() {
        return (zzbea) zzc.get();
    }

    public static void zzc(zzbdz zzbdz) {
        zzb.set(zzbdz);
    }
}
