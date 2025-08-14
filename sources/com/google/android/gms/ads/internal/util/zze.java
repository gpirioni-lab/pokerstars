package com.google.android.gms.ads.internal.util;

import android.util.Log;
import com.google.ads.AdRequest;
import com.google.android.gms.internal.ads.zzbdn;
import com.google.android.gms.internal.ads.zzcaa;

public final class zze extends zzcaa {
    public static void zza(String str) {
        if (!zzc()) {
            return;
        }
        if (str == null || str.length() <= 4000) {
            Log.v(AdRequest.LOGTAG, str);
            return;
        }
        boolean z10 = true;
        for (String str2 : zzcaa.zza.zzd(str)) {
            if (z10) {
                Log.v(AdRequest.LOGTAG, str2);
            } else {
                Log.v("Ads-cont", str2);
            }
            z10 = false;
        }
    }

    public static void zzb(String str, Throwable th2) {
        if (zzc()) {
            Log.v(AdRequest.LOGTAG, str, th2);
        }
    }

    public static boolean zzc() {
        if (!zzcaa.zzm(2) || !((Boolean) zzbdn.zza.zze()).booleanValue()) {
            return false;
        }
        return true;
    }
}
