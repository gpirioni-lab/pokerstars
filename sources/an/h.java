package an;

import bn.g;
import bn.j;
import im.n;
import im.r;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import kotlin.reflect.jvm.internal.impl.protobuf.q;
import kotlin.reflect.jvm.internal.impl.protobuf.s;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;
import kotlin.reflect.l;
import nm.f;
import org.jetbrains.annotations.NotNull;
import pl.e1;
import pl.u0;
import pl.z0;
import ym.m;
import ym.w;

public abstract class h extends i {

    /* renamed from: f  reason: collision with root package name */
    static final /* synthetic */ l<Object>[] f41097f;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final m f41098b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final a f41099c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final bn.i f41100d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final j f41101e;

    private interface a {
        @NotNull
        Set<f> a();

        @NotNull
        Collection<z0> b(@NotNull f fVar, @NotNull wl.b bVar);

        @NotNull
        Collection<u0> c(@NotNull f fVar, @NotNull wl.b bVar);

        @NotNull
        Set<f> d();

        void e(@NotNull Collection<pl.m> collection, @NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super f, Boolean> function1, @NotNull wl.b bVar);

        e1 f(@NotNull f fVar);

        @NotNull
        Set<f> g();
    }

    private final class b implements a {

        /* renamed from: o  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f41102o;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final List<im.i> f41103a;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final List<n> f41104b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final List<r> f41105c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final bn.i f41106d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final bn.i f41107e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final bn.i f41108f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final bn.i f41109g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final bn.i f41110h;
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private final bn.i f41111i;
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        private final bn.i f41112j;
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        private final bn.i f41113k;
        @NotNull

        /* renamed from: l  reason: collision with root package name */
        private final bn.i f41114l;
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        private final bn.i f41115m;

        static final class a extends t implements Function0<List<? extends z0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41117l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b bVar) {
                super(0);
                this.f41117l = bVar;
            }

