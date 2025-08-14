package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;
import qn.j;
import qn.l0;
import sk.t;
import sk.u;

public final class a1 {
    public static final <T> void a(@NotNull z0<? super T> z0Var, int i10) {
        boolean z10;
        d<? super T> d10 = z0Var.d();
        if (i10 == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || !(d10 instanceof j) || b(i10) != b(z0Var.f43848c)) {
            d(z0Var, d10, z10);
            return;
        }
        j0 j0Var = ((j) d10).f45856d;
        CoroutineContext context = d10.getContext();
        if (j0Var.Z0(context)) {
            j0Var.X0(context, z0Var);
        } else {
            e(z0Var);
        }
    }

    public static final boolean b(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static final boolean c(int i10) {
        return i10 == 2;
    }

    public static final <T> void d(@NotNull z0<? super T> z0Var, @NotNull d<? super T> dVar, boolean z10) {
        Object obj;
        e3<?> e3Var;
        Object l10 = z0Var.l();
        Throwable g10 = z0Var.g(l10);
        if (g10 != null) {
            t.a aVar = t.f39789b;
            obj = u.a(g10);
        } else {
            t.a aVar2 = t.f39789b;
            obj = z0Var.j(l10);
        }
        Object b10 = t.b(obj);
        if (z10) {
            j jVar = (j) dVar;
            d<T> dVar2 = jVar.f45857e;
            Object obj2 = jVar.f45859g;
            CoroutineContext context = dVar2.getContext();
            Object c10 = l0.c(context, obj2);
            if (c10 != l0.f45864a) {
                e3Var = i0.g(dVar2, context, c10);
            } else {
                e3Var = null;
            }
            try {
                jVar.f45857e.resumeWith(b10);
                Unit unit = Unit.f39065a;
            } finally {
                if (e3Var == null || e3Var.V0()) {
                    l0.a(context, c10);
                }
            }
        } else {
            dVar.resumeWith(b10);
        }
    }

    private static final void e(z0<?> z0Var) {
        i1 b10 = x2.f43840a.b();
        if (b10.i1()) {
            b10.e1(z0Var);
            return;
        }
        b10.g1(true);
        try {
            d(z0Var, z0Var.d(), true);
            do {
            } while (b10.l1());
        } catch (Throwable th2) {
            b10.b1(true);
            throw th2;
        }
        b10.b1(true);
    }
}
