package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgcg extends zzgaw {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzgce zzd;

    /* synthetic */ zzgcg(int i10, int i11, int i12, zzgce zzgce, zzgcf zzgcf) {
        this.zza = i10;
        this.zzb = i11;
        this.zzd = zzgce;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgcg)) {
            return false;
        }
        zzgcg zzgcg = (zzgcg) obj;
        return zzgcg.zza == this.zza && zzgcg.zzb == this.zzb && zzgcg.zzd == this.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgcg.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzd);
        int i10 = this.zzb;
        int i11 = this.zza;
        return "AesEax Parameters (variant: " + valueOf + ", " + i10 + "-byte IV, " + 16 + "-byte tag, and " + i11 + "-byte key)";
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzgce zzc() {
        return this.zzd;
    }

    public final boolean zzd() {
        return this.zzd != zzgce.zzc;
    }
}
