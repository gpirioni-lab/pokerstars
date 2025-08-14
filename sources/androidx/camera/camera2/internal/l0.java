package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.q0;
import androidx.camera.core.impl.u0;
import m0.a;

@RequiresApi
class l0 implements q0.b {

    /* renamed from: a  reason: collision with root package name */
    static final l0 f1873a = new l0();

    l0() {
    }

    public void a(@NonNull c3<?> c3Var, @NonNull q0.a aVar) {
        q0 p10 = c3Var.p((q0) null);
        u0 I = f2.I();
        int g10 = q0.a().g();
        if (p10 != null) {
            g10 = p10.g();
            aVar.a(p10.b());
            I = p10.d();
        }
        aVar.p(I);
        a aVar2 = new a(c3Var);
        aVar.q(aVar2.L(g10));
        aVar.c(o1.d(aVar2.O(k0.c())));
        aVar.e(aVar2.J());
    }
}
