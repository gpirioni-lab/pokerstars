package pl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

public final class g1 {

    static final class a extends t implements Function1<m, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f45496l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull m mVar) {
            return Boolean.valueOf(mVar instanceof a);
        }
    }

    static final class b extends t implements Function1<m, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f45497l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull m mVar) {
            return Boolean.valueOf(!(mVar instanceof l));
        }
    }

    static final class c extends t implements Function1<m, Sequence<? extends f1>> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f45498l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Sequence<f1> invoke(@NotNull m mVar) {
            return z.V(((a) mVar).getTypeParameters());
        }
    }

    public static final s0 a(@NotNull g0 g0Var) {
        h n10 = g0Var.K0().n();
        return b(g0Var, n10 instanceof i ? (i) n10 : null, 0);
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [pl.m] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final pl.s0 b(kotlin.reflect.jvm.internal.impl.types.g0 r5, pl.i r6, int r7) {
        /*
            r0 = 0
            if (r6 == 0) goto L_0x005a
            boolean r1 = kotlin.reflect.jvm.internal.impl.types.error.k.m(r6)
            if (r1 == 0) goto L_0x000a
            goto L_0x005a
        L_0x000a:
            java.util.List r1 = r6.o()
            int r1 = r1.size()
            int r1 = r1 + r7
            boolean r2 = r6.y()
            if (r2 != 0) goto L_0x003d
            java.util.List r2 = r5.I0()
            int r2 = r2.size()
            if (r1 == r2) goto L_0x0027
            boolean r1 = pm.e.E(r6)
        L_0x0027:
            pl.s0 r1 = new pl.s0
            java.util.List r2 = r5.I0()
            java.util.List r5 = r5.I0()
            int r5 = r5.size()
            java.util.List r5 = r2.subList(r7, r5)
            r1.<init>(r6, r5, r0)
            return r1
        L_0x003d:
            java.util.List r2 = r5.I0()
            java.util.List r7 = r2.subList(r7, r1)
            pl.s0 r2 = new pl.s0
            pl.m r3 = r6.b()
            boolean r4 = r3 instanceof pl.i
            if (r4 == 0) goto L_0x0052
            r0 = r3
            pl.i r0 = (pl.i) r0
        L_0x0052:
            pl.s0 r5 = b(r5, r0, r1)
            r2.<init>(r6, r7, r5)
            return r2
        L_0x005a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pl.g1.b(kotlin.reflect.jvm.internal.impl.types.g0, pl.i, int):pl.s0");
    }

    private static final c c(f1 f1Var, m mVar, int i10) {
        return new c(f1Var, mVar, i10);
    }

    @NotNull
    public static final List<f1> d(@NotNull i iVar) {
        List<f1> list;
        m mVar;
        f1 i10;
        List<f1> o10 = iVar.o();
        if (!iVar.y() && !(iVar.b() instanceof a)) {
            return o10;
        }
        List I = q.I(q.v(q.r(q.G(tm.c.q(iVar), a.f45496l), b.f45497l), c.f45498l));
        Iterator<m> it = tm.c.q(iVar).iterator();
        while (true) {
            list = null;
            if (!it.hasNext()) {
                mVar = null;
                break;
            }
            mVar = it.next();
            if (mVar instanceof e) {
                break;
            }
        }
        e eVar = (e) mVar;
        if (!(eVar == null || (i10 = eVar.i()) == null)) {
            list = i10.getParameters();
        }
        if (list == null) {
            list = r.j();
        }
        if (I.isEmpty() && list.isEmpty()) {
            return iVar.o();
        }
        List<f1> C0 = z.C0(I, list);
        ArrayList arrayList = new ArrayList(s.u(C0, 10));
        for (f1 c10 : C0) {
            arrayList.add(c(c10, iVar, o10.size()));
        }
        return z.C0(o10, arrayList);
    }
}
