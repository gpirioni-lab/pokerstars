package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmr extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzqz zzqz;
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
        if (length == 1) {
            return new zzrk(zzk);
        }
        String zzd = zzjx.zzd(zzqzArr[1]);
        if (length < 3) {
            zzqz = zzrd.zze;
        } else {
            zzqz = zzqzArr[2];
        }
        int indexOf = zzk.indexOf(zzd);
        if (indexOf == -1) {
            return new zzrk(zzk);
        }
        if (zzqz instanceof zzrc) {
            zzqz = ((zzrc) zzqz).zzi().zzd(zzie, new zzrk(zzd), new zzrb(Double.valueOf((double) indexOf)), new zzrk(zzk));
        }
        String zzd2 = zzjx.zzd(zzqz);
        String substring = zzk.substring(0, indexOf);
        String substring2 = zzk.substring(indexOf + zzd.length());
        return new zzrk(substring + zzd2 + substring2);
    }
}
