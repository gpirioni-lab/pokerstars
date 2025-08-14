package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import com.urbanairship.util.PlatformUtils;
import java.util.Map;

final class zzbi extends zzbt {
    private static final String zza = zza.DEVICE_NAME.toString();

    public zzbi() {
        super(zza, new String[0]);
    }

    public final zzam zza(Map map) {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        if (!str2.startsWith(str) && !str.equals(PlatformUtils.UNKNOWN)) {
            str2 = str + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + str2;
        }
        return zzfu.zzb(str2);
    }

    public final boolean zzb() {
        return true;
    }
}
