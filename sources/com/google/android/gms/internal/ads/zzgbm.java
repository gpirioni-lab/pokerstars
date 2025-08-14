package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgbm extends zzgaw {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzgbk zze;
    private final zzgbj zzf;

    /* synthetic */ zzgbm(int i10, int i11, int i12, int i13, zzgbk zzgbk, zzgbj zzgbj, zzgbl zzgbl) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
        this.zzd = i13;
        this.zze = zzgbk;
        this.zzf = zzgbj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgbm)) {
            return false;
        }
        zzgbm zzgbm = (zzgbm) obj;
        return zzgbm.zza == this.zza && zzgbm.zzb == this.zzb && zzgbm.zzc == this.zzc && zzgbm.zzd == this.zzd && zzgbm.zze == this.zze && zzgbm.zzf == this.zzf;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgbm.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zze);
        String valueOf2 = String.valueOf(this.zzf);
        int i10 = this.zzc;
        int i11 = this.zzd;
        int i12 = this.zza;
        int i13 = this.zzb;
        return "AesCtrHmacAead Parameters (variant: " + valueOf + ", hashType: " + valueOf2 + ", " + i10 + "-byte IV, and " + i11 + "-byte tags, and " + i12 + "-byte AES key, and " + i13 + "-byte HMAC key)";
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zzd;
    }

    public final zzgbj zze() {
        return this.zzf;
    }

    public final zzgbk zzf() {
        return this.zze;
    }

    public final boolean zzg() {
        return this.zze != zzgbk.zzc;
    }
}
