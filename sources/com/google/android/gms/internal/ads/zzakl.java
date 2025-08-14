package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.google.android.exoplayer2.audio.WavUtil;
import java.io.IOException;

final class zzakl {
    public static Pair zza(zzabc zzabc) throws IOException {
        zzabc.zzj();
        zzakk zzd = zzd(1684108385, zzabc, new zzfb(8));
        ((zzaar) zzabc).zzo(8, false);
        return Pair.create(Long.valueOf(zzabc.zzf()), Long.valueOf(zzd.zzb));
    }

    public static zzakj zzb(zzabc zzabc) throws IOException {
        boolean z10;
        byte[] bArr;
        zzfb zzfb = new zzfb(16);
        zzakk zzd = zzd(WavUtil.FMT_FOURCC, zzabc, zzfb);
        if (zzd.zzb >= 16) {
            z10 = true;
        } else {
            z10 = false;
        }
        zzdy.zzf(z10);
        zzaar zzaar = (zzaar) zzabc;
        zzaar.zzm(zzfb.zzI(), 0, 16, false);
        zzfb.zzG(0);
        int zzj = zzfb.zzj();
        int zzj2 = zzfb.zzj();
        int zzi = zzfb.zzi();
        int zzi2 = zzfb.zzi();
        int zzj3 = zzfb.zzj();
        int zzj4 = zzfb.zzj();
        int i10 = ((int) zzd.zzb) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            zzaar.zzm(bArr, 0, i10, false);
        } else {
            bArr = zzfk.zzf;
        }
        byte[] bArr2 = bArr;
        ((zzaar) zzabc).zzo((int) (zzabc.zze() - zzabc.zzf()), false);
        return new zzakj(zzj, zzj2, zzi, zzi2, zzj3, zzj4, bArr2);
    }

    public static boolean zzc(zzabc zzabc) throws IOException {
        zzfb zzfb = new zzfb(8);
        int i10 = zzakk.zza(zzabc, zzfb).zza;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        ((zzaar) zzabc).zzm(zzfb.zzI(), 0, 4, false);
        zzfb.zzG(0);
        int zzf = zzfb.zzf();
        if (zzf == 1463899717) {
            return true;
        }
        zzes.zzc("WavHeaderReader", "Unsupported form type: " + zzf);
        return false;
    }

    private static zzakk zzd(int i10, zzabc zzabc, zzfb zzfb) throws IOException {
        zzakk zza = zzakk.zza(zzabc, zzfb);
        while (true) {
            int i11 = zza.zza;
            if (i11 == i10) {
                return zza;
            }
            zzes.zzf("WavHeaderReader", "Ignoring unknown WAV chunk: " + i11);
            long j10 = zza.zzb + 8;
            if (j10 <= 2147483647L) {
                ((zzaar) zzabc).zzo((int) j10, false);
                zza = zzakk.zza(zzabc, zzfb);
            } else {
                int i12 = zza.zza;
                throw zzcd.zzc("Chunk is too large (~2GB+) to skip; id: " + i12);
            }
        }
    }
}
