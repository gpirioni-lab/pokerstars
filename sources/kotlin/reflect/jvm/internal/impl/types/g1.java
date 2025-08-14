package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pl.f1;

public abstract class g1 extends m1 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f43063c = new a((DefaultConstructorMarker) null);

    public static final class a {

        /* renamed from: kotlin.reflect.jvm.internal.impl.types.g1$a$a  reason: collision with other inner class name */
        public static final class C0796a extends g1 {

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ Map<f1, j1> f43064d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ boolean f43065e;

            C0796a(Map<f1, ? extends j1> map, boolean z10) {
                this.f43064d = map;
                this.f43065e = z10;
            }

            public boolean a() {
                return this.f43065e;
            }

            public boolean f() {
                return this.f43064d.isEmpty();
            }

            public j1 k(@NotNull f1 f1Var) {
                return this.f43064d.get(f1Var);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ g1 e(a aVar, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.d(map, z10);
        }

        @NotNull
        public final m1 a(@NotNull g0 g0Var) {
            return b(g0Var.K0(), g0Var.I0());
        }

        @NotNull
        public final m1 b(@NotNull f1 f1Var, @NotNull List<? extends j1> list) {
            List<f1> parameters = f1Var.getParameters();
            f1 f1Var2 = (f1) z.v0(parameters);
            boolean z10 = true;
            if (f1Var2 == null || !f1Var2.O()) {
                z10 = false;
            }
            if (!z10) {
                return new e0(parameters, list);
            }
            List<f1> parameters2 = f1Var.getParameters();
            ArrayList arrayList = new ArrayList(s.u(parameters2, 10));
            for (f1 i10 : parameters2) {
                arrayList.add(i10.i());
            }
            return e(this, n0.t(z.a1(arrayList, list)), false, 2, (Object) null);
        }

        @NotNull
        public final g1 c(@NotNull Map<f1, ? extends j1> map) {
            return e(this, map, false, 2, (Object) null);
        }

        @NotNull
        public final g1 d(@NotNull Map<f1, ? extends j1> map, boolean z10) {
            return new C0796a(map, z10);
        }
    }

    @NotNull
    public static final m1 i(@NotNull f1 f1Var, @NotNull List<? extends j1> list) {
        return f43063c.b(f1Var, list);
    }

    @NotNull
    public static final g1 j(@NotNull Map<f1, ? extends j1> map) {
        return f43063c.c(map);
    }

    public j1 e(@NotNull g0 g0Var) {
        return k(g0Var.K0());
    }

    public abstract j1 k(@NotNull f1 f1Var);
}
