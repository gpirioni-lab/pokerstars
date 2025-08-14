package com.google.android.gms.internal.ads;

import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint;
import androidx.annotation.RequiresApi;
import java.util.List;

@RequiresApi
final class zzrv {
    public static int zza(MediaCodecInfo.VideoCapabilities videoCapabilities, int i10, int i11, double d10) {
        List a10 = videoCapabilities.getSupportedPerformancePoints();
        if (a10 != null && !a10.isEmpty()) {
            String str = zzfk.zzb;
            if (!str.equals("sabrina") && !str.equals("boreal")) {
                String str2 = zzfk.zzd;
                if (!str2.startsWith("Lenovo TB-X605") && !str2.startsWith("Lenovo TB-X606") && !str2.startsWith("Lenovo TB-X616")) {
                    MediaCodecInfo$VideoCapabilities$PerformancePoint mediaCodecInfo$VideoCapabilities$PerformancePoint = new MediaCodecInfo$VideoCapabilities$PerformancePoint(i10, i11, (int) d10);
                    for (int i12 = 0; i12 < a10.size(); i12++) {
                        if (((MediaCodecInfo$VideoCapabilities$PerformancePoint) a10.get(i12)).covers(mediaCodecInfo$VideoCapabilities$PerformancePoint)) {
                            return 2;
                        }
                    }
                    return 1;
                }
            }
        }
        return 0;
    }
}
