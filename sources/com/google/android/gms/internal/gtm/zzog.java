package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;

public final class zzog implements zzjw {
    private final Context zza;

    public zzog(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
    }

    public final zzqz zzd(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        zzrd zzrd;
        if (zzqzArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        String str = null;
        if (zzqzArr.length > 0 && (zzrd = zzqzArr[0]) != zzrd.zze) {
            str = zzjx.zzd(zzrl.zzc(zzie, zzrd));
        }
        String zzb = zzhn.zzb(this.zza, str);
        if (zzb != null) {
            return new zzrk(zzb);
        }
        return zzrd.zze;
    }
}
