package kotlin.reflect.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Executable;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import kl.a;
import kl.e;
import kl.f;
import kl.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.n;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.i;
import kotlin.reflect.jvm.internal.j;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.k;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import pl.y;
import sk.m;
import sk.q;
import sk.r;

public final class p extends KCallableImpl<Object> implements n<Object>, g<Object>, i {

    /* renamed from: l  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f43235l = {n0.j(new e0(n0.b(p.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;"))};
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final o f43236f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final String f43237g;

    /* renamed from: h  reason: collision with root package name */
    private final Object f43238h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final z.a f43239i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final m f43240j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final m f43241k;

    static final class a extends t implements Function0<e<? extends Executable>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f43242l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(p pVar) {
            super(0);
            this.f43242l = pVar;
        }

        @NotNull
        /* renamed from: b */
        public final e<Executable> invoke() {
            Object obj;
            e eVar;
            j g10 = c0.f42612a.g(this.f43242l.A());
            if (g10 instanceof j.d) {
                if (this.f43242l.B()) {
                    Class<?> j10 = this.f43242l.y().j();
                    List<k> parameters = this.f43242l.getParameters();
                    ArrayList arrayList = new ArrayList(s.u(parameters, 10));
                    for (k name : parameters) {
                        arrayList.add(name.getName());
                    }
                    return new kl.a(j10, arrayList, a.C0773a.POSITIONAL_CALL, a.b.KOTLIN, (List) null, 16, (DefaultConstructorMarker) null);
                }
                obj = this.f43242l.y().r(((j.d) g10).b());
            } else if (g10 instanceof j.e) {
                j.e eVar2 = (j.e) g10;
                obj = this.f43242l.y().v(eVar2.c(), eVar2.b());
            } else if (g10 instanceof j.c) {
                obj = ((j.c) g10).b();
            } else if (g10 instanceof j.b) {
                obj = ((j.b) g10).b();
            } else if (g10 instanceof j.a) {
                List<Method> b10 = ((j.a) g10).b();
                Class<?> j11 = this.f43242l.y().j();
                ArrayList arrayList2 = new ArrayList(s.u(b10, 10));
                for (Method name2 : b10) {
                    arrayList2.add(name2.getName());
                }
                return new kl.a(j11, arrayList2, a.C0773a.POSITIONAL_CALL, a.b.JAVA, b10);
            } else {
                throw new r();
            }
            if (obj instanceof Constructor) {
                p pVar = this.f43242l;
                eVar = pVar.I((Constructor) obj, pVar.A(), false);
            } else if (obj instanceof Method) {
                Method method = (Method) obj;
                if (!Modifier.isStatic(method.getModifiers())) {
                    eVar = this.f43242l.J(method);
                } else if (this.f43242l.A().getAnnotations().a(g0.j()) != null) {
                    eVar = this.f43242l.K(method);
                } else {
                    eVar = this.f43242l.L(method);
                }
            } else {
                throw new x("Could not compute caller for function: " + this.f43242l.A() + " (member = " + obj + ')');
            }
            return i.c(eVar, this.f43242l.A(), false, 2, (Object) null);
        }
    }

    static final class b extends t implements Function0<e<? extends Executable>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f43243l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(p pVar) {
            super(0);
            this.f43243l = pVar;
        }

        /* renamed from: b */
        public final e<Executable> invoke() {
            Object obj;
            e eVar;
            j g10 = c0.f42612a.g(this.f43243l.A());
            if (g10 instanceof j.e) {
                j.e eVar2 = (j.e) g10;
                obj = this.f43243l.y().t(eVar2.c(), eVar2.b(), !Modifier.isStatic(this.f43243l.x().a().getModifiers()));
            } else if (g10 instanceof j.d) {
                if (this.f43243l.B()) {
                    Class<?> j10 = this.f43243l.y().j();
                    List<k> parameters = this.f43243l.getParameters();
                    ArrayList arrayList = new ArrayList(s.u(parameters, 10));
                    for (k name : parameters) {
                        arrayList.add(name.getName());
                    }
                    return new kl.a(j10, arrayList, a.C0773a.CALL_BY_NAME, a.b.KOTLIN, (List) null, 16, (DefaultConstructorMarker) null);
                }
                obj = this.f43243l.y().s(((j.d) g10).b());
            } else if (g10 instanceof j.a) {
                List<Method> b10 = ((j.a) g10).b();
                Class<?> j11 = this.f43243l.y().j();
                ArrayList arrayList2 = new ArrayList(s.u(b10, 10));
                for (Method name2 : b10) {
                    arrayList2.add(name2.getName());
                }
                return new kl.a(j11, arrayList2, a.C0773a.CALL_BY_NAME, a.b.JAVA, b10);
            } else {
                obj = null;
            }
            if (obj instanceof Constructor) {
                p pVar = this.f43243l;
                eVar = pVar.I((Constructor) obj, pVar.A(), true);
            } else if (!(obj instanceof Method)) {
                eVar = null;
            } else if (this.f43243l.A().getAnnotations().a(g0.j()) == null || ((pl.e) this.f43243l.A().b()).Y()) {
                eVar = this.f43243l.L((Method) obj);
            } else {
                eVar = this.f43243l.K((Method) obj);
            }
            if (eVar != null) {
                return i.b(eVar, this.f43243l.A(), true);
            }
            return null;
        }
    }

    static final class c extends t implements Function0<y> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ p f43244l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ String f43245m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(p pVar, String str) {
            super(0);
            this.f43244l = pVar;
            this.f43245m = str;
        }

        /* renamed from: b */
        public final y invoke() {
            return this.f43244l.y().u(this.f43245m, this.f43244l.f43237g);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    /* synthetic */ p(o oVar, String str, String str2, y yVar, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, str, str2, yVar, (i10 & 16) != 0 ? f.NO_RECEIVER : obj);
    }

    /* access modifiers changed from: private */
    public final kl.f<Constructor<?>> I(Constructor<?> constructor, y yVar, boolean z10) {
        if (z10 || !um.b.f(yVar)) {
            if (C()) {
                return new f.c(constructor, M());
            }
            return new f.e(constructor);
        } else if (C()) {
            return new f.a(constructor, M());
        } else {
            return new f.b(constructor);
        }
    }

    /* access modifiers changed from: private */
    public final f.h J(Method method) {
        return C() ? new f.h.a(method, M()) : new f.h.d(method);
    }

    /* access modifiers changed from: private */
    public final f.h K(Method method) {
        return C() ? new f.h.b(method) : new f.h.e(method);
    }

    /* access modifiers changed from: private */
    public final f.h L(Method method) {
        return C() ? new f.h.c(method, M()) : new f.h.C0775f(method);
    }

    private final Object M() {
        return i.a(this.f43238h, A());
    }

    public boolean C() {
        return !Intrinsics.a(this.f43238h, kotlin.jvm.internal.f.NO_RECEIVER);
    }

    @NotNull
    /* renamed from: N */
    public y A() {
        return (y) this.f43239i.b(this, f43235l[0]);
    }

    public boolean equals(Object obj) {
        p c10 = g0.c(obj);
        if (c10 != null && Intrinsics.a(y(), c10.y()) && Intrinsics.a(getName(), c10.getName()) && Intrinsics.a(this.f43237g, c10.f43237g) && Intrinsics.a(this.f43238h, c10.f43238h)) {
            return true;
        }
        return false;
    }

    public int getArity() {
        return kl.g.a(x());
    }

    @NotNull
    public String getName() {
        return A().getName().c();
    }

    public int hashCode() {
        return (((y().hashCode() * 31) + getName().hashCode()) * 31) + this.f43237g.hashCode();
    }

    public Object invoke() {
        return i.a.a(this);
    }

    public boolean isExternal() {
        return A().isExternal();
    }

    public boolean isInfix() {
        return A().isInfix();
    }

    public boolean isInline() {
        return A().isInline();
    }

    public boolean isOperator() {
        return A().isOperator();
    }

    public boolean isSuspend() {
        return A().isSuspend();
    }

    public Object m(Object obj, Object obj2, Object obj3, Object obj4) {
        return i.a.e(this, obj, obj2, obj3, obj4);
    }

    @NotNull
    public String toString() {
        return b0.f42597a.d(A());
    }

    @NotNull
    public e<?> x() {
        return (e) this.f43240j.getValue();
    }

    @NotNull
    public o y() {
        return this.f43236f;
    }

    public e<?> z() {
        return (e) this.f43241k.getValue();
    }

    public Object invoke(Object obj) {
        return i.a.b(this, obj);
    }

    private p(o oVar, String str, String str2, y yVar, Object obj) {
        this.f43236f = oVar;
        this.f43237g = str2;
        this.f43238h = obj;
        this.f43239i = z.c(yVar, new c(this, str));
        q qVar = q.PUBLICATION;
        this.f43240j = o.b(qVar, new a(this));
        this.f43241k = o.b(qVar, new b(this));
    }

    public Object invoke(Object obj, Object obj2) {
        return i.a.c(this, obj, obj2);
    }

    public Object invoke(Object obj, Object obj2, Object obj3) {
        return i.a.d(this, obj, obj2, obj3);
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        return i.a.f(this, obj, obj2, obj3, obj4, obj5);
    }

    public Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        return i.a.g(this, obj, obj2, obj3, obj4, obj5, obj6);
    }

    public p(@NotNull o oVar, @NotNull String str, @NotNull String str2, Object obj) {
        this(oVar, str, str2, (y) null, obj);
    }

    public p(@NotNull o oVar, @NotNull y yVar) {
        this(oVar, yVar.getName().c(), c0.f42612a.g(yVar).a(), yVar, (Object) null, 16, (DefaultConstructorMarker) null);
    }
}
