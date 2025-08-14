package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzpk {
    public static zzom zza(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
        if (!AudioManager.isOffloadedPlaybackSupported(audioFormat, audioAttributes)) {
            return zzom.zza;
        }
        zzok zzok = new zzok();
        zzok.zza(true);
        zzok.zzc(z10);
        return zzok.zzd();
    }
}
