package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

public final class zzain implements zzaio {
    private final List zza;
    private final zzace[] zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private long zzf = C.TIME_UNSET;

    public zzain(List list) {
        this.zza = list;
        this.zzb = new zzace[list.size()];
    }

    private final boolean zzf(zzfb zzfb, int i10) {
        if (zzfb.zza() == 0) {
            return false;
        }
        if (zzfb.zzl() != i10) {
            this.zzc = false;
        }
        this.zzd--;
        return this.zzc;
    }

    public final void zza(zzfb zzfb) {
        if (!this.zzc) {
            return;
        }
        if (this.zzd != 2 || zzf(zzfb, 32)) {
            if (this.zzd != 1 || zzf(zzfb, 0)) {
                int zzc2 = zzfb.zzc();
                int zza2 = zzfb.zza();
                for (zzace zzq : this.zzb) {
                    zzfb.zzG(zzc2);
                    zzq.zzq(zzfb, zza2);
                }
                this.zze += zza2;
            }
        }
    }

    public final void zzb(zzabe zzabe, zzaka zzaka) {
        for (int i10 = 0; i10 < this.zzb.length; i10++) {
            zzajx zzajx = (zzajx) this.zza.get(i10);
            zzaka.zzc();
            zzace zzv = zzabe.zzv(zzaka.zza(), 3);
            zzak zzak = new zzak();
            zzak.zzH(zzaka.zzb());
            zzak.zzS(MimeTypes.APPLICATION_DVBSUBS);
            zzak.zzI(Collections.singletonList(zzajx.zzb));
            zzak.zzK(zzajx.zza);
            zzv.zzk(zzak.zzY());
            this.zzb[i10] = zzv;
        }
    }

    public final void zzc(boolean z10) {
        if (this.zzc) {
            if (this.zzf != C.TIME_UNSET) {
                for (zzace zzs : this.zzb) {
                    zzs.zzs(this.zzf, 1, this.zze, 0, (zzacd) null);
                }
            }
            this.zzc = false;
        }
    }

    public final void zzd(long j10, int i10) {
        if ((i10 & 4) != 0) {
            this.zzc = true;
            if (j10 != C.TIME_UNSET) {
                this.zzf = j10;
            }
            this.zze = 0;
            this.zzd = 2;
        }
    }

    public final void zze() {
        this.zzc = false;
        this.zzf = C.TIME_UNSET;
    }
}
