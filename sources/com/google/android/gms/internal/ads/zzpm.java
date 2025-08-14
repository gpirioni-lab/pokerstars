package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioFormat;
import androidx.annotation.Nullable;

public final class zzpm {
    private Boolean zza;

    public zzpm() {
    }

    public zzpm(@Nullable Context context) {
    }

    public final zzom zza(zzam zzam, zzk zzk) {
        zzam.getClass();
        zzk.getClass();
        int i10 = zzfk.zza;
        if (i10 < 29 || zzam.zzA == -1) {
            return zzom.zza;
        }
        Boolean bool = this.zza;
        if (bool != null) {
            bool.booleanValue();
        } else {
            Boolean bool2 = Boolean.FALSE;
            this.zza = bool2;
            bool2.booleanValue();
        }
        String str = zzam.zzm;
        str.getClass();
        int zza2 = zzcc.zza(str, zzam.zzj);
        if (zza2 == 0 || i10 < zzfk.zzf(zza2)) {
            return zzom.zza;
        }
        int zzg = zzfk.zzg(zzam.zzz);
        if (zzg == 0) {
            return zzom.zza;
        }
        try {
            AudioFormat zzt = zzfk.zzt(zzam.zzA, zzg, zza2);
            if (i10 >= 31) {
                return zzpl.zza(zzt, zzk.zza().zza, false);
            }
            return zzpk.zza(zzt, zzk.zza().zza, false);
        } catch (IllegalArgumentException unused) {
            return zzom.zza;
        }
    }
}
