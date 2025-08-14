package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzko extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkNotNull(zzqzArr);
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrg);
        Preconditions.checkArgument(zzqzArr[1] instanceof zzrc);
        zzrg zzrg = zzqzArr[0];
        zzrc zzrc = zzqzArr[1];
        List zzk = zzrg.zzk();
        int size = zzk.size();
        boolean z11 = false;
        int i10 = 0;
        while (!z11 && i10 < size && i10 < zzrg.zzk().size()) {
            if (zzrg.zzn(i10)) {
                z11 = zzjx.zzg(zzrc.zzi().zzd(zzie, (zzqz) zzk.get(i10), new zzrb(Double.valueOf((double) i10)), zzrg));
            }
            i10++;
        }
        return new zzra(Boolean.valueOf(z11));
    }
}
