package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzki extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkNotNull(zzqzArr);
        int length = zzqzArr.length;
        if (length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        zzrg zzrg = zzqzArr[0];
        int size = zzrg.zzk().size();
        zzrg.zzm((length + size) - 1);
        for (int i10 = 1; i10 < zzqzArr.length; i10++) {
            zzrg.zzl(size, zzqzArr[i10]);
            size++;
        }
        return new zzrb(Double.valueOf((double) size));
    }
}
