package kotlin.reflect.jvm.internal.impl.types;

import bn.i;
import bn.n;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.types.checker.h;
import kotlin.reflect.jvm.internal.impl.types.error.k;
import org.jetbrains.annotations.NotNull;
import pl.d1;
import pl.f1;
import sk.m;
import sk.q;

public abstract class g extends m {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i<b> f43046b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f43047c;

    private final class a implements f1 {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.types.checker.g f43048a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final m f43049b;

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.g$a$a  reason: collision with other inner class name */
        static final class C0795a extends t implements Function0<List<? extends g0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f43051l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ g f43052m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0795a(a aVar, g gVar) {
                super(0);
                this.f43051l = aVar;
                this.f43052m = gVar;
            }

            @NotNull
            public final List<g0> invoke() {
                return h.b(this.f43051l.f43048a, this.f43052m.i());
            }
        }

        public a(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            this.f43048a = gVar;
            this.f43049b = o.b(q.PUBLICATION, new C0795a(this, g.this));
        }

        private final List<g0> c() {
            return (List) this.f43049b.getValue();
        }

        @NotNull
        /* renamed from: d */
        public List<g0> i() {
            return c();
        }

        public boolean equals(Object obj) {
            return g.this.equals(obj);
        }

        @NotNull
        public List<f1> getParameters() {
            return g.this.getParameters();
        }

        public int hashCode() {
            return g.this.hashCode();
        }

        @NotNull
        public ml.h l() {
            return g.this.l();
        }

        @NotNull
        public f1 m(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            return g.this.m(gVar);
        }

        @NotNull
        public pl.h n() {
            return g.this.n();
        }

        public boolean o() {
            return g.this.o();
        }

        @NotNull
        public String toString() {
            return g.this.toString();
        }
    }

    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Collection<g0> f43053a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private List<? extends g0> f43054b = q.e(k.f43020a.l());

        public b(@NotNull Collection<? extends g0> collection) {
            this.f43053a = collection;
        }

        @NotNull
        public final Collection<g0> a() {
            return this.f43053a;
        }

        @NotNull
        public final List<g0> b() {
            return this.f43054b;
        }

        public final void c(@NotNull List<? extends g0> list) {
            this.f43054b = list;
        }
    }

    static final class c extends t implements Function0<b> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f43055l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(g gVar) {
            super(0);
            this.f43055l = gVar;
        }

        @NotNull
        /* renamed from: b */
        public final b invoke() {
            return new b(this.f43055l.g());
        }
    }

    static final class d extends t implements Function1<Boolean, b> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f43056l = new d();

        d() {
            super(1);
        }

        @NotNull
        public final b a(boolean z10) {
            return new b(q.e(k.f43020a.l()));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((Boolean) obj).booleanValue());
        }
    }

    static final class e extends t implements Function1<b, Unit> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ g f43057l;

        static final class a extends t implements Function1<f1, Iterable<? extends g0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ g f43058l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(g gVar) {
                super(1);
                this.f43058l = gVar;
            }

            @NotNull
            /* renamed from: a */
            public final Iterable<g0> invoke(@NotNull f1 f1Var) {
                return this.f43058l.f(f1Var, true);
            }
        }

        static final class b extends t implements Function1<g0, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ g f43059l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(g gVar) {
                super(1);
                this.f43059l = gVar;
            }

            public final void a(@NotNull g0 g0Var) {
                this.f43059l.s(g0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g0) obj);
                return Unit.f39065a;
            }
        }

        static final class c extends t implements Function1<f1, Iterable<? extends g0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ g f43060l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(g gVar) {
                super(1);
                this.f43060l = gVar;
            }

            @NotNull
            /* renamed from: a */
            public final Iterable<g0> invoke(@NotNull f1 f1Var) {
                return this.f43060l.f(f1Var, false);
            }
        }

        static final class d extends t implements Function1<g0, Unit> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ g f43061l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(g gVar) {
                super(1);
                this.f43061l = gVar;
            }

            public final void a(@NotNull g0 g0Var) {
                this.f43061l.t(g0Var);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((g0) obj);
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(g gVar) {
            super(1);
            this.f43057l = gVar;
        }

        public final void a(@NotNull b bVar) {
            Collection<g0> a10 = this.f43057l.p().a(this.f43057l, bVar.a(), new c(this.f43057l), new d(this.f43057l));
            List list = null;
            if (a10.isEmpty()) {
                g0 h10 = this.f43057l.h();
                if (h10 != null) {
                    a10 = q.e(h10);
                } else {
                    a10 = null;
                }
                if (a10 == null) {
                    a10 = r.j();
                }
            }
            if (this.f43057l.k()) {
                d1 p10 = this.f43057l.p();
                g gVar = this.f43057l;
                p10.a(gVar, a10, new a(gVar), new b(this.f43057l));
            }
            g gVar2 = this.f43057l;
            if (a10 instanceof List) {
                list = (List) a10;
            }
            if (list == null) {
                list = z.T0(a10);
            }
            bVar.c(gVar2.r(list));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((b) obj);
            return Unit.f39065a;
        }
    }

    public g(@NotNull n nVar) {
        this.f43046b = nVar.f(new c(this), d.f43056l, new e(this));
    }

    /* access modifiers changed from: private */
    public final Collection<g0> f(f1 f1Var, boolean z10) {
        g gVar;
        List C0;
        if (f1Var instanceof g) {
            gVar = (g) f1Var;
        } else {
            gVar = null;
        }
        if (gVar == null || (C0 = z.C0(((b) gVar.f43046b.invoke()).a(), gVar.j(z10))) == null) {
            return f1Var.i();
        }
        return C0;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Collection<g0> g();

    /* access modifiers changed from: protected */
    public g0 h() {
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Collection<g0> j(boolean z10) {
        return r.j();
    }

    /* access modifiers changed from: protected */
    public boolean k() {
        return this.f43047c;
    }

    @NotNull
    public f1 m(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return new a(gVar);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract d1 p();

    @NotNull
    /* renamed from: q */
    public List<g0> i() {
        return ((b) this.f43046b.invoke()).b();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<g0> r(@NotNull List<g0> list) {
        return list;
    }

    /* access modifiers changed from: protected */
    public void s(@NotNull g0 g0Var) {
    }

    /* access modifiers changed from: protected */
    public void t(@NotNull g0 g0Var) {
    }
}
