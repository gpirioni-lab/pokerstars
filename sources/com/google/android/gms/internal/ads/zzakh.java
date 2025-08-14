package com.google.android.gms.internal.ads;

import java.io.IOException;

final class zzakh implements zzakg {
    private final zzabe zza;
    private final zzace zzb;
    private final zzakj zzc;
    private final zzam zzd;
    private final int zze;
    private long zzf;
    private int zzg;
    private long zzh;

    public zzakh(zzabe zzabe, zzace zzace, zzakj zzakj, String str, int i10) throws zzcd {
        this.zza = zzabe;
        this.zzb = zzace;
        this.zzc = zzakj;
        int i11 = zzakj.zzb * zzakj.zze;
        int i12 = zzakj.zzd;
        int i13 = i11 / 8;
        if (i12 == i13) {
            int i14 = zzakj.zzc * i13;
            int i15 = i14 * 8;
            int max = Math.max(i13, i14 / 10);
            this.zze = max;
            zzak zzak = new zzak();
            zzak.zzS(str);
            zzak.zzv(i15);
            zzak.zzO(i15);
            zzak.zzL(max);
            zzak.zzw(zzakj.zzb);
            zzak.zzT(zzakj.zzc);
            zzak.zzN(i10);
            this.zzd = zzak.zzY();
            return;
        }
        throw zzcd.zza("Expected block size: " + i13 + "; got: " + i12, (Throwable) null);
    }

    public final void zza(int i10, long j10) {
        this.zza.zzN(new zzakm(this.zzc, 1, (long) i10, j10));
        this.zzb.zzk(this.zzd);
    }

    public final void zzb(long j10) {
        this.zzf = j10;
        this.zzg = 0;
        this.zzh = 0;
    }

    public final boolean zzc(zzabc zzabc, long j10) throws IOException {
        int i10;
        int i11;
        int i12;
        long j11 = j10;
        while (true) {
            i10 = (j11 > 0 ? 1 : (j11 == 0 ? 0 : -1));
            if (i10 <= 0 || (i11 = this.zzg) >= (i12 = this.zze)) {
                zzakj zzakj = this.zzc;
                int i13 = zzakj.zzd;
                int i14 = this.zzg / i13;
            } else {
                int zza2 = zzacc.zza(this.zzb, zzabc, (int) Math.min((long) (i12 - i11), j11), true);
                if (zza2 == -1) {
                    j11 = 0;
                } else {
                    this.zzg += zza2;
                    j11 -= (long) zza2;
                }
            }
        }
        zzakj zzakj2 = this.zzc;
        int i132 = zzakj2.zzd;
        int i142 = this.zzg / i132;
        if (i142 > 0) {
            int i15 = i142 * i132;
            int i16 = this.zzg - i15;
            this.zzb.zzs(this.zzf + zzfk.zzq(this.zzh, 1000000, (long) zzakj2.zzc), 1, i15, i16, (zzacd) null);
            this.zzh += (long) i142;
            this.zzg = i16;
        }
        if (i10 <= 0) {
            return true;
        }
        return false;
    }
}
