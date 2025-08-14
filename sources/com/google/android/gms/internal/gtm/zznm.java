package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

public final class zznm implements zzjw {
    private final zzgg zza;

    public zznm(Context context) {
        this.zza = zzgg.zzb(context);
    }

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        boolean z11 = true;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        if (zzqzArr.length != 0) {
            z11 = false;
        }
        Preconditions.checkArgument(z11);
        String zzc = this.zza.zzc();
        if (zzc == null) {
            return zzrd.zze;
        }
        return new zzrk(zzc);
    }
}
