package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;

public final class u extends m1 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f43132e = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final m1 f43133c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m1 f43134d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final m1 a(@NotNull m1 m1Var, @NotNull m1 m1Var2) {
            if (m1Var.f()) {
                return m1Var2;
            }
            if (m1Var2.f()) {
                return m1Var;
            }
            return new u(m1Var, m1Var2, (DefaultConstructorMarker) null);
        }
    }

    private u(m1 m1Var, m1 m1Var2) {
        this.f43133c = m1Var;
        this.f43134d = m1Var2;
    }

    public /* synthetic */ u(m1 m1Var, m1 m1Var2, DefaultConstructorMarker defaultConstructorMarker) {
        this(m1Var, m1Var2);
    }

    @NotNull
    public static final m1 i(@NotNull m1 m1Var, @NotNull m1 m1Var2) {
        return f43132e.a(m1Var, m1Var2);
    }

    public boolean a() {
        return this.f43133c.a() || this.f43134d.a();
    }

    public boolean b() {
        return this.f43133c.b() || this.f43134d.b();
    }

    @NotNull
    public g d(@NotNull g gVar) {
        return this.f43134d.d(this.f43133c.d(gVar));
    }

    public j1 e(@NotNull g0 g0Var) {
        j1 e10 = this.f43133c.e(g0Var);
        return e10 == null ? this.f43134d.e(g0Var) : e10;
    }

    public boolean f() {
        return false;
    }

    @NotNull
    public g0 g(@NotNull g0 g0Var, @NotNull v1 v1Var) {
        return this.f43134d.g(this.f43133c.g(g0Var, v1Var), v1Var);
    }
}
