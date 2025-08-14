package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

final class zzcnf implements zzcms {
    zzcnf() {
    }

    public final void zza(Map map) {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjw)).booleanValue() && !map.isEmpty()) {
            String str = (String) map.get("is_topics_ad_personalization_allowed");
            if (!TextUtils.isEmpty(str)) {
                zzt.zzo().zzh().zzI(Boolean.parseBoolean(str));
            }
        }
    }
}
