package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzom {
    public static final zzom zza = new zzok().zzd();
    public final boolean zzb;
    public final boolean zzc;
    public final boolean zzd;

    /* synthetic */ zzom(zzok zzok, zzol zzol) {
        this.zzb = zzok.zza;
        this.zzc = zzok.zzb;
        this.zzd = zzok.zzc;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzom.class == obj.getClass()) {
            zzom zzom = (zzom) obj;
            return this.zzb == zzom.zzb && this.zzc == zzom.zzc && this.zzd == zzom.zzd;
        }
    }

    public final int hashCode() {
        boolean z10 = this.zzc;
        return ((this.zzb ? 1 : 0) << true) + (z10 ? 1 : 0) + z10 + (this.zzd ? 1 : 0);
    }
}
