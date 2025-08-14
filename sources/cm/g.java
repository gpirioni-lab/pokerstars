package cm;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.d0;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.h0;
import kotlin.reflect.jvm.internal.impl.types.h1;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.i1;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.m1;
import kotlin.reflect.jvm.internal.impl.types.o0;
import kotlin.reflect.jvm.internal.impl.types.q1;
import kotlin.reflect.jvm.internal.impl.types.x;
import ml.h;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import sk.y;
import tm.c;

public final class g extends m1 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f41485e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final a f41486f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final a f41487g;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final f f41488c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i1 f41489d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static final class b extends t implements Function1<kotlin.reflect.jvm.internal.impl.types.checker.g, o0> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f41490l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f41491m;

        /* renamed from: n  reason: collision with root package name */
        final /* synthetic */ o0 f41492n;

        /* renamed from: o  reason: collision with root package name */
        final /* synthetic */ a f41493o;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(e eVar, g gVar, o0 o0Var, a aVar) {
            super(1);
            this.f41490l = eVar;
            this.f41491m = gVar;
            this.f41492n = o0Var;
            this.f41493o = aVar;
        }

        /* renamed from: a */
        public final o0 invoke(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            nm.b k10;
            e b10;
            e eVar = this.f41490l;
            if (!(eVar instanceof e)) {
                eVar = null;
            }
            if (eVar == null || (k10 = c.k(eVar)) == null || (b10 = gVar.b(k10)) == null || Intrinsics.a(b10, this.f41490l)) {
                return null;
            }
            return (o0) this.f41491m.j(this.f41492n, b10, this.f41493o).c();
        }
    }

    static {
        q1 q1Var = q1.COMMON;
        f41486f = b.b(q1Var, false, true, (f1) null, 5, (Object) null).l(c.FLEXIBLE_LOWER_BOUND);
        f41487g = b.b(q1Var, false, true, (f1) null, 5, (Object) null).l(c.FLEXIBLE_UPPER_BOUND);
    }

    public g(i1 i1Var) {
        f fVar = new f();
        this.f41488c = fVar;
        this.f41489d = i1Var == null ? new i1(fVar, (h1) null, 2, (DefaultConstructorMarker) null) : i1Var;
    }

    /* access modifiers changed from: private */
    public final Pair<o0, Boolean> j(o0 o0Var, e eVar, a aVar) {
        o0 o0Var2 = o0Var;
        e eVar2 = eVar;
        a aVar2 = aVar;
        if (o0Var.K0().getParameters().isEmpty()) {
            return y.a(o0Var2, Boolean.FALSE);
        }
        if (h.c0(o0Var)) {
            j1 j1Var = o0Var.I0().get(0);
            return y.a(h0.j(o0Var.J0(), o0Var.K0(), q.e(new l1(j1Var.b(), k(j1Var.getType(), aVar2))), o0Var.L0(), (kotlin.reflect.jvm.internal.impl.types.checker.g) null, 16, (Object) null), Boolean.FALSE);
        } else if (i0.a(o0Var)) {
            return y.a(k.d(j.ERROR_RAW_TYPE, o0Var.K0().toString()), Boolean.FALSE);
        } else {
            kotlin.reflect.jvm.internal.impl.resolve.scopes.h p02 = eVar2.p0(this);
            b1 J0 = o0Var.J0();
            kotlin.reflect.jvm.internal.impl.types.f1 i10 = eVar.i();
            List<f1> parameters = eVar.i().getParameters();
            ArrayList arrayList = new ArrayList(s.u(parameters, 10));
            for (f1 b10 : parameters) {
                arrayList.add(x.b(this.f41488c, b10, aVar, this.f41489d, (g0) null, 8, (Object) null));
            }
            return y.a(h0.l(J0, i10, arrayList, o0Var.L0(), p02, new b(eVar2, this, o0Var2, aVar2)), Boolean.TRUE);
        }
    }

    private final g0 k(g0 g0Var, a aVar) {
        pl.h n10 = g0Var.K0().n();
        if (n10 instanceof f1) {
            return k(this.f41489d.c((f1) n10, aVar.j(true)), aVar);
        }
        if (n10 instanceof e) {
            pl.h n11 = d0.d(g0Var).K0().n();
            if (n11 instanceof e) {
                Pair<o0, Boolean> j10 = j(d0.c(g0Var), (e) n10, f41486f);
                o0 a10 = j10.a();
                boolean booleanValue = j10.b().booleanValue();
                Pair<o0, Boolean> j11 = j(d0.d(g0Var), (e) n11, f41487g);
                o0 a11 = j11.a();
                boolean booleanValue2 = j11.b().booleanValue();
                if (booleanValue || booleanValue2) {
                    return new h(a10, a11);
                }
                return h0.d(a10, a11);
            }
            throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + n11 + "\" while for lower it's \"" + n10 + '\"').toString());
        }
        throw new IllegalStateException(("Unexpected declaration kind: " + n10).toString());
    }

    static /* synthetic */ g0 l(g gVar, g0 g0Var, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = new a(q1.COMMON, (c) null, false, false, (Set) null, (o0) null, 62, (DefaultConstructorMarker) null);
        }
        return gVar.k(g0Var, aVar);
    }

    public boolean f() {
        return false;
    }

    @NotNull
    /* renamed from: m */
    public l1 e(@NotNull g0 g0Var) {
        return new l1(l(this, g0Var, (a) null, 2, (Object) null));
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(i1 i1Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : i1Var);
    }
}
