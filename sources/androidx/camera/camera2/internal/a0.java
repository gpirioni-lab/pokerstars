package androidx.camera.camera2.internal;

import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.n2;

public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g0 f1656a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f1657b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ n2 f1658c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c3 f1659d;

    public /* synthetic */ a0(g0 g0Var, String str, n2 n2Var, c3 c3Var) {
        this.f1656a = g0Var;
        this.f1657b = str;
        this.f1658c = n2Var;
        this.f1659d = c3Var;
    }

    public final void run() {
        this.f1656a.U(this.f1657b, this.f1658c, this.f1659d);
    }
}
