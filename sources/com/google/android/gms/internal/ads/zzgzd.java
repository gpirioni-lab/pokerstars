package com.google.android.gms.internal.ads;

import java.util.List;

public final class zzgzd {
    private final List zza;
    private final List zzb;

    /* synthetic */ zzgzd(int i10, int i11, zzgzc zzgzc) {
        this.zza = zzgyq.zzc(i10);
        this.zzb = zzgyq.zzc(i11);
    }

    public final zzgzd zza(zzgzg zzgzg) {
        this.zzb.add(zzgzg);
        return this;
    }

    public final zzgzd zzb(zzgzg zzgzg) {
        this.zza.add(zzgzg);
        return this;
    }

    public final zzgze zzc() {
        return new zzgze(this.zza, this.zzb, (zzgzc) null);
    }
}
