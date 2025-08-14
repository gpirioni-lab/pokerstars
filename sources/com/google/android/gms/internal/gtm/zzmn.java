package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmn extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        if (zzqzArr.length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        StringBuilder sb2 = new StringBuilder(zzqzArr[0].zzk());
        for (int i10 = 1; i10 < zzqzArr.length; i10++) {
            sb2.append(zzjx.zzd(zzqzArr[i10]));
        }
        return new zzrk(sb2.toString());
    }
}
