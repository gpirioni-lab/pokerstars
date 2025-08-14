package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.List;

public final class zzlt extends zzjy {
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkNotNull(zzqzArr);
        if (zzqzArr.length == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        String zzk = zzqzArr[0].zzk();
        Preconditions.checkArgument(zzie.zzf(zzk));
        zzqz zzqz = zzqzArr[1];
        Preconditions.checkNotNull(zzqz);
        zzrg zzrg = zzqzArr[2];
        Preconditions.checkArgument(zzrg instanceof zzrg);
        List zzk2 = zzrg.zzk();
        Iterator zze = zzqz.zze();
        while (zze.hasNext()) {
            zzie.zze(zzk, (zzqz) zze.next());
            zzrd zzf = zzrl.zzf(zzie, zzk2);
            if (zzf == zzrd.zzb) {
                return zzrd.zze;
            }
            if (zzf.zzj()) {
                return zzf;
            }
        }
        return zzrd.zze;
    }
}
