package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

public final class zzeva implements zzesj {
    final zzfyo zza;
    final List zzb;
    final zzbbc zzc;

    public zzeva(zzbbc zzbbc, zzfyo zzfyo, List list) {
        this.zzc = zzbbc;
        this.zza = zzfyo;
        this.zzb = list;
    }

    public final int zza() {
        return 48;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzeuz(this));
    }
}
