package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.List;
import java.util.Map;

final class zzbe extends zzfs {
    private static final String zza = zza.DATA_LAYER_WRITE.toString();
    private static final String zzb = zzb.VALUE.toString();
    private static final String zzc = zzb.CLEAR_PERSISTENT_DATA_LAYER_PREFIX.toString();
    private final DataLayer zzd;

    public zzbe(DataLayer dataLayer) {
        super(zza, zzb);
        this.zzd = dataLayer;
    }

    public final void zzc(Map map) {
        String zzm;
        zzam zzam = (zzam) map.get(zzb);
        if (zzam != null) {
            Object zzk = zzfu.zzk(zzam);
            if (zzk instanceof List) {
                for (Object next : (List) zzk) {
                    if (next instanceof Map) {
                        this.zzd.push((Map) next);
                    }
                }
            }
        }
        zzam zzam2 = (zzam) map.get(zzc);
        if (zzam2 != null && (zzm = zzfu.zzm(zzfu.zzk(zzam2))) != zzfu.zzl()) {
            this.zzd.zzd(zzm);
        }
    }
}
