package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlu implements zzjw {
    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length != 1) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        Preconditions.checkArgument(zzqzArr[0] instanceof zzrk);
        zzqz zzb = zzie.zzb(zzqzArr[0].zzk());
        if (zzb instanceof zzri) {
            throw new IllegalStateException("Illegal Statement type encountered in Get.");
        } else if (!(zzb instanceof zzrd) || zzb == zzrd.zze || zzb == zzrd.zzd) {
            return zzb;
        } else {
            throw new IllegalStateException("Illegal InternalType encountered in Get.");
        }
    }
}
