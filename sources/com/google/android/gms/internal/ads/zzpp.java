package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import android.media.metrics.LogSessionId;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzpp {
    public static void zza(AudioTrack audioTrack, zzoh zzoh) {
        LogSessionId zza = zzoh.zza();
        if (!zza.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            audioTrack.setLogSessionId(zza);
        }
    }
}
