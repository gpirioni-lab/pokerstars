package com.google.android.gms.internal.ads;

public final class zzgyu implements zzgyt, zzgyn {
    private static final zzgyu zza = new zzgyu((Object) null);
    private final Object zzb;

    private zzgyu(Object obj) {
        this.zzb = obj;
    }

    public static zzgyt zza(Object obj) {
        zzgzb.zza(obj, "instance cannot be null");
        return new zzgyu(obj);
    }

    public static zzgyt zzc(Object obj) {
        return obj == null ? zza : new zzgyu(obj);
    }

    public final Object zzb() {
        return this.zzb;
    }
}
