package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgcx extends zzgaw {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzgcv zzd;

    /* synthetic */ zzgcx(int i10, int i11, int i12, zzgcv zzgcv, zzgcw zzgcw) {
        this.zza = i10;
        this.zzd = zzgcv;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgcx)) {
            return false;
        }
        zzgcx zzgcx = (zzgcx) obj;
        return zzgcx.zza == this.zza && zzgcx.zzd == this.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgcx.class, Integer.valueOf(this.zza), 12, 16, this.zzd});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzd);
        int i10 = this.zza;
        return "AesGcm Parameters (variant: " + valueOf + ", " + 12 + "-byte IV, " + 16 + "-byte tag, and " + i10 + "-byte key)";
    }

    public final int zza() {
        return this.zza;
    }

    public final zzgcv zzb() {
        return this.zzd;
    }

    public final boolean zzc() {
        return this.zzd != zzgcv.zzc;
    }
}
