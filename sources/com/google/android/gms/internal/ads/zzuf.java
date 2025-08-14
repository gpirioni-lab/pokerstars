package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

final class zzuf implements zzxf {
    private final zzxf zza;
    private final zzcy zzb;

    public zzuf(zzxf zzxf, zzcy zzcy) {
        this.zza = zzxf;
        this.zzb = zzcy;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzuf)) {
            return false;
        }
        zzuf zzuf = (zzuf) obj;
        if (!this.zza.equals(zzuf.zza) || !this.zzb.equals(zzuf.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.zzb.hashCode() + 527) * 31) + this.zza.hashCode();
    }

    public final int zza(int i10) {
        return this.zza.zza(0);
    }

    public final int zzb(int i10) {
        return this.zza.zzb(i10);
    }

    public final int zzc() {
        return this.zza.zzc();
    }

    public final zzam zzd(int i10) {
        return this.zza.zzd(i10);
    }

    public final zzcy zze() {
        return this.zzb;
    }
}
