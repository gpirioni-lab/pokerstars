package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.avi.AviExtractor;

final class zzacx implements zzacn {
    public final String zza;

    private zzacx(String str) {
        this.zza = str;
    }

    public static zzacx zzb(zzfb zzfb) {
        return new zzacx(zzfb.zzy(zzfb.zza(), zzfqu.zzc));
    }

    public final int zza() {
        return AviExtractor.FOURCC_strn;
    }
}
