package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

abstract class zzdq extends zzdx {
    public zzdq(String str) {
        super(str);
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzc(zzft zzft, zzft zzft2, Map map);

    /* access modifiers changed from: protected */
    public final boolean zzd(zzam zzam, zzam zzam2, Map map) {
        zzft zzd = zzfu.zzd(zzfu.zzk(zzam));
        zzft zzd2 = zzfu.zzd(zzfu.zzk(zzam2));
        if (zzd == zzfu.zzc() || zzd2 == zzfu.zzc()) {
            return false;
        }
        return zzc(zzd, zzd2, map);
    }
}
