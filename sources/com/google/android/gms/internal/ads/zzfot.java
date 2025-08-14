package com.google.android.gms.internal.ads;

import android.os.IBinder;
import androidx.annotation.Nullable;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

final class zzfot extends zzfpm {
    private final IBinder zza;
    private final String zzb;
    private final int zzc;
    private final float zzd;
    private final int zze;
    private final String zzf;

    /* synthetic */ zzfot(IBinder iBinder, boolean z10, String str, int i10, float f10, int i11, String str2, int i12, String str3, zzfos zzfos) {
        this.zza = iBinder;
        this.zzb = str;
        this.zzc = i10;
        this.zzd = f10;
        this.zze = i12;
        this.zzf = str3;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzfpm) {
            zzfpm zzfpm = (zzfpm) obj;
            if (this.zza.equals(zzfpm.zze())) {
                zzfpm.zzi();
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(zzfpm.zzg()) : zzfpm.zzg() == null) {
                    if (this.zzc == zzfpm.zzc() && Float.floatToIntBits(this.zzd) == Float.floatToIntBits(zzfpm.zza())) {
                        zzfpm.zzb();
                        zzfpm.zzh();
                        if (this.zze != zzfpm.zzd() || ((str = this.zzf) != null ? !str.equals(zzfpm.zzf()) : zzfpm.zzf() != null)) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.zza.hashCode() ^ 1000003;
        String str = this.zzb;
        int i11 = 0;
        if (str == null) {
            i10 = 0;
        } else {
            i10 = str.hashCode();
        }
        int floatToIntBits = ((((((((((hashCode * 1000003) ^ 1237) * 1000003) ^ i10) * 1000003) ^ this.zzc) * 1000003) ^ Float.floatToIntBits(this.zzd)) * 583896283) ^ this.zze) * 1000003;
        String str2 = this.zzf;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return floatToIntBits ^ i11;
    }

    public final String toString() {
        String obj = this.zza.toString();
        String str = this.zzb;
        int i10 = this.zzc;
        float f10 = this.zzd;
        int i11 = this.zze;
        String str2 = this.zzf;
        return "OverlayDisplayShowRequest{windowToken=" + obj + ", stableSessionToken=false, appId=" + str + ", layoutGravity=" + i10 + ", layoutVerticalMargin=" + f10 + ", displayMode=0, sessionToken=null, windowWidthPx=" + i11 + ", adFieldEnifd=" + str2 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public final float zza() {
        return this.zzd;
    }

    public final int zzb() {
        return 0;
    }

    public final int zzc() {
        return this.zzc;
    }

    public final int zzd() {
        return this.zze;
    }

    public final IBinder zze() {
        return this.zza;
    }

    @Nullable
    public final String zzf() {
        return this.zzf;
    }

    @Nullable
    public final String zzg() {
        return this.zzb;
    }

    @Nullable
    public final String zzh() {
        return null;
    }

    public final boolean zzi() {
        return false;
    }
}
