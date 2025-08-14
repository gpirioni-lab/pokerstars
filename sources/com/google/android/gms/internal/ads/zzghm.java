package com.google.android.gms.internal.ads;

import java.util.Arrays;

final class zzghm {
    private final Class zza;
    private final Class zzb;

    /* synthetic */ zzghm(Class cls, Class cls2, zzghl zzghl) {
        this.zza = cls;
        this.zzb = cls2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghm)) {
            return false;
        }
        zzghm zzghm = (zzghm) obj;
        if (!zzghm.zza.equals(this.zza) || !zzghm.zzb.equals(this.zzb)) {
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
        return simpleName + " with serialization type: " + simpleName2;
    }
}
