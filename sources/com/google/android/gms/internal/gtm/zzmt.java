package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmt extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        double d10;
        double d11;
        double d12;
        zzrd zzrd;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length <= 0 || length > 3) {
            z10 = false;
        } else {
            z10 = true;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        String zzk = zzqzArr[0].zzk();
        if (length < 2) {
            d10 = 0.0d;
        } else {
            d10 = zzjx.zza(zzqzArr[1]);
        }
        double length2 = (double) zzk.length();
        if (length == 3 && (zzrd = zzqzArr[2]) != zzrd.zze) {
            length2 = zzjx.zza(zzrd);
        }
        if (d10 < 0.0d) {
            d11 = Math.max(((double) zzk.length()) + d10, 0.0d);
        } else {
            d11 = Math.min(d10, (double) zzk.length());
        }
        int i10 = (int) d11;
        if (length2 < 0.0d) {
            d12 = Math.max(((double) zzk.length()) + length2, 0.0d);
        } else {
            d12 = Math.min(length2, (double) zzk.length());
        }
        return new zzrk(zzk.substring(i10, Math.max(0, ((int) d12) - i10) + i10));
    }
}
