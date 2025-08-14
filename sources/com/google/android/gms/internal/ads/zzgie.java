package com.google.android.gms.internal.ads;

import java.util.Arrays;

public final class zzgie extends zzgjf {
    private final int zza;
    private final int zzb;
    private final zzgic zzc;

    /* synthetic */ zzgie(int i10, int i11, zzgic zzgic, zzgid zzgid) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = zzgic;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgie)) {
            return false;
        }
        zzgie zzgie = (zzgie) obj;
        if (zzgie.zza == this.zza && zzgie.zzc() == zzc() && zzgie.zzc == this.zzc) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgie.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc});
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzc);
        int i10 = this.zzb;
        int i11 = this.zza;
        return "AES-CMAC Parameters (variant: " + valueOf + ", " + i10 + "-byte tags, and " + i11 + "-byte key)";
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        zzgic zzgic = this.zzc;
        if (zzgic == zzgic.zzd) {
            return this.zzb;
        }
        if (zzgic == zzgic.zza || zzgic == zzgic.zzb || zzgic == zzgic.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final zzgic zzd() {
        return this.zzc;
    }

    public final boolean zze() {
        return this.zzc != zzgic.zzd;
    }
}
