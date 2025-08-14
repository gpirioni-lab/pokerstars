package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

final class zzbhw implements zzbir {
    zzbhw() {
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject zza;
        zzcfi zzcfi = (zzcfi) obj;
        zzbej zzK = zzcfi.zzK();
        if (zzK == null || (zza = zzK.zza()) == null) {
            zzcfi.zze("nativeAdViewSignalsReady", new JSONObject());
        } else {
            zzcfi.zze("nativeAdViewSignalsReady", zza);
        }
    }
}
