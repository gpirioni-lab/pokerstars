package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzmc extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = true;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrh zzrh = zzqzArr[0];
        zzqz zzqz = zzqzArr[1];
        zzqz zzqz2 = zzqzArr[2];
        if (zzrh != zzrd.zzd) {
            z11 = true;
        } else {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        if (zzrh != zzrd.zze) {
            z12 = true;
        } else {
            z12 = false;
        }
        Preconditions.checkArgument(z12);
        Preconditions.checkArgument(!zzrl.zzi(zzrh));
        Preconditions.checkArgument(!zzrl.zzi(zzqz));
        Preconditions.checkArgument(!zzrl.zzi(zzqz2));
        if (zzrl.zzj(zzrh)) {
            return zzqz2;
        }
        String zzd = zzjx.zzd(zzqz);
        if (zzrh instanceof zzrh) {
            zzrh zzrh2 = zzrh;
            if (!zzrh2.zzk()) {
                zzrh2.zzf(zzd, zzqz2);
            }
            return zzqz2;
        }
        if (zzrh instanceof zzrg) {
            zzrg zzrg = (zzrg) zzrh;
            if ("length".equals(zzd)) {
                double zzb = zzjx.zzb(zzqz2);
                if (Double.isInfinite(zzb) || zzb != Math.floor(zzb)) {
                    z13 = false;
                }
                Preconditions.checkArgument(z13);
                zzrg.zzm((int) zzb);
                return zzqz2;
            }
            double zzb2 = zzjx.zzb(zzqz);
            if (!Double.isInfinite(zzb2) && zzb2 >= 0.0d) {
                int i10 = (int) zzb2;
                if (zzd.equals(Integer.toString(i10))) {
                    zzrg.zzl(i10, zzqz2);
                    return zzqz2;
                }
            }
        }
        zzrh.zzf(zzd, zzqz2);
        return zzqz2;
    }
}
