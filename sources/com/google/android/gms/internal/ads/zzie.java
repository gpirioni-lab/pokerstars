package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzie {
    public final String zza;
    public final zzam zzb;
    public final zzam zzc;
    public final int zzd;
    public final int zze;

    public zzie(String str, zzam zzam, zzam zzam2, int i10, int i11) {
        boolean z10 = false;
        if (i10 != 0) {
            i11 = i11 == 0 ? 0 : i11;
            zzdy.zzd(z10);
            zzdy.zzc(str);
            this.zza = str;
            zzam.getClass();
            this.zzb = zzam;
            zzam2.getClass();
            this.zzc = zzam2;
            this.zzd = i10;
            this.zze = i11;
        }
        z10 = true;
        zzdy.zzd(z10);
        zzdy.zzc(str);
        this.zza = str;
        zzam.getClass();
        this.zzb = zzam;
        zzam2.getClass();
        this.zzc = zzam2;
        this.zzd = i10;
        this.zze = i11;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzie.class == obj.getClass()) {
            zzie zzie = (zzie) obj;
            if (this.zzd != zzie.zzd || this.zze != zzie.zze || !this.zza.equals(zzie.zza) || !this.zzb.equals(zzie.zzb) || !this.zzc.equals(zzie.zzc)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.zzd + 527) * 31) + this.zze) * 31) + this.zza.hashCode()) * 31) + this.zzb.hashCode()) * 31) + this.zzc.hashCode();
    }
}
