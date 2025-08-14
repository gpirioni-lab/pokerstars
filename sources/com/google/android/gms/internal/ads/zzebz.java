package com.google.android.gms.internal.ads;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.overlay.zzl;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzebz extends zzecu {
    private final Activity zza;
    private final zzl zzb;
    private final String zzc;
    private final String zzd;

    /* synthetic */ zzebz(Activity activity, zzl zzl, String str, String str2, zzeby zzeby) {
        this.zza = activity;
        this.zzb = zzl;
        this.zzc = str;
        this.zzd = str2;
    }

    public final boolean equals(Object obj) {
        zzl zzl;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzecu) {
            zzecu zzecu = (zzecu) obj;
            if (!this.zza.equals(zzecu.zza()) || ((zzl = this.zzb) != null ? !zzl.equals(zzecu.zzb()) : zzecu.zzb() != null) || ((str = this.zzc) != null ? !str.equals(zzecu.zzc()) : zzecu.zzc() != null) || ((str2 = this.zzd) != null ? !str2.equals(zzecu.zzd()) : zzecu.zzd() != null)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int hashCode = this.zza.hashCode() ^ 1000003;
        zzl zzl = this.zzb;
        int i12 = 0;
        if (zzl == null) {
            i10 = 0;
        } else {
            i10 = zzl.hashCode();
        }
        int i13 = ((hashCode * 1000003) ^ i10) * 1000003;
        String str = this.zzc;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = (i13 ^ i11) * 1000003;
        String str2 = this.zzd;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i14 ^ i12;
    }

    public final String toString() {
        String obj = this.zza.toString();
        String valueOf = String.valueOf(this.zzb);
        String str = this.zzc;
        String str2 = this.zzd;
        return "OfflineUtilsParams{activity=" + obj + ", adOverlay=" + valueOf + ", gwsQueryId=" + str + ", uri=" + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public final Activity zza() {
        return this.zza;
    }

    @Nullable
    public final zzl zzb() {
        return this.zzb;
    }

    @Nullable
    public final String zzc() {
        return this.zzc;
    }

    @Nullable
    public final String zzd() {
        return this.zzd;
    }
}
