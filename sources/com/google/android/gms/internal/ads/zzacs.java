package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.avi.AviExtractor;

final class zzacs implements zzacn {
    public final int zza;
    public final int zzb;
    public final int zzc;

    private zzacs(int i10, int i11, int i12, int i13) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = i12;
    }

    public static zzacs zzb(zzfb zzfb) {
        int zzh = zzfb.zzh();
        zzfb.zzH(8);
        int zzh2 = zzfb.zzh();
        int zzh3 = zzfb.zzh();
        zzfb.zzH(4);
        int zzh4 = zzfb.zzh();
        zzfb.zzH(12);
        return new zzacs(zzh, zzh2, zzh3, zzh4);
    }

    public final int zza() {
        return AviExtractor.FOURCC_avih;
    }
}
