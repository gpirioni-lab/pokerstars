package com.google.android.gms.internal.ads;

import java.util.Arrays;

final class zzggz {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzggz(Class cls, Class cls2, zzggy zzggy) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzggz)) {
            return false;
        }
        zzggz zzggz = (zzggz) obj;
        if (!zzggz.zza.equals(this.zza) || !zzggz.zzb.equals(this.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        String simpleName = this.zza.getSimpleName();
        String simpleName2 = this.zzb.getSimpleName();
        return simpleName + " with primitive type: " + simpleName2;
    }
}
