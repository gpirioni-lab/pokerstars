package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzfow extends zzfpo {
    private final int zza;
    private final String zzb;

    /* synthetic */ zzfow(int i10, String str, zzfov zzfov) {
        this.zza = i10;
        this.zzb = str;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfpo) {
            zzfpo zzfpo = (zzfpo) obj;
            if (this.zza != zzfpo.zza() || ((str = this.zzb) != null ? !str.equals(zzfpo.zzb()) : zzfpo.zzb() != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.zza ^ 1000003;
        String str = this.zzb;
        return (i10 * 1000003) ^ (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        int i10 = this.zza;
        String str = this.zzb;
        return "OverlayDisplayState{statusCode=" + i10 + ", sessionToken=" + str + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public final int zza() {
        return this.zza;
    }

    @Nullable
    public final String zzb() {
        return this.zzb;
    }
}
