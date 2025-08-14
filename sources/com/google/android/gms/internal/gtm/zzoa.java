package com.google.android.gms.internal.gtm;

import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.PlatformUtils;

public final class zzoa implements zzjw {
    private final String zza = Build.MANUFACTURER;
    private final String zzb = Build.MODEL;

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
        String str = this.zza;
        String str2 = this.zzb;
        if (!str2.startsWith(str) && !str.equals(PlatformUtils.UNKNOWN)) {
            str2 = str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
        }
        return new zzrk(str2);
    }
}
