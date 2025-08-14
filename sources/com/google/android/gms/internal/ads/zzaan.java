package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import java.io.IOException;

public class zzaan {
    protected final zzaah zza;
    protected final zzaam zzb;
    @Nullable
    protected zzaaj zzc;
    private final int zzd;

    protected zzaan(zzaak zzaak, zzaam zzaam, long j10, long j11, long j12, long j13, long j14, long j15, int i10) {
        this.zzb = zzaam;
        this.zzd = i10;
        this.zza = new zzaah(zzaak, j10, 0, j12, j13, j14, j15);
    }

    protected static final int zzf(zzabc zzabc, long j10, zzabx zzabx) {
        if (j10 == zzabc.zzf()) {
            return 0;
        }
        zzabx.zza = j10;
        return 1;
    }

    protected static final boolean zzg(zzabc zzabc, long j10) throws IOException {
        long zzf = j10 - zzabc.zzf();
        if (zzf < 0 || zzf > PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            return false;
        }
        ((zzaar) zzabc).zzo((int) zzf, false);
        return true;
    }

    public final int zza(zzabc zzabc, zzabx zzabx) throws IOException {
        while (true) {
            zzaaj zzaaj = this.zzc;
            zzdy.zzb(zzaaj);
            long zzb2 = zzaaj.zzf;
            long zzc2 = zzaaj.zzh;
            if (zzaaj.zzg - zzb2 <= ((long) this.zzd)) {
                zzc(false, zzb2);
                return zzf(zzabc, zzb2, zzabx);
            } else if (!zzg(zzabc, zzc2)) {
                return zzf(zzabc, zzc2, zzabx);
            } else {
                zzabc.zzj();
                zzaal zza2 = this.zzb.zza(zzabc, zzaaj.zzb);
                int zza3 = zza2.zzb;
                if (zza3 == -3) {
                    zzc(false, zzc2);
                    return zzf(zzabc, zzc2, zzabx);
                } else if (zza3 == -2) {
                    zzaaj.zzh(zzaaj, zza2.zzc, zza2.zzd);
                } else if (zza3 != -1) {
                    zzg(zzabc, zza2.zzd);
                    zzc(true, zza2.zzd);
                    return zzf(zzabc, zza2.zzd, zzabx);
                } else {
                    zzaaj.zzg(zzaaj, zza2.zzc, zza2.zzd);
                }
            }
        }
    }

    public final zzaca zzb() {
        return this.zza;
    }

    /* access modifiers changed from: protected */
    public final void zzc(boolean z10, long j10) {
        this.zzc = null;
        this.zzb.zzb();
    }

    public final void zzd(long j10) {
        long j11 = j10;
        zzaaj zzaaj = this.zzc;
        if (zzaaj == null || zzaaj.zza != j11) {
            long zzf = this.zza.zzf(j11);
            zzaah zzaah = this.zza;
            zzaaj zzaaj2 = r1;
            zzaaj zzaaj3 = new zzaaj(j10, zzf, 0, zzaah.zzc, zzaah.zzd, zzaah.zze, zzaah.zzf);
            this.zzc = zzaaj2;
        }
    }

    public final boolean zze() {
        return this.zzc != null;
    }
}
