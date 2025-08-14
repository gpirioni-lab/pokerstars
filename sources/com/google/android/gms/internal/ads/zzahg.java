package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzahg {
    public final int zza;
    public final int zzb;
    public final long zzc;
    public final long zzd;
    public final long zze;
    public final zzam zzf;
    public final int zzg;
    @Nullable
    public final long[] zzh;
    @Nullable
    public final long[] zzi;
    public final int zzj;
    @Nullable
    private final zzahh[] zzk;

    public zzahg(int i10, int i11, long j10, long j11, long j12, zzam zzam, int i12, @Nullable zzahh[] zzahhArr, int i13, @Nullable long[] jArr, @Nullable long[] jArr2) {
        this.zza = i10;
        this.zzb = i11;
        this.zzc = j10;
        this.zzd = j11;
        this.zze = j12;
        this.zzf = zzam;
        this.zzg = i12;
        this.zzk = zzahhArr;
        this.zzj = i13;
        this.zzh = jArr;
        this.zzi = jArr2;
    }

    @Nullable
    public final zzahh zza(int i10) {
        return this.zzk[i10];
    }
}
