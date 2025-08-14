package kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.e;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.j1;
import kotlin.reflect.jvm.internal.impl.types.r1;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.l;
import org.jetbrains.annotations.NotNull;
import pl.e1;
import pl.f1;
import pl.h;
import sk.m;
import sk.q;
import sk.r;
import ul.d;

public final class u implements s {

    /* renamed from: e  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f43274e;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final g0 f43275a;

    /* renamed from: b  reason: collision with root package name */
    private final z.a<Type> f43276b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final z.a f43277c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final z.a f43278d;

    static final class a extends t implements Function0<List<? extends KTypeProjection>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ u f43279l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Function0<Type> f43280m;

        /* renamed from: kotlin.reflect.jvm.internal.u$a$a  reason: collision with other inner class name */
        static final class C0802a extends t implements Function0<Type> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ u f43281l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ int f43282m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ m<List<Type>> f43283n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0802a(u uVar, int i10, m<? extends List<? extends Type>> mVar) {
                super(0);
                this.f43281l = uVar;
                this.f43282m = i10;
                this.f43283n = mVar;
            }

            @NotNull
            public final Type invoke() {
                Type f10 = this.f43281l.f();
                if (f10 instanceof Class) {
                    Class cls = (Class) f10;
                    return cls.isArray() ? cls.getComponentType() : Object.class;
                } else if (f10 instanceof GenericArrayType) {
                    if (this.f43282m == 0) {
                        return ((GenericArrayType) f10).getGenericComponentType();
                    }
                    throw new x("Array type has been queried for a non-0th argument: " + this.f43281l);
                } else if (f10 instanceof ParameterizedType) {
                    Type type = (Type) a.b(this.f43283n).get(this.f43282m);
                    if (!(type instanceof WildcardType)) {
                        return type;
                    }
                    WildcardType wildcardType = (WildcardType) type;
                    Type type2 = (Type) m.F(wildcardType.getLowerBounds());
                    return type2 == null ? (Type) m.E(wildcardType.getUpperBounds()) : type2;
                } else {
                    throw new x("Non-generic type has been queried for arguments: " + this.f43281l);
                }
            }
        }

        public /* synthetic */ class b {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f43284a;

            /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
            /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
            static {
                /*
                    kotlin.reflect.jvm.internal.impl.types.v1[] r0 = kotlin.reflect.jvm.internal.impl.types.v1.values()
                    int r0 = r0.length
                    int[] r0 = new int[r0]
                    kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.INVARIANT     // Catch:{ NoSuchFieldError -> 0x0010 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                    r2 = 1
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
                L_0x0010:
                    kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.IN_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0019 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                    r2 = 2
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
                L_0x0019:
                    kotlin.reflect.jvm.internal.impl.types.v1 r1 = kotlin.reflect.jvm.internal.impl.types.v1.OUT_VARIANCE     // Catch:{ NoSuchFieldError -> 0x0022 }
                    int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                    r2 = 3
                    r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
                L_0x0022:
                    f43284a = r0
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.u.a.b.<clinit>():void");
            }
        }

        static final class c extends t implements Function0<List<? extends Type>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ u f43285l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(u uVar) {
                super(0);
                this.f43285l = uVar;
            }

            @NotNull
            public final List<Type> invoke() {
                return d.c(this.f43285l.f());
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(u uVar, Function0<? extends Type> function0) {
            super(0);
            this.f43279l = uVar;
            this.f43280m = function0;
        }

        /* access modifiers changed from: private */
        public static final List<Type> b(m<? extends List<? extends Type>> mVar) {
            return (List) mVar.getValue();
        }

        public final List<KTypeProjection> invoke() {
            KTypeProjection kTypeProjection;
            List<j1> I0 = this.f43279l.m().I0();
            if (I0.isEmpty()) {
                return r.j();
            }
            m b10 = o.b(q.PUBLICATION, new c(this.f43279l));
            Function0<Type> function0 = this.f43280m;
            u uVar = this.f43279l;
            ArrayList arrayList = new ArrayList(s.u(I0, 10));
            int i10 = 0;
            for (T next : I0) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    r.t();
                }
                j1 j1Var = (j1) next;
                if (j1Var.a()) {
                    kTypeProjection = KTypeProjection.f39176c.c();
                } else {
                    u uVar2 = new u(j1Var.getType(), function0 == null ? null : new C0802a(uVar, i10, b10));
                    int i12 = b.f43284a[j1Var.b().ordinal()];
                    if (i12 == 1) {
                        kTypeProjection = KTypeProjection.f39176c.d(uVar2);
                    } else if (i12 == 2) {
                        kTypeProjection = KTypeProjection.f39176c.a(uVar2);
                    } else if (i12 == 3) {
                        kTypeProjection = KTypeProjection.f39176c.b(uVar2);
                    } else {
                        throw new r();
                    }
                }
                arrayList.add(kTypeProjection);
                i10 = i11;
            }
            return arrayList;
        }
    }

    static final class b extends t implements Function0<e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ u f43286l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(u uVar) {
            super(0);
            this.f43286l = uVar;
        }

        /* renamed from: b */
        public final e invoke() {
            u uVar = this.f43286l;
            return uVar.k(uVar.m());
        }
    }

    static {
        Class<u> cls = u.class;
        f43274e = new l[]{n0.j(new e0(n0.b(cls), "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")), n0.j(new e0(n0.b(cls), "arguments", "getArguments()Ljava/util/List;"))};
    }

    public u(@NotNull g0 g0Var, Function0<? extends Type> function0) {
        this.f43275a = g0Var;
        z.a<Type> aVar = null;
        z.a<Type> aVar2 = function0 instanceof z.a ? function0 : null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (function0 != null) {
            aVar = z.d(function0);
        }
        this.f43276b = aVar;
        this.f43277c = z.d(new b(this));
        this.f43278d = z.d(new a(this, function0));
    }

    /* access modifiers changed from: private */
    public final e k(g0 g0Var) {
        g0 type;
        h n10 = g0Var.K0().n();
        if (n10 instanceof pl.e) {
            Class<?> p10 = g0.p((pl.e) n10);
            if (p10 == null) {
                return null;
            }
            if (p10.isArray()) {
                j1 j1Var = (j1) z.J0(g0Var.I0());
                if (j1Var == null || (type = j1Var.getType()) == null) {
                    return new l(p10);
                }
                e k10 = k(type);
                if (k10 != null) {
                    return new l(g0.f(bl.a.b(jl.b.a(k10))));
                }
                throw new x("Cannot determine classifier for array element type: " + this);
            } else if (r1.l(g0Var)) {
                return new l(p10);
            } else {
                Class<?> d10 = d.d(p10);
                if (d10 != null) {
                    p10 = d10;
                }
                return new l(p10);
            }
        } else if (n10 instanceof f1) {
            return new v((w) null, (f1) n10);
        } else {
            if (!(n10 instanceof e1)) {
                return null;
            }
            throw new sk.s("An operation is not implemented: " + "Type alias classifiers are not yet supported");
        }
    }

    public boolean a() {
        return this.f43275a.L0();
    }

    public e c() {
        return (e) this.f43277c.b(this, f43274e[0]);
    }

    @NotNull
    public List<KTypeProjection> e() {
        return (List) this.f43278d.b(this, f43274e[1]);
    }

    public boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            return Intrinsics.a(this.f43275a, uVar.f43275a) && Intrinsics.a(c(), uVar.c()) && Intrinsics.a(e(), uVar.e());
        }
    }

    public Type f() {
        z.a<Type> aVar = this.f43276b;
        if (aVar != null) {
            return aVar.invoke();
        }
        return null;
    }

    public int hashCode() {
        int hashCode = this.f43275a.hashCode() * 31;
        e c10 = c();
        return ((hashCode + (c10 != null ? c10.hashCode() : 0)) * 31) + e().hashCode();
    }

    @NotNull
    public final g0 m() {
        return this.f43275a;
    }

    @NotNull
    public String toString() {
        return b0.f42597a.h(this.f43275a);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(g0 g0Var, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(g0Var, (i10 & 2) != 0 ? null : function0);
    }
}
