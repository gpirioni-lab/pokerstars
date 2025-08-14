package com.google.android.gms.internal.ads;

import java.util.Arrays;

final class zzghk {
    private final Class zza;
    private final zzgpo zzb;

    /* synthetic */ zzghk(Class cls, zzgpo zzgpo, zzghj zzghj) {
        this.zza = cls;
        this.zzb = zzgpo;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzghk)) {
            return false;
        }
        zzghk zzghk = (zzghk) obj;
        if (!zzghk.zza.equals(this.zza) || !zzghk.zzb.equals(this.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        String simpleName = this.zza.getSimpleName();
        String valueOf = String.valueOf(this.zzb);
        return simpleName + ", object identifier: " + valueOf;
    }
}
