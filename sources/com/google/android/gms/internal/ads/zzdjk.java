package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Map;

public final /* synthetic */ class zzdjk implements zzbir {
    public final /* synthetic */ zzdjo zza;

    public /* synthetic */ zzdjk(zzdjo zzdjo) {
        this.zza = zzdjo;
    }

    public final void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        zzcfi.zzN().zzA(new zzdjn(this.zza, map));
        String str = (String) map.get("overlayHtml");
        String str2 = (String) map.get("baseUrl");
        if (TextUtils.isEmpty(str2)) {
            zzcfi.loadData(str, "text/html", WebComponentsConstants.UTF_8);
        } else {
            zzcfi.loadDataWithBaseURL(str2, str, "text/html", WebComponentsConstants.UTF_8, (String) null);
        }
    }
}
