package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class zzbyk {
    private final Map zza = new HashMap();
    /* access modifiers changed from: private */
    public final List zzb = new ArrayList();
    private final Context zzc;
    private final zzbxh zzd;

    zzbyk(Context context, zzbxh zzbxh) {
        this.zzc = context;
        this.zzd = zzbxh;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(Map map, SharedPreferences sharedPreferences, String str, String str2) {
        if (map.containsKey(str) && ((Set) map.get(str)).contains(str2)) {
            this.zzd.zze();
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzc(String str) {
        SharedPreferences sharedPreferences;
        if (!this.zza.containsKey(str)) {
            if (str != "__default__") {
                if (str == null || !str.equals("__default__")) {
                    sharedPreferences = this.zzc.getSharedPreferences(str, 0);
                    zzbyj zzbyj = new zzbyj(this, str);
                    this.zza.put(str, zzbyj);
                    sharedPreferences.registerOnSharedPreferenceChangeListener(zzbyj);
                }
            }
            sharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.zzc);
            zzbyj zzbyj2 = new zzbyj(this, str);
            this.zza.put(str, zzbyj2);
            sharedPreferences.registerOnSharedPreferenceChangeListener(zzbyj2);
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized void zzd(zzbyi zzbyi) {
        this.zzb.add(zzbyi);
    }
}
