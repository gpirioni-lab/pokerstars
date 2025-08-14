package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.zzt;

@Deprecated
public final class zzbcb {
    public static boolean zza(@Nullable zzbcj zzbcj, @Nullable zzbcg zzbcg, String... strArr) {
        if (zzbcg == null) {
            return false;
        }
        zzbcj.zze(zzbcg, zzt.zzB().elapsedRealtime(), strArr);
        return true;
    }
}