            @NotNull
            public final List<z0> invoke() {
                return z.C0(this.f41117l.D(), this.f41117l.t());
            }
        }

        /* renamed from: an.h$b$b  reason: collision with other inner class name */
        static final class C0732b extends t implements Function0<List<? extends u0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41118l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0732b(b bVar) {
                super(0);
                this.f41118l = bVar;
            }

            @NotNull
            public final List<u0> invoke() {
                return z.C0(this.f41118l.E(), this.f41118l.u());
            }
        }

        static final class c extends t implements Function0<List<? extends e1>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41119l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            c(b bVar) {
                super(0);
                this.f41119l = bVar;
            }

            @NotNull
            public final List<e1> invoke() {
                return this.f41119l.z();
            }
        }

        static final class d extends t implements Function0<List<? extends z0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41120l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(b bVar) {
                super(0);
                this.f41120l = bVar;
            }

            @NotNull
            public final List<z0> invoke() {
                return this.f41120l.v();
            }
        }

        static final class e extends t implements Function0<List<? extends u0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41121l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(b bVar) {
                super(0);
                this.f41121l = bVar;
            }

            @NotNull
            public final List<u0> invoke() {
                return this.f41121l.y();
            }
        }

        static final class f extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41122l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ h f41123m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(b bVar, h hVar) {
                super(0);
                this.f41122l = bVar;
                this.f41123m = hVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                b bVar = this.f41122l;
                List<q> r10 = bVar.f41103a;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                h hVar = h.this;
                for (q qVar : r10) {
                    linkedHashSet.add(w.b(hVar.p().g(), ((im.i) qVar).Y()));
                }
                return u0.l(linkedHashSet, this.f41123m.t());
            }
        }

        static final class g extends t implements Function0<Map<nm.f, ? extends List<? extends z0>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41124l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            g(b bVar) {
                super(0);
                this.f41124l = bVar;
            }

            @NotNull
            public final Map<nm.f, List<z0>> invoke() {
                List m10 = this.f41124l.A();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object next : m10) {
                    nm.f name = ((z0) next).getName();
                    Object obj = linkedHashMap.get(name);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(name, obj);
                    }
                    ((List) obj).add(next);
                }
                return linkedHashMap;
            }
        }

        /* renamed from: an.h$b$h  reason: collision with other inner class name */
        static final class C0733h extends t implements Function0<Map<nm.f, ? extends List<? extends u0>>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41125l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0733h(b bVar) {
                super(0);
                this.f41125l = bVar;
            }

            @NotNull
            public final Map<nm.f, List<u0>> invoke() {
                List n10 = this.f41125l.B();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object next : n10) {
                    nm.f name = ((u0) next).getName();
                    Object obj = linkedHashMap.get(name);
                    if (obj == null) {
                        obj = new ArrayList();
                        linkedHashMap.put(name, obj);
                    }
                    ((List) obj).add(next);
                }
                return linkedHashMap;
            }
        }

        static final class i extends t implements Function0<Map<nm.f, ? extends e1>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41126l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            i(b bVar) {
                super(0);
                this.f41126l = bVar;
            }

            @NotNull
            public final Map<nm.f, e1> invoke() {
                List o10 = this.f41126l.C();
                LinkedHashMap linkedHashMap = new LinkedHashMap(m.d(m0.e(s.u(o10, 10)), 16));
                for (Object next : o10) {
                    linkedHashMap.put(((e1) next).getName(), next);
                }
                return linkedHashMap;
            }
        }

        static final class j extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ b f41127l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ h f41128m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            j(b bVar, h hVar) {
                super(0);
                this.f41127l = bVar;
                this.f41128m = hVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                b bVar = this.f41127l;
                List<q> s10 = bVar.f41104b;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                h hVar = h.this;
                for (q qVar : s10) {
                    linkedHashSet.add(w.b(hVar.p().g(), ((n) qVar).X()));
                }
                return u0.l(linkedHashSet, this.f41128m.u());
            }
        }

        static {
            Class<b> cls = b.class;
            f41102o = new l[]{n0.j(new e0(n0.b(cls), "declaredFunctions", "getDeclaredFunctions()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "declaredProperties", "getDeclaredProperties()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "allTypeAliases", "getAllTypeAliases()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "allFunctions", "getAllFunctions()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "allProperties", "getAllProperties()Ljava/util/List;")), n0.j(new e0(n0.b(cls), "typeAliasesByName", "getTypeAliasesByName()Ljava/util/Map;")), n0.j(new e0(n0.b(cls), "functionsByName", "getFunctionsByName()Ljava/util/Map;")), n0.j(new e0(n0.b(cls), "propertiesByName", "getPropertiesByName()Ljava/util/Map;")), n0.j(new e0(n0.b(cls), "functionNames", "getFunctionNames()Ljava/util/Set;")), n0.j(new e0(n0.b(cls), "variableNames", "getVariableNames()Ljava/util/Set;"))};
        }

        public b(@NotNull List<im.i> list, @NotNull List<n> list2, @NotNull List<r> list3) {
            this.f41103a = list;
            this.f41104b = list2;
            this.f41105c = !h.this.p().c().g().d() ? r.j() : list3;
            this.f41106d = h.this.p().h().c(new d(this));
            this.f41107e = h.this.p().h().c(new e(this));
            this.f41108f = h.this.p().h().c(new c(this));
            this.f41109g = h.this.p().h().c(new a(this));
            this.f41110h = h.this.p().h().c(new C0732b(this));
            this.f41111i = h.this.p().h().c(new i(this));
            this.f41112j = h.this.p().h().c(new g(this));
            this.f41113k = h.this.p().h().c(new C0733h(this));
            this.f41114l = h.this.p().h().c(new f(this, h.this));
            this.f41115m = h.this.p().h().c(new j(this, h.this));
        }

        /* access modifiers changed from: private */
        public final List<z0> A() {
            return (List) bn.m.a(this.f41109g, this, f41102o[3]);
        }

        /* access modifiers changed from: private */
        public final List<u0> B() {
            return (List) bn.m.a(this.f41110h, this, f41102o[4]);
        }

        /* access modifiers changed from: private */
        public final List<e1> C() {
            return (List) bn.m.a(this.f41108f, this, f41102o[2]);
        }

        /* access modifiers changed from: private */
        public final List<z0> D() {
            return (List) bn.m.a(this.f41106d, this, f41102o[0]);
        }

        /* access modifiers changed from: private */
        public final List<u0> E() {
            return (List) bn.m.a(this.f41107e, this, f41102o[1]);
        }

        private final Map<nm.f, Collection<z0>> F() {
            return (Map) bn.m.a(this.f41112j, this, f41102o[6]);
        }

        private final Map<nm.f, Collection<u0>> G() {
            return (Map) bn.m.a(this.f41113k, this, f41102o[7]);
        }

        private final Map<nm.f, e1> H() {
            return (Map) bn.m.a(this.f41111i, this, f41102o[5]);
        }

        /* access modifiers changed from: private */
        public final List<z0> t() {
            Set<nm.f> t10 = h.this.t();
            ArrayList arrayList = new ArrayList();
            for (nm.f w10 : t10) {
                boolean unused = w.z(arrayList, w(w10));
            }
            return arrayList;
        }

        /* access modifiers changed from: private */
        public final List<u0> u() {
            Set<nm.f> u10 = h.this.u();
            ArrayList arrayList = new ArrayList();
            for (nm.f x10 : u10) {
                boolean unused = w.z(arrayList, x(x10));
            }
            return arrayList;
        }

        /* access modifiers changed from: private */
        public final List<z0> v() {
            List<im.i> list = this.f41103a;
            h hVar = h.this;
            ArrayList arrayList = new ArrayList();
            for (q qVar : list) {
                z0 j10 = hVar.p().f().j((im.i) qVar);
                if (!hVar.x(j10)) {
                    j10 = null;
                }
                if (j10 != null) {
                    arrayList.add(j10);
                }
            }
            return arrayList;
        }

        private final List<z0> w(nm.f fVar) {
            List<z0> D = D();
            h hVar = h.this;
            ArrayList arrayList = new ArrayList();
            for (T next : D) {
                if (Intrinsics.a(((pl.m) next).getName(), fVar)) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size();
            hVar.k(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        private final List<u0> x(nm.f fVar) {
            List<u0> E = E();
            h hVar = h.this;
            ArrayList arrayList = new ArrayList();
            for (T next : E) {
                if (Intrinsics.a(((pl.m) next).getName(), fVar)) {
                    arrayList.add(next);
                }
            }
            int size = arrayList.size();
            hVar.l(fVar, arrayList);
            return arrayList.subList(size, arrayList.size());
        }

        /* access modifiers changed from: private */
        public final List<u0> y() {
            List<n> list = this.f41104b;
            h hVar = h.this;
            ArrayList arrayList = new ArrayList();
            for (q qVar : list) {
                u0 l10 = hVar.p().f().l((n) qVar);
                if (l10 != null) {
                    arrayList.add(l10);
                }
            }
            return arrayList;
        }

        /* access modifiers changed from: private */
        public final List<e1> z() {
            List<r> list = this.f41105c;
            h hVar = h.this;
            ArrayList arrayList = new ArrayList();
            for (q qVar : list) {
                e1 m10 = hVar.p().f().m((r) qVar);
                if (m10 != null) {
                    arrayList.add(m10);
                }
            }
            return arrayList;
        }

        @NotNull
        public Set<nm.f> a() {
            return (Set) bn.m.a(this.f41114l, this, f41102o[8]);
        }

        @NotNull
        public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            if (!a().contains(fVar)) {
                return r.j();
            }
            Collection<z0> collection = F().get(fVar);
            if (collection == null) {
                return r.j();
            }
            return collection;
        }

        @NotNull
        public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            if (!d().contains(fVar)) {
                return r.j();
            }
            Collection<u0> collection = G().get(fVar);
            if (collection == null) {
                return r.j();
            }
            return collection;
        }

        @NotNull
        public Set<nm.f> d() {
            return (Set) bn.m.a(this.f41115m, this, f41102o[9]);
        }

        public void e(@NotNull Collection<pl.m> collection, @NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super nm.f, Boolean> function1, @NotNull wl.b bVar) {
            if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.i())) {
                for (T next : B()) {
                    if (function1.invoke(((u0) next).getName()).booleanValue()) {
                        collection.add(next);
                    }
                }
            }
            if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.d())) {
                for (T next2 : A()) {
                    if (function1.invoke(((z0) next2).getName()).booleanValue()) {
                        collection.add(next2);
                    }
                }
            }
        }

        public e1 f(@NotNull nm.f fVar) {
            return H().get(fVar);
        }

        @NotNull
        public Set<nm.f> g() {
            List<r> list = this.f41105c;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            h hVar = h.this;
            for (q qVar : list) {
                linkedHashSet.add(w.b(hVar.p().g(), ((r) qVar).R()));
            }
            return linkedHashSet;
        }
    }

    private final class c implements a {

        /* renamed from: j  reason: collision with root package name */
        static final /* synthetic */ l<Object>[] f41129j;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final Map<nm.f, byte[]> f41130a;
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public final Map<nm.f, byte[]> f41131b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Map<nm.f, byte[]> f41132c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final g<nm.f, Collection<z0>> f41133d;
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        private final g<nm.f, Collection<u0>> f41134e;
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        private final bn.h<nm.f, e1> f41135f;
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        private final bn.i f41136g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final bn.i f41137h;

        static final class a extends t implements Function0 {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ s f41139l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ ByteArrayInputStream f41140m;

            /* renamed from: n  reason: collision with root package name */
            final /* synthetic */ h f41141n;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            public a(s sVar, ByteArrayInputStream byteArrayInputStream, h hVar) {
                super(0);
                this.f41139l = sVar;
                this.f41140m = byteArrayInputStream;
                this.f41141n = hVar;
            }

            /* renamed from: b */
            public final q invoke() {
                return (q) this.f41139l.d(this.f41140m, this.f41141n.p().c().j());
            }
        }

        static final class b extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41142l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ h f41143m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            b(c cVar, h hVar) {
                super(0);
                this.f41142l = cVar;
                this.f41143m = hVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                return u0.l(this.f41142l.f41130a.keySet(), this.f41143m.t());
            }
        }

        /* renamed from: an.h$c$c  reason: collision with other inner class name */
        static final class C0734c extends t implements Function1<nm.f, Collection<? extends z0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41144l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0734c(c cVar) {
                super(1);
                this.f41144l = cVar;
            }

            @NotNull
            /* renamed from: a */
            public final Collection<z0> invoke(@NotNull nm.f fVar) {
                return this.f41144l.m(fVar);
            }
        }

        static final class d extends t implements Function1<nm.f, Collection<? extends u0>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41145l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            d(c cVar) {
                super(1);
                this.f41145l = cVar;
            }

            @NotNull
            /* renamed from: a */
            public final Collection<u0> invoke(@NotNull nm.f fVar) {
                return this.f41145l.n(fVar);
            }
        }

        static final class e extends t implements Function1<nm.f, e1> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41146l;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            e(c cVar) {
                super(1);
                this.f41146l = cVar;
            }

            /* renamed from: a */
            public final e1 invoke(@NotNull nm.f fVar) {
                return this.f41146l.o(fVar);
            }
        }

        static final class f extends t implements Function0<Set<? extends nm.f>> {

            /* renamed from: l  reason: collision with root package name */
            final /* synthetic */ c f41147l;

            /* renamed from: m  reason: collision with root package name */
            final /* synthetic */ h f41148m;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            f(c cVar, h hVar) {
                super(0);
                this.f41147l = cVar;
                this.f41148m = hVar;
            }

            @NotNull
            /* renamed from: b */
            public final Set<nm.f> invoke() {
                return u0.l(this.f41147l.f41131b.keySet(), this.f41148m.u());
            }
        }

        static {
            Class<c> cls = c.class;
            f41129j = new l[]{n0.j(new e0(n0.b(cls), "functionNames", "getFunctionNames()Ljava/util/Set;")), n0.j(new e0(n0.b(cls), "variableNames", "getVariableNames()Ljava/util/Set;"))};
        }

        public c(@NotNull List<im.i> list, @NotNull List<n> list2, @NotNull List<r> list3) {
            Map<nm.f, byte[]> map;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (T next : list) {
                nm.f b10 = w.b(h.this.p().g(), ((im.i) ((q) next)).Y());
                Object obj = linkedHashMap.get(b10);
                if (obj == null) {
                    obj = new ArrayList();
                    linkedHashMap.put(b10, obj);
                }
                ((List) obj).add(next);
            }
            this.f41130a = p(linkedHashMap);
            h hVar = h.this;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (T next2 : list2) {
                nm.f b11 = w.b(hVar.p().g(), ((n) ((q) next2)).X());
                Object obj2 = linkedHashMap2.get(b11);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(b11, obj2);
                }
                ((List) obj2).add(next2);
            }
            this.f41131b = p(linkedHashMap2);
            if (h.this.p().c().g().d()) {
                h hVar2 = h.this;
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (T next3 : list3) {
                    nm.f b12 = w.b(hVar2.p().g(), ((r) ((q) next3)).R());
                    Object obj3 = linkedHashMap3.get(b12);
                    if (obj3 == null) {
                        obj3 = new ArrayList();
                        linkedHashMap3.put(b12, obj3);
                    }
                    ((List) obj3).add(next3);
                }
                map = p(linkedHashMap3);
            } else {
                map = n0.i();
            }
            this.f41132c = map;
            this.f41133d = h.this.p().h().i(new C0734c(this));
            this.f41134e = h.this.p().h().i(new d(this));
            this.f41135f = h.this.p().h().g(new e(this));
            this.f41136g = h.this.p().h().c(new b(this, h.this));
            this.f41137h = h.this.p().h().c(new f(this, h.this));
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0022, code lost:
            if (r0 != null) goto L_0x0029;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.Collection<pl.z0> m(nm.f r6) {
            /*
                r5 = this;
                java.util.Map<nm.f, byte[]> r0 = r5.f41130a
                kotlin.reflect.jvm.internal.impl.protobuf.s<im.i> r1 = im.i.f42101w
                an.h r2 = an.h.this
                java.lang.Object r0 = r0.get(r6)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L_0x0025
                an.h r3 = an.h.this
                java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                r4.<init>(r0)
                an.h$c$a r0 = new an.h$c$a
                r0.<init>(r1, r4, r3)
                kotlin.sequences.Sequence r0 = kotlin.sequences.o.j(r0)
                java.util.List r0 = kotlin.sequences.q.I(r0)
                if (r0 == 0) goto L_0x0025
                goto L_0x0029
            L_0x0025:
                java.util.List r0 = kotlin.collections.r.j()
            L_0x0029:
                java.util.ArrayList r1 = new java.util.ArrayList
                int r3 = r0.size()
                r1.<init>(r3)
                java.util.Iterator r0 = r0.iterator()
            L_0x0036:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L_0x005c
                java.lang.Object r3 = r0.next()
                im.i r3 = (im.i) r3
                ym.m r4 = r2.p()
                ym.v r4 = r4.f()
                pl.z0 r3 = r4.j(r3)
                boolean r4 = r2.x(r3)
                if (r4 == 0) goto L_0x0055
                goto L_0x0056
            L_0x0055:
                r3 = 0
            L_0x0056:
                if (r3 == 0) goto L_0x0036
                r1.add(r3)
                goto L_0x0036
            L_0x005c:
                r2.k(r6, r1)
                java.util.List r6 = jn.a.c(r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: an.h.c.m(nm.f):java.util.Collection");
        }

        /* access modifiers changed from: private */
        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0022, code lost:
            if (r0 != null) goto L_0x0029;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.util.Collection<pl.u0> n(nm.f r6) {
            /*
                r5 = this;
                java.util.Map<nm.f, byte[]> r0 = r5.f41131b
                kotlin.reflect.jvm.internal.impl.protobuf.s<im.n> r1 = im.n.f42169w
                an.h r2 = an.h.this
                java.lang.Object r0 = r0.get(r6)
                byte[] r0 = (byte[]) r0
                if (r0 == 0) goto L_0x0025
                an.h r3 = an.h.this
                java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                r4.<init>(r0)
                an.h$c$a r0 = new an.h$c$a
                r0.<init>(r1, r4, r3)
                kotlin.sequences.Sequence r0 = kotlin.sequences.o.j(r0)
                java.util.List r0 = kotlin.sequences.q.I(r0)
                if (r0 == 0) goto L_0x0025
                goto L_0x0029
            L_0x0025:
                java.util.List r0 = kotlin.collections.r.j()
            L_0x0029:
                java.util.ArrayList r1 = new java.util.ArrayList
                int r3 = r0.size()
                r1.<init>(r3)
                java.util.Iterator r0 = r0.iterator()
            L_0x0036:
                boolean r3 = r0.hasNext()
                if (r3 == 0) goto L_0x0054
                java.lang.Object r3 = r0.next()
                im.n r3 = (im.n) r3
                ym.m r4 = r2.p()
                ym.v r4 = r4.f()
                pl.u0 r3 = r4.l(r3)
                if (r3 == 0) goto L_0x0036
                r1.add(r3)
                goto L_0x0036
            L_0x0054:
                r2.l(r6, r1)
                java.util.List r6 = jn.a.c(r1)
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: an.h.c.n(nm.f):java.util.Collection");
        }

        /* access modifiers changed from: private */
        public final e1 o(nm.f fVar) {
            r i02;
            byte[] bArr = this.f41132c.get(fVar);
            if (bArr == null || (i02 = r.i0(new ByteArrayInputStream(bArr), h.this.p().c().j())) == null) {
                return null;
            }
            return h.this.p().f().m(i02);
        }

        private final Map<nm.f, byte[]> p(Map<nm.f, ? extends Collection<? extends kotlin.reflect.jvm.internal.impl.protobuf.a>> map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(m0.e(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterable<kotlin.reflect.jvm.internal.impl.protobuf.a> iterable = (Iterable) entry.getValue();
                ArrayList arrayList = new ArrayList(s.u(iterable, 10));
                for (kotlin.reflect.jvm.internal.impl.protobuf.a c10 : iterable) {
                    c10.c(byteArrayOutputStream);
                    arrayList.add(Unit.f39065a);
                }
                linkedHashMap.put(key, byteArrayOutputStream.toByteArray());
            }
            return linkedHashMap;
        }

        @NotNull
        public Set<nm.f> a() {
            return (Set) bn.m.a(this.f41136g, this, f41129j[0]);
        }

        @NotNull
        public Collection<z0> b(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            if (!a().contains(fVar)) {
                return r.j();
            }
            return this.f41133d.invoke(fVar);
        }

        @NotNull
        public Collection<u0> c(@NotNull nm.f fVar, @NotNull wl.b bVar) {
            if (!d().contains(fVar)) {
                return r.j();
            }
            return this.f41134e.invoke(fVar);
        }

        @NotNull
        public Set<nm.f> d() {
            return (Set) bn.m.a(this.f41137h, this, f41129j[1]);
        }

        public void e(@NotNull Collection<pl.m> collection, @NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super nm.f, Boolean> function1, @NotNull wl.b bVar) {
            if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.i())) {
                Set<nm.f> d10 = d();
                ArrayList arrayList = new ArrayList();
                for (nm.f next : d10) {
                    if (function1.invoke(next).booleanValue()) {
                        arrayList.addAll(c(next, bVar));
                    }
                }
                v.y(arrayList, pm.h.f45577a);
                collection.addAll(arrayList);
            }
            if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.d())) {
                Set<nm.f> a10 = a();
                ArrayList arrayList2 = new ArrayList();
                for (nm.f next2 : a10) {
                    if (function1.invoke(next2).booleanValue()) {
                        arrayList2.addAll(b(next2, bVar));
                    }
                }
                v.y(arrayList2, pm.h.f45577a);
                collection.addAll(arrayList2);
            }
        }

        public e1 f(@NotNull nm.f fVar) {
            return this.f41135f.invoke(fVar);
        }

        @NotNull
        public Set<nm.f> g() {
            return this.f41132c.keySet();
        }
    }

    static final class d extends t implements Function0<Set<? extends f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ Function0<Collection<f>> f41149l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Function0<? extends Collection<f>> function0) {
            super(0);
            this.f41149l = function0;
        }

        @NotNull
        /* renamed from: b */
        public final Set<f> invoke() {
            return z.X0(this.f41149l.invoke());
        }
    }

    static final class e extends t implements Function0<Set<? extends f>> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ h f41150l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(h hVar) {
            super(0);
            this.f41150l = hVar;
        }

        /* renamed from: b */
        public final Set<f> invoke() {
            Set<f> s10 = this.f41150l.s();
            if (s10 == null) {
                return null;
            }
            return u0.l(u0.l(this.f41150l.q(), this.f41150l.f41099c.g()), s10);
        }
    }

    static {
        Class<h> cls = h.class;
        f41097f = new l[]{n0.j(new e0(n0.b(cls), "classNames", "getClassNames$deserialization()Ljava/util/Set;")), n0.j(new e0(n0.b(cls), "classifierNamesLazy", "getClassifierNamesLazy()Ljava/util/Set;"))};
    }

    protected h(@NotNull m mVar, @NotNull List<im.i> list, @NotNull List<n> list2, @NotNull List<r> list3, @NotNull Function0<? extends Collection<f>> function0) {
        this.f41098b = mVar;
        this.f41099c = n(list, list2, list3);
        this.f41100d = mVar.h().c(new d(function0));
        this.f41101e = mVar.h().e(new e(this));
    }

    private final a n(List<im.i> list, List<n> list2, List<r> list3) {
        if (this.f41098b.c().g().a()) {
            return new b(list, list2, list3);
        }
        return new c(list, list2, list3);
    }

    private final pl.e o(f fVar) {
        return this.f41098b.c().b(m(fVar));
    }

    private final Set<f> r() {
        return (Set) bn.m.b(this.f41101e, this, f41097f[1]);
    }

    private final e1 v(f fVar) {
        return this.f41099c.f(fVar);
    }

    @NotNull
    public Set<f> a() {
        return this.f41099c.a();
    }

    @NotNull
    public Collection<z0> b(@NotNull f fVar, @NotNull wl.b bVar) {
        return this.f41099c.b(fVar, bVar);
    }

    @NotNull
    public Collection<u0> c(@NotNull f fVar, @NotNull wl.b bVar) {
        return this.f41099c.c(fVar, bVar);
    }

    @NotNull
    public Set<f> d() {
        return this.f41099c.d();
    }

    public pl.h e(@NotNull f fVar, @NotNull wl.b bVar) {
        if (w(fVar)) {
            return o(fVar);
        }
        if (this.f41099c.g().contains(fVar)) {
            return v(fVar);
        }
        return null;
    }

    public Set<f> f() {
        return r();
    }

    /* access modifiers changed from: protected */
    public abstract void i(@NotNull Collection<pl.m> collection, @NotNull Function1<? super f, Boolean> function1);

    /* access modifiers changed from: protected */
    @NotNull
    public final Collection<pl.m> j(@NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.d dVar, @NotNull Function1<? super f, Boolean> function1, @NotNull wl.b bVar) {
        ArrayList arrayList = new ArrayList(0);
        d.a aVar = kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c;
        if (dVar.a(aVar.g())) {
            i(arrayList, function1);
        }
        this.f41099c.e(arrayList, dVar, function1, bVar);
        if (dVar.a(aVar.c())) {
            for (f next : q()) {
                if (function1.invoke(next).booleanValue()) {
                    jn.a.a(arrayList, o(next));
                }
            }
        }
        if (dVar.a(kotlin.reflect.jvm.internal.impl.resolve.scopes.d.f42873c.h())) {
            for (f next2 : this.f41099c.g()) {
                if (function1.invoke(next2).booleanValue()) {
                    jn.a.a(arrayList, this.f41099c.f(next2));
                }
            }
        }
        return jn.a.c(arrayList);
    }

    /* access modifiers changed from: protected */
    public void k(@NotNull f fVar, @NotNull List<z0> list) {
    }

    /* access modifiers changed from: protected */
    public void l(@NotNull f fVar, @NotNull List<u0> list) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract nm.b m(@NotNull f fVar);

    /* access modifiers changed from: protected */
    @NotNull
    public final m p() {
        return this.f41098b;
    }

    @NotNull
    public final Set<f> q() {
        return (Set) bn.m.a(this.f41100d, this, f41097f[0]);
    }

    /* access modifiers changed from: protected */
    public abstract Set<f> s();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Set<f> t();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Set<f> u();

    /* access modifiers changed from: protected */
    public boolean w(@NotNull f fVar) {
        return q().contains(fVar);
    }

    /* access modifiers changed from: protected */
    public boolean x(@NotNull z0 z0Var) {
        return true;
    }
}
