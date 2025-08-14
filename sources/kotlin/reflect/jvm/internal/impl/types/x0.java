package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.e1;
import pl.f1;
import pl.h;

public final class x0 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f43143e = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private final x0 f43144a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e1 f43145b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final List<j1> f43146c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<f1, j1> f43147d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final x0 a(x0 x0Var, @NotNull e1 e1Var, @NotNull List<? extends j1> list) {
            List<f1> parameters = e1Var.i().getParameters();
            ArrayList arrayList = new ArrayList(s.u(parameters, 10));
            for (f1 a10 : parameters) {
                arrayList.add(a10.a());
            }
            return new x0(x0Var, e1Var, list, n0.t(z.a1(arrayList, list)), (DefaultConstructorMarker) null);
        }
    }

    private x0(x0 x0Var, e1 e1Var, List<? extends j1> list, Map<f1, ? extends j1> map) {
        this.f43144a = x0Var;
        this.f43145b = e1Var;
        this.f43146c = list;
        this.f43147d = map;
    }

    public /* synthetic */ x0(x0 x0Var, e1 e1Var, List list, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(x0Var, e1Var, list, map);
    }

    @NotNull
    public final List<j1> a() {
        return this.f43146c;
    }

    @NotNull
    public final e1 b() {
        return this.f43145b;
    }

    public final j1 c(@NotNull f1 f1Var) {
        h n10 = f1Var.n();
        if (n10 instanceof f1) {
            return this.f43147d.get(n10);
        }
        return null;
    }

    public final boolean d(@NotNull e1 e1Var) {
        if (!Intrinsics.a(this.f43145b, e1Var)) {
            x0 x0Var = this.f43144a;
            return x0Var != null ? x0Var.d(e1Var) : false;
        }
    }
}
