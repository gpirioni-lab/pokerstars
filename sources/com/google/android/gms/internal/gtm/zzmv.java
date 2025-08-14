package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmv extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        zzrd zzrd2;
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
            zzrd = zzrd.zze;
        } else {
            zzrd = zzqzArr[1];
        }
        int zza = (int) zzjx.zza(zzrd);
        int length2 = zzk.length();
        if (length == 3 && (zzrd2 = zzqzArr[2]) != zzrd.zze) {
            length2 = (int) zzjx.zza(zzrl.zzc(zzie, zzrd2));
        }
        int min = Math.min(Math.max(zza, 0), zzk.length());
        int min2 = Math.min(Math.max(length2, 0), zzk.length());
        return new zzrk(zzk.substring(Math.min(min, min2), Math.max(min, min2)));
    }
}
