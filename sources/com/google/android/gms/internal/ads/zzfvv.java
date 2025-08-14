package com.google.android.gms.internal.ads;

import java.io.Serializable;

final class zzfvv extends zzfvm implements Serializable {
    final zzfvm zza;

    zzfvv(zzfvm zzfvm) {
        this.zza = zzfvm;
    }

    public final int compare(Object obj, Object obj2) {
        return this.zza.compare(obj2, obj);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfvv) {
            return this.zza.equals(((zzfvv) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return -this.zza.hashCode();
    }

    public final String toString() {
        return this.zza.toString().concat(".reverse()");
    }

    public final zzfvm zza() {
        return this.zza;
    }
}
