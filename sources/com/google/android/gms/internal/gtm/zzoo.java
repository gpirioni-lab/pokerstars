package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzoo extends zzjy {
    private static final zzrb zza = new zzrb(Double.valueOf(0.0d));
    private static final zzrb zzb = new zzrb(Double.valueOf(2.147483647E9d));

    private static final boolean zzb(zzqz zzqz) {
        return (zzqz instanceof zzrb) && !Double.isNaN(((zzrb) zzqz).zzi().doubleValue());
    }

    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        zzrb zzrb;
        zzrb zzrb2;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length > 0) {
            zzrb = zzqzArr[0];
        } else {
            zzrb = zza;
        }
        if (length > 1) {
            zzrb2 = zzqzArr[1];
        } else {
            zzrb2 = zzb;
        }
        double d10 = 0.0d;
        double d11 = 2.147483647E9d;
        if (zzb(zzrb) && zzb(zzrb2) && zzjx.zzf(zzrb, zzrb2)) {
            d10 = zzrb.zzi().doubleValue();
            d11 = zzrb2.zzi().doubleValue();
        }
        return new zzrb(Double.valueOf((double) Math.round((Math.random() * (d11 - d10)) + d10)));
    }
}
