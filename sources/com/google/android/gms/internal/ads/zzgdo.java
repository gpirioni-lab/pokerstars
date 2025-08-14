package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgdo extends zzgaw {
    private final int zza;
    private final zzgdm zzb;

    /* synthetic */ zzgdo(int i10, zzgdm zzgdm, zzgdn zzgdn) {
        this.zza = i10;
        this.zzb = zzgdm;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgdo)) {
            return false;
        }
        zzgdo zzgdo = (zzgdo) obj;
        return zzgdo.zza == this.zza && zzgdo.zzb == this.zzb;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgdo.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzb);
        int i10 = this.zza;
        return "AesGcmSiv Parameters (variant: " + valueOf + ", " + i10 + "-byte key)";
    }

    public final int zza() {
        return this.zza;
    }

    public final zzgdm zzb() {
        return this.zzb;
    }

    public final boolean zzc() {
        return this.zzb != zzgdm.zzc;
    }
}
