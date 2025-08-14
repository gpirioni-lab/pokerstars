package com.google.android.gms.internal.ads;

import com.google.android.gms.tagmanager.DataLayer;
import java.util.HashMap;

final class zzcdr implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ zzcdu zzd;

    zzcdr(zzcdu zzcdu, String str, String str2, int i10) {
        this.zzd = zzcdu;
        this.zza = str;
        this.zzb = str2;
        this.zzc = i10;
    }

    public final void run() {
        HashMap hashMap = new HashMap();
        hashMap.put(DataLayer.EVENT_KEY, "precacheComplete");
        hashMap.put("src", this.zza);
        hashMap.put("cachedSrc", this.zzb);
        hashMap.put("totalBytes", Integer.toString(this.zzc));
        zzcdu.zze(this.zzd, "onPrecacheEvent", hashMap);
    }
}
