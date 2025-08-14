package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzfw extends zzbt {
    private static final String zza = zza.UPPERCASE_STRING.toString();
    private static final String zzb = zzb.ARG0.toString();

    public zzfw() {
        super(zza, zzb);
    }

    public final zzam zza(Map map) {
        return zzfu.zzb(zzfu.zzm(zzfu.zzk((zzam) map.get(zzb))).toUpperCase());
    }

    public final boolean zzb() {
        return true;
    }
}
