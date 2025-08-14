package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

public final class zzacf {
    private final byte[] zza = new byte[10];
    private boolean zzb;
    private int zzc;
    private long zzd;
    private int zze;
    private int zzf;
    private int zzg;

    public final void zza(zzace zzace, @Nullable zzacd zzacd) {
        if (this.zzc > 0) {
            zzace.zzs(this.zzd, this.zze, this.zzf, this.zzg, zzacd);
            this.zzc = 0;
        }
    }

    public final void zzb() {
        this.zzb = false;
        this.zzc = 0;
    }

    public final void zzc(zzace zzace, long j10, int i10, int i11, int i12, @Nullable zzacd zzacd) {
        if (this.zzg > i11 + i12) {
            throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
        } else if (this.zzb) {
            int i13 = this.zzc;
            int i14 = i13 + 1;
            this.zzc = i14;
            if (i13 == 0) {
                this.zzd = j10;
                this.zze = i10;
                this.zzf = 0;
            }
            this.zzf += i11;
            this.zzg = i12;
            if (i14 >= 16) {
                zza(zzace, zzacd);
            }
        }
    }

    public final void zzd(zzabc zzabc) throws IOException {
        if (!this.zzb) {
            zzabc.zzh(this.zza, 0, 10);
            zzabc.zzj();
            byte[] bArr = this.zza;
            int i10 = zzaac.zza;
            if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111 && (bArr[7] & 254) == 186) {
                this.zzb = true;
            }
        }
    }
}
