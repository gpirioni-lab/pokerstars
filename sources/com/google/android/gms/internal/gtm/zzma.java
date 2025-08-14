package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzma implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        ArrayList arrayList = new ArrayList(r1);
        for (zzqz add : zzqzArr) {
            arrayList.add(add);
        }
        return new zzrg(arrayList);
    }
}
