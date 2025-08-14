package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

public class zzfxv extends zzfyf {
    zzfxv() {
    }

    public static zzfxv zzu(ListenableFuture listenableFuture) {
        if (listenableFuture instanceof zzfxv) {
            return (zzfxv) listenableFuture;
        }
        return new zzfxw(listenableFuture);
    }
}
