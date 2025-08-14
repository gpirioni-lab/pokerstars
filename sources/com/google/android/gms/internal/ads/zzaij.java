package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.IOException;

public final class zzaij implements zzabb {
    public static final zzabi zza = zzaii.zza;
    private final zzaik zzb;
    private final zzfb zzc;
    private final zzfb zzd;
    private final zzfa zze;
    private zzabe zzf;
    private long zzg;
    private long zzh;
    private boolean zzi;
    private boolean zzj;

    public zzaij() {
        this(0);
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        zzdy.zzb(this.zzf);
        int zza2 = zzabc.zza(this.zzc.zzI(), 0, 2048);
        if (!this.zzj) {
            this.zzf.zzN(new zzabz(C.TIME_UNSET, 0));
            this.zzj = true;
        }
        if (zza2 == -1) {
            return -1;
        }
        this.zzc.zzG(0);
        this.zzc.zzF(zza2);
        if (!this.zzi) {
            this.zzb.zzd(this.zzg, 4);
            this.zzi = true;
        }
        this.zzb.zza(this.zzc);
        return 0;
    }

    public final void zzb(zzabe zzabe) {
        this.zzf = zzabe;
        this.zzb.zzb(zzabe, new zzaka(Integer.MIN_VALUE, 0, 1));
        zzabe.zzC();
    }

    public final void zzc(long j10, long j11) {
        this.zzi = false;
        this.zzb.zze();
        this.zzg = j11;
    }

    public final boolean zzd(zzabc zzabc) throws IOException {
        int i10 = 0;
        while (true) {
            zzaar zzaar = (zzaar) zzabc;
            zzaar.zzm(this.zzd.zzI(), 0, 10, false);
            this.zzd.zzG(0);
            if (this.zzd.zzn() != 4801587) {
                break;
            }
            this.zzd.zzH(3);
            int zzk = this.zzd.zzk();
            i10 += zzk + 10;
            zzaar.zzl(zzk, false);
        }
        zzabc.zzj();
        zzaar zzaar2 = (zzaar) zzabc;
        zzaar2.zzl(i10, false);
        if (this.zzh == -1) {
            this.zzh = (long) i10;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        do {
            zzaar2.zzm(this.zzd.zzI(), 0, 2, false);
            this.zzd.zzG(0);
            if (!zzaik.zzf(this.zzd.zzp())) {
                i11++;
                zzabc.zzj();
                zzaar2.zzl(i11, false);
            } else {
                i12++;
                if (i12 >= 4 && i13 > 188) {
                    return true;
                }
                zzaar2.zzm(this.zzd.zzI(), 0, 4, false);
                this.zze.zzj(14);
                int zzd2 = this.zze.zzd(13);
                if (zzd2 <= 6) {
                    i11++;
                    zzabc.zzj();
                    zzaar2.zzl(i11, false);
                } else {
                    zzaar2.zzl(zzd2 - 6, false);
                    i13 += zzd2;
                }
            }
            i12 = 0;
            i13 = 0;
        } while (i11 - i10 < 8192);
        return false;
    }

    public zzaij(int i10) {
        this.zzb = new zzaik(true, (String) null);
        this.zzc = new zzfb(2048);
        this.zzh = -1;
        zzfb zzfb = new zzfb(10);
        this.zzd = zzfb;
        byte[] zzI = zzfb.zzI();
        this.zze = new zzfa(zzI, zzI.length);
    }
}
