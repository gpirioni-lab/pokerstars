package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.ads.internal.zzt;
import java.util.Map;

public final class zzcdj implements zzbir {
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        float f10;
        zzccj zzccj = (zzccj) obj;
        zzcge zzq = zzccj.zzq();
        if (zzq == null) {
            try {
                zzcge zzcge = new zzcge(zzccj, Float.parseFloat((String) map.get("duration")), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("customControlsAllowed")), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("clickToExpandAllowed")));
                zzccj.zzC(zzcge);
                zzq = zzcge;
            } catch (NullPointerException e10) {
                e = e10;
                zzcaa.zzh("Unable to parse videoMeta message.", e);
                zzt.zzo().zzu(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            } catch (NumberFormatException e11) {
                e = e11;
                zzcaa.zzh("Unable to parse videoMeta message.", e);
                zzt.zzo().zzu(e, "VideoMetaGmsgHandler.onGmsg");
                return;
            }
        }
        float parseFloat = Float.parseFloat((String) map.get("duration"));
        boolean equals = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(map.get("muted"));
        float parseFloat2 = Float.parseFloat((String) map.get("currentTime"));
        int parseInt = Integer.parseInt((String) map.get("playbackState"));
        int i10 = 0;
        if (parseInt >= 0) {
            if (parseInt <= 3) {
                i10 = parseInt;
            }
        }
        String str = (String) map.get("aspectRatio");
        if (TextUtils.isEmpty(str)) {
            f10 = 0.0f;
        } else {
            f10 = Float.parseFloat(str);
        }
        if (zzcaa.zzm(3)) {
            zzcaa.zze("Video Meta GMSG: currentTime : " + parseFloat2 + " , duration : " + parseFloat + " , isMuted : " + equals + " , playbackState : " + i10 + " , aspectRatio : " + str);
        }
        zzq.zzc(parseFloat2, parseFloat, i10, equals, f10);
    }
}
