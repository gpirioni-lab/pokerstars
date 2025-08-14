package com.google.android.gms.tagmanager;

import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;

final class zzat {
    public final String zza;
    @Nullable
    public final Object zzb;

    zzat(String str, @Nullable Object obj) {
        this.zza = str;
        this.zzb = obj;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzat)) {
            return false;
        }
        zzat zzat = (zzat) obj;
        if (!this.zza.equals(zzat.zza)) {
            return false;
        }
        Object obj2 = this.zzb;
        if (obj2 == null && zzat.zzb == null) {
            return true;
        }
        if (obj2 == null || !obj2.equals(zzat.zzb)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Preconditions.checkNotNull(this.zzb);
        return Arrays.hashCode(new Integer[]{Integer.valueOf(this.zza.hashCode()), Integer.valueOf(this.zzb.hashCode())});
    }

    public final String toString() {
        String str = this.zza;
        String valueOf = String.valueOf(this.zzb);
        return "Key: " + str + " value: " + valueOf;
    }
}
