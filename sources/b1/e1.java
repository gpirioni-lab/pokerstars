package b1;

import androidx.camera.core.impl.n;
import androidx.camera.core.impl.n2;
import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class e1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f7795a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n2.b f7796b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n f7797c;

    public /* synthetic */ e1(AtomicBoolean atomicBoolean, n2.b bVar, n nVar) {
        this.f7795a = atomicBoolean;
        this.f7796b = bVar;
        this.f7797c = nVar;
    }

    public final void run() {
        g1.r0(this.f7795a, this.f7796b, this.f7797c);
    }
}
