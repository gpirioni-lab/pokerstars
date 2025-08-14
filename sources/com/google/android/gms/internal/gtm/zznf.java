package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.io.UnsupportedEncodingException;

public final class zznf extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        zzqz zzqz;
        Preconditions.checkArgument(true);
        if (zzqzArr.length > 0) {
            zzqz = (zzqz) Preconditions.checkNotNull(zzqzArr[0]);
        } else {
            zzqz = zzrd.zze;
        }
        try {
            return new zzrk(zzne.zzb(zzjx.zzd(zzqz), "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_.!~*'()"));
        } catch (UnsupportedEncodingException unused) {
            return zzrd.zze;
        }
    }
}
