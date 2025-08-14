package androidx.camera.camera2.internal;

import androidx.concurrent.futures.c;

public final /* synthetic */ class h3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i3 f1813a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f1814b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f1815c;

    public /* synthetic */ h3(i3 i3Var, c.a aVar, boolean z10) {
        this.f1813a = i3Var;
        this.f1814b = aVar;
        this.f1815c = z10;
    }

    public final void run() {
        this.f1813a.g(this.f1814b, this.f1815c);
    }
}
