package androidx.camera.camera2.internal;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.a2;
import androidx.camera.core.impl.c3;
import androidx.camera.core.impl.f2;
import androidx.camera.core.impl.n2;
import androidx.camera.core.impl.u0;
import m0.a;
import m0.c;

@RequiresApi
final class f1 implements n2.d {

    /* renamed from: a  reason: collision with root package name */
    static final f1 f1727a = new f1();

    f1() {
    }

    public void a(@NonNull c3<?> c3Var, @NonNull n2.b bVar) {
        n2 j10 = c3Var.j((n2) null);
        u0 I = f2.I();
        int l10 = n2.a().l();
        if (j10 != null) {
            l10 = j10.l();
            bVar.a(j10.b());
            bVar.c(j10.i());
            bVar.b(j10.g());
            I = j10.d();
        }
        bVar.r(I);
        a aVar = new a(c3Var);
        bVar.t(aVar.L(l10));
        bVar.e(aVar.M(j1.b()));
        bVar.j(aVar.P(i1.b()));
        bVar.d(o1.d(aVar.O(k0.c())));
        a2 L = a2.L();
        L.o(a.G, aVar.I(c.e()));
        L.o(a.I, aVar.N((String) null));
        L.o(a.C, Long.valueOf(aVar.Q(-1)));
        bVar.g(L);
        bVar.g(aVar.J());
    }
}
