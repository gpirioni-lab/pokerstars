package androidx.camera.core;

import androidx.camera.core.r2;

public final /* synthetic */ class t2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r2.f f2758a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f2759b;

    public /* synthetic */ t2(r2.f fVar, Exception exc) {
        this.f2758a = fVar;
        this.f2759b = exc;
    }

    public final void run() {
        this.f2758a.a(this.f2759b.getMessage(), this.f2759b.getCause());
    }
}
