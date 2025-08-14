package kotlin.reflect.jvm.internal;

import hm.a;
import im.n;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.f;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.o;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.p;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.f1;
import pl.u0;
import pl.x;
import pl.y;
import sk.r;
import ym.v;

public final class l<T> extends o implements kotlin.reflect.d<T>, m, w {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Class<T> f43173d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final z.b<l<T>.a> f43174e = z.b(new c(this));

    public final class a extends o.b {

        /* renamed from: w  reason: collision with root package name */
        static final /* synthetic */ kotlin.reflect.l<Object>[] f43175w;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final z.a f43176d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final z.a f43177e = z.d(new d(this));
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final z.a f43178f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final z.a f43179g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final z.a f43180h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final z.a f43181i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final z.b f43182j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        private final z.a f43183k;
        @NotNull

        /* renamed from: l  reason: collision with root package name */
        private final z.a f43184l;
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private final z.a f43185m;
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        private final z.a f43186n;
        @NotNull

        /* renamed from: o  reason: collision with root package name */
        private final z.a f43187o;
        @NotNull

        /* renamed from: p  reason: collision with root package name */
        private final z.a f43188p;
        @NotNull

        /* renamed from: q  reason: collision with root package name */
        private final z.a f43189q;
        @NotNull

        /* renamed from: r  reason: collision with root package name */
        private final z.a f43190r;
        @NotNull

        /* renamed from: s  reason: collision with root package name */
        private final z.a f43191s;
        @NotNull

        /* renamed from: t  reason: collision with root package name */
        private final z.a f43192t;
        @NotNull

        /* renamed from: u  reason: collision with root package name */
        private final z.a f43193u;

        /* renamed from: kotlin.reflect.jvm.internal.l$a$a  reason: collision with other inner class name */
        static final class C0798a extends t implements Function0<List<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43195l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0798a(l<T>.a aVar) {
                super(0);
                this.f43195l = aVar;
            }

            public final List<KCallableImpl<?>> invoke() {
                return z.C0(this.f43195l.g(), this.f43195l.h());
            }
        }

        static final class b extends t implements Function0<List<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43196l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(l<T>.a aVar) {
                super(0);
                this.f43196l = aVar;
            }

