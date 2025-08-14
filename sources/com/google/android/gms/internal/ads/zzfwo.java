package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

final class zzfwo extends zzfwq {
    zzfwo(ListenableFuture listenableFuture, Class cls, zzfxl zzfxl) {
        super(listenableFuture, cls, zzfxl);
    }

    /* access modifiers changed from: package-private */
    public final /* bridge */ /* synthetic */ Object zze(Object obj, Throwable th2) throws Exception {
        zzfxl zzfxl = (zzfxl) obj;
        ListenableFuture zza = zzfxl.zza(th2);
        zzfri.zzd(zza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzfxl);
        return zza;
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void zzf(Object obj) {
        zzs((ListenableFuture) obj);
    }
}
