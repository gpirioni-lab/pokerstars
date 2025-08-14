package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

public final class zzgq implements zzgh {
    private final zzhe zza = new zzhe();
    @Nullable
    private zzhk zzb;
    @Nullable
    private String zzc;
    private int zzd = 8000;
    private int zze = 8000;
    private boolean zzf;

    public final zzgq zzb(boolean z10) {
        this.zzf = true;
        return this;
    }

    public final zzgq zzc(int i10) {
        this.zzd = i10;
        return this;
    }

    public final zzgq zzd(int i10) {
        this.zze = i10;
        return this;
    }

    public final zzgq zze(@Nullable zzhk zzhk) {
        this.zzb = zzhk;
        return this;
    }

    public final zzgq zzf(@Nullable String str) {
        this.zzc = str;
        return this;
    }

    /* renamed from: zzg */
    public final zzgv zza() {
        zzgv zzgv = new zzgv(this.zzc, this.zzd, this.zze, this.zzf, this.zza, (zzfrj) null, false, (zzgu) null);
        zzhk zzhk = this.zzb;
        if (zzhk != null) {
            zzgv.zzf(zzhk);
        }
        return zzgv;
    }
}
