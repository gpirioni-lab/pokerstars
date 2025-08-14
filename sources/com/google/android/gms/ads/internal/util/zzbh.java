package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzalt;
import com.google.android.gms.internal.ads.zzaly;
import com.google.android.gms.internal.ads.zzcaa;

final class zzbh implements zzalt {
    final /* synthetic */ String zza;
    final /* synthetic */ zzbl zzb;

    zzbh(zzbo zzbo, String str, zzbl zzbl) {
        this.zza = str;
        this.zzb = zzbl;
    }

    public final void zza(zzaly zzaly) {
        String str = this.zza;
        String obj = zzaly.toString();
        zzcaa.zzj("Failed to load URL: " + str + "\n" + obj);
        this.zzb.zza((Object) null);
    }
}
