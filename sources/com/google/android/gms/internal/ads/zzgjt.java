package com.google.android.gms.internal.ads;

import java.util.Map;

public final class zzgjt {
    public static final zzgjt zza = new zzgjr().zza();
    private final Map zzb;

    /* synthetic */ zzgjt(Map map, zzgjs zzgjs) {
        this.zzb = map;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgjt)) {
            return false;
        }
        return this.zzb.equals(((zzgjt) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final Map zza() {
        return this.zzb;
    }
}
