package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

public final class zzlw extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzqz zzi;
        Preconditions.checkArgument(true);
        boolean z11 = false;
        if (zzqzArr.length == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        zzrg zzrg = zzqzArr[0];
        boolean z12 = zzrg instanceof zzrk;
        zzqz zzqz = zzqzArr[1];
        if (z12 || !zzrl.zzj(zzrg)) {
            z11 = true;
        }
        Preconditions.checkArgument(z11);
        Preconditions.checkArgument(!zzrl.zzi(zzrg));
        Preconditions.checkArgument(true ^ zzrl.zzi(zzqz));
        String zzd = zzjx.zzd(zzqz);
        if (zzrg instanceof zzrg) {
            zzrg zzrg2 = zzrg;
            if ("length".equals(zzd)) {
                return new zzrb(Double.valueOf((double) zzrg2.zzk().size()));
            }
            double zzb = zzjx.zzb(zzqz);
            if (zzb == Math.floor(zzb)) {
                int i10 = (int) zzb;
                if (zzd.equals(Integer.toString(i10)) && (zzi = zzrg2.zzi(i10)) != zzrd.zze) {
                    return zzi;
                }
            }
        } else if (z12) {
            zzrk zzrk = (zzrk) zzrg;
            if ("length".equals(zzd)) {
                return new zzrb(Double.valueOf((double) zzrk.zzk().length()));
            }
            double zzb2 = zzjx.zzb(zzqz);
            if (zzb2 == Math.floor(zzb2)) {
                int i11 = (int) zzb2;
                if (zzd.equals(Integer.toString(i11))) {
                    return zzrk.zzi(i11);
                }
            }
            return zzrd.zze;
        }
        return zzrg.zzb(zzd);
    }
}
