package kotlin.reflect.jvm.internal.impl.types;

import bn.f;
import bn.g;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.error.h;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g1;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import sk.m;
import sk.r;
import sk.y;

public final class i1 {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final a f43082f = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final x f43083a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h1 f43084b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f43085c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f43086d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final g<b, g0> f43087e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final g0 a(@NotNull g0 g0Var, @NotNull o1 o1Var, Set<? extends f1> set, boolean z10) {
            u1 u1Var;
            boolean z11;
            boolean z12;
            g0 type;
            boolean z13;
            boolean z14;
            g0 type2;
            boolean z15;
            boolean z16;
            g0 type3;
            Set<? extends f1> set2 = set;
            u1 N0 = g0Var.N0();
            if (N0 instanceof a0) {
                a0 a0Var = (a0) N0;
                o0 S0 = a0Var.S0();
                if (!S0.K0().getParameters().isEmpty() && S0.K0().n() != null) {
                    List<f1> parameters = S0.K0().getParameters();
                    ArrayList arrayList = new ArrayList(s.u(parameters, 10));
                    for (f1 f1Var : parameters) {
                        j1 j1Var = (j1) z.k0(g0Var.I0(), f1Var.getIndex());
                        if (z10) {
                            if (j1Var == null || (type3 = j1Var.getType()) == null || en.a.e(type3)) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            if (z16) {
                                arrayList.add(j1Var);
                            }
                        }
                        if (set2 == null || !set2.contains(f1Var)) {
                            z15 = false;
                        } else {
                            z15 = true;
                        }
                        if (j1Var == null || z15 || o1Var.j().e(j1Var.getType()) == null) {
                            j1Var = new StarProjectionImpl(f1Var);
                            arrayList.add(j1Var);
                        } else {
                            arrayList.add(j1Var);
                        }
                    }
                    S0 = n1.f(S0, arrayList, (b1) null, 2, (Object) null);
                }
                o0 T0 = a0Var.T0();
                if (!T0.K0().getParameters().isEmpty() && T0.K0().n() != null) {
                    List<f1> parameters2 = T0.K0().getParameters();
                    ArrayList arrayList2 = new ArrayList(s.u(parameters2, 10));
                    for (f1 f1Var2 : parameters2) {
                        j1 j1Var2 = (j1) z.k0(g0Var.I0(), f1Var2.getIndex());
                        if (z10) {
                            if (j1Var2 == null || (type2 = j1Var2.getType()) == null || en.a.e(type2)) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (z14) {
                                arrayList2.add(j1Var2);
                            }
                        }
                        if (set2 == null || !set2.contains(f1Var2)) {
                            z13 = false;
                        } else {
                            z13 = true;
                        }
                        if (j1Var2 == null || z13 || o1Var.j().e(j1Var2.getType()) == null) {
                            j1Var2 = new StarProjectionImpl(f1Var2);
                            arrayList2.add(j1Var2);
                        } else {
                            arrayList2.add(j1Var2);
                        }
                    }
                    T0 = n1.f(T0, arrayList2, (b1) null, 2, (Object) null);
                }
                u1Var = h0.d(S0, T0);
            } else if (N0 instanceof o0) {
                o0 o0Var = (o0) N0;
                if (o0Var.K0().getParameters().isEmpty() || o0Var.K0().n() == null) {
                    u1Var = o0Var;
                } else {
                    List<f1> parameters3 = o0Var.K0().getParameters();
                    ArrayList arrayList3 = new ArrayList(s.u(parameters3, 10));
                    for (f1 f1Var3 : parameters3) {
                        j1 j1Var3 = (j1) z.k0(g0Var.I0(), f1Var3.getIndex());
                        if (z10) {
                            if (j1Var3 == null || (type = j1Var3.getType()) == null || en.a.e(type)) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            if (z12) {
                                arrayList3.add(j1Var3);
                            }
                        }
                        if (set2 == null || !set2.contains(f1Var3)) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (j1Var3 == null || z11 || o1Var.j().e(j1Var3.getType()) == null) {
                            j1Var3 = new StarProjectionImpl(f1Var3);
                            arrayList3.add(j1Var3);
                        } else {
                            arrayList3.add(j1Var3);
                        }
                    }
                    u1Var = n1.f(o0Var, arrayList3, (b1) null, 2, (Object) null);
                }
            } else {
                throw new r();
            }
            return o1Var.n(t1.b(u1Var, N0), v1.OUT_VARIANCE);
        }
    }

    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final f1 f43088a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final y f43089b;

        public b(@NotNull f1 f1Var, @NotNull y yVar) {
            this.f43088a = f1Var;
            this.f43089b = yVar;
        }

        @NotNull
        public final y a() {
            return this.f43089b;
        }

        @NotNull
        public final f1 b() {
            return this.f43088a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!Intrinsics.a(bVar.f43088a, this.f43088a) || !Intrinsics.a(bVar.f43089b, this.f43089b)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            int hashCode = this.f43088a.hashCode();
            return hashCode + (hashCode * 31) + this.f43089b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f43088a + ", typeAttr=" + this.f43089b + ')';
        }
    }

    static final class c extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i1 f43090l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(i1 i1Var) {
            super(0);
            this.f43090l = i1Var;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            return k.d(j.CANNOT_COMPUTE_ERASED_BOUND, this.f43090l.toString());
        }
    }

    static final class d extends t implements Function1<b, g0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ i1 f43091l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(i1 i1Var) {
            super(1);
            this.f43091l = i1Var;
        }

        /* renamed from: a */
        public final g0 invoke(b bVar) {
            return this.f43091l.d(bVar.b(), bVar.a());
        }
    }

    public i1(@NotNull x xVar, @NotNull h1 h1Var) {
        this.f43083a = xVar;
        this.f43084b = h1Var;
        f fVar = new f("Type parameter upper bound erasure results");
        this.f43085c = fVar;
        this.f43086d = o.a(new c(this));
        this.f43087e = fVar.i(new d(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = en.a.y(r1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final kotlin.reflect.jvm.internal.impl.types.g0 b(kotlin.reflect.jvm.internal.impl.types.y r1) {
        /*
            r0 = this;
            kotlin.reflect.jvm.internal.impl.types.o0 r1 = r1.a()
            if (r1 == 0) goto L_0x000c
            kotlin.reflect.jvm.internal.impl.types.g0 r1 = en.a.y(r1)
            if (r1 != 0) goto L_0x0010
        L_0x000c:
            kotlin.reflect.jvm.internal.impl.types.error.h r1 = r0.e()
        L_0x0010:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.i1.b(kotlin.reflect.jvm.internal.impl.types.y):kotlin.reflect.jvm.internal.impl.types.g0");
    }

    /* access modifiers changed from: private */
    public final g0 d(f1 f1Var, y yVar) {
        j1 j1Var;
        Set<f1> c10 = yVar.c();
        if (c10 != null && c10.contains(f1Var.a())) {
            return b(yVar);
        }
        Set<f1> g10 = en.a.g(f1Var.n(), c10);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(g10, 10)), 16));
        for (f1 f1Var2 : g10) {
            if (c10 == null || !c10.contains(f1Var2)) {
                j1Var = this.f43083a.a(f1Var2, yVar, this, c(f1Var2, yVar.d(f1Var)));
            } else {
                j1Var = r1.t(f1Var2, yVar);
            }
            Pair a10 = y.a(f1Var2.i(), j1Var);
            linkedHashMap.put(a10.c(), a10.d());
        }
        boolean z10 = false;
        Set<g0> f10 = f(o1.g(g1.a.e(g1.f43063c, linkedHashMap, false, 2, (Object) null)), f1Var.getUpperBounds(), yVar);
        if (!(!f10.isEmpty())) {
            return b(yVar);
        }
        if (!this.f43084b.a()) {
            if (f10.size() == 1) {
                z10 = true;
            }
            if (z10) {
                return (g0) z.G0(f10);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds".toString());
        }
        List<g0> T0 = z.T0(f10);
        ArrayList arrayList = new ArrayList(s.u(T0, 10));
        for (g0 N0 : T0) {
            arrayList.add(N0.N0());
        }
        return kotlin.reflect.jvm.internal.impl.types.checker.d.a(arrayList);
    }

    private final h e() {
        return (h) this.f43086d.getValue();
    }

    private final Set<g0> f(o1 o1Var, List<? extends g0> list, y yVar) {
        Set b10 = s0.b();
        for (g0 g0Var : list) {
            pl.h n10 = g0Var.K0().n();
            if (n10 instanceof e) {
                b10.add(f43082f.a(g0Var, o1Var, yVar.c(), this.f43084b.b()));
            } else if (n10 instanceof f1) {
                Set<f1> c10 = yVar.c();
                boolean z10 = true;
                if (c10 == null || !c10.contains(n10)) {
                    z10 = false;
                }
                if (z10) {
                    b10.add(b(yVar));
                } else {
                    b10.addAll(f(o1Var, ((f1) n10).getUpperBounds(), yVar));
                }
            }
            if (!this.f43084b.a()) {
                break;
            }
        }
        return s0.a(b10);
    }

    @NotNull
    public final g0 c(@NotNull f1 f1Var, @NotNull y yVar) {
        return this.f43087e.invoke(new b(f1Var, yVar));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(x xVar, h1 h1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(xVar, (i10 & 2) != 0 ? new h1(false, false) : h1Var);
    }
}
