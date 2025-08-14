package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzfoq extends zzfpb {
    private final String zza;
    private final String zzb;

    /* synthetic */ zzfoq(String str, String str2, zzfop zzfop) {
        this.zza = str;
        this.zzb = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfpb) {
            zzfpb zzfpb = (zzfpb) obj;
            String str = this.zza;
            if (str != null ? str.equals(zzfpb.zzb()) : zzfpb.zzb() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzfpb.zza()) : zzfpb.zza() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        String str = this.zza;
        int i11 = 0;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        String str2 = this.zzb;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return ((i10 ^ 1000003) * 1000003) ^ i11;
    }

    public final String toString() {
        String str = this.zza;
        String str2 = this.zzb;
        return "OverlayDisplayDismissRequest{sessionToken=" + str + ", appId=" + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    @Nullable
    public final String zza() {
        return this.zzb;
    }

    @Nullable
    public final String zzb() {
        return this.zza;
    }
}
