package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.regex.Pattern;

public final class zzfhq {
    public static void zza(ListenableFuture listenableFuture, zzfhr zzfhr, zzfhg zzfhg) {
        zzg(listenableFuture, zzfhr, zzfhg, false);
    }

    public static void zzb(ListenableFuture listenableFuture, zzfhr zzfhr, zzfhg zzfhg) {
        zzg(listenableFuture, zzfhr, zzfhg, true);
    }

    public static void zzc(ListenableFuture listenableFuture, zzfhr zzfhr, zzfhg zzfhg) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            zzfye.zzr(zzfxv.zzu(listenableFuture), new zzfhp(zzfhr, zzfhg), zzcan.zzf);
        }
    }

    public static void zzd(ListenableFuture listenableFuture, zzfhg zzfhg) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            zzfye.zzr(zzfxv.zzu(listenableFuture), new zzfhn(zzfhg), zzcan.zzf);
        }
    }

    public static boolean zze(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches((String) zzba.zzc().zzb(zzbbr.zzit), str);
    }

    public static int zzf(zzfca zzfca) {
        int zze = zzf.zze(zzfca) - 1;
        return (zze == 0 || zze == 1) ? 7 : 23;
    }

    private static void zzg(ListenableFuture listenableFuture, zzfhr zzfhr, zzfhg zzfhg, boolean z10) {
        if (((Boolean) zzbdd.zzc.zze()).booleanValue()) {
            zzfye.zzr(zzfxv.zzu(listenableFuture), new zzfho(zzfhr, zzfhg, z10), zzcan.zzf);
        }
    }
}
