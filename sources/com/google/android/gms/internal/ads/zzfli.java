package com.google.android.gms.internal.ads;

import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzfli extends zzfle {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;

    /* synthetic */ zzfli(String str, boolean z10, boolean z11, zzflh zzflh) {
        this.zza = str;
        this.zzb = z10;
        this.zzc = z11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfle) {
            zzfle zzfle = (zzfle) obj;
            if (this.zza.equals(zzfle.zzb()) && this.zzb == zzfle.zzd() && this.zzc == zzfle.zzc()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.zza.hashCode() ^ 1000003;
        int i10 = 1237;
        int i11 = true != this.zzb ? 1237 : 1231;
        if (true == this.zzc) {
            i10 = 1231;
        }
        return (((hashCode * 1000003) ^ i11) * 1000003) ^ i10;
    }

    public final String toString() {
        String str = this.zza;
        boolean z10 = this.zzb;
        boolean z11 = this.zzc;
        return "AdShield2Options{clientVersion=" + str + ", shouldGetAdvertisingId=" + z10 + ", isGooglePlayServicesAvailable=" + z11 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public final String zzb() {
        return this.zza;
    }

    public final boolean zzc() {
        return this.zzc;
    }

    public final boolean zzd() {
        return this.zzb;
    }
}
