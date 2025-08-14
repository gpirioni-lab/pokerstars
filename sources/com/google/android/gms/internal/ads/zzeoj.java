package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicReference;

public final class zzeoj implements zzesj {
    private final AtomicReference zza = new AtomicReference();
    private final Clock zzb;
    private final zzesj zzc;
    private final long zzd;

    public zzeoj(zzesj zzesj, long j10, Clock clock) {
        this.zzb = clock;
        this.zzc = zzesj;
        this.zzd = j10;
    }

    public final int zza() {
        return 16;
    }

    public final ListenableFuture zzb() {
        zzeoi zzeoi = (zzeoi) this.zza.get();
        if (zzeoi == null || zzeoi.zza()) {
            zzeoi = new zzeoi(this.zzc.zzb(), this.zzd, this.zzb);
            this.zza.set(zzeoi);
        }
        return zzeoi.zza;
    }
}
