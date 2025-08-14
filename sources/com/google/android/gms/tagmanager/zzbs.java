package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

@VisibleForTesting
final class zzbs extends zzbt {
    private static final String zza = zza.EVENT.toString();
    private final zzet zzb;

    public zzbs(zzet zzet) {
        super(zza, new String[0]);
        this.zzb = zzet;
    }

    public final zzam zza(Map map) {
        String zzb2 = this.zzb.zzb();
        if (zzb2 == null) {
            return zzfu.zza();
        }
        return zzfu.zzb(zzb2);
    }

    public final boolean zzb() {
        return false;
    }
}
