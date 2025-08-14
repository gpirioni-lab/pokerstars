package rm;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.i0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.l1;
import kotlin.reflect.jvm.internal.impl.types.v1;
import ml.h;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.h0;
import pl.x;
import sk.r;
import tm.c;

public final class q extends g<b> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f46375b = new a((DefaultConstructorMarker) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g<?> a(@NotNull g0 g0Var) {
            if (i0.a(g0Var)) {
                return null;
            }
            g0 g0Var2 = g0Var;
            int i10 = 0;
            while (h.c0(g0Var2)) {
                g0Var2 = ((j1) z.H0(g0Var2.I0())).getType();
                i10++;
            }
            pl.h n10 = g0Var2.K0().n();
            if (n10 instanceof e) {
                nm.b k10 = c.k(n10);
                if (k10 == null) {
                    return new q((b) new b.a(g0Var));
                }
                return new q(k10, i10);
            } else if (n10 instanceof f1) {
                return new q(nm.b.m(k.a.f43927b.l()), 0);
            } else {
                return null;
            }
        }
    }

    public static abstract class b {

        public static final class a extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final g0 f46376a;

            public a(@NotNull g0 g0Var) {
                super((DefaultConstructorMarker) null);
                this.f46376a = g0Var;
            }

            @NotNull
            public final g0 a() {
                return this.f46376a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && Intrinsics.a(this.f46376a, ((a) obj).f46376a);
            }

            public int hashCode() {
                return this.f46376a.hashCode();
            }

            @NotNull
            public String toString() {
                return "LocalClass(type=" + this.f46376a + ')';
            }
        }

        /* renamed from: rm.q$b$b  reason: collision with other inner class name */
        public static final class C0859b extends b {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final f f46377a;

            public C0859b(@NotNull f fVar) {
                super((DefaultConstructorMarker) null);
                this.f46377a = fVar;
            }

            public final int a() {
                return this.f46377a.c();
            }

            @NotNull
            public final nm.b b() {
                return this.f46377a.d();
            }

            @NotNull
            public final f c() {
                return this.f46377a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0859b) && Intrinsics.a(this.f46377a, ((C0859b) obj).f46377a);
            }

            public int hashCode() {
                return this.f46377a.hashCode();
            }

            @NotNull
            public String toString() {
                return "NormalClass(value=" + this.f46377a + ')';
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public q(@NotNull b bVar) {
        super(bVar);
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        return kotlin.reflect.jvm.internal.impl.types.h0.g(b1.f42936b.h(), h0Var.l().E(), q.e(new l1(c(h0Var))));
    }

    @NotNull
    public final g0 c(@NotNull h0 h0Var) {
        b bVar = (b) b();
        if (bVar instanceof b.a) {
            return ((b.a) b()).a();
        }
        if (bVar instanceof b.C0859b) {
            f c10 = ((b.C0859b) b()).c();
            nm.b a10 = c10.a();
            int b10 = c10.b();
            e a11 = x.a(h0Var, a10);
            if (a11 == null) {
                return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.UNRESOLVED_KCLASS_CONSTANT_VALUE, a10.toString(), String.valueOf(b10));
            }
            g0 y10 = en.a.y(a11.n());
            for (int i10 = 0; i10 < b10; i10++) {
                y10 = h0Var.l().l(v1.INVARIANT, y10);
            }
            return y10;
        }
        throw new r();
    }

    public q(@NotNull f fVar) {
        this((b) new b.C0859b(fVar));
    }

    public q(@NotNull nm.b bVar, int i10) {
        this(new f(bVar, i10));
    }
}
