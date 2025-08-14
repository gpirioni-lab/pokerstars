package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgjc extends zzgjf {
    private final int zza;
    private final int zzb;
    private final zzgja zzc;
    private final zzgiz zzd;

    /* synthetic */ zzgjc(int i10, int i11, zzgja zzgja, zzgiz zzgiz, zzgjb zzgjb) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = zzgja;
        this.zzd = zzgiz;
    }

    public static zzgiy zzd() {
        return new zzgiy((zzgix) null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgjc)) {
            return false;
        }
        zzgjc zzgjc = (zzgjc) obj;
        if (zzgjc.zza == this.zza && zzgjc.zzc() == zzc() && zzgjc.zzc == this.zzc && zzgjc.zzd == this.zzd) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgjc.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        String valueOf2 = String.valueOf(this.zzd);
        int i10 = this.zzb;
        int i11 = this.zza;
        return "HMAC Parameters (variant: " + valueOf + ", hashType: " + valueOf2 + ", " + i10 + "-byte tags, and " + i11 + "-byte key)";
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        zzgja zzgja = this.zzc;
        if (zzgja == zzgja.zzd) {
            return this.zzb;
        }
        if (zzgja == zzgja.zza || zzgja == zzgja.zzb || zzgja == zzgja.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzgiz zze() {
        return this.zzd;
    }

    public final zzgja zzf() {
        return this.zzc;
    }

    public final boolean zzg() {
        return this.zzc != zzgja.zzd;
    }
}
