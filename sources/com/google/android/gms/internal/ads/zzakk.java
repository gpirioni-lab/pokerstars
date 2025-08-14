package com.google.android.gms.internal.ads;

import java.io.IOException;

final class zzakk {
    public final int zza;
    public final long zzb;

    private zzakk(int i10, long j10) {
        this.zza = i10;
        this.zzb = j10;
    }

    public static zzakk zza(zzabc zzabc, zzfb zzfb) throws IOException {
        ((zzaar) zzabc).zzm(zzfb.zzI(), 0, 8, false);
        zzfb.zzG(0);
        return new zzakk(zzfb.zzf(), zzfb.zzr());
    }
}
