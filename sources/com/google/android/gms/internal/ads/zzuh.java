package com.google.android.gms.internal.ads;

import java.io.IOException;

final class zzuh implements zzvj {
    private final zzvj zza;
    private final long zzb;

    public zzuh(zzvj zzvj, long j10) {
        this.zza = zzvj;
        this.zzb = j10;
    }

    public final int zza(zzkn zzkn, zzht zzht, int i10) {
        int zza2 = this.zza.zza(zzkn, zzht, i10);
        if (zza2 != -4) {
            return zza2;
        }
        zzht.zzd += this.zzb;
        return -4;
    }

    public final int zzb(long j10) {
        return this.zza.zzb(j10 - this.zzb);
    }

    public final zzvj zzc() {
        return this.zza;
    }

    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    public final boolean zze() {
        return this.zza.zze();
    }
}
