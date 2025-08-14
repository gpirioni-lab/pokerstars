package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzfc {
    public static final zzfc zza = new zzfc(-1, -1);
    public static final zzfc zzb = new zzfc(0, 0);
    private final int zzc;
    private final int zzd;

    public zzfc(int i10, int i11) {
        boolean z10 = false;
        if ((i10 == -1 || i10 >= 0) && (i11 == -1 || i11 >= 0)) {
            z10 = true;
        }
        zzdy.zzd(z10);
        this.zzc = i10;
        this.zzd = i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzfc) {
            zzfc zzfc = (zzfc) obj;
            return this.zzc == zzfc.zzc && this.zzd == zzfc.zzd;
        }
    }

    public final int hashCode() {
        int i10 = this.zzd;
        int i11 = this.zzc;
        return i10 ^ ((i11 >>> 16) | (i11 << 16));
    }

    public final String toString() {
        int i10 = this.zzc;
        int i11 = this.zzd;
        return i10 + "x" + i11;
    }

    public final int zza() {
        return this.zzd;
    }

    public final int zzb() {
        return this.zzc;
    }
}
