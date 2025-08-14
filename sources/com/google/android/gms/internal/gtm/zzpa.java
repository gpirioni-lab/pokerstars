package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public abstract class zzpa extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        try {
            double zzb = zzjx.zzb(zzqzArr[0]);
            double zzb2 = zzjx.zzb(zzqzArr[1]);
            if (Double.isNaN(zzb) || Double.isNaN(zzb2)) {
                return new zzra(Boolean.FALSE);
            }
            return new zzra(Boolean.valueOf(zzb(zzb, zzb2)));
        } catch (IllegalArgumentException unused) {
            return new zzra(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzb(double d10, double d11);
}
