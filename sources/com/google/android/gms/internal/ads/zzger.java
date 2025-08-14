package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzger extends zzgaw {
    private final zzgeq zza;

    private zzger(zzgeq zzgeq) {
        this.zza = zzgeq;
    }

    public static zzger zzb(zzgeq zzgeq) {
        return new zzger(zzgeq);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzger) && ((zzger) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzger.class, this.zza});
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "XChaCha20Poly1305 Parameters (variant: " + obj + ")";
    }

    public final zzgeq zza() {
        return this.zza;
    }
}
