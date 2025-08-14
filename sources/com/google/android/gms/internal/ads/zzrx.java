package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzrx {
    public static void zza(zzrr zzrr, zzoh zzoh) {
        LogSessionId zza = zzoh.zza();
        if (!zza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            zzrr.zzb.setString("log-session-id", zza.getStringId());
        }
    }
}
