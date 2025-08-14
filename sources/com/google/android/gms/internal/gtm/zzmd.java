package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

public final class zzmd extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(zzqzArr[1] instanceof zzrg);
        Preconditions.checkArgument(zzqzArr[2] instanceof zzrg);
        zzqz zzqz = zzqzArr[0];
        List zzk = zzqzArr[1].zzk();
        List zzk2 = zzqzArr[2].zzk();
        if (zzk2.size() <= zzk.size() + 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        boolean z12 = false;
        for (int i10 = 0; i10 < zzk.size(); i10++) {
            if (z12 || zzjx.zzh(zzqz, zzrl.zzc(zzie, (zzqz) zzk.get(i10)))) {
                zzqz zzc = zzrl.zzc(zzie, (zzqz) zzk2.get(i10));
                if (!(zzc instanceof zzrd)) {
                    z12 = true;
                } else if (zzc == zzrd.zzc || ((zzrd) zzc).zzj()) {
                    return zzc;
                } else {
                    if (zzc == zzrd.zzb) {
                        return zzrd.zze;
                    }
                }
            }
        }
        if (zzk.size() < zzk2.size()) {
            zzqz zzc2 = zzrl.zzc(zzie, (zzqz) zzk2.get(zzk2.size() - 1));
            if ((zzc2 instanceof zzrd) && (zzc2 == zzrd.zzc || ((zzrd) zzc2).zzj())) {
                return zzc2;
            }
        }
        return zzrd.zze;
    }
}
