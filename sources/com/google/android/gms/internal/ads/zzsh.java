package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

final class zzsh {
    public final String zza;
    public final boolean zzb;
    public final boolean zzc;

    public zzsh(String str, boolean z10, boolean z11) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = z11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && obj.getClass() == zzsh.class) {
            zzsh zzsh = (zzsh) obj;
            if (TextUtils.equals(this.zza, zzsh.zza) && this.zzb == zzsh.zzb && this.zzc == zzsh.zzc) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() + 31;
        int i10 = 1237;
        int i11 = true != this.zzb ? 1237 : 1231;
        if (true == this.zzc) {
            i10 = 1231;
        }
        return (((hashCode * 31) + i11) * 31) + i10;
    }
}
