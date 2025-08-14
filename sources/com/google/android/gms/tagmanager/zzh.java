package com.google.android.gms.tagmanager;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.internal.gtm.zza;
import com.google.android.gms.internal.gtm.zzam;
import com.google.android.gms.internal.gtm.zzb;
import java.util.Map;

final class zzh extends zzbt {
    private static final String zza = zza.ADWORDS_CLICK_REFERRER.toString();
    private static final String zzb = zzb.COMPONENT.toString();
    private static final String zzc = zzb.CONVERSION_ID.toString();
    private final Context zzd;

    public zzh(Context context) {
        super(zza, zzc);
        this.zzd = context;
    }

    public final zzam zza(Map map) {
        String str;
        zzam zzam = (zzam) map.get(zzc);
        if (zzam == null) {
            return zzfu.zza();
        }
        String zzm = zzfu.zzm(zzfu.zzk(zzam));
        zzam zzam2 = (zzam) map.get(zzb);
        if (zzam2 != null) {
            str = zzfu.zzm(zzfu.zzk(zzam2));
        } else {
            str = null;
        }
        Context context = this.zzd;
        Map map2 = zzcw.zza;
        String str2 = (String) map2.get(zzm);
        if (str2 == null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("gtm_click_referrers", 0);
            str2 = "";
            if (sharedPreferences != null) {
                str2 = sharedPreferences.getString(zzm, str2);
            }
            map2.put(zzm, str2);
        }
        String zza2 = zzcw.zza(str2, str);
        if (zza2 != null) {
            return zzfu.zzb(zza2);
        }
        return zzfu.zza();
    }

    public final boolean zzb() {
        return true;
    }
}
