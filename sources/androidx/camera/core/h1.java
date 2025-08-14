package androidx.camera.core;

import java.util.concurrent.ExecutorService;

public final /* synthetic */ class h1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExecutorService f2209a;

    public /* synthetic */ h1(ExecutorService executorService) {
        this.f2209a = executorService;
    }

    public final void run() {
        this.f2209a.shutdown();
    }
}
