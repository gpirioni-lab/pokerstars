package com.google.android.gms.tagmanager;

import com.google.android.gms.internal.gtm.zzam;
import java.util.Map;

abstract class zzfk extends zzdx {
    public zzfk(String str) {
        super(str);
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzc(String str, String str2, Map map);

    /* access modifiers changed from: protected */
    public final boolean zzd(zzam zzam, zzam zzam2, Map map) {
        String zzm = zzfu.zzm(zzfu.zzk(zzam));
        String zzm2 = zzfu.zzm(zzfu.zzk(zzam2));
        if (zzm == zzfu.zzl() || zzm2 == zzfu.zzl()) {
            return false;
        }
        return zzc(zzm, zzm2, map);
    }
}
