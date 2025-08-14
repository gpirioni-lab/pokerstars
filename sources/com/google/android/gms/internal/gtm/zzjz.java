package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzjz extends zzjy {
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
        ArrayList arrayList = new ArrayList();
        for (zzqz add : zzqzArr[0].zzk()) {
            arrayList.add(add);
        }
        for (int i10 = 1; i10 < zzqzArr.length; i10++) {
            zzrg zzrg = zzqzArr[i10];
            if (zzrg instanceof zzrg) {
                for (zzqz add2 : zzrg.zzk()) {
                    arrayList.add(add2);
                }
            } else {
                arrayList.add(zzrg);
            }
        }
        return new zzrg(arrayList);
    }
}
