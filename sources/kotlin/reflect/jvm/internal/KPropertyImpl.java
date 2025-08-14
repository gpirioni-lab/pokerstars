package kotlin.reflect.jvm.internal;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kl.e;
import kl.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.g;
import kotlin.reflect.h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.g;
import kotlin.reflect.jvm.internal.k;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.l;
import lm.a;
import org.jetbrains.annotations.NotNull;
import pl.t0;
import pl.u0;
import pl.v0;
import pl.w0;
import sk.m;
import sk.q;

public abstract class KPropertyImpl<V> extends KCallableImpl<V> implements l<V> {
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final b f42578l = new b((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private static final Object f42579m = new Object();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final o f42580f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f42581g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final String f42582h;

    /* renamed from: i  reason: collision with root package name */
    private final Object f42583i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final m<Field> f42584j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final z.a<u0> f42585k;

    public static abstract class a<PropertyType, ReturnType> extends KCallableImpl<ReturnType> implements g<ReturnType>, l.a<PropertyType> {
        public boolean C() {
            return E().C();
        }

        @NotNull
        public abstract t0 D();

        @NotNull
        public abstract KPropertyImpl<PropertyType> E();

        public boolean isExternal() {
            return D().isExternal();
        }

        public boolean isInfix() {
            return D().isInfix();
        }

        public boolean isInline() {
            return D().isInline();
        }

        public boolean isOperator() {
            return D().isOperator();
        }

        public boolean isSuspend() {
            return D().isSuspend();
        }

        @NotNull
        public o y() {
            return E().y();
        }

        public e<?> z() {
            return null;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static abstract class c<V> extends a<V, V> implements l.b<V> {

        /* renamed from: h  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f42586h = {n0.j(new e0(n0.b(c.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final z.a f42587f = z.d(new b(this));
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final m f42588g = o.b(q.PUBLICATION, new a(this));

        static final class a extends t implements Function0<e<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c<V> f42589l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c<? extends V> cVar) {
                super(0);
                this.f42589l = cVar;
            }

            @NotNull
            /* renamed from: b */
            public final e<?> invoke() {
                return t.a(this.f42589l, true);
            }
        }

        static final class b extends t implements Function0<v0> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c<V> f42590l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c<? extends V> cVar) {
                super(0);
                this.f42590l = cVar;
            }

            /* renamed from: b */
            public final v0 invoke() {
                v0 d10 = this.f42590l.E().A().d();
                return d10 == null ? pm.d.d(this.f42590l.E().A(), kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b()) : d10;
            }
        }

        @NotNull
        /* renamed from: F */
        public v0 D() {
            return (v0) this.f42587f.b(this, f42586h[0]);
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && Intrinsics.a(E(), ((c) obj).E());
        }

        @NotNull
        public String getName() {
            return "<get-" + E().getName() + '>';
        }

        public int hashCode() {
            return E().hashCode();
        }

        @NotNull
        public String toString() {
            return "getter of " + E();
        }

        @NotNull
        public e<?> x() {
            return (e) this.f42588g.getValue();
        }
    }

    public static abstract class d<V> extends a<V, Unit> implements h.a<V> {

        /* renamed from: h  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f42591h = {n0.j(new e0(n0.b(d.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;"))};
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final z.a f42592f = z.d(new b(this));
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final m f42593g = o.b(q.PUBLICATION, new a(this));

        static final class a extends t implements Function0<e<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ d<V> f42594l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(d<V> dVar) {
                super(0);
                this.f42594l = dVar;
            }

            @NotNull
            /* renamed from: b */
            public final e<?> invoke() {
                return t.a(this.f42594l, false);
            }
        }

        static final class b extends t implements Function0<w0> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ d<V> f42595l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(d<V> dVar) {
                super(0);
                this.f42595l = dVar;
            }

            /* renamed from: b */
            public final w0 invoke() {
                w0 g10 = this.f42595l.E().A().g();
                if (g10 != null) {
                    return g10;
                }
                u0 G = this.f42595l.E().A();
                g.a aVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W;
                return pm.d.e(G, aVar.b(), aVar.b());
            }
        }

        @NotNull
        /* renamed from: F */
        public w0 D() {
            return (w0) this.f42592f.b(this, f42591h[0]);
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && Intrinsics.a(E(), ((d) obj).E());
        }

        @NotNull
        public String getName() {
            return "<set-" + E().getName() + '>';
        }

        public int hashCode() {
            return E().hashCode();
        }

        @NotNull
        public String toString() {
            return "setter of " + E();
        }

