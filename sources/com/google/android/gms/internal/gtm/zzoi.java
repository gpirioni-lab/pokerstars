package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Locale;

public final class zzoi implements zzjw {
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
        Locale locale = Locale.getDefault();
        if (locale == null) {
            return new zzrk("");
        }
        String language = locale.getLanguage();
        if (language == null) {
            return new zzrk("");
        }
        return new zzrk(language.toLowerCase());
    }
}
