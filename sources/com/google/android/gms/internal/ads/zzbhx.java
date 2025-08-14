package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

final class zzbhx implements zzbir {
    zzbhx() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zzb;
        zzcfi zzcfi = (zzcfi) obj;
        zzbej zzK = zzcfi.zzK();
        if (zzK == null || (zzb = zzK.zzb()) == null) {
            zzcfi.zze("nativeClickMetaReady", new JSONObject());
        } else {
            zzcfi.zze("nativeClickMetaReady", zzb);
        }
    }
}
