package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

@VisibleForTesting
final class zzax extends zzbt {
    private static final String zza = zza.CUSTOM_VAR.toString();
    private static final String zzb = zzb.NAME.toString();
    private static final String zzc = zzb.DEFAULT_VALUE.toString();
    private final DataLayer zzd;

    public zzax(DataLayer dataLayer) {
        super(zza, zzb);
        this.zzd = dataLayer;
    }

    public final zzam zza(Map map) {
        Object obj = this.zzd.get(zzfu.zzm(zzfu.zzk((zzam) map.get(zzb))));
        if (obj != null) {
            return zzfu.zzb(obj);
        }
        zzam zzam = (zzam) map.get(zzc);
        if (zzam != null) {
            return zzam;
        }
        return zzfu.zza();
    }

    public final boolean zzb() {
        return false;
    }
}
