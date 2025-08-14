package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.zze;
import com.google.android.gms.ads.internal.zzt;

public final class zzfcv {
    public static void zza(Context context, boolean z10) {
        if (z10) {
            zzcaa.zzi("This request is sent from a test device.");
            return;
        }
        zzay.zzb();
        String zzy = zzbzt.zzy(context);
        zzcaa.zzi("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + zzy + "\")) to get test ads on this device.");
    }

    public static void zzb(int i10, Throwable th2, String str) {
        zzcaa.zzi("Ad failed to load : " + i10);
        zze.zzb(str, th2);
        if (i10 != 3) {
            zzt.zzo().zzt(th2, str);
        }
    }
}
