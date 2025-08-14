package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public abstract class zzjy implements zzjw {
    /* access modifiers changed from: protected */
    public abstract zzqz zza(zzie zzie, zzqz... zzqzArr);

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16 = true;
        Preconditions.checkArgument(true);
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzqz[] zzqzArr2 = new zzqz[zzqzArr.length];
        for (int i10 = 0; i10 < zzqzArr.length; i10++) {
            if (zzqzArr[i10] != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            Preconditions.checkArgument(z11);
            zzrd zzrd = zzqzArr[i10];
            zzrd zzrd2 = zzrd.zzb;
            if (zzrd != zzrd2) {
                z12 = true;
            } else {
                z12 = false;
            }
            Preconditions.checkArgument(z12);
            zzrd zzrd3 = zzqzArr[i10];
            zzrd zzrd4 = zzrd.zzc;
            if (zzrd3 != zzrd4) {
                z13 = true;
            } else {
                z13 = false;
            }
            Preconditions.checkArgument(z13);
            zzqzArr2[i10] = zzrl.zzc(zzie, zzqzArr[i10]);
            Preconditions.checkArgument(true);
            if (zzqzArr2[i10] != zzrd2) {
                z14 = true;
            } else {
                z14 = false;
            }
            Preconditions.checkArgument(z14);
            if (zzqzArr2[i10] != zzrd4) {
                z15 = true;
            } else {
                z15 = false;
            }
            Preconditions.checkArgument(z15);
        }
        zzqz zza = zza(zzie, zzqzArr2);
        if (zza == null) {
            z16 = false;
        }
        Preconditions.checkState(z16);
        return zza;
    }
}
