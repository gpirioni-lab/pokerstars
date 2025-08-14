package com.google.android.play.core.internal;

import java.io.IOException;
import java.io.InputStream;

public final class zzcn extends zzcm {
    private final zzcm zza;
    private final long zzb;
    private final long zzc;

    public zzcn(zzcm zzcm, long j10, long j11) {
        this.zza = zzcm;
        long zzd = zzd(j10);
        this.zzb = zzd;
        this.zzc = zzd(zzd + j11);
    }

    private final long zzd(long j10) {
        if (j10 < 0) {
            return 0;
        }
        if (j10 > this.zza.zza()) {
            return this.zza.zza();
        }
        return j10;
    }

    public final void close() throws IOException {
    }

    public final long zza() {
        return this.zzc - this.zzb;
    }

    /* access modifiers changed from: protected */
    public final InputStream zzb(long j10, long j11) throws IOException {
        long zzd = zzd(this.zzb);
        return this.zza.zzb(zzd, zzd(j11 + zzd) - zzd);
    }
}
