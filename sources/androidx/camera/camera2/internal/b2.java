package androidx.camera.camera2.internal;

import androidx.concurrent.futures.c;

public final /* synthetic */ class b2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c2 f1670a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c.a f1671b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1672c;

    public /* synthetic */ b2(c2 c2Var, c.a aVar, int i10) {
        this.f1670a = c2Var;
        this.f1671b = aVar;
        this.f1672c = i10;
    }

    public final void run() {
        this.f1670a.h(this.f1671b, this.f1672c);
    }
}
