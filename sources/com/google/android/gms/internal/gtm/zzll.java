package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzll extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[1] instanceof zzrk);
        Preconditions.checkArgument(zzqzArr[2] instanceof zzrg);
        zzqz zzqz = zzqzArr[0];
        String zzk = zzqzArr[1].zzk();
        List zzk2 = zzqzArr[2].zzk();
        if (zzqz.zzh(zzk)) {
            zzqz zzb = zzqz.zzb(zzk);
            if (zzb instanceof zzrc) {
                return ((zzrc) zzb).zzi().zzd(zzie, (zzqz[]) zzk2.toArray(new zzqz[zzk2.size()]));
            }
            throw new IllegalArgumentException("Apply TypeError: " + zzk + " is not a function");
        } else if (zzqz.zzg(zzk)) {
            zzjw zza = zzqz.zza(zzk);
            zzk2.add(0, zzqz);
            return zza.zzd(zzie, (zzqz[]) zzk2.toArray(new zzqz[zzk2.size()]));
        } else {
            throw new IllegalArgumentException("Apply TypeError: object has no " + zzk + " property");
        }
    }
}
