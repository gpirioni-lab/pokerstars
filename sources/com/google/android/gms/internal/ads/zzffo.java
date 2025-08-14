package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.Callable;

public final class zzffo {
    public static final zzffv zza(Callable callable, Object obj, zzffw zzffw) {
        return zzb(callable, zzffw.zzb, obj, zzffw);
    }

    public static final zzffv zzb(Callable callable, zzfyo zzfyo, Object obj, zzffw zzffw) {
        return new zzffv(zzffw, obj, (String) null, zzffw.zza, Collections.emptyList(), zzfyo.zzb(callable), (zzffu) null);
    }

    public static final zzffv zzc(ListenableFuture listenableFuture, Object obj, zzffw zzffw) {
        return new zzffv(zzffw, obj, (String) null, zzffw.zza, Collections.emptyList(), listenableFuture, (zzffu) null);
    }

    public static final zzffv zzd(zzffi zzffi, zzfyo zzfyo, Object obj, zzffw zzffw) {
        return zzb(new zzffn(zzffi), zzfyo, obj, zzffw);
    }
}
