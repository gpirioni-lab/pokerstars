package androidx.camera.camera2.internal;

import androidx.camera.core.impl.z0;

public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f1708a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ t1 f1709b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ z0 f1710c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Runnable f1711d;

    public /* synthetic */ e0(g0 g0Var, t1 t1Var, z0 z0Var, Runnable runnable) {
        this.f1708a = g0Var;
        this.f1709b = t1Var;
        this.f1710c = z0Var;
        this.f1711d = runnable;
    }

    public final void run() {
        this.f1708a.P(this.f1709b, this.f1710c, this.f1711d);
    }
}
