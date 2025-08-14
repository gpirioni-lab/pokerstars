package kotlin.reflect.jvm.internal;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.k;
import kotlin.reflect.l;
import kotlin.reflect.p;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.b;
import pl.e;
import pl.j1;
import pl.r0;
import pl.x0;
import tm.c;

public final class s implements k {

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f43266f;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final KCallableImpl<?> f43267a;

    /* renamed from: b  reason: collision with root package name */
    private final int f43268b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final k.a f43269c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final z.a f43270d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final z.a f43271e = z.d(new a(this));

    static final class a extends t implements Function0<List<? extends Annotation>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s f43272l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(s sVar) {
            super(0);
            this.f43272l = sVar;
        }

        public final List<Annotation> invoke() {
            return g0.e(this.f43272l.m());
        }
    }

    static final class b extends t implements Function0<Type> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ s f43273l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(s sVar) {
            super(0);
            this.f43273l = sVar;
        }

        @NotNull
        public final Type invoke() {
            r0 j10 = this.f43273l.m();
            if (!(j10 instanceof x0) || !Intrinsics.a(g0.i(this.f43273l.k().A()), j10) || this.f43273l.k().A().getKind() != b.a.FAKE_OVERRIDE) {
                return this.f43273l.k().x().b().get(this.f43273l.getIndex());
            }
            Class<?> p10 = g0.p((e) this.f43273l.k().A().b());
            if (p10 != null) {
                return p10;
            }
            throw new x("Cannot determine receiver Java type of inherited declaration: " + j10);
        }
    }

    static {
        Class<s> cls = s.class;
        f43266f = new l[]{n0.j(new e0(n0.b(cls), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;")), n0.j(new e0(n0.b(cls), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public s(@NotNull KCallableImpl<?> kCallableImpl, int i10, @NotNull k.a aVar, @NotNull Function0<? extends r0> function0) {
        this.f43267a = kCallableImpl;
        this.f43268b = i10;
        this.f43269c = aVar;
        this.f43270d = z.d(function0);
    }

    /* access modifiers changed from: private */
    public final r0 m() {
        return (r0) this.f43270d.b(this, f43266f[0]);
    }

    public boolean b() {
        r0 m10 = m();
        return (m10 instanceof j1) && ((j1) m10).t0() != null;
    }

    public boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            return Intrinsics.a(this.f43267a, sVar.f43267a) && getIndex() == sVar.getIndex();
        }
    }

    public int getIndex() {
        return this.f43268b;
    }

    @NotNull
    public k.a getKind() {
        return this.f43269c;
    }

    public String getName() {
        j1 j1Var;
        r0 m10 = m();
        if (m10 instanceof j1) {
            j1Var = (j1) m10;
        } else {
            j1Var = null;
        }
        if (j1Var == null || j1Var.b().e0()) {
            return null;
        }
        f name = j1Var.getName();
        if (name.n()) {
            return null;
        }
        return name.c();
    }

    @NotNull
    public p getType() {
        return new u(m().getType(), new b(this));
    }

    public int hashCode() {
        return (this.f43267a.hashCode() * 31) + getIndex();
    }

    @NotNull
    public final KCallableImpl<?> k() {
        return this.f43267a;
    }

    public boolean o() {
        r0 m10 = m();
        j1 j1Var = m10 instanceof j1 ? (j1) m10 : null;
        if (j1Var != null) {
            return c.c(j1Var);
        }
        return false;
    }

    @NotNull
    public String toString() {
        return b0.f42597a.f(this);
    }
}
