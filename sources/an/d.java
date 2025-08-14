package an;

import im.c;
import im.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.h;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.k;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.a1;
import pl.d1;
import pl.e0;
import pl.f1;
import pl.g1;
import pl.h1;
import pl.j1;
import pl.k0;
import pl.m;
import pl.u;
import pl.u0;
import pl.v;
import pl.x0;
import pl.y0;
import pl.z0;
import rl.f0;
import rl.n;
import rl.p;
import ym.a0;
import ym.c0;
import ym.w;
import ym.y;
import ym.z;

public final class d extends rl.a implements m {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final im.c f41051f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final km.a f41052g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final a1 f41053h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final nm.b f41054i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final e0 f41055j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final u f41056k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final pl.f f41057l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final ym.m f41058m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.resolve.scopes.i f41059n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final b f41060o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final y0<a> f41061p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final c f41062q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final m f41063r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final bn.j<pl.d> f41064s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final bn.i<Collection<pl.d>> f41065t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final bn.j<pl.e> f41066u;
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private final bn.i<Collection<pl.e>> f41067v;
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    private final bn.j<h1<o0>> f41068w;
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    private final y.a f41069x;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    private final kotlin.reflect.jvm.internal.impl.descriptors.annotations.g f41070y;

    private final class a extends h {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public final kotlin.reflect.jvm.internal.impl.types.checker.g f41071g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final bn.i<Collection<m>> f41072h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final bn.i<Collection<g0>> f41073i;

        /* renamed from: an.d$a$a  reason: collision with other inner class name */
        static final class C0728a extends t implements Function0<List<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ List<nm.f> f41075l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0728a(List<nm.f> list) {
                super(0);
                this.f41075l = list;
            }

            @NotNull
            public final List<nm.f> invoke() {
                return this.f41075l;
            }
        }

        static final class b extends t implements Function0<Collection<? extends m>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f41076l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(a aVar) {
                super(0);
                this.f41076l = aVar;
            }

