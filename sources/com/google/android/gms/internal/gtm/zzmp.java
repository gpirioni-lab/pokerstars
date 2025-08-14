package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmp extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        int length = zzqzArr.length;
        if (length != 2) {
            if (length == 3) {
                length = 3;
            } else {
                z10 = false;
                Preconditions.checkArgument(z10);
                Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
                String zzk = zzqzArr[0].zzk();
                String zzd = zzjx.zzd(zzqzArr[1]);
                double d10 = Double.POSITIVE_INFINITY;
                if (length == 3 && !Double.isNaN(zzjx.zzb(zzqzArr[2]))) {
                    d10 = zzjx.zza(zzqzArr[2]);
                }
                return new zzrb(Double.valueOf((double) zzk.lastIndexOf(zzd, (int) Math.min(Math.max(d10, 0.0d), (double) zzk.length()))));
            }
        }
        z10 = true;
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        String zzk2 = zzqzArr[0].zzk();
        String zzd2 = zzjx.zzd(zzqzArr[1]);
        double d102 = Double.POSITIVE_INFINITY;
        d102 = zzjx.zza(zzqzArr[2]);
        return new zzrb(Double.valueOf((double) zzk2.lastIndexOf(zzd2, (int) Math.min(Math.max(d102, 0.0d), (double) zzk2.length()))));
    }
}
