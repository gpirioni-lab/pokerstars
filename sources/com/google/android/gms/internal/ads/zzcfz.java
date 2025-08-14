package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

final class zzcfz implements zzbir {
    final /* synthetic */ zzcgb zza;

    zzcfz(zzcgb zzcgb) {
        this.zza = zzcgb;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        if (map != null) {
            String str = (String) map.get("height");
            if (!TextUtils.isEmpty(str)) {
                try {
                    int parseInt = Integer.parseInt(str);
                    synchronized (this.zza) {
                        zzcgb zzcgb = this.zza;
                        if (zzcgb.zzG != parseInt) {
                            zzcgb.zzG = parseInt;
                            this.zza.requestLayout();
                        }
                    }
                } catch (Exception e10) {
                    zzcaa.zzk("Exception occurred while getting webview content height", e10);
                }
            }
        }
    }
}
