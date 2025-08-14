package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmk extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        double d10;
        Preconditions.checkArgument(true);
        boolean z12 = false;
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        double zzb = zzjx.zzb(zzqzArr[0]);
        double zzb2 = zzjx.zzb(zzqzArr[1]);
        if (Double.isNaN(zzb) || Double.isNaN(zzb2)) {
            return new zzrb(Double.valueOf(Double.NaN));
        }
        if ((Double.isInfinite(zzb) && zzb2 == 0.0d) || (zzb == 0.0d && Double.isInfinite(zzb2))) {
            return new zzrb(Double.valueOf(Double.NaN));
        }
        if (!Double.isInfinite(zzb) && !Double.isInfinite(zzb2)) {
            return new zzrb(Double.valueOf(zzb * zzb2));
        }
        if (((double) Double.compare(zzb, 0.0d)) < 0.0d) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (((double) Double.compare(zzb2, 0.0d)) < 0.0d) {
            z12 = true;
        }
        if (true != (z11 ^ z12)) {
            d10 = Double.POSITIVE_INFINITY;
        } else {
            d10 = Double.NEGATIVE_INFINITY;
        }
        return new zzrb(Double.valueOf(d10));
    }
}
