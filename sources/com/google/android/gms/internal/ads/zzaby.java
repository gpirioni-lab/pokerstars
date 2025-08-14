package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzaby {
    public final zzacb zza;
    public final zzacb zzb;

    public zzaby(zzacb zzacb, zzacb zzacb2) {
        this.zza = zzacb;
        this.zzb = zzacb2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaby.class == obj.getClass()) {
            zzaby zzaby = (zzaby) obj;
            if (!this.zza.equals(zzaby.zza) || !this.zzb.equals(zzaby.zzb)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.zza.hashCode() * 31) + this.zzb.hashCode();
    }

    public final String toString() {
        String obj = this.zza.toString();
        String concat = this.zza.equals(this.zzb) ? "" : ", ".concat(this.zzb.toString());
        return "[" + obj + concat + "]";
    }
}
