package qm;

import bn.f;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.e0;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.j0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.q;
import kotlin.reflect.jvm.internal.impl.types.v1;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public final class d {

    static final class a extends t implements Function0<g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j1 f45836l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(j1 j1Var) {
            super(0);
            this.f45836l = j1Var;
        }

        @NotNull
        public final g0 invoke() {
            return this.f45836l.getType();
        }
    }

    public static final class b extends q {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ boolean f45837d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(m1 m1Var, boolean z10) {
            super(m1Var);
            this.f45837d = z10;
        }

        public boolean b() {
            return this.f45837d;
        }

        /* JADX WARNING: type inference failed for: r4v2, types: [pl.h] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public kotlin.reflect.jvm.internal.impl.types.j1 e(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.g0 r4) {
            /*
                r3 = this;
                kotlin.reflect.jvm.internal.impl.types.j1 r0 = super.e(r4)
                r1 = 0
                if (r0 == 0) goto L_0x001a
                kotlin.reflect.jvm.internal.impl.types.f1 r4 = r4.K0()
                pl.h r4 = r4.n()
                boolean r2 = r4 instanceof pl.f1
                if (r2 == 0) goto L_0x0016
                r1 = r4
                pl.f1 r1 = (pl.f1) r1
            L_0x0016:
                kotlin.reflect.jvm.internal.impl.types.j1 r1 = qm.d.b(r0, r1)
            L_0x001a:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: qm.d.b.e(kotlin.reflect.jvm.internal.impl.types.g0):kotlin.reflect.jvm.internal.impl.types.j1");
        }
    }

    /* access modifiers changed from: private */
    public static final j1 b(j1 j1Var, f1 f1Var) {
        if (f1Var == null || j1Var.b() == v1.INVARIANT) {
            return j1Var;
        }
        if (f1Var.k() != j1Var.b()) {
            return new l1(c(j1Var));
        }
        if (j1Var.a()) {
            return new l1(new j0(f.f41416e, new a(j1Var)));
        }
        return new l1(j1Var.getType());
    }

    @NotNull
    public static final g0 c(@NotNull j1 j1Var) {
        return new a(j1Var, (b) null, false, (b1) null, 14, (DefaultConstructorMarker) null);
    }

    public static final boolean d(@NotNull g0 g0Var) {
        return g0Var.K0() instanceof b;
    }

    @NotNull
    public static final m1 e(@NotNull m1 m1Var, boolean z10) {
        if (!(m1Var instanceof e0)) {
            return new b(m1Var, z10);
        }
        e0 e0Var = (e0) m1Var;
        f1[] j10 = e0Var.j();
        List<Pair> G0 = m.G0(e0Var.i(), e0Var.j());
        ArrayList arrayList = new ArrayList(s.u(G0, 10));
        for (Pair pair : G0) {
            arrayList.add(b((j1) pair.c(), (f1) pair.d()));
        }
        return new e0(j10, (j1[]) arrayList.toArray(new j1[0]), z10);
    }

    public static /* synthetic */ m1 f(m1 m1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return e(m1Var, z10);
    }
}
