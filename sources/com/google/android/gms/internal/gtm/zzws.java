package com.google.android.gms.internal.gtm;

final class zzws {
    private final Object zza;
    private final int zzb;

    zzws(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzws)) {
            return false;
        }
        zzws zzws = (zzws) obj;
        if (this.zza == zzws.zza && this.zzb == zzws.zzb) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