            public final List<KCallableImpl<?>> invoke() {
                return z.C0(this.f43196l.i(), this.f43196l.l());
            }
        }

        static final class c extends t implements Function0<List<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43197l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(l<T>.a aVar) {
                super(0);
                this.f43197l = aVar;
            }

            public final List<KCallableImpl<?>> invoke() {
                return z.C0(this.f43197l.j(), this.f43197l.m());
            }
        }

        static final class d extends t implements Function0<List<? extends Annotation>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43198l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(l<T>.a aVar) {
                super(0);
                this.f43198l = aVar;
            }

            public final List<Annotation> invoke() {
                return g0.e(this.f43198l.k());
            }
        }

        static final class e extends t implements Function0<List<? extends kotlin.reflect.g<? extends T>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43199l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(l<T> lVar) {
                super(0);
                this.f43199l = lVar;
            }

            public final List<kotlin.reflect.g<T>> invoke() {
                Collection<pl.l> y10 = this.f43199l.y();
                l<T> lVar = this.f43199l;
                ArrayList arrayList = new ArrayList(s.u(y10, 10));
                for (pl.l pVar : y10) {
                    arrayList.add(new p(lVar, pVar));
                }
                return arrayList;
            }
        }

        static final class f extends t implements Function0<List<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43200l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(l<T>.a aVar) {
                super(0);
                this.f43200l = aVar;
            }

            public final List<KCallableImpl<?>> invoke() {
                return z.C0(this.f43200l.i(), this.f43200l.j());
            }
        }

        static final class g extends t implements Function0<Collection<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43201l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(l<T> lVar) {
                super(0);
                this.f43201l = lVar;
            }

            public final Collection<KCallableImpl<?>> invoke() {
                l<T> lVar = this.f43201l;
                return lVar.B(lVar.P(), o.c.DECLARED);
            }
        }

        static final class h extends t implements Function0<Collection<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43202l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            h(l<T> lVar) {
                super(0);
                this.f43202l = lVar;
            }

            public final Collection<KCallableImpl<?>> invoke() {
                l<T> lVar = this.f43202l;
                return lVar.B(lVar.Q(), o.c.DECLARED);
            }
        }

        static final class i extends t implements Function0<pl.e> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43203l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i(l<T> lVar) {
                super(0);
                this.f43203l = lVar;
            }

            /* renamed from: b */
            public final pl.e invoke() {
                pl.e eVar;
                nm.b K = this.f43203l.M();
                tl.k a10 = this.f43203l.N().invoke().a();
                if (K.k()) {
                    eVar = a10.a().b(K);
                } else {
                    eVar = x.a(a10.b(), K);
                }
                if (eVar != null) {
                    return eVar;
                }
                Void unused = this.f43203l.R();
                throw null;
            }
        }

        static final class j extends t implements Function0<Collection<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43204l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(l<T> lVar) {
                super(0);
                this.f43204l = lVar;
            }

            public final Collection<KCallableImpl<?>> invoke() {
                l<T> lVar = this.f43204l;
                return lVar.B(lVar.P(), o.c.INHERITED);
            }
        }

        static final class k extends t implements Function0<Collection<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43205l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            k(l<T> lVar) {
                super(0);
                this.f43205l = lVar;
            }

            public final Collection<KCallableImpl<?>> invoke() {
                l<T> lVar = this.f43205l;
                return lVar.B(lVar.Q(), o.c.INHERITED);
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.l$a$l  reason: collision with other inner class name */
        static final class C0799l extends t implements Function0<List<? extends l<? extends Object>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43206l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0799l(l<T>.a aVar) {
                super(0);
                this.f43206l = aVar;
            }

            public final List<l<? extends Object>> invoke() {
                Collection a10 = k.a.a(this.f43206l.k().R(), (kotlin.reflect.jvm.internal.impl.resolve.scopes.d) null, (Function1) null, 3, (Object) null);
                ArrayList<pl.m> arrayList = new ArrayList<>();
                for (Object next : a10) {
                    if (!pm.e.B((pl.m) next)) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (pl.m mVar : arrayList) {
                    pl.e eVar = mVar instanceof pl.e ? (pl.e) mVar : null;
                    Class<?> p10 = eVar != null ? g0.p(eVar) : null;
                    l lVar = p10 != null ? new l(p10) : null;
                    if (lVar != null) {
                        arrayList2.add(lVar);
                    }
                }
                return arrayList2;
            }
        }

        static final class m extends t implements Function0<T> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43207l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ l<T> f43208m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            m(l<T>.a aVar, l<T> lVar) {
                super(0);
                this.f43207l = aVar;
                this.f43208m = lVar;
            }

            public final T invoke() {
                Field field;
                pl.e k10 = this.f43207l.k();
                if (k10.getKind() != pl.f.OBJECT) {
                    return null;
                }
                if (!k10.Y() || ml.d.a(ml.c.f43864a, k10)) {
                    field = this.f43208m.j().getDeclaredField("INSTANCE");
                } else {
                    field = this.f43208m.j().getEnclosingClass().getDeclaredField(k10.getName().c());
                }
                return field.get((Object) null);
            }
        }

        static final class n extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43209l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            n(l<T> lVar) {
                super(0);
                this.f43209l = lVar;
            }

            public final String invoke() {
                if (this.f43209l.j().isAnonymousClass()) {
                    return null;
                }
                nm.b K = this.f43209l.M();
                if (K.k()) {
                    return null;
                }
                return K.b().b();
            }
        }

        static final class o extends t implements Function0<List<? extends l<? extends T>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43210l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            o(l<T>.a aVar) {
                super(0);
                this.f43210l = aVar;
            }

            public final List<l<? extends T>> invoke() {
                Collection<pl.e> x10 = this.f43210l.k().x();
                ArrayList arrayList = new ArrayList();
                for (pl.e p10 : x10) {
                    Class<?> p11 = g0.p(p10);
                    l lVar = p11 != null ? new l(p11) : null;
                    if (lVar != null) {
                        arrayList.add(lVar);
                    }
                }
                return arrayList;
            }
        }

        static final class p extends t implements Function0<String> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T> f43211l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43212m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            p(l<T> lVar, l<T>.a aVar) {
                super(0);
                this.f43211l = lVar;
                this.f43212m = aVar;
            }

            public final String invoke() {
                if (this.f43211l.j().isAnonymousClass()) {
                    return null;
                }
                nm.b K = this.f43211l.M();
                if (K.k()) {
                    return this.f43212m.f(this.f43211l.j());
                }
                return K.j().c();
            }
        }

        static final class q extends t implements Function0<List<? extends u>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43213l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ l<T> f43214m;

            /* renamed from: kotlin.reflect.jvm.internal.l$a$q$a  reason: collision with other inner class name */
            static final class C0800a extends t implements Function0<Type> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ g0 f43215l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ l<T>.a f43216m;

                /* renamed from: n  reason: collision with root package name */
                final /* synthetic */ l<T> f43217n;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0800a(g0 g0Var, l<T>.a aVar, l<T> lVar) {
                    super(0);
                    this.f43215l = g0Var;
                    this.f43216m = aVar;
                    this.f43217n = lVar;
                }

                @NotNull
                public final Type invoke() {
                    pl.h n10 = this.f43215l.K0().n();
                    if (n10 instanceof pl.e) {
                        Class<?> p10 = g0.p((pl.e) n10);
                        if (p10 == null) {
                            throw new x("Unsupported superclass of " + this.f43216m + ": " + n10);
                        } else if (Intrinsics.a(this.f43217n.j().getSuperclass(), p10)) {
                            return this.f43217n.j().getGenericSuperclass();
                        } else {
                            int R = m.R(this.f43217n.j().getInterfaces(), p10);
                            if (R >= 0) {
                                return this.f43217n.j().getGenericInterfaces()[R];
                            }
                            throw new x("No superclass of " + this.f43216m + " in Java reflection for " + n10);
                        }
                    } else {
                        throw new x("Supertype not a class: " + n10);
                    }
                }
            }

            static final class b extends t implements Function0<Type> {

                /* renamed from: l  reason: collision with root package name */
                public static final b f43218l = new b();

                b() {
                    super(0);
                }

                @NotNull
                public final Type invoke() {
                    return Object.class;
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            q(l<T>.a aVar, l<T> lVar) {
                super(0);
                this.f43213l = aVar;
                this.f43214m = lVar;
            }

            public final List<u> invoke() {
                boolean z10;
                Collection<g0> i10 = this.f43213l.k().i().i();
                ArrayList arrayList = new ArrayList(i10.size());
                l<T>.a aVar = this.f43213l;
                l<T> lVar = this.f43214m;
                for (g0 g0Var : i10) {
                    arrayList.add(new u(g0Var, new C0800a(g0Var, aVar, lVar)));
                }
                if (!ml.h.u0(this.f43213l.k())) {
                    boolean z11 = false;
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            pl.f kind = pm.e.e(((u) it.next()).m()).getKind();
                            if (kind == pl.f.INTERFACE || kind == pl.f.ANNOTATION_CLASS) {
                                z10 = true;
                                continue;
                            } else {
                                z10 = false;
                                continue;
                            }
                            if (!z10) {
                                break;
                            }
                        }
                    }
                    z11 = true;
                    if (z11) {
                        arrayList.add(new u(tm.c.j(this.f43213l.k()).i(), b.f43218l));
                    }
                }
                return jn.a.c(arrayList);
            }
        }

        static final class r extends t implements Function0<List<? extends v>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ l<T>.a f43219l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ l<T> f43220m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            r(l<T>.a aVar, l<T> lVar) {
                super(0);
                this.f43219l = aVar;
                this.f43220m = lVar;
            }

            public final List<v> invoke() {
                List<f1> o10 = this.f43219l.k().o();
                l<T> lVar = this.f43220m;
                ArrayList arrayList = new ArrayList(s.u(o10, 10));
                for (f1 vVar : o10) {
                    arrayList.add(new v(lVar, vVar));
                }
                return arrayList;
            }
        }

        static {
            Class<a> cls = a.class;
            f43175w = new kotlin.reflect.l[]{n0.j(new e0(n0.b(cls), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), n0.j(new e0(n0.b(cls), "annotations", "getAnnotations()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "simpleName", "getSimpleName()Ljava/lang/String;")), n0.j(new e0(n0.b(cls), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), n0.j(new e0(n0.b(cls), "constructors", "getConstructors()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "objectInstance", "getObjectInstance()Ljava/lang/Object;")), n0.j(new e0(n0.b(cls), "typeParameters", "getTypeParameters()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "supertypes", "getSupertypes()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), n0.j(new e0(n0.b(cls), "allMembers", "getAllMembers()Ljava/util/Collection;"))};
        }

        public a() {
            super();
            this.f43176d = z.d(new i(l.this));
            this.f43178f = z.d(new p(l.this, this));
            this.f43179g = z.d(new n(l.this));
            this.f43180h = z.d(new e(l.this));
            this.f43181i = z.d(new C0799l(this));
            this.f43182j = z.b(new m(this, l.this));
            this.f43183k = z.d(new r(this, l.this));
            this.f43184l = z.d(new q(this, l.this));
            this.f43185m = z.d(new o(this));
            this.f43186n = z.d(new g(l.this));
            this.f43187o = z.d(new h(l.this));
            this.f43188p = z.d(new j(l.this));
            this.f43189q = z.d(new k(l.this));
            this.f43190r = z.d(new b(this));
            this.f43191s = z.d(new c(this));
            this.f43192t = z.d(new f(this));
            this.f43193u = z.d(new C0798a(this));
        }

        /* access modifiers changed from: private */
        public final String f(Class<?> cls) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return s.a1(simpleName, enclosingMethod.getName() + '$', (String) null, 2, (Object) null);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                return s.Z0(simpleName, '$', (String) null, 2, (Object) null);
            }
            return s.a1(simpleName, enclosingConstructor.getName() + '$', (String) null, 2, (Object) null);
        }

        /* access modifiers changed from: private */
        public final Collection<KCallableImpl<?>> j() {
            return (Collection) this.f43187o.b(this, f43175w[11]);
        }

        /* access modifiers changed from: private */
        public final Collection<KCallableImpl<?>> l() {
            return (Collection) this.f43188p.b(this, f43175w[12]);
        }

        /* access modifiers changed from: private */
        public final Collection<KCallableImpl<?>> m() {
            return (Collection) this.f43189q.b(this, f43175w[13]);
        }

        @NotNull
        public final Collection<KCallableImpl<?>> g() {
            return (Collection) this.f43190r.b(this, f43175w[14]);
        }

        @NotNull
        public final Collection<KCallableImpl<?>> h() {
            return (Collection) this.f43191s.b(this, f43175w[15]);
        }

        @NotNull
        public final Collection<KCallableImpl<?>> i() {
            return (Collection) this.f43186n.b(this, f43175w[10]);
        }

        @NotNull
        public final pl.e k() {
            return (pl.e) this.f43176d.b(this, f43175w[0]);
        }

        public final String n() {
            return (String) this.f43179g.b(this, f43175w[3]);
        }

        public final String o() {
            return (String) this.f43178f.b(this, f43175w[2]);
        }

        @NotNull
        public final List<kotlin.reflect.p> p() {
            return (List) this.f43184l.b(this, f43175w[8]);
        }
    }

    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f43221a;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|1|2|3|4|5|6|7|8|9|10|11|12|13|15) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                hm.a$a[] r0 = hm.a.C0757a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                hm.a$a r1 = hm.a.C0757a.FILE_FACADE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                hm.a$a r1 = hm.a.C0757a.MULTIFILE_CLASS     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                hm.a$a r1 = hm.a.C0757a.MULTIFILE_CLASS_PART     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                hm.a$a r1 = hm.a.C0757a.SYNTHETIC_CLASS     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                hm.a$a r1 = hm.a.C0757a.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                hm.a$a r1 = hm.a.C0757a.CLASS     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                f43221a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.l.b.<clinit>():void");
        }
    }

    static final class c extends t implements Function0<l<T>.a> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ l<T> f43222l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(l<T> lVar) {
            super(0);
            this.f43222l = lVar;
        }

        /* renamed from: b */
        public final l<T>.a invoke() {
            return new a();
        }
    }

    /* synthetic */ class d extends kotlin.jvm.internal.o implements Function2<v, n, u0> {

        /* renamed from: a  reason: collision with root package name */
        public static final d f43223a = new d();

        d() {
            super(2);
        }

        @NotNull
        public final String getName() {
            return "loadProperty";
        }

        @NotNull
        public final f getOwner() {
            return n0.b(v.class);
        }

        @NotNull
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @NotNull
        /* renamed from: j */
        public final u0 invoke(@NotNull v vVar, @NotNull n nVar) {
            return vVar.l(nVar);
        }
    }

    public l(@NotNull Class<T> cls) {
        this.f43173d = cls;
    }

    /* access modifiers changed from: private */
    public final nm.b M() {
        return c0.f42612a.c(j());
    }

    /* access modifiers changed from: private */
    public final Void R() {
        a.C0757a aVar;
        int i10;
        hm.a c10;
        tl.f a10 = tl.f.f46517c.a(j());
        if (a10 == null || (c10 = a10.c()) == null) {
            aVar = null;
        } else {
            aVar = c10.c();
        }
        if (aVar == null) {
            i10 = -1;
        } else {
            i10 = b.f43221a[aVar.ordinal()];
        }
        switch (i10) {
            case -1:
            case 6:
                throw new x("Unresolved class: " + j());
            case 1:
            case 2:
            case 3:
                throw new UnsupportedOperationException("Packages and file facades are not yet supported in Kotlin reflection. Meanwhile please use Java reflection to inspect this class: " + j());
            case 4:
                throw new UnsupportedOperationException("This class is an internal synthetic class generated by the Kotlin compiler, such as an anonymous class for a lambda, a SAM wrapper, a callable reference, etc. It's not a Kotlin class or interface, so the reflection library has no idea what declarations it has. Please use Java reflection to inspect this class: " + j());
            case 5:
                throw new x("Unknown class: " + j() + " (kind = " + aVar + ')');
            default:
                throw new r();
        }
    }

    public u0 A(int i10) {
        an.d dVar;
        n nVar;
        Class<?> declaringClass;
        if (Intrinsics.a(j().getSimpleName(), "DefaultImpls") && (declaringClass = j().getDeclaringClass()) != null && declaringClass.isInterface()) {
            return ((l) bl.a.e(declaringClass)).A(i10);
        }
        e O = getDescriptor();
        if (O instanceof an.d) {
            dVar = (an.d) O;
        } else {
            dVar = null;
        }
        if (dVar == null || (nVar = (n) km.e.b(dVar.Y0(), lm.a.f43639j, i10)) == null) {
            return null;
        }
        return (u0) g0.h(j(), nVar, dVar.X0().g(), dVar.X0().j(), dVar.a1(), d.f43223a);
    }

    @NotNull
    public Collection<u0> D(@NotNull nm.f fVar) {
        h P = P();
        wl.d dVar = wl.d.FROM_REFLECTION;
        return z.C0(P.c(fVar, dVar), Q().c(fVar, dVar));
    }

    @NotNull
    public final z.b<l<T>.a> N() {
        return this.f43174e;
    }

    @NotNull
    /* renamed from: O */
    public e getDescriptor() {
        return this.f43174e.invoke().k();
    }

    @NotNull
    public final h P() {
        return getDescriptor().n().m();
    }

    @NotNull
    public final h Q() {
        return getDescriptor().l0();
    }

    public boolean equals(Object obj) {
        return (obj instanceof l) && Intrinsics.a(bl.a.c(this), bl.a.c((kotlin.reflect.d) obj));
    }

    public boolean h() {
        return getDescriptor().Y();
    }

    public int hashCode() {
        return bl.a.c(this).hashCode();
    }

    @NotNull
    public List<p> i() {
        return this.f43174e.invoke().p();
    }

    @NotNull
    public Class<T> j() {
        return this.f43173d;
    }

    public String l() {
        return this.f43174e.invoke().n();
    }

    public String n() {
        return this.f43174e.invoke().o();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        nm.b M = M();
        nm.c h10 = M.h();
        if (h10.d()) {
            str = "";
        } else {
            str = h10.b() + '.';
        }
        sb2.append(str + r.K(M.i().b(), '.', '$', false, 4, (Object) null));
        return sb2.toString();
    }

    @NotNull
    public Collection<pl.l> y() {
        e O = getDescriptor();
        if (O.getKind() == pl.f.INTERFACE || O.getKind() == pl.f.OBJECT) {
            return r.j();
        }
        return O.j();
    }

    @NotNull
    public Collection<y> z(@NotNull nm.f fVar) {
        h P = P();
        wl.d dVar = wl.d.FROM_REFLECTION;
        return z.C0(P.b(fVar, dVar), Q().b(fVar, dVar));
    }
}
