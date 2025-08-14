package xl;

import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import nm.c;
import org.jetbrains.annotations.NotNull;
import sk.m;

public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0 f46880a;

    /* renamed from: b  reason: collision with root package name */
    private final g0 f46881b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<c, g0> f46882c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f46883d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f46884e;

    static final class a extends t implements Function0<String[]> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ z f46885l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(z zVar) {
            super(0);
            this.f46885l = zVar;
        }

        @NotNull
        /* renamed from: b */
        public final String[] invoke() {
            z zVar = this.f46885l;
            List c10 = q.c();
            c10.add(zVar.a().getDescription());
            g0 b10 = zVar.b();
            if (b10 != null) {
                c10.add("under-migration:" + b10.getDescription());
            }
            for (Map.Entry next : zVar.c().entrySet()) {
                c10.add('@' + next.getKey() + ':' + ((g0) next.getValue()).getDescription());
            }
            return (String[]) q.a(c10).toArray(new String[0]);
        }
    }

    public z(@NotNull g0 g0Var, g0 g0Var2, @NotNull Map<c, ? extends g0> map) {
        this.f46880a = g0Var;
        this.f46881b = g0Var2;
        this.f46882c = map;
        this.f46883d = o.a(new a(this));
        g0 g0Var3 = g0.IGNORE;
        this.f46884e = g0Var == g0Var3 && g0Var2 == g0Var3 && map.isEmpty();
    }

    @NotNull
    public final g0 a() {
        return this.f46880a;
    }

    public final g0 b() {
        return this.f46881b;
    }

    @NotNull
    public final Map<c, g0> c() {
        return this.f46882c;
    }

    public final boolean d() {
        return this.f46884e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f46880a == zVar.f46880a && this.f46881b == zVar.f46881b && Intrinsics.a(this.f46882c, zVar.f46882c);
    }

    public int hashCode() {
        int hashCode = this.f46880a.hashCode() * 31;
        g0 g0Var = this.f46881b;
        return ((hashCode + (g0Var == null ? 0 : g0Var.hashCode())) * 31) + this.f46882c.hashCode();
    }

    @NotNull
    public String toString() {
        return "Jsr305Settings(globalLevel=" + this.f46880a + ", migrationLevel=" + this.f46881b + ", userDefinedLevelForSpecificAnnotation=" + this.f46882c + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(g0 g0Var, g0 g0Var2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, (i10 & 2) != 0 ? null : g0Var2, (i10 & 4) != 0 ? n0.i() : map);
    }
}
