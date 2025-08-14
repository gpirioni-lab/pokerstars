package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.internal.zzt;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzeps implements zzesj {
    private final zzfyo zza;
    private final zzdue zzb;

    zzeps(zzfyo zzfyo, zzdue zzdue) {
        this.zza = zzfyo;
        this.zzb = zzdue;
    }

    public final int zza() {
        return 23;
    }

    public final ListenableFuture zzb() {
        return this.zza.zzb(new zzepr(this));
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ zzept zzc() throws Exception {
        return new zzept(this.zzb.zzc(), this.zzb.zzq(), zzt.zzs().zzl(), this.zzb.zzo(), this.zzb.zzr());
    }
}
