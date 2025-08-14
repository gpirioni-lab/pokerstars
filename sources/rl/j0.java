package rl;

import bn.j;
import bn.n;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o1;
import kotlin.reflect.l;
import nm.f;
import nm.h;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.b;
import pl.d;
import pl.e;
import pl.e1;
import pl.m;
import pl.u;
import pl.x0;
import pl.y;

public final class j0 extends p implements i0 {
    @NotNull
    public static final a I = new a((DefaultConstructorMarker) null);
    static final /* synthetic */ l<Object>[] K = {n0.j(new e0(n0.b(j0.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};
    @NotNull
    private final n E;
    @NotNull
    private final e1 F;
    @NotNull
    private final j G;
    @NotNull
    private d H;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final o1 c(e1 e1Var) {
            if (e1Var.r() == null) {
                return null;
            }
            return o1.f(e1Var.F());
        }

        /* JADX WARNING: Code restructure failed: missing block: B:6:0x0015, code lost:
            r1 = new rl.j0(r17, r18, r14, (rl.i0) null, r19.getAnnotations(), r19.getKind(), r18.getSource(), (kotlin.jvm.internal.DefaultConstructorMarker) null);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final rl.i0 b(@org.jetbrains.annotations.NotNull bn.n r17, @org.jetbrains.annotations.NotNull pl.e1 r18, @org.jetbrains.annotations.NotNull pl.d r19) {
            /*
                r16 = this;
                r0 = r16
                r10 = r18
                kotlin.reflect.jvm.internal.impl.types.o1 r11 = r0.c(r10)
                r12 = 0
                if (r11 != 0) goto L_0x000c
                return r12
            L_0x000c:
                r13 = r19
                pl.d r14 = r13.c(r11)
                if (r14 != 0) goto L_0x0015
                return r12
            L_0x0015:
                rl.j0 r15 = new rl.j0
                r5 = 0
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r6 = r19.getAnnotations()
                pl.b$a r7 = r19.getKind()
                pl.a1 r8 = r18.getSource()
                r9 = 0
                r1 = r15
                r2 = r17
                r3 = r18
                r4 = r14
                r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
                java.util.List r1 = r19.h()
                java.util.List r6 = rl.p.M0(r15, r1, r11)
                if (r6 != 0) goto L_0x0039
                return r12
            L_0x0039:
                kotlin.reflect.jvm.internal.impl.types.g0 r1 = r14.getReturnType()
                kotlin.reflect.jvm.internal.impl.types.u1 r1 = r1.N0()
                kotlin.reflect.jvm.internal.impl.types.o0 r1 = kotlin.reflect.jvm.internal.impl.types.d0.c(r1)
                kotlin.reflect.jvm.internal.impl.types.o0 r2 = r18.n()
                kotlin.reflect.jvm.internal.impl.types.o0 r7 = kotlin.reflect.jvm.internal.impl.types.s0.j(r1, r2)
                pl.x0 r1 = r19.I()
                if (r1 == 0) goto L_0x0067
                kotlin.reflect.jvm.internal.impl.types.g0 r1 = r1.getType()
                kotlin.reflect.jvm.internal.impl.types.v1 r2 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
                kotlin.reflect.jvm.internal.impl.types.g0 r1 = r11.n(r1, r2)
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g$a r2 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r2 = r2.b()
                pl.x0 r12 = pm.d.i(r15, r1, r2)
            L_0x0067:
                r2 = r12
                pl.e r1 = r18.r()
                if (r1 == 0) goto L_0x00b8
                java.util.List r3 = r19.v0()
                java.util.ArrayList r4 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.s.u(r3, r5)
                r4.<init>(r5)
                r5 = 0
                java.util.Iterator r3 = r3.iterator()
            L_0x0082:
                boolean r8 = r3.hasNext()
                if (r8 == 0) goto L_0x00bd
                java.lang.Object r8 = r3.next()
                int r9 = r5 + 1
                if (r5 >= 0) goto L_0x0093
                kotlin.collections.r.t()
            L_0x0093:
                pl.x0 r8 = (pl.x0) r8
                kotlin.reflect.jvm.internal.impl.types.g0 r12 = r8.getType()
                kotlin.reflect.jvm.internal.impl.types.v1 r13 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT
                kotlin.reflect.jvm.internal.impl.types.g0 r12 = r11.n(r12, r13)
                wm.g r8 = r8.getValue()
                wm.f r8 = (wm.f) r8
                nm.f r8 = r8.a()
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g$a r13 = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W
                kotlin.reflect.jvm.internal.impl.descriptors.annotations.g r13 = r13.b()
                pl.x0 r5 = pm.d.c(r1, r12, r8, r13, r5)
                r4.add(r5)
                r5 = r9
                goto L_0x0082
            L_0x00b8:
                java.util.List r1 = kotlin.collections.r.j()
                r4 = r1
            L_0x00bd:
                r3 = 0
                java.util.List r5 = r18.o()
                pl.e0 r8 = pl.e0.FINAL
                pl.u r9 = r18.getVisibility()
                r1 = r15
                r1.P0(r2, r3, r4, r5, r6, r7, r8, r9)
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: rl.j0.a.b(bn.n, pl.e1, pl.d):rl.i0");
        }
    }

    static final class b extends t implements Function0<j0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ j0 f46221l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ d f46222m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(j0 j0Var, d dVar) {
            super(0);
            this.f46221l = j0Var;
            this.f46222m = dVar;
        }

        /* renamed from: b */
        public final j0 invoke() {
            n J = this.f46221l.J();
            e1 m12 = this.f46221l.m1();
            d dVar = this.f46222m;
            j0 j0Var = new j0(J, m12, dVar, this.f46221l, dVar.getAnnotations(), this.f46222m.getKind(), this.f46221l.m1().getSource(), (DefaultConstructorMarker) null);
            j0 j0Var2 = this.f46221l;
            d dVar2 = this.f46222m;
            o1 a10 = j0.I.c(j0Var2.m1());
            x0 x0Var = null;
            if (a10 == null) {
                return null;
            }
            x0 I = dVar2.I();
            if (I != null) {
                x0Var = I.c(a10);
            }
            List<x0> v02 = dVar2.v0();
            ArrayList arrayList = new ArrayList(s.u(v02, 10));
            for (x0 c10 : v02) {
                arrayList.add(c10.c(a10));
            }
            j0Var.P0((x0) null, x0Var, arrayList, j0Var2.m1().o(), j0Var2.h(), j0Var2.getReturnType(), pl.e0.FINAL, j0Var2.m1().getVisibility());
            return j0Var;
        }
    }

    private j0(n nVar, e1 e1Var, d dVar, i0 i0Var, g gVar, b.a aVar, a1 a1Var) {
        super(e1Var, i0Var, gVar, h.f44072j, aVar, a1Var);
        this.E = nVar;
        this.F = e1Var;
        T0(m1().V());
        this.G = nVar.e(new b(this, dVar));
        this.H = dVar;
    }

    public /* synthetic */ j0(n nVar, e1 e1Var, d dVar, i0 i0Var, g gVar, b.a aVar, a1 a1Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, e1Var, dVar, i0Var, gVar, aVar, a1Var);
    }

    @NotNull
    public final n J() {
        return this.E;
    }

    @NotNull
    public d P() {
        return this.H;
    }

    public boolean a0() {
        return P().a0();
    }

    @NotNull
    public e b0() {
        return P().b0();
    }

    @NotNull
    public g0 getReturnType() {
        return super.getReturnType();
    }

    @NotNull
    /* renamed from: i1 */
    public i0 w(@NotNull m mVar, @NotNull pl.e0 e0Var, @NotNull u uVar, @NotNull b.a aVar, boolean z10) {
        return (i0) s().p(mVar).h(e0Var).d(uVar).k(aVar).q(z10).build();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: j1 */
    public j0 J0(@NotNull m mVar, y yVar, @NotNull b.a aVar, f fVar, @NotNull g gVar, @NotNull a1 a1Var) {
        b.a aVar2 = b.a.DECLARATION;
        if (aVar != aVar2) {
            b.a aVar3 = b.a.SYNTHESIZED;
        }
        return new j0(this.E, m1(), P(), this, gVar, aVar2, a1Var);
    }

    @NotNull
    /* renamed from: k1 */
    public e1 b() {
        return m1();
    }

    @NotNull
    /* renamed from: l1 */
    public i0 a() {
        return (i0) super.a();
    }

    @NotNull
    public e1 m1() {
        return this.F;
    }

    /* renamed from: n1 */
    public i0 c(@NotNull o1 o1Var) {
        j0 j0Var = (j0) super.c(o1Var);
        d c10 = P().a().c(o1.f(j0Var.getReturnType()));
        if (c10 == null) {
            return null;
        }
        j0Var.H = c10;
        return j0Var;
    }
}
