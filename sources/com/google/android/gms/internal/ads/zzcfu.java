package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.StrictMode;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zza;
import com.google.android.gms.ads.internal.zzl;

public final class zzcfu {
    /* JADX WARNING: type inference failed for: r0v3, types: [com.google.android.gms.internal.ads.zzcfi, java.lang.Object] */
    public static final zzcfi zza(Context context, zzcgx zzcgx, String str, boolean z10, boolean z11, @Nullable zzaqx zzaqx, @Nullable zzbct zzbct, zzcag zzcag, @Nullable zzbcj zzbcj, @Nullable zzl zzl, @Nullable zza zza, zzaxe zzaxe, @Nullable zzfbe zzfbe, @Nullable zzfbi zzfbi, @Nullable zzecs zzecs) throws zzcft {
        StrictMode.ThreadPolicy threadPolicy;
        zzbbr.zza(context);
        try {
            zzcfq zzcfq = new zzcfq(context, zzcgx, str, z10, z11, zzaqx, zzbct, zzcag, (zzbcj) null, zzl, zza, zzaxe, zzfbe, zzfbi, zzecs);
            threadPolicy = StrictMode.getThreadPolicy();
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().permitDiskWrites().build());
            ? zza2 = zzcfq.zza();
            StrictMode.setThreadPolicy(threadPolicy);
            return zza2;
        } catch (Throwable th2) {
            throw new zzcft("Webview initialization failed.", th2);
        }
    }
}
