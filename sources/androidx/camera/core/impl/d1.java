package androidx.camera.core.impl;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class d1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f2283a;

    public /* synthetic */ d1(ListenableFuture listenableFuture) {
        this.f2283a = listenableFuture;
    }

    public final void run() {
        this.f2283a.cancel(true);
    }
}
