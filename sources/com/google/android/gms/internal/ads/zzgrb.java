package com.google.android.gms.internal.ads;

final class zzgrb {
    private final Object zza;
    private final int zzb;

    zzgrb(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzgrb)) {
            return false;
        }
        zzgrb zzgrb = (zzgrb) obj;
        if (this.zza == zzgrb.zza && this.zzb == zzgrb.zzb) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
