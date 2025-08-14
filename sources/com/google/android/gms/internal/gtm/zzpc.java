package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzpc extends zzjy {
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
        return new zzra(Boolean.valueOf(zzjx.zzd(zzqzArr[0]).startsWith(zzjx.zzd(zzqzArr[1]))));
    }
}
