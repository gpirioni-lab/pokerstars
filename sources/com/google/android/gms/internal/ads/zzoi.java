package com.google.android.gms.internal.ads;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.audio.OpusUtil;

@RequiresApi
final class zzoi {
    private static final AudioAttributes zza = new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build();

    public static int zza(int i10, int i11) {
        for (int i12 = 10; i12 > 0; i12--) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i10).setSampleRate(i11).setChannelMask(zzfk.zzg(i12)).build(), zza)) {
                return i12;
            }
        }
        return 0;
    }

    public static zzfud<Integer> zzb() {
        zzfua zzfua = new zzfua();
        zzfwd zze = zzoj.zzc.keySet().iterator();
        while (zze.hasNext()) {
            int intValue = ((Integer) zze.next()).intValue();
            if (zzfk.zza >= zzfk.zzf(intValue) && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(intValue).setSampleRate(OpusUtil.SAMPLE_RATE).build(), zza)) {
                zzfua.zzf(Integer.valueOf(intValue));
            }
        }
        zzfua.zzf(2);
        return zzfua.zzi();
    }
}
