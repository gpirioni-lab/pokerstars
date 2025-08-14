package kotlin.reflect.jvm.internal.impl.types;

import dn.d;
import dn.e;
import dn.i;
import dn.k;
import dn.l;
import dn.m;
import dn.n;
import dn.o;
import dn.p;
import dn.u;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.e1;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final f f43027a = new f();

    /* renamed from: b  reason: collision with root package name */
    public static boolean f43028b;

    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f43029a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f43030b;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003b */
        static {
            /*
                dn.u[] r0 = dn.u.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                dn.u r2 = dn.u.INV     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                dn.u r3 = dn.u.OUT     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                dn.u r4 = dn.u.IN     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f43029a = r0
                kotlin.reflect.jvm.internal.impl.types.e1$b[] r0 = kotlin.reflect.jvm.internal.impl.types.e1.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                kotlin.reflect.jvm.internal.impl.types.e1$b r4 = kotlin.reflect.jvm.internal.impl.types.e1.b.CHECK_ONLY_LOWER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                kotlin.reflect.jvm.internal.impl.types.e1$b r1 = kotlin.reflect.jvm.internal.impl.types.e1.b.CHECK_SUBTYPE_AND_LOWER     // Catch:{ NoSuchFieldError -> 0x003b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                kotlin.reflect.jvm.internal.impl.types.e1$b r1 = kotlin.reflect.jvm.internal.impl.types.e1.b.SKIP_LOWER     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                f43030b = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.f.a.<clinit>():void");
        }
    }

    static final class b extends t implements Function1<e1.a, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ List<k> f43031l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ e1 f43032m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ p f43033n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ k f43034o;

        static final class a extends t implements Function0<Boolean> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ e1 f43035l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ p f43036m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ k f43037n;

            /* renamed from: o  reason: collision with root package name */
            final /* synthetic */ k f43038o;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(e1 e1Var, p pVar, k kVar, k kVar2) {
                super(0);
                this.f43035l = e1Var;
                this.f43036m = pVar;
                this.f43037n = kVar;
                this.f43038o = kVar2;
            }

            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(f.f43027a.q(this.f43035l, this.f43036m.v(this.f43037n), this.f43038o));
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(List<? extends k> list, e1 e1Var, p pVar, k kVar) {
            super(1);
            this.f43031l = list;
            this.f43032m = e1Var;
            this.f43033n = pVar;
            this.f43034o = kVar;
        }

        public final void a(@NotNull e1.a aVar) {
            for (k aVar2 : this.f43031l) {
                aVar.a(new a(this.f43032m, this.f43033n, aVar2, this.f43034o));
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((e1.a) obj);
            return Unit.f39065a;
        }
    }

    private f() {
    }

    private final Boolean a(e1 e1Var, k kVar, k kVar2) {
        p j10 = e1Var.j();
        if (!j10.q0(kVar) && !j10.q0(kVar2)) {
            return null;
        }
        if (d(j10, kVar) && d(j10, kVar2)) {
            return Boolean.TRUE;
        }
        if (j10.q0(kVar)) {
            if (e(j10, e1Var, kVar, kVar2, false)) {
                return Boolean.TRUE;
            }
        } else if (j10.q0(kVar2) && (c(j10, kVar) || e(j10, e1Var, kVar2, kVar, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    private static final boolean b(p pVar, k kVar) {
        if (!(kVar instanceof d)) {
            return false;
        }
        m x02 = pVar.x0(pVar.t0((d) kVar));
        if (pVar.I(x02) || !pVar.q0(pVar.i0(pVar.O(x02)))) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final boolean c(dn.p r3, dn.k r4) {
        /*
            dn.n r4 = r3.c(r4)
            boolean r0 = r4 instanceof dn.h
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x003f
            java.util.Collection r4 = r3.w(r4)
            boolean r0 = r4 instanceof java.util.Collection
            if (r0 == 0) goto L_0x001a
            boolean r0 = r4.isEmpty()
            if (r0 == 0) goto L_0x001a
        L_0x0018:
            r3 = 0
            goto L_0x003c
        L_0x001a:
            java.util.Iterator r4 = r4.iterator()
        L_0x001e:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x0018
            java.lang.Object r0 = r4.next()
            dn.i r0 = (dn.i) r0
            dn.k r0 = r3.f(r0)
            if (r0 == 0) goto L_0x0038
            boolean r0 = r3.q0(r0)
            if (r0 != r1) goto L_0x0038
            r0 = 1
            goto L_0x0039
        L_0x0038:
            r0 = 0
        L_0x0039:
            if (r0 == 0) goto L_0x001e
            r3 = 1
        L_0x003c:
            if (r3 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r1 = 0
        L_0x0040:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.f.c(dn.p, dn.k):boolean");
    }

    private static final boolean d(p pVar, k kVar) {
        return pVar.q0(kVar) || b(pVar, kVar);
    }

    private static final boolean e(p pVar, e1 e1Var, k kVar, k kVar2, boolean z10) {
        boolean z11;
        Collection<i> P = pVar.P(kVar);
        if (!(P instanceof Collection) || !P.isEmpty()) {
            for (i iVar : P) {
                if (Intrinsics.a(pVar.Z(iVar), pVar.c(kVar2)) || (z10 && t(f43027a, e1Var, kVar2, iVar, false, 8, (Object) null))) {
                    z11 = true;
                    continue;
                } else {
                    z11 = false;
                    continue;
                }
                if (z11) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0127, code lost:
        if (r10 != false) goto L_0x0129;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Boolean f(kotlin.reflect.jvm.internal.impl.types.e1 r15, dn.k r16, dn.k r17) {
        /*
            r14 = this;
            r7 = r16
            r8 = r17
            dn.p r9 = r15.j()
            boolean r0 = r9.o0(r7)
            r10 = 0
            if (r0 != 0) goto L_0x014d
            boolean r0 = r9.o0(r8)
            if (r0 == 0) goto L_0x0017
            goto L_0x014d
        L_0x0017:
            boolean r0 = r9.l(r7)
            r11 = 1
            if (r0 == 0) goto L_0x0038
            boolean r0 = r9.l(r8)
            if (r0 == 0) goto L_0x0038
            kotlin.reflect.jvm.internal.impl.types.f r0 = f43027a
            boolean r0 = r0.p(r9, r7, r8)
            if (r0 != 0) goto L_0x0032
            boolean r0 = r15.n()
            if (r0 == 0) goto L_0x0033
        L_0x0032:
            r10 = 1
        L_0x0033:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            return r0
        L_0x0038:
            boolean r0 = r9.y0(r7)
            if (r0 != 0) goto L_0x0143
            boolean r0 = r9.y0(r8)
            if (r0 == 0) goto L_0x0046
            goto L_0x0143
        L_0x0046:
            dn.e r0 = r9.r(r8)
            if (r0 == 0) goto L_0x0052
            dn.k r0 = r9.p0(r0)
            if (r0 != 0) goto L_0x0053
        L_0x0052:
            r0 = r8
        L_0x0053:
            dn.d r0 = r9.d(r0)
            r12 = 0
            if (r0 == 0) goto L_0x005f
            dn.i r1 = r9.p(r0)
            goto L_0x0060
        L_0x005f:
            r1 = r12
        L_0x0060:
            if (r0 == 0) goto L_0x00b2
            if (r1 == 0) goto L_0x00b2
            boolean r2 = r9.y(r8)
            if (r2 == 0) goto L_0x0071
            dn.i r1 = r9.N(r1, r11)
        L_0x006e:
            r13 = r15
            r3 = r1
            goto L_0x007c
        L_0x0071:
            boolean r2 = r9.u0(r8)
            if (r2 == 0) goto L_0x006e
            dn.i r1 = r9.D(r1)
            goto L_0x006e
        L_0x007c:
            kotlin.reflect.jvm.internal.impl.types.e1$b r0 = r15.g(r7, r0)
            int[] r1 = kotlin.reflect.jvm.internal.impl.types.f.a.f43030b
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 == r11) goto L_0x00a0
            r1 = 2
            if (r0 == r1) goto L_0x008e
            goto L_0x00b3
        L_0x008e:
            kotlin.reflect.jvm.internal.impl.types.f r0 = f43027a
            r4 = 0
            r5 = 8
            r6 = 0
            r1 = r15
            r2 = r16
            boolean r0 = t(r0, r1, r2, r3, r4, r5, r6)
            if (r0 == 0) goto L_0x00b3
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L_0x00a0:
            kotlin.reflect.jvm.internal.impl.types.f r0 = f43027a
            r4 = 0
            r5 = 8
            r6 = 0
            r1 = r15
            r2 = r16
            boolean r0 = t(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L_0x00b2:
            r13 = r15
        L_0x00b3:
            dn.n r0 = r9.c(r8)
            boolean r1 = r9.J(r0)
            if (r1 == 0) goto L_0x00f5
            r9.y(r8)
            java.util.Collection r0 = r9.w(r0)
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L_0x00d0
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x00d0
        L_0x00ce:
            r10 = 1
            goto L_0x00f0
        L_0x00d0:
            java.util.Iterator r8 = r0.iterator()
        L_0x00d4:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x00ce
            java.lang.Object r0 = r8.next()
            r3 = r0
            dn.i r3 = (dn.i) r3
            kotlin.reflect.jvm.internal.impl.types.f r0 = f43027a
            r4 = 0
            r5 = 8
            r6 = 0
            r1 = r15
            r2 = r16
            boolean r0 = t(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L_0x00d4
        L_0x00f0:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            return r0
        L_0x00f5:
            dn.n r0 = r9.c(r7)
            boolean r1 = r7 instanceof dn.d
            if (r1 != 0) goto L_0x0129
            boolean r1 = r9.J(r0)
            if (r1 == 0) goto L_0x0142
            java.util.Collection r0 = r9.w(r0)
            boolean r1 = r0 instanceof java.util.Collection
            if (r1 == 0) goto L_0x0113
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0113
        L_0x0111:
            r10 = 1
            goto L_0x0127
        L_0x0113:
            java.util.Iterator r0 = r0.iterator()
        L_0x0117:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0111
            java.lang.Object r1 = r0.next()
            dn.i r1 = (dn.i) r1
            boolean r1 = r1 instanceof dn.d
            if (r1 != 0) goto L_0x0117
        L_0x0127:
            if (r10 == 0) goto L_0x0142
        L_0x0129:
            kotlin.reflect.jvm.internal.impl.types.f r0 = f43027a
            dn.p r1 = r15.j()
            dn.o r0 = r0.m(r1, r8, r7)
            if (r0 == 0) goto L_0x0142
            dn.n r1 = r9.c(r8)
            boolean r0 = r9.v0(r0, r1)
            if (r0 == 0) goto L_0x0142
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L_0x0142:
            return r12
        L_0x0143:
            r13 = r15
            boolean r0 = r15.n()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L_0x014d:
            r13 = r15
            boolean r0 = r15.m()
            if (r0 == 0) goto L_0x0157
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L_0x0157:
            boolean r0 = r9.y(r7)
            if (r0 == 0) goto L_0x0166
            boolean r0 = r9.y(r8)
            if (r0 != 0) goto L_0x0166
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        L_0x0166:
            kotlin.reflect.jvm.internal.impl.types.d r0 = kotlin.reflect.jvm.internal.impl.types.d.f42978a
            dn.k r1 = r9.b(r7, r10)
            dn.k r2 = r9.b(r8, r10)
            boolean r0 = r0.b(r9, r1, r2)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.f.f(kotlin.reflect.jvm.internal.impl.types.e1, dn.k, dn.k):java.lang.Boolean");
    }

    private final List<k> g(e1 e1Var, k kVar, n nVar) {
        e1.c cVar;
        p j10 = e1Var.j();
        List<k> D0 = j10.D0(kVar, nVar);
        if (D0 != null) {
            return D0;
        }
        if (!j10.M(nVar) && j10.k(kVar)) {
            return r.j();
        }
        if (!j10.B(nVar)) {
            jn.f fVar = new jn.f();
            e1Var.k();
            ArrayDeque<k> h10 = e1Var.h();
            Set<k> i10 = e1Var.i();
            h10.push(kVar);
            while (!h10.isEmpty()) {
                if (i10.size() <= 1000) {
                    k pop = h10.pop();
                    if (i10.add(pop)) {
                        k x10 = j10.x(pop, dn.b.FOR_SUBTYPING);
                        if (x10 == null) {
                            x10 = pop;
                        }
                        if (j10.A(j10.c(x10), nVar)) {
                            fVar.add(x10);
                            cVar = e1.c.C0794c.f42998a;
                        } else if (j10.u(x10) == 0) {
                            cVar = e1.c.b.f42997a;
                        } else {
                            cVar = e1Var.j().B0(x10);
                        }
                        if (!(!Intrinsics.a(cVar, e1.c.C0794c.f42998a))) {
                            cVar = null;
                        }
                        if (cVar != null) {
                            p j11 = e1Var.j();
                            for (i a10 : j11.w(j11.c(pop))) {
                                h10.add(cVar.a(e1Var, a10));
                            }
                        }
                    }
                } else {
                    throw new IllegalStateException(("Too many supertypes for type: " + kVar + ". Supertypes = " + z.r0(i10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
                }
            }
            e1Var.e();
            return fVar;
        } else if (!j10.A(j10.c(kVar), nVar)) {
            return r.j();
        } else {
            k x11 = j10.x(kVar, dn.b.FOR_SUBTYPING);
            if (x11 != null) {
                kVar = x11;
            }
            return q.e(kVar);
        }
    }

    private final List<k> h(e1 e1Var, k kVar, n nVar) {
        return w(e1Var, g(e1Var, kVar, nVar));
    }

    private final boolean i(e1 e1Var, i iVar, i iVar2, boolean z10) {
        p j10 = e1Var.j();
        i o10 = e1Var.o(e1Var.p(iVar));
        i o11 = e1Var.o(e1Var.p(iVar2));
        f fVar = f43027a;
        Boolean f10 = fVar.f(e1Var, j10.T(o10), j10.i0(o11));
        if (f10 != null) {
            boolean booleanValue = f10.booleanValue();
            e1Var.c(o10, o11, z10);
            return booleanValue;
        }
        Boolean c10 = e1Var.c(o10, o11, z10);
        if (c10 != null) {
            return c10.booleanValue();
        }
        return fVar.u(e1Var, j10.T(o10), j10.i0(o11));
    }

    private final o m(p pVar, i iVar, i iVar2) {
        i O;
        int u10 = pVar.u(iVar);
        int i10 = 0;
        while (true) {
            m mVar = null;
            if (i10 >= u10) {
                return null;
            }
            m z02 = pVar.z0(iVar, i10);
            boolean z10 = true;
            if (!pVar.I(z02)) {
                mVar = z02;
            }
            if (!(mVar == null || (O = pVar.O(mVar)) == null)) {
                if (!pVar.A0(pVar.e0(pVar.T(O))) || !pVar.A0(pVar.e0(pVar.T(iVar2)))) {
                    z10 = false;
                }
                if (!Intrinsics.a(O, iVar2) && (!z10 || !Intrinsics.a(pVar.Z(O), pVar.Z(iVar2)))) {
                    o m10 = m(pVar, O, iVar2);
                    if (m10 != null) {
                        return m10;
                    }
                }
            }
            i10++;
        }
        return pVar.h0(pVar.Z(iVar), i10);
    }

    private final boolean n(e1 e1Var, k kVar) {
        e1.c cVar;
        p j10 = e1Var.j();
        n c10 = j10.c(kVar);
        if (j10.M(c10)) {
            return j10.K(c10);
        }
        if (j10.K(j10.c(kVar))) {
            return true;
        }
        e1Var.k();
        ArrayDeque<k> h10 = e1Var.h();
        Set<k> i10 = e1Var.i();
        h10.push(kVar);
        while (!h10.isEmpty()) {
            if (i10.size() <= 1000) {
                k pop = h10.pop();
                if (i10.add(pop)) {
                    if (j10.k(pop)) {
                        cVar = e1.c.C0794c.f42998a;
                    } else {
                        cVar = e1.c.b.f42997a;
                    }
                    if (!(!Intrinsics.a(cVar, e1.c.C0794c.f42998a))) {
                        cVar = null;
                    }
                    if (cVar == null) {
                        continue;
                    } else {
                        p j11 = e1Var.j();
                        for (i a10 : j11.w(j11.c(pop))) {
                            k a11 = cVar.a(e1Var, a10);
                            if (j10.K(j10.c(a11))) {
                                e1Var.e();
                                return true;
                            }
                            h10.add(a11);
                        }
                        continue;
                    }
                }
            } else {
                throw new IllegalStateException(("Too many supertypes for type: " + kVar + ". Supertypes = " + z.r0(i10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
            }
        }
        e1Var.e();
        return false;
    }

    private final boolean o(p pVar, i iVar) {
        if (!pVar.k0(pVar.Z(iVar)) || pVar.F0(iVar) || pVar.u0(iVar) || pVar.o(iVar) || !Intrinsics.a(pVar.c(pVar.T(iVar)), pVar.c(pVar.i0(iVar)))) {
            return false;
        }
        return true;
    }

    private final boolean p(p pVar, k kVar, k kVar2) {
        k kVar3;
        k kVar4;
        e r10 = pVar.r(kVar);
        if (r10 == null || (kVar3 = pVar.p0(r10)) == null) {
            kVar3 = kVar;
        }
        e r11 = pVar.r(kVar2);
        if (r11 == null || (kVar4 = pVar.p0(r11)) == null) {
            kVar4 = kVar2;
        }
        if (pVar.c(kVar3) != pVar.c(kVar4)) {
            return false;
        }
        if (!pVar.u0(kVar) && pVar.u0(kVar2)) {
            return false;
        }
        if (!pVar.y(kVar) || pVar.y(kVar2)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean t(f fVar, e1 e1Var, i iVar, i iVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return fVar.s(e1Var, iVar, iVar2, z10);
    }

    private final boolean u(e1 e1Var, k kVar, k kVar2) {
        boolean z10;
        i O;
        e1 e1Var2 = e1Var;
        k kVar3 = kVar;
        k kVar4 = kVar2;
        p j10 = e1Var.j();
        if (f43028b) {
            if (!j10.a(kVar3) && !j10.J(j10.c(kVar3))) {
                boolean l10 = e1Var.l(kVar);
            }
            if (!j10.a(kVar4)) {
                boolean l11 = e1Var2.l(kVar4);
            }
        }
        if (!c.f42938a.d(e1Var2, kVar3, kVar4)) {
            return false;
        }
        f fVar = f43027a;
        Boolean a10 = fVar.a(e1Var2, j10.T(kVar3), j10.i0(kVar4));
        if (a10 != null) {
            boolean booleanValue = a10.booleanValue();
            e1.d(e1Var, kVar, kVar2, false, 4, (Object) null);
            return booleanValue;
        }
        n c10 = j10.c(kVar4);
        if ((j10.A(j10.c(kVar3), c10) && j10.X(c10) == 0) || j10.E0(j10.c(kVar4))) {
            return true;
        }
        List<k> l12 = fVar.l(e1Var2, kVar3, c10);
        int i10 = 10;
        ArrayList<k> arrayList = new ArrayList<>(s.u(l12, 10));
        for (k kVar5 : l12) {
            k f10 = j10.f(e1Var2.o(kVar5));
            if (f10 != null) {
                kVar5 = f10;
            }
            arrayList.add(kVar5);
        }
        int size = arrayList.size();
        if (size == 0) {
            return f43027a.n(e1Var2, kVar3);
        }
        if (size == 1) {
            return f43027a.q(e1Var2, j10.v((k) z.h0(arrayList)), kVar4);
        }
        dn.a aVar = new dn.a(j10.X(c10));
        int X = j10.X(c10);
        int i11 = 0;
        boolean z11 = false;
        while (i11 < X) {
            if (z11 || j10.t(j10.h0(c10, i11)) != u.OUT) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                ArrayList arrayList2 = new ArrayList(s.u(arrayList, i10));
                for (k kVar6 : arrayList) {
                    m i12 = j10.i(kVar6, i11);
                    if (i12 != null) {
                        if (j10.Q(i12) == u.INV) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            i12 = null;
                        }
                        if (!(i12 == null || (O = j10.O(i12)) == null)) {
                            arrayList2.add(O);
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + kVar6 + ", subType: " + kVar3 + ", superType: " + kVar4).toString());
                }
                aVar.add(j10.m0(j10.c0(arrayList2)));
            }
            i11++;
            i10 = 10;
        }
        if (z11 || !f43027a.q(e1Var2, aVar, kVar4)) {
            return e1Var2.q(new b(arrayList, e1Var2, j10, kVar4));
        }
        return true;
    }

    private final boolean v(p pVar, i iVar, i iVar2, n nVar) {
        dn.t tVar;
        o F;
        k f10 = pVar.f(iVar);
        if (!(f10 instanceof d)) {
            return false;
        }
        d dVar = (d) f10;
        if (pVar.n0(dVar) || !pVar.I(pVar.x0(pVar.t0(dVar))) || pVar.n(dVar) != dn.b.FOR_SUBTYPING) {
            return false;
        }
        n Z = pVar.Z(iVar2);
        if (Z instanceof dn.t) {
            tVar = (dn.t) Z;
        } else {
            tVar = null;
        }
        if (tVar == null || (F = pVar.F(tVar)) == null || !pVar.v0(F, nVar)) {
            return false;
        }
        return true;
    }

    private final List<k> w(e1 e1Var, List<? extends k> list) {
        boolean z10;
        p j10 = e1Var.j();
        if (list.size() < 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            boolean z11 = true;
            if (!it.hasNext()) {
                break;
            }
            T next = it.next();
            l v10 = j10.v((k) next);
            int g02 = j10.g0(v10);
            int i10 = 0;
            while (true) {
                if (i10 >= g02) {
                    break;
                }
                if (j10.s0(j10.O(j10.E(v10, i10))) == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    z11 = false;
                    break;
                }
                i10++;
            }
            if (z11) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        return list;
    }

    public final u j(@NotNull u uVar, @NotNull u uVar2) {
        u uVar3 = u.INV;
        if (uVar == uVar3) {
            return uVar2;
        }
        if (uVar2 == uVar3 || uVar == uVar2) {
            return uVar;
        }
        return null;
    }

    public final boolean k(@NotNull e1 e1Var, @NotNull i iVar, @NotNull i iVar2) {
        p j10 = e1Var.j();
        if (iVar == iVar2) {
            return true;
        }
        f fVar = f43027a;
        if (fVar.o(j10, iVar) && fVar.o(j10, iVar2)) {
            i o10 = e1Var.o(e1Var.p(iVar));
            i o11 = e1Var.o(e1Var.p(iVar2));
            k T = j10.T(o10);
            if (!j10.A(j10.Z(o10), j10.Z(o11))) {
                return false;
            }
            if (j10.u(T) == 0) {
                if (j10.Y(o10) || j10.Y(o11) || j10.y(T) == j10.y(j10.T(o11))) {
                    return true;
                }
                return false;
            }
        }
        if (!t(fVar, e1Var, iVar, iVar2, false, 8, (Object) null) || !t(fVar, e1Var, iVar2, iVar, false, 8, (Object) null)) {
            return false;
        }
        return true;
    }

    @NotNull
    public final List<k> l(@NotNull e1 e1Var, @NotNull k kVar, @NotNull n nVar) {
        e1.c cVar;
        p j10 = e1Var.j();
        if (j10.k(kVar)) {
            return f43027a.h(e1Var, kVar, nVar);
        }
        if (!j10.M(nVar) && !j10.l0(nVar)) {
            return f43027a.g(e1Var, kVar, nVar);
        }
        jn.f<k> fVar = new jn.f<>();
        e1Var.k();
        ArrayDeque<k> h10 = e1Var.h();
        Set<k> i10 = e1Var.i();
        h10.push(kVar);
        while (!h10.isEmpty()) {
            if (i10.size() <= 1000) {
                k pop = h10.pop();
                if (i10.add(pop)) {
                    if (j10.k(pop)) {
                        fVar.add(pop);
                        cVar = e1.c.C0794c.f42998a;
                    } else {
                        cVar = e1.c.b.f42997a;
                    }
                    if (!(!Intrinsics.a(cVar, e1.c.C0794c.f42998a))) {
                        cVar = null;
                    }
                    if (cVar != null) {
                        p j11 = e1Var.j();
                        for (i a10 : j11.w(j11.c(pop))) {
                            h10.add(cVar.a(e1Var, a10));
                        }
                    }
                }
            } else {
                throw new IllegalStateException(("Too many supertypes for type: " + kVar + ". Supertypes = " + z.r0(i10, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)).toString());
            }
        }
        e1Var.e();
        ArrayList arrayList = new ArrayList();
        for (k h11 : fVar) {
            boolean unused = w.z(arrayList, f43027a.h(e1Var, h11, nVar));
        }
        return arrayList;
    }

    public final boolean q(@NotNull e1 e1Var, @NotNull l lVar, @NotNull k kVar) {
        boolean z10;
        boolean z11;
        e1 e1Var2 = e1Var;
        l lVar2 = lVar;
        k kVar2 = kVar;
        p j10 = e1Var.j();
        n c10 = j10.c(kVar2);
        int g02 = j10.g0(lVar2);
        int X = j10.X(c10);
        if (g02 != X || g02 != j10.u(kVar2)) {
            return false;
        }
        for (int i10 = 0; i10 < X; i10++) {
            m z02 = j10.z0(kVar2, i10);
            if (!j10.I(z02)) {
                i O = j10.O(z02);
                m E = j10.E(lVar2, i10);
                j10.Q(E);
                u uVar = u.INV;
                i O2 = j10.O(E);
                f fVar = f43027a;
                u j11 = fVar.j(j10.t(j10.h0(c10, i10)), j10.Q(z02));
                if (j11 == null) {
                    return e1Var.m();
                }
                if (j11 != uVar || (!fVar.v(j10, O2, O, c10) && !fVar.v(j10, O, O2, c10))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    continue;
                } else if (e1Var.f42992g <= 100) {
                    e1Var2.f42992g = e1Var.f42992g + 1;
                    int i11 = a.f43029a[j11.ordinal()];
                    if (i11 == 1) {
                        z11 = fVar.k(e1Var2, O2, O);
                    } else if (i11 == 2) {
                        z11 = t(fVar, e1Var, O2, O, false, 8, (Object) null);
                    } else if (i11 == 3) {
                        z11 = t(fVar, e1Var, O, O2, false, 8, (Object) null);
                    } else {
                        throw new r();
                    }
                    e1Var2.f42992g = e1Var.f42992g - 1;
                    if (!z11) {
                        return false;
                    }
                } else {
                    throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + O2).toString());
                }
            }
        }
        return true;
    }

    public final boolean r(@NotNull e1 e1Var, @NotNull i iVar, @NotNull i iVar2) {
        return t(this, e1Var, iVar, iVar2, false, 8, (Object) null);
    }

    public final boolean s(@NotNull e1 e1Var, @NotNull i iVar, @NotNull i iVar2, boolean z10) {
        if (iVar == iVar2) {
            return true;
        }
        if (!e1Var.f(iVar, iVar2)) {
            return false;
        }
        return i(e1Var, iVar, iVar2, z10);
    }
}
