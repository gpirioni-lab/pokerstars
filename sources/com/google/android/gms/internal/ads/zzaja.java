package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;

public final class zzaja implements zzaio {
    private final zzfb zza = new zzfb(10);
    private zzace zzb;
    private boolean zzc;
    private long zzd = C.TIME_UNSET;
    private int zze;
    private int zzf;

    public final void zza(zzfb zzfb) {
        zzdy.zzb(this.zzb);
        if (this.zzc) {
            int zza2 = zzfb.zza();
            int i10 = this.zzf;
            if (i10 < 10) {
                int min = Math.min(zza2, 10 - i10);
                System.arraycopy(zzfb.zzI(), zzfb.zzc(), this.zza.zzI(), this.zzf, min);
                if (this.zzf + min == 10) {
                    this.zza.zzG(0);
                    if (this.zza.zzl() == 73 && this.zza.zzl() == 68 && this.zza.zzl() == 51) {
                        this.zza.zzH(3);
                        this.zze = this.zza.zzk() + 10;
                    } else {
                        zzes.zzf("Id3Reader", "Discarding invalid ID3 tag");
                        this.zzc = false;
                        return;
                    }
                }
            }
            int min2 = Math.min(zza2, this.zze - this.zzf);
            this.zzb.zzq(zzfb, min2);
            this.zzf += min2;
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        zzaka.zzc();
        zzace zzv = zzabe.zzv(zzaka.zza(), 5);
        this.zzb = zzv;
        zzak zzak = new zzak();
        zzak.zzH(zzaka.zzb());
        zzak.zzS(MimeTypes.APPLICATION_ID3);
        zzv.zzk(zzak.zzY());
    }

    public final void zzc(boolean z10) {
        int i10;
        zzdy.zzb(this.zzb);
        if (this.zzc && (i10 = this.zze) != 0 && this.zzf == i10) {
            long j10 = this.zzd;
            if (j10 != C.TIME_UNSET) {
                this.zzb.zzs(j10, 1, i10, 0, (zzacd) null);
            }
            this.zzc = false;
        }
    }

    public final void zzd(long j10, int i10) {
        if ((i10 & 4) != 0) {
            this.zzc = true;
            if (j10 != C.TIME_UNSET) {
                this.zzd = j10;
            }
            this.zze = 0;
            this.zzf = 0;
        }
    }

    public final void zze() {
        this.zzc = false;
        this.zzd = C.TIME_UNSET;
    }
}
