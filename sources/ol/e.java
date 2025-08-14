package ol;

import bn.i;
import bn.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.l;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d;
import pl.h0;
import pl.l0;
import pl.m;
import rl.h;

public final class e implements ql.b {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final b f44311d = new b((DefaultConstructorMarker) null);

    /* renamed from: e  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f44312e = {n0.j(new e0(n0.b(e.class), "cloneable", "getCloneable()Lorg/jetbrains/kotlin/descriptors/impl/ClassDescriptorImpl;"))};
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final nm.c f44313f = k.f43920v;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final f f44314g;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final nm.b f44315h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final h0 f44316a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<h0, m> f44317b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final i f44318c;

    static final class a extends t implements Function1<h0, ml.b> {

        /* renamed from: l  reason: collision with root package name */
        public static final a f44319l = new a();

        a() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final ml.b invoke(@NotNull h0 h0Var) {
            List<l0> g02 = h0Var.A(e.f44313f).g0();
            ArrayList arrayList = new ArrayList();
            for (T next : g02) {
                if (next instanceof ml.b) {
                    arrayList.add(next);
                }
            }
            return (ml.b) z.h0(arrayList);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final nm.b a() {
            return e.f44315h;
        }
    }

    static final class c extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ e f44320l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ n f44321m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(e eVar, n nVar) {
            super(0);
            this.f44320l = eVar;
            this.f44321m = nVar;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            h hVar = new h((m) this.f44320l.f44317b.invoke(this.f44320l.f44316a), e.f44314g, pl.e0.ABSTRACT, pl.f.INTERFACE, q.e(this.f44320l.f44316a.l().i()), a1.f45488a, false, this.f44321m);
            hVar.I0(new a(this.f44321m, hVar), t0.e(), (d) null);
            return hVar;
        }
    }

    static {
        nm.d dVar = k.a.f43931d;
        f44314g = dVar.i();
        f44315h = nm.b.m(dVar.l());
    }

    public e(@NotNull n nVar, @NotNull h0 h0Var, @NotNull Function1<? super h0, ? extends m> function1) {
        this.f44316a = h0Var;
        this.f44317b = function1;
        this.f44318c = nVar.c(new c(this, nVar));
    }

    private final h i() {
        return (h) bn.m.a(this.f44318c, this, f44312e[0]);
    }

    public pl.e a(@NotNull nm.b bVar) {
        if (Intrinsics.a(bVar, f44315h)) {
            return i();
        }
        return null;
    }

    public boolean b(@NotNull nm.c cVar, @NotNull f fVar) {
        return Intrinsics.a(fVar, f44314g) && Intrinsics.a(cVar, f44313f);
    }

    @NotNull
    public Collection<pl.e> c(@NotNull nm.c cVar) {
        if (Intrinsics.a(cVar, f44313f)) {
            return s0.d(i());
        }
        return t0.e();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(n nVar, h0 h0Var, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(nVar, h0Var, (i10 & 4) != 0 ? a.f44319l : function1);
    }
}
