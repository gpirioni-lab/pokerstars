package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzjs {
    public static zzoh zza(Context context, zzkb zzkb, boolean z10) {
        zzod zzb = zzod.zzb(context);
        if (zzb == null) {
            zzes.zzf("ExoPlayerImpl", "MediaMetricsService unavailable.");
            return new zzoh(LogSessionId.LOG_SESSION_ID_NONE);
        }
        if (z10) {
            zzkb.zzz(zzb);
        }
        return new zzoh(zzb.zza());
    }
}
