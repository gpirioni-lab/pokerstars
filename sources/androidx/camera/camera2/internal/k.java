package androidx.camera.camera2.internal;

import androidx.camera.core.impl.n;
import java.util.concurrent.Executor;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f1856a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f1857b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n f1858c;

    public /* synthetic */ k(t tVar, Executor executor, n nVar) {
        this.f1856a = tVar;
        this.f1857b = executor;
        this.f1858c = nVar;
    }

    public final void run() {
        this.f1856a.P(this.f1857b, this.f1858c);
    }
}
