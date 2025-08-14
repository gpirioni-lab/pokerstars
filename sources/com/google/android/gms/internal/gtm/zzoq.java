package com.google.android.gms.internal.gtm;

import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;

public final class zzoq implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length != 0) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        int i10 = Build.VERSION.SDK_INT;
        return new zzrk("5.06-" + i10);
    }
}
