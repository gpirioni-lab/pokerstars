package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.common.util.concurrent.ListenableFuture;

public final class zzesc implements zzesj {
    private final boolean zza;

    zzesc(@Nullable zzeyz zzeyz) {
        this.zza = zzeyz != null;
    }

    public final int zza() {
        return 36;
    }

    public final ListenableFuture zzb() {
        return zzfye.zzh(this.zza ? zzesb.zza : null);
    }
}
