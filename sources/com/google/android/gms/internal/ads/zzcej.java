package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;

final class zzcej implements zzgi {
    private final zzgi zza;
    private final long zzb;
    private final zzgi zzc;
    private long zzd;
    private Uri zze;

    zzcej(zzgi zzgi, int i10, zzgi zzgi2) {
        this.zza = zzgi;
        this.zzb = (long) i10;
        this.zzc = zzgi2;
    }

    public final int zza(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        long j10 = this.zzd;
        long j11 = this.zzb;
        if (j10 < j11) {
            int zza2 = this.zza.zza(bArr, i10, (int) Math.min((long) i11, j11 - j10));
            long j12 = this.zzd + ((long) zza2);
            this.zzd = j12;
            i12 = zza2;
            j10 = j12;
        } else {
            i12 = 0;
        }
        if (j10 < this.zzb) {
            return i12;
        }
        int zza3 = this.zzc.zza(bArr, i10 + i12, i11 - i12);
        int i13 = i12 + zza3;
        this.zzd += (long) zza3;
        return i13;
    }

    public final long zzb(zzgn zzgn) throws IOException {
        zzgn zzgn2;
        long j10;
        long j11;
        long j12;
        zzgn zzgn3 = zzgn;
        this.zze = zzgn3.zza;
        long j13 = zzgn3.zzf;
        long j14 = this.zzb;
        zzgn zzgn4 = null;
        if (j13 >= j14) {
            zzgn2 = null;
        } else {
            long j15 = zzgn3.zzg;
            if (j15 != -1) {
                j12 = Math.min(j15, j14 - j13);
            } else {
                j12 = j14 - j13;
            }
            zzgn2 = new zzgn(zzgn3.zza, (byte[]) null, j13, j13, j12, (String) null, 0);
        }
        long j16 = zzgn3.zzg;
        if (j16 == -1 || zzgn3.zzf + j16 > this.zzb) {
            long max = Math.max(this.zzb, zzgn3.zzf);
            long j17 = zzgn3.zzg;
            if (j17 != -1) {
                j11 = Math.min(j17, (zzgn3.zzf + j17) - this.zzb);
            } else {
                j11 = -1;
            }
            zzgn4 = new zzgn(zzgn3.zza, (byte[]) null, max, max, j11, (String) null, 0);
        }
        long j18 = 0;
        if (zzgn2 != null) {
            j10 = this.zza.zzb(zzgn2);
        } else {
            j10 = 0;
        }
        if (zzgn4 != null) {
            j18 = this.zzc.zzb(zzgn4);
        }
        this.zzd = zzgn3.zzf;
        if (j10 == -1 || j18 == -1) {
            return -1;
        }
        return j10 + j18;
    }

    public final Uri zzc() {
        return this.zze;
    }

    public final void zzd() throws IOException {
        this.zza.zzd();
        this.zzc.zzd();
    }

    public final Map zze() {
        return zzfug.zzd();
    }

    public final void zzf(zzhk zzhk) {
    }
}
