package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

public final class zzdh {
    public static final zzdh zza = new zzdh(zzfud.zzl());
    public static final zzn zzb = zzde.zza;
    private static final String zzc = Integer.toString(0, 36);
    private final zzfud zzd;

    public zzdh(List list) {
        this.zzd = zzfud.zzj(list);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzdh.class != obj.getClass()) {
            return false;
        }
        return this.zzd.equals(((zzdh) obj).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }

    public final zzfud zza() {
        return this.zzd;
    }

    public final boolean zzb(int i10) {
        for (int i11 = 0; i11 < this.zzd.size(); i11++) {
            zzdg zzdg = (zzdg) this.zzd.get(i11);
            if (zzdg.zzc() && zzdg.zza() == i10) {
                return true;
            }
        }
        return false;
    }
}
