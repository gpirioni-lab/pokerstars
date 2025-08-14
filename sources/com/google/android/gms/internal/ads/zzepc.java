package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzepc implements zzesj {
    private final Context zza;
    private final zzfyo zzb;

    public zzepc(Context context, zzfyo zzfyo) {
        this.zza = context;
        this.zzb = zzfyo;
    }

    public final int zza() {
        return 19;
    }

    public final ListenableFuture zzb() {
        return this.zzb.zzb(new zzepb(this));
    }
}
