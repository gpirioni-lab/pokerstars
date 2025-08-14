package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

public final class zzbji implements zzbir {
    private final zzbjh zza;

    public zzbji(zzbjh zzbjh) {
        this.zza = zzbjh;
    }

    public static void zzb(zzcfi zzcfi, zzbjh zzbjh) {
        zzcfi.zzad("/reward", new zzbji(zzbjh));
    }

    public final void zza(Object obj, Map map) {
        String str = (String) map.get("action");
        if ("grant".equals(str)) {
            zzbvp zzbvp = null;
            try {
                int parseInt = Integer.parseInt((String) map.get("amount"));
                String str2 = (String) map.get(SessionDescription.ATTR_TYPE);
                if (!TextUtils.isEmpty(str2)) {
                    zzbvp = new zzbvp(str2, parseInt);
                }
            } catch (NumberFormatException e10) {
                zzcaa.zzk("Unable to parse reward amount.", e10);
            }
            this.zza.zza(zzbvp);
        } else if ("video_start".equals(str)) {
            this.zza.zzc();
        } else if ("video_complete".equals(str)) {
            this.zza.zzb();
        }
    }
}
