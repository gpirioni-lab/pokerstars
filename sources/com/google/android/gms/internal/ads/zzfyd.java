package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final class zzfyd {
    private final boolean zza;
    private final zzfud zzb;

    /* synthetic */ zzfyd(boolean z10, zzfud zzfud, zzfyc zzfyc) {
        this.zza = z10;
        this.zzb = zzfud;
    }

    public final ListenableFuture zza(Callable callable, Executor executor) {
        return new zzfxr(this.zzb, this.zza, executor, callable);
    }
}