        @NotNull
        public e<?> x() {
            return (e) this.f42593g.getValue();
        }
    }

    private KPropertyImpl(o oVar, String str, String str2, u0 u0Var, Object obj) {
        this.f42580f = oVar;
        this.f42581g = str;
        this.f42582h = str2;
        this.f42583i = obj;
        this.f42584j = o.b(q.PUBLICATION, new KPropertyImpl$_javaField$1(this));
        this.f42585k = z.c(u0Var, new KPropertyImpl$_descriptor$1(this));
    }

    public boolean C() {
        return !Intrinsics.a(this.f42583i, f.NO_RECEIVER);
    }

    /* access modifiers changed from: protected */
    public final Member D() {
        if (!A().z()) {
            return null;
        }
        k f10 = c0.f42612a.f(A());
        if (f10 instanceof k.c) {
            k.c cVar = (k.c) f10;
            if (cVar.f().z()) {
                a.c u10 = cVar.f().u();
                if (!u10.u() || !u10.t()) {
                    return null;
                }
                return y().v(cVar.d().getString(u10.s()), cVar.d().getString(u10.r()));
            }
        }
        return I();
    }

    public final Object E() {
        return i.a(this.f42583i, A());
    }

    /* access modifiers changed from: protected */
    public final Object F(Member member, Object obj, Object obj2) {
        Object obj3;
        boolean z10;
        boolean z11;
        AccessibleObject accessibleObject;
        try {
            Object obj4 = f42579m;
            if ((obj == obj4 || obj2 == obj4) && A().L() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            if (C()) {
                obj3 = E();
            } else {
                obj3 = obj;
            }
            if (obj3 != obj4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                obj3 = null;
            }
            if (!C()) {
                obj = obj2;
            }
            if (obj != obj4) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                obj = null;
            }
            if (member instanceof AccessibleObject) {
                accessibleObject = (AccessibleObject) member;
            } else {
                accessibleObject = null;
            }
            if (accessibleObject != null) {
                accessibleObject.setAccessible(jl.a.a(this));
            }
            if (member == null) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(obj3);
            }
            if (member instanceof Method) {
                int length = ((Method) member).getParameterTypes().length;
                if (length == 0) {
                    return ((Method) member).invoke((Object) null, new Object[0]);
                }
                if (length == 1) {
                    Method method = (Method) member;
                    Object[] objArr = new Object[1];
                    if (obj3 == null) {
                        obj3 = g0.g(((Method) member).getParameterTypes()[0]);
                    }
                    objArr[0] = obj3;
                    return method.invoke((Object) null, objArr);
                } else if (length == 2) {
                    Method method2 = (Method) member;
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = obj3;
                    if (obj == null) {
                        obj = g0.g(((Method) member).getParameterTypes()[1]);
                    }
                    objArr2[1] = obj;
                    return method2.invoke((Object) null, objArr2);
                } else {
                    throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
                }
            } else {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
        } catch (IllegalAccessException e10) {
            throw new il.b(e10);
        }
    }

    @NotNull
    /* renamed from: G */
    public u0 A() {
        return this.f42585k.invoke();
    }

    @NotNull
    public abstract c<V> H();

    public final Field I() {
        return this.f42584j.getValue();
    }

    @NotNull
    public final String J() {
        return this.f42582h;
    }

    public boolean equals(Object obj) {
        KPropertyImpl<?> d10 = g0.d(obj);
        if (d10 != null && Intrinsics.a(y(), d10.y()) && Intrinsics.a(getName(), d10.getName()) && Intrinsics.a(this.f42582h, d10.f42582h) && Intrinsics.a(this.f42583i, d10.f42583i)) {
            return true;
        }
        return false;
    }

    @NotNull
    public String getName() {
        return this.f42581g;
    }

    public int hashCode() {
        return (((y().hashCode() * 31) + getName().hashCode()) * 31) + this.f42582h.hashCode();
    }

    public boolean isSuspend() {
        return false;
    }

    @NotNull
    public String toString() {
        return b0.f42597a.g(A());
    }

    @NotNull
    public e<?> x() {
        return H().x();
    }

    @NotNull
    public o y() {
        return this.f42580f;
    }

    public e<?> z() {
        return H().z();
    }

    public KPropertyImpl(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        this(oVar, str, str2, (u0) null, obj);
    }

    public KPropertyImpl(@NotNull o oVar, @NotNull u0 u0Var) {
        this(oVar, u0Var.getName().c(), c0.f42612a.f(u0Var).a(), u0Var, f.NO_RECEIVER);
    }
}
