package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzacb {
    public static final zzacb zza = new zzacb(0, 0);
    public final long zzb;
    public final long zzc;

    public zzacb(long j10, long j11) {
        this.zzb = j10;
        this.zzc = j11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzacb.class == obj.getClass()) {
            zzacb zzacb = (zzacb) obj;
            return this.zzb == zzacb.zzb && this.zzc == zzacb.zzc;
        }
    }

    public final int hashCode() {
        return (((int) this.zzb) * 31) + ((int) this.zzc);
    }

    public final String toString() {
        long j10 = this.zzb;
        long j11 = this.zzc;
        return "[timeUs=" + j10 + ", position=" + j11 + "]";
    }
}
