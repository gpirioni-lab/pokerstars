package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzut {
    public final int zza;
    public final boolean zzb;

    public zzut(int i10, boolean z10) {
        this.zza = i10;
        this.zzb = z10;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzut.class == obj.getClass()) {
            zzut zzut = (zzut) obj;
            return this.zza == zzut.zza && this.zzb == zzut.zzb;
        }
    }

    public final int hashCode() {
        return (this.zza * 31) + (this.zzb ? 1 : 0);
    }
}
