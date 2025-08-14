package com.google.android.gms.internal.gtm;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.common.internal.Preconditions;

public final class zzlk extends zzjy {
    /* access modifiers changed from: protected */
    public final zzqz zza(zzie zzie, zzqz... zzqzArr) {
        boolean z10;
        String str;
        Preconditions.checkArgument(true);
        if (zzqzArr.length == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        Preconditions.checkArgument(z10);
        Preconditions.checkArgument(!(zzqzArr[0] instanceof zzri));
        Preconditions.checkArgument(true ^ zzrl.zzi(zzqzArr[0]));
        zzrd zzrd = zzqzArr[0];
        if (zzrd == zzrd.zze) {
            str = AdError.UNDEFINED_DOMAIN;
        } else if (zzrd instanceof zzra) {
            str = "boolean";
        } else if (zzrd instanceof zzrb) {
            str = "number";
        } else if (zzrd instanceof zzrk) {
            str = "string";
        } else if (zzrd instanceof zzrc) {
            str = "function";
        } else {
            str = "object";
        }
        return new zzrk(str);
    }
}
