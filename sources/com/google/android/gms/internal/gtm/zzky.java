package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzky extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        boolean z11 = false;
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrk zzrk = zzqzArr[0];
        boolean z12 = zzrk instanceof zzrh;
        zzrk zzrk2 = zzqzArr[1];
        if (z12 || (zzrk instanceof zzrg) || (zzrk instanceof zzrc)) {
            zzrk = new zzrk(zzjx.zzd(zzrk));
        }
        if ((zzrk2 instanceof zzrh) || (zzrk2 instanceof zzrg) || (zzrk2 instanceof zzrc)) {
            zzrk2 = new zzrk(zzjx.zzd(zzrk2));
        }
        if (((zzrk instanceof zzrk) && (zzrk2 instanceof zzrk)) || (!Double.isNaN(zzjx.zzb(zzrk)) && !Double.isNaN(zzjx.zzb(zzrk2)))) {
            z11 = !zzjx.zzf(zzrk, zzrk2);
        }
        return new zzra(Boolean.valueOf(z11));
    }
}
