package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzku extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkNotNull(zzqzArr);
        if (zzqzArr.length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        zzrg zzrg = zzqzArr[0];
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 < zzqzArr.length; i10++) {
            arrayList.add(zzqzArr[i10]);
        }
        zzrg.zzk().addAll(0, arrayList);
        return new zzrb(Double.valueOf((double) zzrg.zzk().size()));
    }
}
