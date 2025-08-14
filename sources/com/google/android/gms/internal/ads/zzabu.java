package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.plaid.internal.f;

public final class zzabu {
    public int zza;
    @Nullable
    public String zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;

    public final boolean zza(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (!zzabv.zzm(i10) || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return false;
        }
        this.zza = i11;
        this.zzb = zzabv.zza[3 - i12];
        int i17 = zzabv.zzb[i14];
        this.zzd = i17;
        int i18 = 2;
        if (i11 == 2) {
            i17 /= 2;
            this.zzd = i17;
        } else if (i11 == 0) {
            i17 /= 4;
            this.zzd = i17;
        }
        int i19 = (i10 >>> 9) & 1;
        this.zzg = zzabv.zzl(i11, i12);
        if (i12 == 3) {
            if (i11 == 3) {
                i16 = zzabv.zzc[i13 - 1];
            } else {
                i16 = zzabv.zzd[i13 - 1];
            }
            this.zzf = i16;
            this.zzc = (((i16 * 12) / i17) + i19) * 4;
        } else {
            int i20 = f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE;
            if (i11 == 3) {
                if (i12 == 2) {
                    i15 = zzabv.zze[i13 - 1];
                } else {
                    i15 = zzabv.zzf[i13 - 1];
                }
                this.zzf = i15;
                this.zzc = ((i15 * f.SDK_ASSET_ILLUSTRATION_PLAID_OVERLAY_BANK_VALUE) / i17) + i19;
            } else {
                int i21 = zzabv.zzg[i13 - 1];
                this.zzf = i21;
                if (i12 == 1) {
                    i20 = 72;
                }
                this.zzc = ((i20 * i21) / i17) + i19;
            }
        }
        if (((i10 >> 6) & 3) == 3) {
            i18 = 1;
        }
        this.zze = i18;
        return true;
    }
}
