package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ScheduledExecutorService;

public abstract class zzffw {
    /* access modifiers changed from: private */
    public static final ListenableFuture zza = zzfye.zzh((Object) null);
    /* access modifiers changed from: private */
    public final zzfyo zzb;
    /* access modifiers changed from: private */
    public final ScheduledExecutorService zzc;
    /* access modifiers changed from: private */
    public final zzffx zzd;

    public zzffw(zzfyo zzfyo, ScheduledExecutorService scheduledExecutorService, zzffx zzffx) {
        this.zzb = zzfyo;
        this.zzc = scheduledExecutorService;
        this.zzd = zzffx;
    }

    public final zzffm zza(Object obj, ListenableFuture... listenableFutureArr) {
        return new zzffm(this, obj, Arrays.asList(listenableFutureArr), (zzffl) null);
    }

    public final zzffv zzb(Object obj, ListenableFuture listenableFuture) {
        return new zzffv(this, obj, (String) null, listenableFuture, Collections.singletonList(listenableFuture), listenableFuture, (zzffu) null);
    }

    /* access modifiers changed from: protected */
    public abstract String zzf(Object obj);
}
