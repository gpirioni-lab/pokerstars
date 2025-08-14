package kotlin.reflect.jvm.internal;

import im.n;
import java.util.Collection;
import km.g;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.o;
import kotlin.reflect.jvm.internal.z;
import kotlin.reflect.l;
import mm.e;
import mm.i;
import org.jetbrains.annotations.NotNull;
import pl.u0;
import pl.y;
import sk.x;
import tl.f;
import wl.d;
import ym.v;

public final class r extends o {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Class<?> f43248d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final z.b<a> f43249e = z.b(new b(this));

    private final class a extends o.b {

        /* renamed from: j  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f43250j;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final z.a f43251d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final z.a f43252e = z.d(new e(this));
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final z.b f43253f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final z.b f43254g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final z.a f43255h;

        /* renamed from: kotlin.reflect.jvm.internal.r$a$a  reason: collision with other inner class name */
        static final class C0801a extends t implements Function0<f> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ r f43257l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0801a(r rVar) {
                super(0);
                this.f43257l = rVar;
            }

            /* renamed from: b */
            public final f invoke() {
                return f.f46517c.a(this.f43257l.j());
            }
        }

        static final class b extends t implements Function0<Collection<? extends KCallableImpl<?>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ r f43258l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ a f43259m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(r rVar, a aVar) {
                super(0);
                this.f43258l = rVar;
                this.f43259m = aVar;
            }

            public final Collection<KCallableImpl<?>> invoke() {
                return this.f43258l.B(this.f43259m.f(), o.c.DECLARED);
            }
        }

        static final class c extends t implements Function0<x<? extends mm.f, ? extends im.l, ? extends mm.e>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f43260l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(a aVar) {
                super(0);
                this.f43260l = aVar;
            }

            /* renamed from: b */
            public final x<mm.f, im.l, mm.e> invoke() {
                hm.a c10;
                f b10 = this.f43260l.c();
                if (b10 == null || (c10 = b10.c()) == null) {
                    return null;
                }
                String[] a10 = c10.a();
                String[] g10 = c10.g();
                if (a10 == null || g10 == null) {
                    return null;
                }
                Pair<mm.f, im.l> m10 = i.m(a10, g10);
                return new x<>(m10.a(), m10.b(), c10.d());
            }
        }

        static final class d extends t implements Function0<Class<?>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f43261l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ r f43262m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(a aVar, r rVar) {
                super(0);
                this.f43261l = aVar;
                this.f43262m = rVar;
            }

            /* renamed from: b */
            public final Class<?> invoke() {
                String str;
                boolean z10;
                hm.a c10;
                f b10 = this.f43261l.c();
                if (b10 == null || (c10 = b10.c()) == null) {
                    str = null;
                } else {
                    str = c10.e();
                }
                if (str == null) {
                    return null;
                }
                if (str.length() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return this.f43262m.j().getClassLoader().loadClass(r.K(str, '/', '.', false, 4, (Object) null));
                }
                return null;
            }
        }

        static final class e extends t implements Function0<h> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f43263l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(a aVar) {
                super(0);
                this.f43263l = aVar;
            }

            /* renamed from: b */
            public final h invoke() {
                f b10 = this.f43263l.c();
                if (b10 != null) {
                    return this.f43263l.a().c().a(b10);
                }
                return h.b.f42914b;
            }
        }

        static {
            Class<a> cls = a.class;
            f43250j = new l[]{n0.j(new e0(n0.b(cls), "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;")), n0.j(new e0(n0.b(cls), "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;")), n0.j(new e0(n0.b(cls), "multifileFacade", "getMultifileFacade()Ljava/lang/Class;")), n0.j(new e0(n0.b(cls), TtmlNode.TAG_METADATA, "getMetadata()Lkotlin/Triple;")), n0.j(new e0(n0.b(cls), "members", "getMembers()Ljava/util/Collection;"))};
        }

        public a() {
            super();
            this.f43251d = z.d(new C0801a(r.this));
            this.f43253f = z.b(new d(this, r.this));
            this.f43254g = z.b(new c(this));
            this.f43255h = z.d(new b(r.this, this));
        }

        /* access modifiers changed from: private */
        public final f c() {
            return (f) this.f43251d.b(this, f43250j[0]);
        }

        public final x<mm.f, im.l, mm.e> d() {
            return (x) this.f43254g.b(this, f43250j[3]);
        }

        public final Class<?> e() {
            return (Class) this.f43253f.b(this, f43250j[2]);
        }

        @NotNull
        public final h f() {
            return (h) this.f43252e.b(this, f43250j[1]);
        }
    }

    static final class b extends t implements Function0<a> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ r f43264l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(r rVar) {
            super(0);
            this.f43264l = rVar;
        }

        /* renamed from: b */
        public final a invoke() {
            return new a();
        }
    }

    /* synthetic */ class c extends kotlin.jvm.internal.o implements Function2<v, n, u0> {

        /* renamed from: a  reason: collision with root package name */
        public static final c f43265a = new c();

        c() {
            super(2);
        }

        @NotNull
        public final String getName() {
            return "loadProperty";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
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

    public r(@NotNull Class<?> cls) {
        this.f43248d = cls;
    }

    private final h K() {
        return this.f43249e.invoke().f();
    }

    public u0 A(int i10) {
        x<mm.f, im.l, e> d10 = this.f43249e.invoke().d();
        if (d10 == null) {
            return null;
        }
        mm.f a10 = d10.a();
        im.l b10 = d10.b();
        e c10 = d10.c();
        n nVar = (n) km.e.b(b10, lm.a.f43643n, i10);
        if (nVar != null) {
            return (u0) g0.h(j(), nVar, a10, new g(b10.Q()), c10, c.f43265a);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public Class<?> C() {
        Class<?> e10 = this.f43249e.invoke().e();
        return e10 == null ? j() : e10;
    }

    @NotNull
    public Collection<u0> D(@NotNull nm.f fVar) {
        return K().c(fVar, d.FROM_REFLECTION);
    }

    public boolean equals(Object obj) {
        return (obj instanceof r) && Intrinsics.a(j(), ((r) obj).j());
    }

    public int hashCode() {
        return j().hashCode();
    }

    @NotNull
    public Class<?> j() {
        return this.f43248d;
    }

    @NotNull
    public String toString() {
        return "file class " + ul.d.a(j()).b();
    }

    @NotNull
    public Collection<pl.l> y() {
        return r.j();
    }

    @NotNull
    public Collection<y> z(@NotNull nm.f fVar) {
        return K().b(fVar, d.FROM_REFLECTION);
    }
}
