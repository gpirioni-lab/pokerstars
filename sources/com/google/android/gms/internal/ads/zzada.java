package com.google.android.gms.internal.ads;

import com.google.common.primitives.UnsignedBytes;
import java.io.IOException;

final class zzada implements zzaam {
    private final zzabo zza;
    private final int zzb;
    private final zzabj zzc = new zzabj();

    /* synthetic */ zzada(zzabo zzabo, int i10, zzacz zzacz) {
        this.zza = zzabo;
        this.zzb = i10;
    }

    private final long zzc(zzabc zzabc) throws IOException {
        zzabc zzabc2 = zzabc;
        while (zzabc.zze() < zzabc.zzd() - 6) {
            zzabo zzabo = this.zza;
            int i10 = this.zzb;
            zzabj zzabj = this.zzc;
            long zze = zzabc.zze();
            byte[] bArr = new byte[2];
            zzaar zzaar = (zzaar) zzabc2;
            zzaar.zzm(bArr, 0, 2, false);
            if ((((bArr[0] & UnsignedBytes.MAX_VALUE) << 8) | (bArr[1] & UnsignedBytes.MAX_VALUE)) != i10) {
                zzabc.zzj();
                zzaar.zzl((int) (zze - zzabc.zzf()), false);
            } else {
                zzfb zzfb = new zzfb(16);
                System.arraycopy(bArr, 0, zzfb.zzI(), 0, 2);
                zzfb.zzF(zzabf.zza(zzabc2, zzfb.zzI(), 2, 14));
                zzabc.zzj();
                zzaar.zzl((int) (zze - zzabc.zzf()), false);
                if (zzabk.zzc(zzfb, zzabo, i10, zzabj)) {
                    break;
                }
            }
            zzaar.zzl(1, false);
        }
        if (zzabc.zze() < zzabc.zzd() - 6) {
            return this.zzc.zza;
        }
        ((zzaar) zzabc2).zzl((int) (zzabc.zzd() - zzabc.zze()), false);
        return this.zza.zzj;
    }

    public final zzaal zza(zzabc zzabc, long j10) throws IOException {
        long zzf = zzabc.zzf();
        long zzc2 = zzc(zzabc);
        long zze = zzabc.zze();
        ((zzaar) zzabc).zzl(Math.max(6, this.zza.zzc), false);
        int i10 = (zzc2 > j10 ? 1 : (zzc2 == j10 ? 0 : -1));
        long zzc3 = zzc(zzabc);
        long zze2 = zzabc.zze();
        if (i10 <= 0 && zzc3 > j10) {
            return zzaal.zze(zze);
        }
        if (zzc3 <= j10) {
            return zzaal.zzf(zzc3, zze2);
        }
        return zzaal.zzd(zzc2, zzf);
    }

    public final /* synthetic */ void zzb() {
    }
}
