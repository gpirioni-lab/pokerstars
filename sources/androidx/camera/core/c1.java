package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class c1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f2170a;

    public /* synthetic */ c1(ListenableFuture listenableFuture) {
        this.f2170a = listenableFuture;
    }

    public final void run() {
        this.f2170a.cancel(true);
    }
}
