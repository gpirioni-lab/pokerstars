package com.google.android.gms.tagmanager;

import android.os.Build;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzds extends zzbt {
    private static final String zza = zza.OS_VERSION.toString();

    public zzds() {
        super(zza, new String[0]);
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(Build.VERSION.RELEASE);
    }

    public final boolean zzb() {
        return true;
    }
}
