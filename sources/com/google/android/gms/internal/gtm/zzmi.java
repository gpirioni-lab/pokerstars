package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmi extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        zzqz[] zzqzArr2 = zzqzArr;
        Preconditions.checkArgument(true);
        boolean z12 = false;
        if (zzqzArr2.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        double zzb = zzjx.zzb(zzqzArr2[0]);
        double zzb2 = zzjx.zzb(zzqzArr2[1]);
        if (Double.isNaN(zzb) || Double.isNaN(zzb2)) {
            return new zzrb(Double.valueOf(Double.NaN));
        }
        if (Double.isInfinite(zzb) && Double.isInfinite(zzb2)) {
            return new zzrb(Double.valueOf(Double.NaN));
        }
        if (((double) Double.compare(zzb, 0.0d)) < 0.0d) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (((double) Double.compare(zzb2, 0.0d)) < 0.0d) {
            z12 = true;
        }
        boolean z13 = z11 ^ z12;
        double d10 = Double.POSITIVE_INFINITY;
        if (Double.isInfinite(zzb) && !Double.isInfinite(zzb2)) {
            if (true == z13) {
                d10 = Double.NEGATIVE_INFINITY;
            }
            return new zzrb(Double.valueOf(d10));
        } else if (!Double.isInfinite(zzb) && Double.isInfinite(zzb2)) {
            return new zzrb(Double.valueOf(0.0d));
        } else {
            int i10 = (zzb > 0.0d ? 1 : (zzb == 0.0d ? 0 : -1));
            if (i10 == 0) {
                if (zzb2 == 0.0d) {
                    return new zzrb(Double.valueOf(Double.NaN));
                }
                return new zzrb(Double.valueOf(0.0d));
            } else if (Double.isInfinite(zzb) || i10 == 0 || zzb2 != 0.0d) {
                return new zzrb(Double.valueOf(zzb / zzb2));
            } else {
                if (true == z13) {
                    d10 = Double.NEGATIVE_INFINITY;
                }
                return new zzrb(Double.valueOf(d10));
            }
        }
    }
}
