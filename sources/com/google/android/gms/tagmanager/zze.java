package com.google.android.gms.tagmanager;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

final class zze extends zzbt {
    private static final String zza = zza.ADVERTISER_ID.toString();
    private final zzd zzb;

    @VisibleForTesting
    zze(zzd zzd) {
        super(zza, new String[0]);
        this.zzb = zzd;
        zzd.zzc();
    }

    public final zzam zza(Map map) {
        String zzc = this.zzb.zzc();
        if (zzc == null) {
            return zzfu.zza();
        }
        return zzfu.zzb(zzc);
    }

    public final boolean zzb() {
        return false;
    }
}
