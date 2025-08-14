package com.google.android.gms.internal.ads;

import java.io.IOException;

final class zzus implements zzvj {
    final /* synthetic */ zzuv zza;
    /* access modifiers changed from: private */
    public final int zzb;

    public zzus(zzuv zzuv, int i10) {
        this.zza = zzuv;
        this.zzb = i10;
    }

    public final int zza(zzkn zzkn, zzht zzht, int i10) {
        return this.zza.zzg(this.zzb, zzkn, zzht, i10);
    }

    public final int zzb(long j10) {
        return this.zza.zzi(this.zzb, j10);
    }

    public final void zzd() throws IOException {
        this.zza.zzH(this.zzb);
    }

    public final boolean zze() {
        return this.zza.zzO(this.zzb);
    }
}
