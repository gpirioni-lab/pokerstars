package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzkh extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        Preconditions.checkNotNull(zzqzArr);
        boolean z10 = true;
        if (zzqzArr.length != 1) {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        List zzk = zzqzArr[0].zzk();
        zzrd zzrd = zzrd.zze;
        if (!zzk.isEmpty()) {
            return (zzqz) zzk.remove(zzk.size() - 1);
        }
        return zzrd;
    }
}