            @NotNull
            public final Collection<m> invoke() {
                return this.f41076l.j(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42885o, kotlin.reflect.jvm.internal.impl.resolve.scopes.h.f42910a.a(), wl.d.WHEN_GET_ALL_DESCRIPTORS);
            }
        }

        public static final class c extends pm.i {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ List<D> f41077a;

            c(List<D> list) {
                this.f41077a = list;
            }

            public void a(@NotNull pl.b bVar) {
                pm.k.K(bVar, (Function1<pl.b, Unit>) null);
                this.f41077a.add(bVar);
            }

            /* access modifiers changed from: protected */
            public void e(@NotNull pl.b bVar, @NotNull pl.b bVar2) {
                if (bVar2 instanceof p) {
                    ((p) bVar2).S0(v.f45551a, bVar);
                }
            }
        }

        /* renamed from: an.d$a$d  reason: collision with other inner class name */
        static final class C0729d extends t implements Function0<Collection<? extends g0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ a f41078l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0729d(a aVar) {
                super(0);
                this.f41078l = aVar;
            }

            @NotNull
            public final Collection<g0> invoke() {
                return this.f41078l.f41071g.g(this.f41078l.B());
            }
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public a(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.checker.g r9) {
            /*
                r7 = this;
                an.d.this = r8
                ym.m r1 = r8.X0()
                im.c r0 = r8.Y0()
                java.util.List r2 = r0.C0()
                im.c r0 = r8.Y0()
                java.util.List r3 = r0.Q0()
                im.c r0 = r8.Y0()
                java.util.List r4 = r0.Y0()
                im.c r0 = r8.Y0()
                java.util.List r0 = r0.N0()
                ym.m r8 = r8.X0()
                km.c r8 = r8.g()
                java.util.ArrayList r5 = new java.util.ArrayList
                r6 = 10
                int r6 = kotlin.collections.s.u(r0, r6)
                r5.<init>(r6)
                java.util.Iterator r0 = r0.iterator()
            L_0x003d:
                boolean r6 = r0.hasNext()
                if (r6 == 0) goto L_0x0055
                java.lang.Object r6 = r0.next()
                java.lang.Number r6 = (java.lang.Number) r6
                int r6 = r6.intValue()
                nm.f r6 = ym.w.b(r8, r6)
                r5.add(r6)
                goto L_0x003d
            L_0x0055:
                an.d$a$a r8 = new an.d$a$a
                r8.<init>(r5)
                r0 = r7
                r5 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                r7.f41071g = r9
                ym.m r8 = r7.p()
                bn.n r8 = r8.h()
                an.d$a$b r9 = new an.d$a$b
                r9.<init>(r7)
                bn.i r8 = r8.c(r9)
                r7.f41072h = r8
                ym.m r8 = r7.p()
                bn.n r8 = r8.h()
                an.d$a$d r9 = new an.d$a$d
                r9.<init>(r7)
                bn.i r8 = r8.c(r9)
                r7.f41073i = r8
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: an.d.a.<init>(an.d, kotlin.reflect.jvm.internal.impl.types.checker.g):void");
        }

        private final <D extends pl.b> void A(nm.f fVar, Collection<? extends D> collection, List<D> list) {
            nm.f fVar2 = fVar;
            Collection<? extends D> collection2 = collection;
            p().c().m().a().v(fVar2, collection2, new ArrayList(list), B(), new c(list));
        }

        /* access modifiers changed from: private */
        public final d B() {
            return d.this;
        }

        public void C(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            vl.a.a(p().c().o(), bVar, B(), fVar);
        }

        @NotNull
        public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            C(fVar, bVar);
            return super.b(fVar, bVar);
        }

        @NotNull
        public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            C(fVar, bVar);
            return super.c(fVar, bVar);
        }

        public pl.h e(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            pl.e f10;
            C(fVar, bVar);
            c O0 = B().f41062q;
            if (O0 == null || (f10 = O0.f(fVar)) == null) {
                return super.e(fVar, bVar);
            }
            return f10;
        }

        @NotNull
        public Collection<m> g(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super nm.f, Boolean> function1) {
            return (Collection) this.f41072h.invoke();
        }

        /* access modifiers changed from: protected */
        public void i(@NotNull Collection<m> collection, @NotNull Function1<? super nm.f, Boolean> function1) {
            c O0 = B().f41062q;
            Collection d10 = O0 != null ? O0.d() : null;
            if (d10 == null) {
                d10 = r.j();
            }
            collection.addAll(d10);
        }

        /* access modifiers changed from: protected */
        public void k(@NotNull nm.f fVar, @NotNull List<z0> list) {
            ArrayList arrayList = new ArrayList();
            for (g0 m10 : (Collection) this.f41073i.invoke()) {
                arrayList.addAll(m10.m().b(fVar, wl.d.FOR_ALREADY_TRACKED));
            }
            list.addAll(p().c().c().c(fVar, d.this));
            A(fVar, arrayList, list);
        }

        /* access modifiers changed from: protected */
        public void l(@NotNull nm.f fVar, @NotNull List<u0> list) {
            ArrayList arrayList = new ArrayList();
            for (g0 m10 : (Collection) this.f41073i.invoke()) {
                arrayList.addAll(m10.m().c(fVar, wl.d.FOR_ALREADY_TRACKED));
            }
            A(fVar, arrayList, list);
        }

        /* access modifiers changed from: protected */
        @NotNull
        public nm.b m(@NotNull nm.f fVar) {
            return d.this.f41054i.d(fVar);
        }

        /* access modifiers changed from: protected */
        public Set<nm.f> s() {
            List<g0> q10 = B().f41060o.i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (g0 m10 : q10) {
                Set<nm.f> f10 = m10.m().f();
                if (f10 == null) {
                    return null;
                }
                boolean unused = w.z(linkedHashSet, f10);
            }
            return linkedHashSet;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Set<nm.f> t() {
            List<g0> q10 = B().f41060o.i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (g0 m10 : q10) {
                boolean unused = w.z(linkedHashSet, m10.m().a());
            }
            linkedHashSet.addAll(p().c().c().b(d.this));
            return linkedHashSet;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Set<nm.f> u() {
            List<g0> q10 = B().f41060o.i();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (g0 m10 : q10) {
                boolean unused = w.z(linkedHashSet, m10.m().d());
            }
            return linkedHashSet;
        }

        /* access modifiers changed from: protected */
        public boolean x(@NotNull z0 z0Var) {
            return p().c().s().e(d.this, z0Var);
        }
    }

    private final class b extends kotlin.reflect.jvm.internal.impl.types.b {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final bn.i<List<f1>> f41079d;

        static final class a extends t implements Function0<List<? extends f1>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ d f41081l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(d dVar) {
                super(0);
                this.f41081l = dVar;
            }

            @NotNull
            public final List<f1> invoke() {
                return g1.d(this.f41081l);
            }
        }

        public b() {
            super(d.this.X0().h());
            this.f41079d = d.this.X0().h().c(new a(d.this));
        }

        /* access modifiers changed from: protected */
        @NotNull
        public Collection<g0> g() {
            String str;
            nm.c b10;
            k0.b bVar;
            List<q> o10 = km.f.o(d.this.Y0(), d.this.X0().j());
            d dVar = d.this;
            ArrayList arrayList = new ArrayList(s.u(o10, 10));
            for (q q10 : o10) {
                arrayList.add(dVar.X0().i().q(q10));
            }
            List<g0> C0 = z.C0(arrayList, d.this.X0().c().c().d(d.this));
            ArrayList<k0.b> arrayList2 = new ArrayList<>();
            for (g0 K0 : C0) {
                pl.h n10 = K0.K0().n();
                if (n10 instanceof k0.b) {
                    bVar = (k0.b) n10;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                ym.q i10 = d.this.X0().c().i();
                d dVar2 = d.this;
                ArrayList arrayList3 = new ArrayList(s.u(arrayList2, 10));
                for (k0.b bVar2 : arrayList2) {
                    nm.b k10 = tm.c.k(bVar2);
                    if (k10 == null || (b10 = k10.b()) == null || (str = b10.b()) == null) {
                        str = bVar2.getName().c();
                    }
                    arrayList3.add(str);
                }
                i10.b(dVar2, arrayList3);
            }
            return z.T0(C0);
        }

        @NotNull
        public List<f1> getParameters() {
            return (List) this.f41079d.invoke();
        }

        public boolean o() {
            return true;
        }

        /* access modifiers changed from: protected */
        @NotNull
        public d1 p() {
            return d1.a.f45494a;
        }

        @NotNull
        public String toString() {
            return d.this.getName().toString();
        }

        @NotNull
        /* renamed from: w */
        public d v() {
            return d.this;
        }
    }

    private final class c {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Map<nm.f, im.g> f41082a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final bn.h<nm.f, pl.e> f41083b;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public final bn.i<Set<nm.f>> f41084c;

        static final class a extends t implements Function1<nm.f, pl.e> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41086l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ d f41087m;

            /* renamed from: an.d$c$a$a  reason: collision with other inner class name */
            static final class C0730a extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

                /* renamed from: l  reason: collision with root package name */
                final /* synthetic */ d f41088l;

                /* renamed from: m  reason: collision with root package name */
                final /* synthetic */ im.g f41089m;

                /* JADX INFO: super call moved to the top of the method (can break code semantics) */
                C0730a(d dVar, im.g gVar) {
                    super(0);
                    this.f41088l = dVar;
                    this.f41089m = gVar;
                }

                @NotNull
                public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
                    return z.T0(this.f41088l.X0().c().d().c(this.f41088l.c1(), this.f41089m));
                }
            }

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(c cVar, d dVar) {
                super(1);
                this.f41086l = cVar;
                this.f41087m = dVar;
            }

            /* renamed from: a */
            public final pl.e invoke(@NotNull nm.f fVar) {
                im.g gVar = (im.g) this.f41086l.f41082a.get(fVar);
                if (gVar == null) {
                    return null;
                }
                d dVar = this.f41087m;
                c cVar = this.f41086l;
                return n.J0(dVar.X0().h(), dVar, fVar, cVar.f41084c, new a(dVar.X0().h(), new C0730a(dVar, gVar)), a1.f45488a);
            }
        }

        static final class b extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41090l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar) {
                super(0);
                this.f41090l = cVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                return this.f41090l.e();
            }
        }

        public c() {
            List<im.g> x02 = d.this.Y0().x0();
            LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(x02, 10)), 16));
            for (T next : x02) {
                linkedHashMap.put(w.b(d.this.X0().g(), ((im.g) next).A()), next);
            }
            this.f41082a = linkedHashMap;
            this.f41083b = d.this.X0().h().g(new a(this, d.this));
            this.f41084c = d.this.X0().h().c(new b(this));
        }

        /* access modifiers changed from: private */
        public final Set<nm.f> e() {
            HashSet hashSet = new HashSet();
            for (g0 m10 : d.this.i().i()) {
                for (m mVar : k.a.a(m10.m(), (kotlin.reflect.jvm.internal.impl.resolve.scopes.d) null, (Function1) null, 3, (Object) null)) {
                    if ((mVar instanceof z0) || (mVar instanceof u0)) {
                        hashSet.add(mVar.getName());
                    }
                }
            }
            List<im.i> C0 = d.this.Y0().C0();
            d dVar = d.this;
            for (im.i Y : C0) {
                hashSet.add(w.b(dVar.X0().g(), Y.Y()));
            }
            List<im.n> Q0 = d.this.Y0().Q0();
            d dVar2 = d.this;
            for (im.n X : Q0) {
                hashSet.add(w.b(dVar2.X0().g(), X.X()));
            }
            return u0.l(hashSet, hashSet);
        }

        @NotNull
        public final Collection<pl.e> d() {
            Set<nm.f> keySet = this.f41082a.keySet();
            ArrayList arrayList = new ArrayList();
            for (nm.f f10 : keySet) {
                pl.e f11 = f(f10);
                if (f11 != null) {
                    arrayList.add(f11);
                }
            }
            return arrayList;
        }

        public final pl.e f(@NotNull nm.f fVar) {
            return this.f41083b.invoke(fVar);
        }
    }

    /* renamed from: an.d$d  reason: collision with other inner class name */
    static final class C0731d extends t implements Function0<List<? extends kotlin.reflect.jvm.internal.impl.descriptors.annotations.c>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41091l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0731d(d dVar) {
            super(0);
            this.f41091l = dVar;
        }

        @NotNull
        public final List<kotlin.reflect.jvm.internal.impl.descriptors.annotations.c> invoke() {
            return z.T0(this.f41091l.X0().c().d().b(this.f41091l.c1()));
        }
    }

    static final class e extends t implements Function0<pl.e> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41092l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(d dVar) {
            super(0);
            this.f41092l = dVar;
        }

        /* renamed from: b */
        public final pl.e invoke() {
            return this.f41092l.R0();
        }
    }

    /* synthetic */ class f extends o implements Function1<q, o0> {
        f(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "simpleType";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(Intrinsics.a.class);
        }

        @NotNull
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @NotNull
        /* renamed from: j */
        public final o0 invoke(@NotNull q qVar) {
            return c0.n((c0) this.receiver, qVar, false, 2, (Object) null);
        }
    }

    /* synthetic */ class g extends o implements Function1<nm.f, o0> {
        g(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "getValueClassPropertyType";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(d.class);
        }

        @NotNull
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        /* renamed from: j */
        public final o0 invoke(@NotNull nm.f fVar) {
            return ((d) this.receiver).d1(fVar);
        }
    }

    static final class h extends t implements Function0<Collection<? extends pl.d>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41093l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(d dVar) {
            super(0);
            this.f41093l = dVar;
        }

        @NotNull
        public final Collection<pl.d> invoke() {
            return this.f41093l.S0();
        }
    }

    /* synthetic */ class i extends o implements Function1<kotlin.reflect.jvm.internal.impl.types.checker.g, a> {
        i(Object obj) {
            super(1, obj);
        }

        @NotNull
        public final String getName() {
            return "<init>";
        }

        @NotNull
        public final kotlin.reflect.f getOwner() {
            return n0.b(a.class);
        }

        @NotNull
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }

        @NotNull
        /* renamed from: j */
        public final a invoke(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
            return new a(gVar);
        }
    }

    static final class j extends t implements Function0<pl.d> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41094l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(d dVar) {
            super(0);
            this.f41094l = dVar;
        }

        /* renamed from: b */
        public final pl.d invoke() {
            return this.f41094l.T0();
        }
    }

    static final class k extends t implements Function0<Collection<? extends pl.e>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41095l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        k(d dVar) {
            super(0);
            this.f41095l = dVar;
        }

        @NotNull
        public final Collection<pl.e> invoke() {
            return this.f41095l.V0();
        }
    }

    static final class l extends t implements Function0<h1<o0>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ d f41096l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        l(d dVar) {
            super(0);
            this.f41096l = dVar;
        }

        /* renamed from: b */
        public final h1<o0> invoke() {
            return this.f41096l.W0();
        }
    }

    public d(@NotNull ym.m mVar, @NotNull im.c cVar, @NotNull km.c cVar2, @NotNull km.a aVar, @NotNull a1 a1Var) {
        super(mVar.h(), w.a(cVar2, cVar.z0()).j());
        kotlin.reflect.jvm.internal.impl.resolve.scopes.i iVar;
        c cVar3;
        d dVar;
        kotlin.reflect.jvm.internal.impl.descriptors.annotations.g gVar;
        this.f41051f = cVar;
        this.f41052g = aVar;
        this.f41053h = a1Var;
        this.f41054i = w.a(cVar2, cVar.z0());
        z zVar = z.f47080a;
        this.f41055j = zVar.b(km.b.f42489e.d(cVar.y0()));
        this.f41056k = a0.a(zVar, km.b.f42488d.d(cVar.y0()));
        pl.f a10 = zVar.a(km.b.f42490f.d(cVar.y0()));
        this.f41057l = a10;
        ym.m a11 = mVar.a(this, cVar.b1(), cVar2, new km.g(cVar.c1()), km.h.f42518b.a(cVar.e1()), aVar);
        this.f41058m = a11;
        pl.f fVar = pl.f.ENUM_CLASS;
        if (a10 == fVar) {
            iVar = new kotlin.reflect.jvm.internal.impl.resolve.scopes.l(a11.h(), this);
        } else {
            iVar = h.b.f42914b;
        }
        this.f41059n = iVar;
        this.f41060o = new b();
        this.f41061p = y0.f45554e.a(this, a11.h(), a11.c().m().c(), new i(this));
        y.a aVar2 = null;
        if (a10 == fVar) {
            cVar3 = new c();
        } else {
            cVar3 = null;
        }
        this.f41062q = cVar3;
        m e10 = mVar.e();
        this.f41063r = e10;
        this.f41064s = a11.h().e(new j(this));
        this.f41065t = a11.h().c(new h(this));
        this.f41066u = a11.h().e(new e(this));
        this.f41067v = a11.h().c(new k(this));
        this.f41068w = a11.h().e(new l(this));
        km.c g10 = a11.g();
        km.g j10 = a11.j();
        if (e10 instanceof d) {
            dVar = (d) e10;
        } else {
            dVar = null;
        }
        this.f41069x = new y.a(cVar, g10, j10, a1Var, dVar != null ? dVar.f41069x : aVar2);
        if (!km.b.f42487c.d(cVar.y0()).booleanValue()) {
            gVar = kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b();
        } else {
            gVar = new n(a11.h(), new C0731d(this));
        }
        this.f41070y = gVar;
    }

    /* access modifiers changed from: private */
    public final pl.e R0() {
        if (!this.f41051f.f1()) {
            return null;
        }
        pl.h e10 = Z0().e(w.b(this.f41058m.g(), this.f41051f.l0()), wl.d.FROM_DESERIALIZATION);
        if (e10 instanceof pl.e) {
            return (pl.e) e10;
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final Collection<pl.d> S0() {
        return z.C0(z.C0(U0(), r.n(C())), this.f41058m.c().c().a(this));
    }

    /* access modifiers changed from: private */
    public final pl.d T0() {
        T t10;
        if (this.f41057l.isSingleton()) {
            rl.f l10 = pm.d.l(this, a1.f45488a);
            l10.e1(n());
            return l10;
        }
        Iterator<T> it = this.f41051f.o0().iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (!km.b.f42497m.d(((im.d) t10).E()).booleanValue()) {
                break;
            }
        }
        im.d dVar = (im.d) t10;
        if (dVar != null) {
            return this.f41058m.f().i(dVar, true);
        }
        return null;
    }

    private final List<pl.d> U0() {
        List<im.d> o02 = this.f41051f.o0();
        ArrayList<im.d> arrayList = new ArrayList<>();
        for (T next : o02) {
            if (km.b.f42497m.d(((im.d) next).E()).booleanValue()) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(s.u(arrayList, 10));
        for (im.d i10 : arrayList) {
            arrayList2.add(this.f41058m.f().i(i10, false));
        }
        return arrayList2;
    }

    /* access modifiers changed from: private */
    public final Collection<pl.e> V0() {
        if (this.f41055j != e0.SEALED) {
            return r.j();
        }
        List<Integer> R0 = this.f41051f.R0();
        if (!(!R0.isEmpty())) {
            return pm.a.f45565a.a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer intValue : R0) {
            pl.e b10 = this.f41058m.c().b(w.a(this.f41058m.g(), intValue.intValue()));
            if (b10 != null) {
                arrayList.add(b10);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public final h1<o0> W0() {
        if (!isInline() && !h0()) {
            return null;
        }
        h1<o0> a10 = ym.e0.a(this.f41051f, this.f41058m.g(), this.f41058m.j(), new f(this.f41058m.i()), new g(this));
        if (a10 != null) {
            return a10;
        }
        if (this.f41052g.c(1, 5, 1)) {
            return null;
        }
        pl.d C = C();
        if (C != null) {
            nm.f name = ((j1) z.h0(C.h())).getName();
            o0 d12 = d1(name);
            if (d12 != null) {
                return new pl.z(name, d12);
            }
            throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
        }
        throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
    }

    private final a Z0() {
        return this.f41061p.c(this.f41058m.c().m().c());
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        if (r3 == false) goto L_0x0033;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlin.reflect.jvm.internal.impl.types.o0 d1(nm.f r8) {
        /*
            r7 = this;
            an.d$a r0 = r7.Z0()
            wl.d r1 = wl.d.FROM_DESERIALIZATION
            java.util.Collection r8 = r0.c(r8, r1)
            java.util.Iterator r8 = r8.iterator()
            r0 = 1
            r1 = 0
            r2 = 0
            r4 = r2
            r3 = 0
        L_0x0013:
            boolean r5 = r8.hasNext()
            if (r5 == 0) goto L_0x0031
            java.lang.Object r5 = r8.next()
            r6 = r5
            pl.u0 r6 = (pl.u0) r6
            pl.x0 r6 = r6.L()
            if (r6 != 0) goto L_0x0028
            r6 = 1
            goto L_0x0029
        L_0x0028:
            r6 = 0
        L_0x0029:
            if (r6 == 0) goto L_0x0013
            if (r3 == 0) goto L_0x002e
            goto L_0x0033
        L_0x002e:
            r4 = r5
            r3 = 1
            goto L_0x0013
        L_0x0031:
            if (r3 != 0) goto L_0x0034
        L_0x0033:
            r4 = r2
        L_0x0034:
            pl.u0 r4 = (pl.u0) r4
            if (r4 == 0) goto L_0x003c
            kotlin.reflect.jvm.internal.impl.types.g0 r2 = r4.getType()
        L_0x003c:
            kotlin.reflect.jvm.internal.impl.types.o0 r2 = (kotlin.reflect.jvm.internal.impl.types.o0) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: an.d.d1(nm.f):kotlin.reflect.jvm.internal.impl.types.o0");
    }

    public pl.d C() {
        return (pl.d) this.f41064s.invoke();
    }

    public boolean F0() {
        return km.b.f42492h.d(this.f41051f.y0()).booleanValue();
    }

    public h1<o0> S() {
        return (h1) this.f41068w.invoke();
    }

    public boolean V() {
        return false;
    }

    @NotNull
    public List<x0> W() {
        List<q> b10 = km.f.b(this.f41051f, this.f41058m.j());
        ArrayList arrayList = new ArrayList(s.u(b10, 10));
        for (q q10 : b10) {
            arrayList.add(new f0(G0(), new wm.b(this, this.f41058m.i().q(q10), (nm.f) null, (wm.g) null), kotlin.reflect.jvm.internal.impl.descriptors.annotations.g.W.b()));
        }
        return arrayList;
    }

    @NotNull
    public final ym.m X0() {
        return this.f41058m;
    }

    public boolean Y() {
        return km.b.f42490f.d(this.f41051f.y0()) == c.C0766c.COMPANION_OBJECT;
    }

    @NotNull
    public final im.c Y0() {
        return this.f41051f;
    }

    @NotNull
    public final km.a a1() {
        return this.f41052g;
    }

    @NotNull
    public m b() {
        return this.f41063r;
    }

    @NotNull
    /* renamed from: b1 */
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.i l0() {
        return this.f41059n;
    }

    public boolean c0() {
        return km.b.f42496l.d(this.f41051f.y0()).booleanValue();
    }

    @NotNull
    public final y.a c1() {
        return this.f41069x;
    }

    public final boolean e1(@NotNull nm.f fVar) {
        return Z0().q().contains(fVar);
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.g getAnnotations() {
        return this.f41070y;
    }

    @NotNull
    public pl.f getKind() {
        return this.f41057l;
    }

    @NotNull
    public a1 getSource() {
        return this.f41053h;
    }

    @NotNull
    public u getVisibility() {
        return this.f41056k;
    }

    public boolean h0() {
        return km.b.f42495k.d(this.f41051f.y0()).booleanValue() && this.f41052g.c(1, 4, 2);
    }

    @NotNull
    public kotlin.reflect.jvm.internal.impl.types.f1 i() {
        return this.f41060o;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public kotlin.reflect.jvm.internal.impl.resolve.scopes.h i0(@NotNull kotlin.reflect.jvm.internal.impl.types.checker.g gVar) {
        return this.f41061p.c(gVar);
    }

    public boolean isExternal() {
        return km.b.f42493i.d(this.f41051f.y0()).booleanValue();
    }

    public boolean isInline() {
        return km.b.f42495k.d(this.f41051f.y0()).booleanValue() && this.f41052g.e(1, 4, 1);
    }

    @NotNull
    public Collection<pl.d> j() {
        return (Collection) this.f41065t.invoke();
    }

    public boolean k0() {
        return km.b.f42494j.d(this.f41051f.y0()).booleanValue();
    }

    public pl.e m0() {
        return (pl.e) this.f41066u.invoke();
    }

    @NotNull
    public List<f1> o() {
        return this.f41058m.i().j();
    }

    @NotNull
    public e0 q() {
        return this.f41055j;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(k0() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @NotNull
    public Collection<pl.e> x() {
        return (Collection) this.f41067v.invoke();
    }

    public boolean y() {
        return km.b.f42491g.d(this.f41051f.y0()).booleanValue();
    }
}
