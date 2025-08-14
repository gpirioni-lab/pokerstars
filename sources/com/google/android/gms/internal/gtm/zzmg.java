package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzmg implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length == 4) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        zzqz zzc = zzrl.zzc(zzie, zzqzArr[3]);
        Preconditions.checkArgument(zzc instanceof zzrg);
        List zzk = ((zzrg) zzc).zzk();
        zzra zzra = zzqzArr[2];
        Preconditions.checkArgument(zzra instanceof zzra);
        if (zzra.zzi().booleanValue()) {
            zzrd zzf = zzrl.zzf(zzie, zzk);
            if (zzf == zzrd.zzb) {
                return zzrd.zze;
            }
            if (zzf.zzj()) {
                return zzf;
            }
        }
        while (zzjx.zzg(zzrl.zzc(zzie, zzqzArr[0]))) {
            zzrd zzf2 = zzrl.zzf(zzie, zzk);
            if (zzf2 == zzrd.zzb) {
                return zzrd.zze;
            }
            if (zzf2.zzj()) {
                return zzf2;
            }
            zzrl.zzc(zzie, zzqzArr[1]);
        }
        return zzrd.zze;
    }
}
