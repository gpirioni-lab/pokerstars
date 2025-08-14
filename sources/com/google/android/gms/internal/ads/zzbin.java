package com.google.android.gms.internal.ads;

import java.util.Map;

final class zzbin implements zzbir {
    zzbin() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        String str = (String) map.get("action");
        if ("pause".equals(str)) {
            zzcfi.zzbj();
        } else if ("resume".equals(str)) {
            zzcfi.zzbk();
        }
    }
}
