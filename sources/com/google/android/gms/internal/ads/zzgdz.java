package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgdz extends zzgaw {
    private final zzgdy zza;

    private zzgdz(zzgdy zzgdy) {
        this.zza = zzgdy;
    }

    public static zzgdz zzb(zzgdy zzgdy) {
        return new zzgdz(zzgdy);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzgdz) && ((zzgdz) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgdz.class, this.zza});
    }

    public final String toString() {
        String obj = this.zza.toString();
        return "ChaCha20Poly1305 Parameters (variant: " + obj + ")";
    }

    public final zzgdy zza() {
        return this.zza;
    }
}
