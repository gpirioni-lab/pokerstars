package androidx.camera.core;

import android.os.HandlerThread;

public final /* synthetic */ class k2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerThread f2529a;

    public /* synthetic */ k2(HandlerThread handlerThread) {
        this.f2529a = handlerThread;
    }

    public final void run() {
        this.f2529a.quitSafely();
    }
}
