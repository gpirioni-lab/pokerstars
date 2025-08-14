package com.google.android.gms.internal.ads;

import java.io.IOException;

public final class zzahq implements zzabb {
    public static final zzabi zza = zzahp.zza;
    private zzabe zzb;
    private zzahy zzc;
    private boolean zzd;

    private final boolean zze(zzabc zzabc) throws IOException {
        zzahs zzahs = new zzahs();
        if (zzahs.zzb(zzabc, true) && (zzahs.zza & 2) == 2) {
            int min = Math.min(zzahs.zze, 8);
            zzfb zzfb = new zzfb(min);
            ((zzaar) zzabc).zzm(zzfb.zzI(), 0, min, false);
            zzfb.zzG(0);
            if (zzfb.zza() >= 5 && zzfb.zzl() == 127 && zzfb.zzt() == 1179402563) {
                this.zzc = new zzaho();
            } else {
                zzfb.zzG(0);
                try {
                    if (zzack.zzd(1, zzfb, true)) {
                        this.zzc = new zzaia();
                    }
                } catch (zzcd unused) {
                }
                zzfb.zzG(0);
                if (zzahu.zzd(zzfb)) {
                    this.zzc = new zzahu();
                }
            }
            return true;
        }
        return false;
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        zzdy.zzb(this.zzb);
        if (this.zzc == null) {
            if (zze(zzabc)) {
                zzabc.zzj();
            } else {
                throw zzcd.zza("Failed to determine bitstream type", (Throwable) null);
            }
        }
        if (!this.zzd) {
            zzace zzv = this.zzb.zzv(0, 1);
            this.zzb.zzC();
            this.zzc.zzh(this.zzb, zzv);
            this.zzd = true;
        }
        return this.zzc.zze(zzabc, zzabx);
    }

    public final void zzb(zzabe zzabe) {
        this.zzb = zzabe;
    }

    public final void zzc(long j10, long j11) {
        zzahy zzahy = this.zzc;
        if (zzahy != null) {
            zzahy.zzj(j10, j11);
        }
    }

    public final boolean zzd(zzabc zzabc) throws IOException {
        try {
            return zze(zzabc);
        } catch (zzcd unused) {
            return false;
        }
    }
}
