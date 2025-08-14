package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzdh extends zzbt {
    private static final String zza = zza.LOWERCASE_STRING.toString();
    private static final String zzb = zzb.ARG0.toString();

    public zzdh() {
        super(zza, zzb);
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(zzfu.zzm(zzfu.zzk((zzam) map.get(zzb))).toLowerCase());
    }

    public final boolean zzb() {
        return true;
    }
}
