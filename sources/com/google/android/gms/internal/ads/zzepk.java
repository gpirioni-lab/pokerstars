package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.signalgeneration.zzf;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzepk implements zzesj {
    private final zzfyo zza;
    private final zzfca zzb;

    zzepk(zzfyo zzfyo, zzfca zzfca) {
        this.zza = zzfyo;
        this.zzb = zzfca;
    }

    public final int zza() {
        return 21;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzepj(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzepl zzc() throws Exception {
        return new zzepl("requester_type_2".equals(zzf.zzb(this.zzb.zzd)));
    }
}
