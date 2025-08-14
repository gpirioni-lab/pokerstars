package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

public final class zzggf {
    private static final zzggf zza = new zzggf();
    private static final zzgge zzb = new zzgge((zzggd) null);
    private final AtomicReference zzc = new AtomicReference();

    public static zzggf zza() {
        return zza;
    }

    public final zzgjv zzb() {
        zzgjv zzgjv = (zzgjv) this.zzc.get();
        return zzgjv == null ? zzb : zzgjv;
    }
}
