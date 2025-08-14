package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzs extends zzbt {
    private static final String zza = zza.CONSTANT.toString();
    private static final String zzb = zzb.VALUE.toString();

    public zzs() {
        super(zza, zzb);
    }

    public static String zzc() {
        return zza;
    }

    public static String zzd() {
        return zzb;
    }

    public final zzam zza(Map map) {
        return (zzam) map.get(zzb);
    }

    public final boolean zzb() {
        return true;
    }
}
