package com.google.android.gms.tagmanager;

import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

@VisibleForTesting
@ShowFirstParty
public abstract class zzdx extends zzbt {
    private static final String zza = zzb.ARG0.toString();
    private static final String zzb = zzb.ARG1.toString();

    public zzdx(String str) {
        super(str, zza, zzb);
    }

    public final zzam zza(Map map) {
        for (zzam zzam : map.values()) {
            if (zzam == zzfu.zza()) {
                return zzfu.zzb(Boolean.FALSE);
            }
        }
        zzam zzam2 = (zzam) map.get(zza);
        zzam zzam3 = (zzam) map.get(zzb);
        boolean z10 = false;
        if (!(zzam2 == null || zzam3 == null)) {
            z10 = zzd(zzam2, zzam3, map);
        }
        return zzfu.zzb(Boolean.valueOf(z10));
    }

    public final boolean zzb() {
        return true;
    }

    /* access modifiers changed from: protected */
    public abstract boolean zzd(zzam zzam, zzam zzam2, Map map);
}
