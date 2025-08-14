package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.annotation.RequiresApi;

@RequiresApi
final class zzpl {
    public static zzom zza(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z10) {
        int a10 = AudioManager.getPlaybackOffloadSupport(audioFormat, audioAttributes);
        if (a10 == 0) {
            return zzom.zza;
        }
        zzok zzok = new zzok();
        boolean z11 = false;
        if (zzfk.zza > 32 && a10 == 2) {
            z11 = true;
        }
        zzok.zza(true);
        zzok.zzb(z11);
        zzok.zzc(z10);
        return zzok.zzd();
    }
}
