package ml;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.b1;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.l;
import ml.k;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.h0;
import pl.k0;
import pl.x;
import sk.m;
import sk.q;
import wl.d;

public final class j {
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final b f43885k = new b((DefaultConstructorMarker) null);

    /* renamed from: l  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f43886l;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final k0 f43887a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f43888b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f43889c = new a(1);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a f43890d = new a(1);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final a f43891e = new a(1);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final a f43892f = new a(2);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final a f43893g = new a(3);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a f43894h = new a(1);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final a f43895i = new a(2);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final a f43896j = new a(3);

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final int f43897a;

        public a(int i10) {
            this.f43897a = i10;
        }

        @NotNull
        public final e a(@NotNull j jVar, @NotNull l<?> lVar) {
            return jVar.b(hn.a.a(lVar.getName()), this.f43897a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final g0 a(@NotNull h0 h0Var) {
            e a10 = x.a(h0Var, k.a.f43964t0);
            if (a10 == null) {
                return null;
            }
            return kotlin.reflect.jvm.internal.impl.types.h0.g(b1.f42936b.h(), a10, q.e(new StarProjectionImpl((f1) z.H0(a10.i().getParameters()))));
        }
    }

    static final class c extends t implements Function0<h> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h0 f43898l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(h0 h0Var) {
            super(0);
            this.f43898l = h0Var;
        }

        @NotNull
        /* renamed from: b */
        public final h invoke() {
            return this.f43898l.A(k.f43917s).m();
        }
    }

    static {
        Class<j> cls = j.class;
        f43886l = new l[]{n0.j(new e0(n0.b(cls), "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;"))};
    }

    public j(@NotNull h0 h0Var, @NotNull k0 k0Var) {
        this.f43887a = k0Var;
        this.f43888b = o.b(q.PUBLICATION, new c(h0Var));
    }

    /* access modifiers changed from: private */
    public final e b(String str, int i10) {
        e eVar;
        f m10 = f.m(str);
        pl.h e10 = d().e(m10, d.FROM_REFLECTION);
        if (e10 instanceof e) {
            eVar = (e) e10;
        } else {
            eVar = null;
        }
        if (eVar == null) {
            return this.f43887a.d(new nm.b(k.f43917s, m10), q.e(Integer.valueOf(i10)));
        }
        return eVar;
    }

    private final h d() {
        return (h) this.f43888b.getValue();
    }

    @NotNull
    public final e c() {
        return this.f43889c.a(this, f43886l[0]);
    }
}
