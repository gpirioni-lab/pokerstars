package com.google.android.gms.tagmanager;

import android.content.Context;
import android.util.Log;

public final class zzbg {
    private static zzbg zza;
    private static final Object zzb = new Object();
    private final zzeb zzc;
    private final zzcb zzd;

    private zzbg(Context context) {
        zzcb zzb2 = zzcb.zzb(context);
        zzew zzew = new zzew();
        this.zzd = zzb2;
        this.zzc = zzew;
    }

    public static zzbg zzb(Context context) {
        zzbg zzbg;
        synchronized (zzb) {
            if (zza == null) {
                zza = new zzbg(context);
            }
            zzbg = zza;
        }
        return zzbg;
    }

    public final boolean zza(String str) {
        if (!this.zzc.zza()) {
            Log.w("GoogleTagManager", "Too many urls sent too quickly with the TagManagerSender, rate limiting invoked.");
            return false;
        }
        this.zzd.zzf(str, System.currentTimeMillis());
        return true;
    }
}
