package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzkd extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        zzrd zzrd2;
        Preconditions.checkNotNull(zzqzArr);
        int length = zzqzArr.length;
        int i10 = 0;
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
        if (length < 3) {
            zzrd2 = zzrd.zze;
        } else {
            zzrd2 = zzqzArr[2];
        }
        List zzk = zzrg.zzk();
        int size = zzk.size();
        if (zzrd2 != zzrd.zze) {
            int zza = (int) zzjx.zza(zzrd2);
            if (zza < 0) {
                i10 = Math.max(size - Math.abs(zza), 0);
            } else {
                i10 = zza;
            }
        }
        while (true) {
            if (i10 < size) {
                if (zzrg.zzn(i10) && zzjx.zzh(zzrd, (zzqz) zzk.get(i10))) {
                    break;
                }
                i10++;
            } else {
                i10 = -1;
                break;
            }
        }
        return new zzrb(Double.valueOf((double) i10));
    }
}
