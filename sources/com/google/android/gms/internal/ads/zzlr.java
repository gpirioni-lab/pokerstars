package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzlr {
    public static final zzlr zza;
    public static final zzlr zzb = new zzlr(Long.MAX_VALUE, Long.MAX_VALUE);
    public static final zzlr zzc = new zzlr(Long.MAX_VALUE, 0);
    public static final zzlr zzd = new zzlr(0, Long.MAX_VALUE);
    public static final zzlr zze;
    public final long zzf;
    public final long zzg;

    static {
        zzlr zzlr = new zzlr(0, 0);
        zza = zzlr;
        zze = zzlr;
    }

    public zzlr(long j10, long j11) {
        boolean z10;
        boolean z11 = true;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzd(z10);
        zzdy.zzd(j11 < 0 ? false : z11);
        this.zzf = j10;
        this.zzg = j11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzlr.class == obj.getClass()) {
            zzlr zzlr = (zzlr) obj;
            return this.zzf == zzlr.zzf && this.zzg == zzlr.zzg;
        }
    }

    public final int hashCode() {
        return (((int) this.zzf) * 31) + ((int) this.zzg);
    }
}
