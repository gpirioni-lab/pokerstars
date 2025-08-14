package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zzf extends zzbt {
    private static final String zza = zza.ADVERTISING_TRACKING_ENABLED.toString();
    private final zzd zzb;

    @VisibleForTesting
    zzf(zzd zzd) {
        super(zza, new String[0]);
        this.zzb = zzd;
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(Boolean.valueOf(!this.zzb.zzf()));
    }

    public final boolean zzb() {
        return false;
    }
}
