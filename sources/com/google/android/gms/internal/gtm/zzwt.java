package com.google.android.gms.internal.gtm;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class zzwt {
    static final zzwt zza = new zzwt(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzwt zzd;
    private final Map zze;

    zzwt() {
        this.zze = new HashMap();
    }

    public static zzwt zza() {
        Class<zzwt> cls = zzwt.class;
        zzwt zzwt = zzd;
        if (zzwt != null) {
            return zzwt;
        }
        synchronized (cls) {
            zzwt zzwt2 = zzd;
            if (zzwt2 != null) {
                return zzwt2;
            }
            zzwt zzb2 = zzxb.zzb(cls);
            zzd = zzb2;
            return zzb2;
        }
    }

    public zzxh zzb(zzyu zzyu, int i10) {
        return (zzxh) this.zze.get(new zzws(zzyu, i10));
    }

    zzwt(boolean z10) {
        this.zze = Collections.emptyMap();
    }
}
