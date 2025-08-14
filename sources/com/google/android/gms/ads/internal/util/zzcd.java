package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.zzt;
import com.google.android.gms.internal.ads.zzbbr;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class zzcd {
    private final Map zza = new HashMap();
    /* access modifiers changed from: private */
    public final List zzb = new ArrayList();
    private final Context zzc;

    zzcd(Context context) {
        this.zzc = context;
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzb(String str) {
        SharedPreferences sharedPreferences;
        if (!this.zza.containsKey(str)) {
            if (str != "__default__") {
                if (str == null || !str.equals("__default__")) {
                    sharedPreferences = this.zzc.getSharedPreferences(str, 0);
                    zzcc zzcc = new zzcc(this, str);
                    this.zza.put(str, zzcc);
                    sharedPreferences.registerOnSharedPreferenceChangeListener(zzcc);
                }
            }
            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.zzc);
            zzcc zzcc2 = new zzcc(this, str);
            this.zza.put(str, zzcc2);
            sharedPreferences.registerOnSharedPreferenceChangeListener(zzcc2);
        }
    }

    public final void zzc() {
        if (((Boolean) zzba.zzc().zzb(zzbbr.zzjw)).booleanValue()) {
            zzt.zzp();
            Map zzs = zzs.zzs((String) zzba.zzc().zzb(zzbbr.zzjz));
            for (String zzb2 : zzs.keySet()) {
                zzb(zzb2);
            }
            zzd(new zzcb(zzs));
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzd(zzcb zzcb) {
        this.zzb.add(zzcb);
    }
}
