package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class zzcno implements zzcms {
    private final CookieManager zza;

    public zzcno(Context context) {
        this.zza = zzt.zzq().zzb(context);
    }

    public final void zza(Map map) {
        if (this.zza != null) {
            if (((String) map.get(WebComponentsConstants.CLEAR)) != null) {
                String str = (String) zzba.zzc().zzb(zzbbr.zzaL);
                String cookie = this.zza.getCookie(str);
                if (cookie != null) {
                    List zzf = zzfrv.zzc(zzfqt.zzc(';')).zzf(cookie);
                    int i10 = 0;
                    while (i10 < zzf.size()) {
                        CookieManager cookieManager = this.zza;
                        Iterator it = zzfrv.zzc(zzfqt.zzc('=')).zzd((String) zzf.get(i10)).iterator();
                        it.getClass();
                        if (it.hasNext()) {
                            cookieManager.setCookie(str, String.valueOf((String) it.next()).concat(String.valueOf((String) zzba.zzc().zzb(zzbbr.zzax))));
                            i10++;
                        } else {
                            throw new IndexOutOfBoundsException("position (0) must be less than the number of elements that remained (" + 0 + ")");
                        }
                    }
                    return;
                }
                return;
            }
            String str2 = (String) map.get("cookie");
            if (!TextUtils.isEmpty(str2)) {
                this.zza.setCookie((String) zzba.zzc().zzb(zzbbr.zzaL), str2);
            }
        }
    }
}
