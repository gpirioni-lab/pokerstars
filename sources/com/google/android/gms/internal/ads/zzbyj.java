package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;

final class zzbyj implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzbyk zza;
    private final String zzb;

    public zzbyj(zzbyk zzbyk, String str) {
        this.zza = zzbyk;
        this.zzb = str;
    }

    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        synchronized (this.zza) {
            for (zzbyi zzbyi : this.zza.zzb) {
                zzbyi.zza.zzb(zzbyi.zzb, sharedPreferences, this.zzb, str);
            }
        }
    }
}
