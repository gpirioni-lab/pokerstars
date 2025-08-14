package com.google.android.gms.internal.ads;

import java.util.Map;

final class zzbip implements zzbir {
    zzbip() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        if (map.keySet().contains(TtmlNode.START)) {
            zzcfi.zzas(true);
        }
        if (map.keySet().contains("stop")) {
            zzcfi.zzas(false);
        }
    }
}
