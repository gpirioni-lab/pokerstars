package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

final class zzgpy extends zzgqa {
    final /* synthetic */ zzgqi zza;
    private int zzb = 0;
    private final int zzc;

    zzgpy(zzgqi zzgqi) {
        this.zza = zzgqi;
        this.zzc = zzgqi.zzd();
    }

    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    public final byte zza() {
        int i10 = this.zzb;
        if (i10 < this.zzc) {
            this.zzb = i10 + 1;
            return this.zza.zzb(i10);
        }
        throw new NoSuchElementException();
    }
}
