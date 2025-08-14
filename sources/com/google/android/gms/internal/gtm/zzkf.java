package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzkf extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        Preconditions.checkNotNull(zzqzArr);
        int length = zzqzArr.length;
        if (length <= 0 || length > 3) {
            z10 = false;
        } else {
            z10 = true;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        zzrg zzrg = zzqzArr[0];
        if (length < 2) {
            zzrd = zzrd.zze;
        } else {
            zzrd = zzqzArr[1];
        }
        List zzk = zzrg.zzk();
        int size = zzk.size();
        int i10 = size - 1;
        if (length == 3) {
            int zza = (int) zzjx.zza(zzqzArr[2]);
            if (zza < 0) {
                i10 = size - Math.abs(zza);
            } else {
                i10 = Math.min(zza, i10);
            }
        }
        while (true) {
            if (i10 >= 0) {
                if (zzrg.zzn(i10) && zzjx.zzh(zzrd, (zzqz) zzk.get(i10))) {
                    break;
                }
                i10--;
            } else {
                i10 = -1;
                break;
            }
        }
        return new zzrb(Double.valueOf((double) i10));
    }
}
