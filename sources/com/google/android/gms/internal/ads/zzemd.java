package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzemd implements zzesj {
    private final Clock zza;
    private final zzfca zzb;

    zzemd(Clock clock, zzfca zzfca) {
        this.zza = clock;
        this.zzb = zzfca;
    }

    public final int zza() {
        return 4;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzh(new zzeme(this.zzb, this.zza.currentTimeMillis()));
    }
}
