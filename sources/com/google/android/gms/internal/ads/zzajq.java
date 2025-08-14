package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

final class zzajq implements zzaam {
    private final zzfi zza;
    private final zzfb zzb = new zzfb();
    private final int zzc;

    public zzajq(int i10, zzfi zzfi, int i11) {
        this.zzc = i10;
        this.zza = zzfi;
    }

    public final zzaal zza(zzabc zzabc, long j10) throws IOException {
        int zza2;
        int i10;
        long j11;
        long zzf = zzabc.zzf();
        int min = (int) Math.min(112800, zzabc.zzd() - zzf);
        this.zzb.zzD(min);
        ((zzaar) zzabc).zzm(this.zzb.zzI(), 0, min, false);
        zzfb zzfb = this.zzb;
        int zzd = zzfb.zzd();
        long j12 = -1;
        long j13 = -9223372036854775807L;
        long j14 = -1;
        while (zzfb.zza() >= 188 && (i10 = zza2 + 188) <= zzd) {
            long zzb2 = zzakc.zzb(zzfb, (zza2 = zzakc.zza(zzfb.zzI(), zzfb.zzc(), zzd)), this.zzc);
            if (zzb2 != C.TIME_UNSET) {
                long zzb3 = this.zza.zzb(zzb2);
                if (zzb3 > j10) {
                    if (j13 == C.TIME_UNSET) {
                        return zzaal.zzd(zzb3, zzf);
                    }
                    j11 = zzf + j14;
                } else if (100000 + zzb3 > j10) {
                    j11 = zzf + ((long) zza2);
                } else {
                    j14 = (long) zza2;
                    j13 = zzb3;
                }
                return zzaal.zze(j11);
            }
            zzfb.zzG(i10);
            j12 = (long) i10;
        }
        if (j13 != C.TIME_UNSET) {
            return zzaal.zzf(j13, zzf + j12);
        }
        return zzaal.zza;
    }

    public final void zzb() {
        zzfb zzfb = this.zzb;
        byte[] bArr = zzfk.zzf;
        int length = bArr.length;
        zzfb.zzE(bArr, 0);
    }
}
