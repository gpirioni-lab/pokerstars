package fm;

import am.g;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.n0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.u1;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.f1;
import pl.h;
import pl.j1;
import pl.s;

public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final d f41571a;

    static final class a extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f41572l = new a();

        a() {
            super(1);
        }

        /* renamed from: a */
        public final Boolean invoke(u1 u1Var) {
            boolean z10;
            h n10 = u1Var.K0().n();
            if (n10 == null) {
                return Boolean.FALSE;
            }
            f name = n10.getName();
            ol.c cVar = ol.c.f44290a;
            if (!Intrinsics.a(name, cVar.h().g()) || !Intrinsics.a(tm.c.h(n10), cVar.h())) {
                z10 = false;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
    }

    static final class b extends t implements Function1<pl.b, g0> {

        /* renamed from: l  reason: collision with root package name */
        public static final b f41573l = new b();

        b() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull pl.b bVar) {
            return bVar.L().getType();
        }
    }

    static final class c extends t implements Function1<pl.b, g0> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f41574l = new c();

        c() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull pl.b bVar) {
            return bVar.getReturnType();
        }
    }

    static final class d extends t implements Function1<pl.b, g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j1 f41575l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(j1 j1Var) {
            super(1);
            this.f41575l = j1Var;
        }

        @NotNull
        /* renamed from: a */
        public final g0 invoke(@NotNull pl.b bVar) {
            return bVar.h().get(this.f41575l.getIndex()).getType();
        }
    }

    static final class e extends t implements Function1<u1, Boolean> {

        /* renamed from: l  reason: collision with root package name */
        public static final e f41576l = new e();

        e() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean invoke(@NotNull u1 u1Var) {
            return Boolean.valueOf(u1Var instanceof n0);
        }
    }

    public l(@NotNull d dVar) {
        this.f41571a = dVar;
    }

    private final boolean a(g0 g0Var) {
        return r1.c(g0Var, a.f41572l);
    }

    private final g0 b(n nVar, g0 g0Var, List<? extends g0> list, q qVar, boolean z10) {
        return this.f41571a.a(g0Var, nVar.b(g0Var, list, qVar, z10), nVar.u());
    }

    private final g0 c(pl.b bVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.a aVar, boolean z10, g gVar, xl.b bVar2, q qVar, boolean z11, Function1<? super pl.b, ? extends g0> function1) {
        Function1<? super pl.b, ? extends g0> function12 = function1;
        n nVar = new n(aVar, z10, gVar, bVar2, false, 16, (DefaultConstructorMarker) null);
        pl.b bVar3 = bVar;
        g0 g0Var = (g0) function12.invoke(bVar);
        Collection<? extends pl.b> e10 = bVar.e();
        ArrayList arrayList = new ArrayList(s.u(e10, 10));
        for (pl.b invoke : e10) {
            arrayList.add((g0) function12.invoke(invoke));
        }
        return b(nVar, g0Var, arrayList, qVar, z11);
    }

    static /* synthetic */ g0 d(l lVar, n nVar, g0 g0Var, List list, q qVar, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            qVar = null;
        }
        return lVar.b(nVar, g0Var, list, qVar, (i10 & 8) != 0 ? false : z10);
    }

    static /* synthetic */ g0 e(l lVar, pl.b bVar, kotlin.reflect.jvm.internal.impl.descriptors.annotations.a aVar, boolean z10, g gVar, xl.b bVar2, q qVar, boolean z11, Function1 function1, int i10, Object obj) {
        return lVar.c(bVar, aVar, z10, gVar, bVar2, qVar, (i10 & 32) != 0 ? false : z11, function1);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00de  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00f8  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x014d  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01c3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final <D extends pl.b> D f(D r21, am.g r22) {
        /*
            r20 = this;
            r11 = r20
            r12 = r21
            boolean r0 = r12 instanceof zl.a
            if (r0 != 0) goto L_0x0009
            return r12
        L_0x0009:
            r13 = r12
            zl.a r13 = (zl.a) r13
            pl.b$a r0 = r13.getKind()
            pl.b$a r1 = pl.b.a.FAKE_OVERRIDE
            r14 = 1
            if (r0 != r1) goto L_0x0024
            pl.b r0 = r13.a()
            java.util.Collection r0 = r0.e()
            int r0 = r0.size()
            if (r0 != r14) goto L_0x0024
            return r12
        L_0x0024:
            kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r0 = r20.k(r21, r22)
            r7 = r22
            am.g r8 = am.a.h(r7, r0)
            boolean r0 = r12 instanceof zl.f
            r15 = 0
            if (r0 == 0) goto L_0x004d
            r0 = r12
            zl.f r0 = (zl.f) r0
            rl.d0 r1 = r0.d()
            if (r1 == 0) goto L_0x0044
            boolean r1 = r1.E()
            if (r1 != 0) goto L_0x0044
            r1 = 1
            goto L_0x0045
        L_0x0044:
            r1 = 0
        L_0x0045:
            if (r1 == 0) goto L_0x004d
            rl.d0 r0 = r0.d()
            r9 = r0
            goto L_0x004e
        L_0x004d:
            r9 = r12
        L_0x004e:
            pl.x0 r0 = r13.L()
            r10 = 0
            if (r0 == 0) goto L_0x007b
            boolean r0 = r9 instanceof pl.y
            if (r0 == 0) goto L_0x005d
            r0 = r9
            pl.y r0 = (pl.y) r0
            goto L_0x005e
        L_0x005d:
            r0 = r10
        L_0x005e:
            if (r0 == 0) goto L_0x006a
            pl.a$a<pl.j1> r1 = zl.e.G
            java.lang.Object r0 = r0.j0(r1)
            pl.j1 r0 = (pl.j1) r0
            r2 = r0
            goto L_0x006b
        L_0x006a:
            r2 = r10
        L_0x006b:
            r4 = 0
            r5 = 0
            fm.l$b r6 = fm.l.b.f41573l
            r0 = r20
            r1 = r21
            r3 = r8
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.j(r1, r2, r3, r4, r5, r6)
            r16 = r0
            goto L_0x007d
        L_0x007b:
            r16 = r10
        L_0x007d:
            boolean r0 = r12 instanceof zl.e
            if (r0 == 0) goto L_0x0085
            r0 = r12
            zl.e r0 = (zl.e) r0
            goto L_0x0086
        L_0x0085:
            r0 = r10
        L_0x0086:
            if (r0 == 0) goto L_0x00a8
            gm.z r1 = gm.z.f41716a
            pl.m r2 = r0.b()
            pl.e r2 = (pl.e) r2
            r3 = 3
            java.lang.String r0 = gm.x.c(r0, r15, r15, r3, r10)
            java.lang.String r0 = gm.w.a(r1, r2, r0)
            if (r0 == 0) goto L_0x00a8
            java.util.Map r1 = fm.j.d()
            java.lang.Object r0 = r1.get(r0)
            fm.k r0 = (fm.k) r0
            r17 = r0
            goto L_0x00aa
        L_0x00a8:
            r17 = r10
        L_0x00aa:
            if (r17 == 0) goto L_0x00ba
            java.util.List r0 = r17.a()
            r0.size()
            java.util.List r0 = r13.h()
            r0.size()
        L_0x00ba:
            am.b r0 = r22.a()
            xl.x r0 = r0.i()
            boolean r0 = xl.j0.c(r0)
            if (r0 != 0) goto L_0x00d6
            am.b r0 = r8.a()
            am.c r0 = r0.q()
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x00de
        L_0x00d6:
            boolean r0 = xl.j0.b(r21)
            if (r0 == 0) goto L_0x00de
            r7 = 1
            goto L_0x00df
        L_0x00de:
            r7 = 0
        L_0x00df:
            java.util.List r0 = r9.h()
            java.util.ArrayList r6 = new java.util.ArrayList
            r5 = 10
            int r1 = kotlin.collections.s.u(r0, r5)
            r6.<init>(r1)
            java.util.Iterator r18 = r0.iterator()
        L_0x00f2:
            boolean r0 = r18.hasNext()
            if (r0 == 0) goto L_0x0132
            java.lang.Object r0 = r18.next()
            r2 = r0
            pl.j1 r2 = (pl.j1) r2
            if (r17 == 0) goto L_0x0113
            java.util.List r0 = r17.a()
            if (r0 == 0) goto L_0x0113
            int r1 = r2.getIndex()
            java.lang.Object r0 = kotlin.collections.z.k0(r0, r1)
            fm.q r0 = (fm.q) r0
            r4 = r0
            goto L_0x0114
        L_0x0113:
            r4 = r10
        L_0x0114:
            fm.l$d r3 = new fm.l$d
            r3.<init>(r2)
            r0 = r20
            r1 = r21
            r19 = r3
            r3 = r8
            r15 = 10
            r5 = r7
            r15 = r6
            r6 = r19
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r0.j(r1, r2, r3, r4, r5, r6)
            r15.add(r0)
            r6 = r15
            r5 = 10
            r15 = 0
            goto L_0x00f2
        L_0x0132:
            r15 = r6
            r3 = 1
            boolean r0 = r12 instanceof pl.u0
            if (r0 == 0) goto L_0x013c
            r0 = r12
            pl.u0 r0 = (pl.u0) r0
            goto L_0x013d
        L_0x013c:
            r0 = r10
        L_0x013d:
            if (r0 == 0) goto L_0x0147
            boolean r0 = bm.c.a(r0)
            if (r0 != r14) goto L_0x0147
            r0 = 1
            goto L_0x0148
        L_0x0147:
            r0 = 0
        L_0x0148:
            if (r0 == 0) goto L_0x014d
            xl.b r0 = xl.b.FIELD
            goto L_0x014f
        L_0x014d:
            xl.b r0 = xl.b.METHOD_RETURN_TYPE
        L_0x014f:
            r5 = r0
            if (r17 == 0) goto L_0x0158
            fm.q r0 = r17.b()
            r6 = r0
            goto L_0x0159
        L_0x0158:
            r6 = r10
        L_0x0159:
            r7 = 0
            fm.l$c r17 = fm.l.c.f41574l
            r18 = 32
            r19 = 0
            r0 = r20
            r1 = r21
            r2 = r9
            r4 = r8
            r8 = r17
            r9 = r18
            r17 = r10
            r10 = r19
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = e(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r13.getReturnType()
            boolean r1 = r11.a(r1)
            if (r1 != 0) goto L_0x01c0
            pl.x0 r1 = r13.L()
            if (r1 == 0) goto L_0x018d
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
            if (r1 == 0) goto L_0x018d
            boolean r1 = r11.a(r1)
            goto L_0x018e
        L_0x018d:
            r1 = 0
        L_0x018e:
            if (r1 != 0) goto L_0x01c0
            java.util.List r1 = r13.h()
            boolean r2 = r1 instanceof java.util.Collection
            if (r2 == 0) goto L_0x01a0
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L_0x01a0
        L_0x019e:
            r1 = 0
            goto L_0x01bb
        L_0x01a0:
            java.util.Iterator r1 = r1.iterator()
        L_0x01a4:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x019e
            java.lang.Object r2 = r1.next()
            pl.j1 r2 = (pl.j1) r2
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r2.getType()
            boolean r2 = r11.a(r2)
            if (r2 == 0) goto L_0x01a4
            r1 = 1
        L_0x01bb:
            if (r1 == 0) goto L_0x01be
            goto L_0x01c0
        L_0x01be:
            r1 = 0
            goto L_0x01c1
        L_0x01c0:
            r1 = 1
        L_0x01c1:
            if (r1 == 0) goto L_0x01d1
            pl.a$a r1 = sm.d.a()
            xl.j r2 = new xl.j
            r2.<init>(r12)
            kotlin.Pair r10 = sk.y.a(r1, r2)
            goto L_0x01d3
        L_0x01d1:
            r10 = r17
        L_0x01d3:
            if (r16 != 0) goto L_0x01fc
            if (r0 != 0) goto L_0x01fc
            boolean r1 = r15.isEmpty()
            if (r1 == 0) goto L_0x01df
        L_0x01dd:
            r14 = 0
            goto L_0x01f6
        L_0x01df:
            java.util.Iterator r1 = r15.iterator()
        L_0x01e3:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x01dd
            java.lang.Object r2 = r1.next()
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = (kotlin.reflect.jvm.internal.impl.types.g0) r2
            if (r2 == 0) goto L_0x01f3
            r2 = 1
            goto L_0x01f4
        L_0x01f3:
            r2 = 0
        L_0x01f4:
            if (r2 == 0) goto L_0x01e3
        L_0x01f6:
            if (r14 != 0) goto L_0x01fc
            if (r10 == 0) goto L_0x01fb
            goto L_0x01fc
        L_0x01fb:
            return r12
        L_0x01fc:
            if (r16 != 0) goto L_0x020c
            pl.x0 r1 = r13.L()
            if (r1 == 0) goto L_0x0209
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
            goto L_0x020e
        L_0x0209:
            r1 = r17
            goto L_0x020e
        L_0x020c:
            r1 = r16
        L_0x020e:
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.s.u(r15, r3)
            r2.<init>(r3)
            java.util.Iterator r3 = r15.iterator()
            r15 = 0
        L_0x021e:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0246
            java.lang.Object r4 = r3.next()
            int r5 = r15 + 1
            if (r15 >= 0) goto L_0x022f
            kotlin.collections.r.t()
        L_0x022f:
            kotlin.reflect.jvm.internal.impl.types.g0 r4 = (kotlin.reflect.jvm.internal.impl.types.g0) r4
            if (r4 != 0) goto L_0x0241
            java.util.List r4 = r13.h()
            java.lang.Object r4 = r4.get(r15)
            pl.j1 r4 = (pl.j1) r4
            kotlin.reflect.jvm.internal.impl.types.g0 r4 = r4.getType()
        L_0x0241:
            r2.add(r4)
            r15 = r5
            goto L_0x021e
        L_0x0246:
            if (r0 != 0) goto L_0x024c
            kotlin.reflect.jvm.internal.impl.types.g0 r0 = r13.getReturnType()
        L_0x024c:
            zl.a r0 = r13.X(r1, r2, r0, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.l.f(pl.b, am.g):pl.b");
    }

    private final g0 j(pl.b bVar, j1 j1Var, g gVar, q qVar, boolean z10, Function1<? super pl.b, ? extends g0> function1) {
        g gVar2;
        g h10;
        if (j1Var == null || (h10 = am.a.h(gVar, j1Var.getAnnotations())) == null) {
            gVar2 = gVar;
        } else {
            gVar2 = h10;
        }
        return c(bVar, j1Var, false, gVar2, xl.b.VALUE_PARAMETER, qVar, z10, function1);
    }

    private final <D extends pl.b> kotlin.reflect.jvm.internal.impl.descriptors.annotations.g k(D d10, g gVar) {
        bm.f fVar;
        boolean z10;
        h a10 = s.a(d10);
        if (a10 == null) {
            return d10.getAnnotations();
        }
        List<em.a> list = null;
        if (a10 instanceof bm.f) {
            fVar = (bm.f) a10;
        } else {
            fVar = null;
        }
        if (fVar != null) {
            list = fVar.O0();
        }
        if (list == null || list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return d10.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (em.a eVar : list) {
            arrayList.add(new bm.e(gVar, eVar, true));
        }
        return kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.a(z.A0(d10.getAnnotations(), arrayList));
    }

    @NotNull
    public final <D extends pl.b> Collection<D> g(@NotNull g gVar, @NotNull Collection<? extends D> collection) {
        ArrayList arrayList = new ArrayList(s.u(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(f((pl.b) it.next(), gVar));
        }
        return arrayList;
    }

    @NotNull
    public final g0 h(@NotNull g0 g0Var, @NotNull g gVar) {
        g0 d10 = d(this, new n((kotlin.reflect.jvm.internal.impl.descriptors.annotations.a) null, false, gVar, xl.b.TYPE_USE, true), g0Var, r.j(), (q) null, false, 12, (Object) null);
        if (d10 == null) {
            return g0Var;
        }
        return d10;
    }

    @NotNull
    public final List<g0> i(@NotNull f1 f1Var, @NotNull List<? extends g0> list, @NotNull g gVar) {
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (g0 g0Var : list) {
            if (!en.a.b(g0Var, e.f41576l)) {
                g0 g0Var2 = g0Var;
                g0 d10 = d(this, new n(f1Var, false, gVar, xl.b.TYPE_PARAMETER_BOUNDS, false, 16, (DefaultConstructorMarker) null), g0Var2, r.j(), (q) null, false, 12, (Object) null);
                if (d10 != null) {
                    g0Var = d10;
                }
            }
            arrayList.add(g0Var);
        }
        return arrayList;
    }
}
