package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

public final class zzly {
    public final long zza;
    public final zzcw zzb;
    public final int zzc;
    @Nullable
    public final zzts zzd;
    public final long zze;
    public final zzcw zzf;
    public final int zzg;
    @Nullable
    public final zzts zzh;
    public final long zzi;
    public final long zzj;

    public zzly(long j10, zzcw zzcw, int i10, @Nullable zzts zzts, long j11, zzcw zzcw2, int i11, @Nullable zzts zzts2, long j12, long j13) {
        this.zza = j10;
        this.zzb = zzcw;
        this.zzc = i10;
        this.zzd = zzts;
        this.zze = j11;
        this.zzf = zzcw2;
        this.zzg = i11;
        this.zzh = zzts2;
        this.zzi = j12;
        this.zzj = j13;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzly.class == obj.getClass()) {
            zzly zzly = (zzly) obj;
            if (this.zza == zzly.zza && this.zzc == zzly.zzc && this.zze == zzly.zze && this.zzg == zzly.zzg && this.zzi == zzly.zzi && this.zzj == zzly.zzj && zzfrd.zza(this.zzb, zzly.zzb) && zzfrd.zza(this.zzd, zzly.zzd) && zzfrd.zza(this.zzf, zzly.zzf) && zzfrd.zza(this.zzh, zzly.zzh)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zza), this.zzb, Integer.valueOf(this.zzc), this.zzd, Long.valueOf(this.zze), this.zzf, Integer.valueOf(this.zzg), this.zzh, Long.valueOf(this.zzi), Long.valueOf(this.zzj)});
    }
}
