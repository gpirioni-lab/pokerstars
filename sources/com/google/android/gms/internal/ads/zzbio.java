package com.google.android.gms.internal.ads;

import com.pokerstars.mpsrv.mpsrvConstants;
import java.util.Map;

final class zzbio implements zzbir {
    zzbio() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        if (map.keySet().contains(TtmlNode.START)) {
            zzcfi.zzN().zzl();
        } else if (map.keySet().contains("stop")) {
            zzcfi.zzN().zzm();
        } else if (map.keySet().contains(mpsrvConstants.PYRBEButtonNameCancel)) {
            zzcfi.zzN().zzk();
        }
    }
}
