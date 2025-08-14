package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzkt extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        int i10;
        Preconditions.checkNotNull(zzqzArr);
        if (zzqzArr.length >= 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        zzrg zzrg = zzqzArr[0];
        int zza = (int) zzjx.zza(zzqzArr[1]);
        if (zza < 0) {
            i10 = Math.max(zzrg.zzk().size() + zza, 0);
        } else {
            i10 = Math.min(zza, zzrg.zzk().size());
        }
        int min = Math.min(Math.max((int) zzjx.zza(zzqzArr[2]), 0), zzrg.zzk().size() - i10) + i10;
        ArrayList arrayList = new ArrayList(zzrg.zzk().subList(i10, min));
        zzrg.zzk().subList(i10, min).clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 3; i11 < zzqzArr.length; i11++) {
            arrayList2.add(zzqzArr[i11]);
        }
        zzrg.zzk().addAll(i10, arrayList2);
        return new zzrg(arrayList);
    }
}
