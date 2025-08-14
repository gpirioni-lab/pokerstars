package fm;

import am.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.c1;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.f1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.impl.types.s0;
import kotlin.reflect.jvm.internal.impl.types.u1;
import org.jetbrains.annotations.NotNull;
import pl.h;

public final class d {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final c f41516a;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final g0 f41517a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41518b;

        public a(g0 g0Var, int i10) {
            this.f41517a = g0Var;
            this.f41518b = i10;
        }

        public final int a() {
            return this.f41518b;
        }

        public final g0 b() {
            return this.f41517a;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final o0 f41519a;

        /* renamed from: b  reason: collision with root package name */
        private final int f41520b;

        /* renamed from: c  reason: collision with root package name */
        private final boolean f41521c;

        public b(o0 o0Var, int i10, boolean z10) {
            this.f41519a = o0Var;
            this.f41520b = i10;
            this.f41521c = z10;
        }

        public final boolean a() {
            return this.f41521c;
        }

        public final int b() {
            return this.f41520b;
        }

        public final o0 c() {
            return this.f41519a;
        }
    }

    public d(@NotNull c cVar) {
        this.f41516a = cVar;
    }

    private final b b(o0 o0Var, Function1<? super Integer, e> function1, int i10, o oVar, boolean z10, boolean z11) {
        boolean z12;
        f1 f1Var;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        a aVar;
        j1 j1Var;
        Function1<? super Integer, e> function12 = function1;
        o oVar2 = oVar;
        boolean z20 = z11;
        boolean a10 = p.a(oVar);
        if (!z20 || !z10) {
            z12 = true;
        } else {
            z12 = false;
        }
        g0 g0Var = null;
        if (!a10 && o0Var.I0().isEmpty()) {
            return new b((o0) null, 1, false);
        }
        h n10 = o0Var.K0().n();
        if (n10 == null) {
            return new b((o0) null, 1, false);
        }
        e invoke = function12.invoke(Integer.valueOf(i10));
        h b10 = r.f(n10, invoke, oVar2);
        Boolean d10 = r.h(invoke, oVar2);
        if (b10 == null || (f1Var = b10.i()) == null) {
            f1Var = o0Var.K0();
        }
        f1 f1Var2 = f1Var;
        int i11 = i10 + 1;
        List<j1> I0 = o0Var.I0();
        List<pl.f1> parameters = f1Var2.getParameters();
        Iterator<T> it = I0.iterator();
        Iterator<T> it2 = parameters.iterator();
        ArrayList arrayList = new ArrayList(Math.min(s.u(I0, 10), s.u(parameters, 10)));
        while (it.hasNext() && it2.hasNext()) {
            T next = it.next();
            pl.f1 f1Var3 = (pl.f1) it2.next();
            j1 j1Var2 = (j1) next;
            if (!z12) {
                z19 = z12;
                aVar = new a(g0Var, 0);
            } else {
                z19 = z12;
                if (!j1Var2.a()) {
                    aVar = d(j1Var2.getType().N0(), function12, i11, z20);
                } else if (function12.invoke(Integer.valueOf(i11)).d() == h.FORCE_FLEXIBILITY) {
                    u1 N0 = j1Var2.getType().N0();
                    aVar = new a(h0.d(d0.c(N0).R0(false), d0.d(N0).R0(true)), 1);
                } else {
                    aVar = new a((g0) null, 1);
                }
            }
            i11 += aVar.a();
            if (aVar.b() != null) {
                j1Var = en.a.f(aVar.b(), j1Var2.b(), f1Var3);
            } else if (b10 != null && !j1Var2.a()) {
                j1Var = en.a.f(j1Var2.getType(), j1Var2.b(), f1Var3);
            } else if (b10 != null) {
                j1Var = r1.s(f1Var3);
            } else {
                j1Var = null;
            }
            arrayList.add(j1Var);
            function12 = function1;
            z12 = z19;
            g0Var = null;
        }
        int i12 = i11 - i10;
        if (b10 == null && d10 == null) {
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (((j1) it3.next()) == null) {
                        z18 = true;
                        continue;
                    } else {
                        z18 = false;
                        continue;
                    }
                    if (!z18) {
                        z17 = false;
                        break;
                    }
                }
            }
            z17 = true;
            if (z17) {
                return new b((o0) null, i12, false);
            }
        }
        g[] gVarArr = new g[3];
        gVarArr[0] = o0Var.getAnnotations();
        c c10 = r.f41591b;
        if (b10 != null) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (!z13) {
            c10 = null;
        }
        gVarArr[1] = c10;
        g g10 = r.g();
        if (d10 != null) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (!z14) {
            g10 = null;
        }
        gVarArr[2] = g10;
        b1 b11 = c1.b(r.e(r.o(gVarArr)));
        List<j1> I02 = o0Var.I0();
        Iterator it4 = arrayList.iterator();
        Iterator<T> it5 = I02.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(s.u(arrayList, 10), s.u(I02, 10)));
        while (it4.hasNext() && it5.hasNext()) {
            Object next2 = it4.next();
            j1 j1Var3 = (j1) it5.next();
            j1 j1Var4 = (j1) next2;
            if (j1Var4 != null) {
                j1Var3 = j1Var4;
            }
            arrayList2.add(j1Var3);
        }
        if (d10 != null) {
            z15 = d10.booleanValue();
        } else {
            z15 = o0Var.L0();
        }
        o0 j10 = h0.j(b11, f1Var2, arrayList2, z15, (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null);
        if (invoke.b()) {
            j10 = e(j10);
        }
        if (d10 == null || !invoke.e()) {
            z16 = false;
        } else {
            z16 = true;
        }
        return new b(j10, i12, z16);
    }

    static /* synthetic */ b c(d dVar, o0 o0Var, Function1 function1, int i10, o oVar, boolean z10, boolean z11, int i11, Object obj) {
        return dVar.b(o0Var, function1, i10, oVar, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? false : z11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0096, code lost:
        if (r13 == null) goto L_0x0098;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final fm.d.a d(kotlin.reflect.jvm.internal.impl.types.u1 r12, kotlin.jvm.functions.Function1<? super java.lang.Integer, fm.e> r13, int r14, boolean r15) {
        /*
            r11 = this;
            boolean r0 = kotlin.reflect.jvm.internal.impl.types.i0.a(r12)
            r1 = 0
            if (r0 == 0) goto L_0x000e
            fm.d$a r12 = new fm.d$a
            r13 = 1
            r12.<init>(r1, r13)
            return r12
        L_0x000e:
            boolean r0 = r12 instanceof kotlin.reflect.jvm.internal.impl.types.a0
            if (r0 == 0) goto L_0x00aa
            boolean r0 = r12 instanceof kotlin.reflect.jvm.internal.impl.types.n0
            r9 = r12
            kotlin.reflect.jvm.internal.impl.types.a0 r9 = (kotlin.reflect.jvm.internal.impl.types.a0) r9
            kotlin.reflect.jvm.internal.impl.types.o0 r3 = r9.S0()
            fm.o r6 = fm.o.FLEXIBLE_LOWER
            r2 = r11
            r4 = r13
            r5 = r14
            r7 = r0
            r8 = r15
            fm.d$b r10 = r2.b(r3, r4, r5, r6, r7, r8)
            kotlin.reflect.jvm.internal.impl.types.o0 r3 = r9.T0()
            fm.o r6 = fm.o.FLEXIBLE_UPPER
            fm.d$b r13 = r2.b(r3, r4, r5, r6, r7, r8)
            r10.b()
            r13.b()
            kotlin.reflect.jvm.internal.impl.types.o0 r14 = r10.c()
            if (r14 != 0) goto L_0x0043
            kotlin.reflect.jvm.internal.impl.types.o0 r14 = r13.c()
            if (r14 != 0) goto L_0x0043
            goto L_0x00a0
        L_0x0043:
            boolean r14 = r10.a()
            if (r14 != 0) goto L_0x0085
            boolean r14 = r13.a()
            if (r14 == 0) goto L_0x0050
            goto L_0x0085
        L_0x0050:
            if (r0 == 0) goto L_0x006c
            cm.h r1 = new cm.h
            kotlin.reflect.jvm.internal.impl.types.o0 r12 = r10.c()
            if (r12 != 0) goto L_0x005e
            kotlin.reflect.jvm.internal.impl.types.o0 r12 = r9.S0()
        L_0x005e:
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r13.c()
            if (r13 != 0) goto L_0x0068
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r9.T0()
        L_0x0068:
            r1.<init>(r12, r13)
            goto L_0x00a0
        L_0x006c:
            kotlin.reflect.jvm.internal.impl.types.o0 r12 = r10.c()
            if (r12 != 0) goto L_0x0076
            kotlin.reflect.jvm.internal.impl.types.o0 r12 = r9.S0()
        L_0x0076:
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r13.c()
            if (r13 != 0) goto L_0x0080
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r9.T0()
        L_0x0080:
            kotlin.reflect.jvm.internal.impl.types.u1 r1 = kotlin.reflect.jvm.internal.impl.types.h0.d(r12, r13)
            goto L_0x00a0
        L_0x0085:
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r13.c()
            if (r13 == 0) goto L_0x0098
            kotlin.reflect.jvm.internal.impl.types.o0 r14 = r10.c()
            if (r14 != 0) goto L_0x0092
            r14 = r13
        L_0x0092:
            kotlin.reflect.jvm.internal.impl.types.u1 r13 = kotlin.reflect.jvm.internal.impl.types.h0.d(r14, r13)
            if (r13 != 0) goto L_0x009c
        L_0x0098:
            kotlin.reflect.jvm.internal.impl.types.o0 r13 = r10.c()
        L_0x009c:
            kotlin.reflect.jvm.internal.impl.types.u1 r1 = kotlin.reflect.jvm.internal.impl.types.t1.d(r12, r13)
        L_0x00a0:
            fm.d$a r12 = new fm.d$a
            int r13 = r10.b()
            r12.<init>(r1, r13)
            goto L_0x00dc
        L_0x00aa:
            boolean r0 = r12 instanceof kotlin.reflect.jvm.internal.impl.types.o0
            if (r0 == 0) goto L_0x00dd
            r2 = r12
            kotlin.reflect.jvm.internal.impl.types.o0 r2 = (kotlin.reflect.jvm.internal.impl.types.o0) r2
            fm.o r5 = fm.o.INFLEXIBLE
            r6 = 0
            r8 = 8
            r9 = 0
            r1 = r11
            r3 = r13
            r4 = r14
            r7 = r15
            fm.d$b r13 = c(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            fm.d$a r14 = new fm.d$a
            boolean r15 = r13.a()
            if (r15 == 0) goto L_0x00d0
            kotlin.reflect.jvm.internal.impl.types.o0 r15 = r13.c()
            kotlin.reflect.jvm.internal.impl.types.u1 r12 = kotlin.reflect.jvm.internal.impl.types.t1.d(r12, r15)
            goto L_0x00d4
        L_0x00d0:
            kotlin.reflect.jvm.internal.impl.types.o0 r12 = r13.c()
        L_0x00d4:
            int r13 = r13.b()
            r14.<init>(r12, r13)
            r12 = r14
        L_0x00dc:
            return r12
        L_0x00dd:
            sk.r r12 = new sk.r
            r12.<init>()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: fm.d.d(kotlin.reflect.jvm.internal.impl.types.u1, kotlin.jvm.functions.Function1, int, boolean):fm.d$a");
    }

    private final o0 e(o0 o0Var) {
        if (this.f41516a.a()) {
            return s0.h(o0Var, true);
        }
        return new g(o0Var);
    }

    public final g0 a(@NotNull g0 g0Var, @NotNull Function1<? super Integer, e> function1, boolean z10) {
        return d(g0Var.N0(), function1, 0, z10).b();
    }
}
