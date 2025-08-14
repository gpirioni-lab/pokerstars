package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.y0;
import org.jetbrains.annotations.NotNull;
import pl.e1;
import pl.f1;

public final class w0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f43139c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final w0 f43140d = new w0(y0.a.f43151a, false);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final y0 f43141a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f43142b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final void b(int i10, e1 e1Var) {
            if (i10 > 100) {
                throw new AssertionError("Too deep recursion while expanding type alias " + e1Var.getName());
            }
        }
    }

    public w0(@NotNull y0 y0Var, boolean z10) {
        this.f43141a = y0Var;
        this.f43142b = z10;
    }

    private final void a(g gVar, g gVar2) {
        HashSet hashSet = new HashSet();
        Iterator it = gVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((c) it.next()).f());
        }
        Iterator it2 = gVar2.iterator();
        while (it2.hasNext()) {
            c cVar = (c) it2.next();
            if (hashSet.contains(cVar.f())) {
                this.f43141a.d(cVar);
            }
        }
    }

    private final void b(g0 g0Var, g0 g0Var2) {
        o1 f10 = o1.f(g0Var2);
        int i10 = 0;
        for (T next : g0Var2.I0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                r.t();
            }
            j1 j1Var = (j1) next;
            if (!j1Var.a() && !en.a.d(j1Var.getType())) {
                j1 j1Var2 = g0Var.I0().get(i10);
                f1 f1Var = g0Var.K0().getParameters().get(i10);
                if (this.f43142b) {
                    this.f43141a.a(f10, j1Var2.getType(), j1Var.getType(), f1Var);
                }
            }
            i10 = i11;
        }
    }

    private final v c(v vVar, b1 b1Var) {
        return vVar.Q0(h(vVar, b1Var));
    }

    private final o0 d(o0 o0Var, b1 b1Var) {
        return i0.a(o0Var) ? o0Var : n1.f(o0Var, (List) null, h(o0Var, b1Var), 1, (Object) null);
    }

    private final o0 e(o0 o0Var, g0 g0Var) {
        return r1.r(o0Var, g0Var.L0());
    }

    private final o0 f(o0 o0Var, g0 g0Var) {
        return d(e(o0Var, g0Var), g0Var.J0());
    }

    private final o0 g(x0 x0Var, b1 b1Var, boolean z10) {
        return h0.k(b1Var, x0Var.b().i(), x0Var.a(), z10, h.b.f42914b);
    }

    private final b1 h(g0 g0Var, b1 b1Var) {
        if (i0.a(g0Var)) {
            return g0Var.J0();
        }
        return b1Var.f(g0Var.J0());
    }

    private final j1 j(j1 j1Var, x0 x0Var, int i10) {
        u1 N0 = j1Var.getType().N0();
        if (w.a(N0)) {
            return j1Var;
        }
        o0 a10 = n1.a(N0);
        if (i0.a(a10) || !en.a.z(a10)) {
            return j1Var;
        }
        f1 K0 = a10.K0();
        pl.h n10 = K0.n();
        K0.getParameters().size();
        a10.I0().size();
        if (n10 instanceof f1) {
            return j1Var;
        }
        if (n10 instanceof e1) {
            e1 e1Var = (e1) n10;
            int i11 = 0;
            if (x0Var.d(e1Var)) {
                this.f43141a.b(e1Var);
                return new l1(v1.INVARIANT, k.d(j.RECURSIVE_TYPE_ALIAS, e1Var.getName().toString()));
            }
            List<j1> I0 = a10.I0();
            ArrayList arrayList = new ArrayList(s.u(I0, 10));
            for (T next : I0) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    r.t();
                }
                arrayList.add(l((j1) next, x0Var, K0.getParameters().get(i11), i10 + 1));
                i11 = i12;
            }
            o0 k10 = k(x0.f43143e.a(x0Var, e1Var, arrayList), a10.J0(), a10.L0(), i10 + 1, false);
            o0 m10 = m(a10, x0Var, i10);
            if (!w.a(k10)) {
                k10 = s0.j(k10, m10);
            }
            return new l1(j1Var.b(), k10);
        }
        o0 m11 = m(a10, x0Var, i10);
        b(a10, m11);
        return new l1(j1Var.b(), m11);
    }

    private final o0 k(x0 x0Var, b1 b1Var, boolean z10, int i10, boolean z11) {
        j1 l10 = l(new l1(v1.INVARIANT, x0Var.b().s0()), x0Var, (f1) null, i10);
        o0 a10 = n1.a(l10.getType());
        if (i0.a(a10)) {
            return a10;
        }
        l10.b();
        a(a10.getAnnotations(), k.a(b1Var));
        o0 r10 = r1.r(d(a10, b1Var), z10);
        if (z11) {
            return s0.j(r10, g(x0Var, b1Var, z10));
        }
        return r10;
    }

    private final j1 l(j1 j1Var, x0 x0Var, f1 f1Var, int i10) {
        v1 v1Var;
        g0 g0Var;
        v1 v1Var2;
        v1 v1Var3;
        f43139c.b(i10, x0Var.b());
        if (j1Var.a()) {
            return r1.s(f1Var);
        }
        g0 type = j1Var.getType();
        j1 c10 = x0Var.c(type.K0());
        if (c10 == null) {
            return j(j1Var, x0Var, i10);
        }
        if (c10.a()) {
            return r1.s(f1Var);
        }
        u1 N0 = c10.getType().N0();
        v1 b10 = c10.b();
        v1 b11 = j1Var.b();
        if (!(b11 == b10 || b11 == (v1Var3 = v1.INVARIANT))) {
            if (b10 == v1Var3) {
                b10 = b11;
            } else {
                this.f43141a.c(x0Var.b(), f1Var, N0);
            }
        }
        if (f1Var == null || (v1Var = f1Var.k()) == null) {
            v1Var = v1.INVARIANT;
        }
        if (!(v1Var == b10 || v1Var == (v1Var2 = v1.INVARIANT))) {
            if (b10 == v1Var2) {
                b10 = v1Var2;
            } else {
                this.f43141a.c(x0Var.b(), f1Var, N0);
            }
        }
        a(type.getAnnotations(), N0.getAnnotations());
        if (N0 instanceof v) {
            g0Var = c((v) N0, type.J0());
        } else {
            g0Var = f(n1.a(N0), type);
        }
        return new l1(b10, g0Var);
    }

    private final o0 m(o0 o0Var, x0 x0Var, int i10) {
        f1 K0 = o0Var.K0();
        List<j1> I0 = o0Var.I0();
        ArrayList arrayList = new ArrayList(s.u(I0, 10));
        int i11 = 0;
        for (T next : I0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.t();
            }
            j1 j1Var = (j1) next;
            j1 l10 = l(j1Var, x0Var, K0.getParameters().get(i11), i10 + 1);
            if (!l10.a()) {
                l10 = new l1(l10.b(), r1.q(l10.getType(), j1Var.getType().L0()));
            }
            arrayList.add(l10);
            i11 = i12;
        }
        return n1.f(o0Var, arrayList, (b1) null, 2, (Object) null);
    }

    @NotNull
    public final o0 i(@NotNull x0 x0Var, @NotNull b1 b1Var) {
        return k(x0Var, b1Var, false, 0, true);
    }
}
