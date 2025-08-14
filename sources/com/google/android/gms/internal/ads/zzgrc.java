package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzgrc {
    static final zzgrc zza = new zzgrc(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzgrc zzd;
    private final Map zze;

    zzgrc() {
        this.zze = new HashMap();
    }

    public static zzgrc zza() {
        return zza;
    }

    public static zzgrc zzb() {
        Class<zzgrc> cls = zzgrc.class;
        zzgrc zzgrc = zzd;
        if (zzgrc != null) {
            return zzgrc;
        }
        synchronized (cls) {
            zzgrc zzgrc2 = zzd;
            if (zzgrc2 != null) {
                return zzgrc2;
            }
            zzgrc zzb2 = zzgrk.zzb(cls);
            zzd = zzb2;
            return zzb2;
        }
    }

    public final zzgro zzc(zzgta zzgta, int i10) {
        return (zzgro) this.zze.get(new zzgrb(zzgta, i10));
    }

    zzgrc(boolean z10) {
        this.zze = Collections.emptyMap();
    }
}
