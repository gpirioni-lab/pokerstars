package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.google.android.gms.ads.internal.zzb;
import com.google.android.gms.common.util.CollectionUtils;
import java.util.Map;

public final class zzbix implements zzbir {
    static final Map zza = CollectionUtils.mapOfKeyValueArrays(new String[]{"resize", "playVideo", "storePicture", "createCalendarEvent", "setOrientationProperties", "closeResizedAd", "unload"}, new Integer[]{1, 2, 3, 4, 5, 6, 7});
    private final zzb zzb;
    private final zzbqz zzc;
    private final zzbrg zzd;

    public zzbix(zzb zzb2, zzbqz zzbqz, zzbrg zzbrg) {
        this.zzb = zzb2;
        this.zzc = zzbqz;
        this.zzd = zzbrg;
    }

    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        zzcfi zzcfi = (zzcfi) obj;
        int intValue = ((Integer) zza.get((String) map.get(CmcdHeadersFactory.OBJECT_TYPE_AUDIO_ONLY))).intValue();
        int i10 = 6;
        boolean z10 = true;
        if (intValue != 5) {
            if (intValue != 7) {
                if (!this.zzb.zzc()) {
                    this.zzb.zzb((String) null);
                    return;
                } else if (intValue == 1) {
                    this.zzc.zzb(map);
                    return;
                } else if (intValue == 3) {
                    new zzbrc(zzcfi, map).zzb();
                    return;
                } else if (intValue == 4) {
                    new zzbqx(zzcfi, map).zzc();
                    return;
                } else if (intValue != 5) {
                    if (intValue == 6) {
                        this.zzc.zza(true);
                        return;
                    } else if (intValue != 7) {
                        zzcaa.zzi("Unknown MRAID command called.");
                        return;
                    }
                }
            }
            this.zzd.zzc();
            return;
        }
        String str = (String) map.get("forceOrientation");
        if (map.containsKey("allowOrientationChange")) {
            z10 = Boolean.parseBoolean((String) map.get("allowOrientationChange"));
        }
        if (zzcfi == null) {
            zzcaa.zzj("AdWebView is null");
            return;
        }
        if ("portrait".equalsIgnoreCase(str)) {
            i10 = 7;
        } else if (!"landscape".equalsIgnoreCase(str)) {
            if (z10) {
                i10 = -1;
            } else {
                i10 = 14;
            }
        }
        zzcfi.zzaq(i10);
    }
}
