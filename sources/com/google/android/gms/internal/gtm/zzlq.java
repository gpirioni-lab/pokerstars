package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

public final class zzlq extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        Preconditions.checkArgument(true);
        ArrayList arrayList = new ArrayList();
        for (zzrd zzrd : zzqzArr) {
            if (!(zzrd instanceof zzrd) || zzrd == zzrd.zze || zzrd == zzrd.zzd) {
                z10 = true;
            } else {
                z10 = false;
            }
            Preconditions.checkArgument(z10);
            arrayList.add(zzrd);
        }
        return new zzrg(arrayList);
    }
}
