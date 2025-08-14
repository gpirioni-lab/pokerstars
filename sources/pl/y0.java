package pl;

import bn.i;
import bn.m;
import bn.n;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;

public final class y0<T extends h> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f45554e = new a((DefaultConstructorMarker) null);

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f45555f = {n0.j(new e0(n0.b(y0.class), "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;"))};
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f45556a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final Function1<g, T> f45557b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final g f45558c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final i f45559d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final <T extends h> y0<T> a(@NotNull e eVar, @NotNull n nVar, @NotNull g gVar, @NotNull Function1<? super g, ? extends T> function1) {
            return new y0(eVar, nVar, function1, gVar, (DefaultConstructorMarker) null);
        }
    }

    static final class b extends t implements Function0<T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y0<T> f45560l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ g f45561m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(y0<T> y0Var, g gVar) {
            super(0);
            this.f45560l = y0Var;
            this.f45561m = gVar;
        }

        @NotNull
        /* renamed from: b */
        public final T invoke() {
            return (h) this.f45560l.f45557b.invoke(this.f45561m);
        }
    }

    static final class c extends t implements Function0<T> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ y0<T> f45562l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(y0<T> y0Var) {
            super(0);
            this.f45562l = y0Var;
        }

        @NotNull
        /* renamed from: b */
        public final T invoke() {
            return (h) this.f45562l.f45557b.invoke(this.f45562l.f45558c);
        }
    }

    private y0(e eVar, n nVar, Function1<? super g, ? extends T> function1, g gVar) {
        this.f45556a = eVar;
        this.f45557b = function1;
        this.f45558c = gVar;
        this.f45559d = nVar.c(new c(this));
    }

    public /* synthetic */ y0(e eVar, n nVar, Function1 function1, g gVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar, nVar, function1, gVar);
    }

    private final T d() {
        return (h) m.a(this.f45559d, this, f45555f[0]);
    }

    @NotNull
    public final T c(@NotNull g gVar) {
        if (!gVar.d(tm.c.p(this.f45556a))) {
            return d();
        }
        if (!gVar.e(this.f45556a.i())) {
            return d();
        }
        return gVar.c(this.f45556a, new b(this, gVar));
    }
}
