package com.google.android.gms.internal.ads;

import android.media.AudioTrack;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzpo {
    public static void zza(AudioTrack audioTrack, @Nullable zzpq zzpq) {
        boolean unused = audioTrack.setPreferredDevice(zzpq == null ? null : zzpq.zza);
    }
}
