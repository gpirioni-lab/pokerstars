package a1;

import java.util.concurrent.atomic.AtomicReference;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f126a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AtomicReference f127b;

    public /* synthetic */ z(a0 a0Var, AtomicReference atomicReference) {
        this.f126a = a0Var;
        this.f127b = atomicReference;
    }

    public final void run() {
        this.f126a.i(this.f127b);
    }
}
