package androidx.camera.camera2.internal;

import androidx.camera.core.impl.n2;

public final /* synthetic */ class z implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n2.c f2108a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ n2 f2109b;

    public /* synthetic */ z(n2.c cVar, n2 n2Var) {
        this.f2108a = cVar;
        this.f2109b = n2Var;
    }

    public final void run() {
        this.f2108a.a(this.f2109b, n2.f.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }
}
