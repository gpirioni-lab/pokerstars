package com.google.android.gms.internal.gtm;

import android.content.Context;
import android.provider.Settings;
import com.google.android.gms.common.internal.Preconditions;

public final class zzol implements zzjw {
    private final Context zza;

    public zzol(Context context) {
        this.zza = (Context) Preconditions.checkNotNull(context);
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
        String string = Settings.Secure.getString(this.zza.getContentResolver(), "android_id");
        if (string != null) {
            return new zzrk(string);
        }
        return zzrd.zze;
    }
}
