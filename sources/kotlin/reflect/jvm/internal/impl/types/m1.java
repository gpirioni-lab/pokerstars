package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import org.jetbrains.annotations.NotNull;

public abstract class m1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f43106a = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final m1 f43107b = new a();

    public static final class a extends m1 {
        a() {
        }

        public /* bridge */ /* synthetic */ j1 e(g0 g0Var) {
            return (j1) i(g0Var);
        }

        public boolean f() {
            return true;
        }

        public Void i(@NotNull g0 g0Var) {
            return null;
        }

        @NotNull
        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class c extends m1 {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ m1 f43108c;

        c(m1 m1Var) {
            this.f43108c = m1Var;
        }

        public boolean a() {
            return false;
        }

        public boolean b() {
            return false;
        }

        @NotNull
        public g d(@NotNull g gVar) {
            return this.f43108c.d(gVar);
        }

        public j1 e(@NotNull g0 g0Var) {
            return this.f43108c.e(g0Var);
        }

        public boolean f() {
            return this.f43108c.f();
        }

        @NotNull
        public g0 g(@NotNull g0 g0Var, @NotNull v1 v1Var) {
            return this.f43108c.g(g0Var, v1Var);
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    @NotNull
    public final o1 c() {
        return o1.g(this);
    }

    @NotNull
    public g d(@NotNull g gVar) {
        return gVar;
    }

    public abstract j1 e(@NotNull g0 g0Var);

    public boolean f() {
        return false;
    }

    @NotNull
    public g0 g(@NotNull g0 g0Var, @NotNull v1 v1Var) {
        return g0Var;
    }

    @NotNull
    public final m1 h() {
        return new c(this);
    }
}
