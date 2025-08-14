package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.util.zzby;
import java.util.Map;

public final /* synthetic */ class zzbhq implements zzbir {
    public static final /* synthetic */ zzbhq zza = new zzbhq();

    private /* synthetic */ zzbhq() {
    }

    public final void zza(Object obj, Map map) {
        zzcgj zzcgj = (zzcgj) obj;
        zzbir zzbir = zzbiq.zza;
        String str = (String) map.get("u");
        if (str == null) {
            zzcaa.zzj("URL missing from httpTrack GMSG.");
        } else {
            new zzby(zzcgj.getContext(), ((zzcgr) zzcgj).zzn().zza, str).zzb();
        }
    }
}
