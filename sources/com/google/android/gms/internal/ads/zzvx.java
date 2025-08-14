package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzvx {
    public final long zza;
    public final long zzb;

    public zzvx(long j10, long j11) {
        this.zza = j10;
        this.zzb = j11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzvx)) {
            return false;
        }
        zzvx zzvx = (zzvx) obj;
        if (this.zza == zzvx.zza && this.zzb == zzvx.zzb) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.zza) * 31) + ((int) this.zzb);
    }
}
