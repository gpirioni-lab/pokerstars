package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.avi.AviExtractor;

final class zzact implements zzacn {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;

    private zzact(int i10, int i11, int i12, int i13, int i14, int i15) {
        this.zza = i10;
        this.zzb = i12;
        this.zzc = i13;
        this.zzd = i14;
        this.zze = i15;
    }

    public static zzact zzb(zzfb zzfb) {
        int zzh = zzfb.zzh();
        zzfb.zzH(12);
        int zzh2 = zzfb.zzh();
        int zzh3 = zzfb.zzh();
        int zzh4 = zzfb.zzh();
        zzfb.zzH(4);
        int zzh5 = zzfb.zzh();
        int zzh6 = zzfb.zzh();
        zzfb.zzH(8);
        return new zzact(zzh, zzh2, zzh3, zzh4, zzh5, zzh6);
    }

    public final int zza() {
        return AviExtractor.FOURCC_strh;
    }
}
