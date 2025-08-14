package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzev extends zzbt {
    private static final String zza = zza.SDK_VERSION.toString();

    public zzev() {
        super(zza, new String[0]);
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(Integer.valueOf(Build.VERSION.SDK_INT));
    }

    public final boolean zzb() {
        return true;
    }
}
