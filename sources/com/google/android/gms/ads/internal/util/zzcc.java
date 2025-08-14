package com.google.android.gms.ads.internal.util;

import android.content.SharedPreferences;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;
import java.util.Set;

final class zzcc implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzcd zza;
    private final String zzb;

    public zzcc(zzcd zzcd, String str) {
        this.zza = zzcd;
        this.zzb = str;
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        synchronized (this.zza) {
            for (zzcb zzcb : this.zza.zzb) {
                String str2 = this.zzb;
                Map map = zzcb.zza;
                if (map.containsKey(str2) && ((Set) map.get(str2)).contains(str)) {
                    zzt.zzo().zzh().zzI(false);
                }
            }
        }
    }
}
