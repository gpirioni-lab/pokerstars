package com.nimbusds.jose.shaded.gson;

import ad.g;
import ad.h;
import ad.i;
import ad.j;
import ad.k;
import ad.n;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class e {
    static final d A = c.IDENTITY;
    static final t B = s.DOUBLE;
    static final t C = s.LAZILY_PARSED_NUMBER;

    /* renamed from: z  reason: collision with root package name */
    static final String f21307z = null;

    /* renamed from: a  reason: collision with root package name */
    private final ThreadLocal<Map<dd.a<?>, f<?>>> f21308a;

    /* renamed from: b  reason: collision with root package name */
    private final ConcurrentMap<dd.a<?>, u<?>> f21309b;

    /* renamed from: c  reason: collision with root package name */
    private final zc.c f21310c;

    /* renamed from: d  reason: collision with root package name */
    private final ad.e f21311d;

    /* renamed from: e  reason: collision with root package name */
    final List<v> f21312e;

    /* renamed from: f  reason: collision with root package name */
    final zc.d f21313f;

    /* renamed from: g  reason: collision with root package name */
    final d f21314g;

    /* renamed from: h  reason: collision with root package name */
    final Map<Type, f<?>> f21315h;

    /* renamed from: i  reason: collision with root package name */
    final boolean f21316i;

    /* renamed from: j  reason: collision with root package name */
    final boolean f21317j;

    /* renamed from: k  reason: collision with root package name */
    final boolean f21318k;

    /* renamed from: l  reason: collision with root package name */
    final boolean f21319l;

    /* renamed from: m  reason: collision with root package name */
    final boolean f21320m;

    /* renamed from: n  reason: collision with root package name */
    final boolean f21321n;

    /* renamed from: o  reason: collision with root package name */
    final boolean f21322o;

    /* renamed from: p  reason: collision with root package name */
    final boolean f21323p;

    /* renamed from: q  reason: collision with root package name */
    final String f21324q;

    /* renamed from: r  reason: collision with root package name */
    final int f21325r;

    /* renamed from: s  reason: collision with root package name */
    final int f21326s;

    /* renamed from: t  reason: collision with root package name */
    final q f21327t;

    /* renamed from: u  reason: collision with root package name */
    final List<v> f21328u;

    /* renamed from: v  reason: collision with root package name */
    final List<v> f21329v;

    /* renamed from: w  reason: collision with root package name */
    final t f21330w;

    /* renamed from: x  reason: collision with root package name */
    final t f21331x;

    /* renamed from: y  reason: collision with root package name */
    final List<r> f21332y;

    class a extends u<Number> {
        a() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
                return;
            }
            double doubleValue = number.doubleValue();
            e.c(doubleValue);
            bVar.z0(doubleValue);
        }
    }

    class b extends u<Number> {
        b() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
                return;
            }
            float floatValue = number.floatValue();
            e.c((double) floatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(floatValue);
            }
            bVar.X0(number);
        }
    }

    class c extends u<Number> {
        c() {
        }

        /* renamed from: d */
        public void c(ed.b bVar, Number number) throws IOException {
            if (number == null) {
                bVar.X();
            } else {
                bVar.Y0(number.toString());
            }
        }
    }

    class d extends u<AtomicLong> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f21335a;

        d(u uVar) {
            this.f21335a = uVar;
        }

        /* renamed from: d */
        public void c(ed.b bVar, AtomicLong atomicLong) throws IOException {
            this.f21335a.c(bVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: com.nimbusds.jose.shaded.gson.e$e  reason: collision with other inner class name */
    class C0301e extends u<AtomicLongArray> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ u f21336a;

        C0301e(u uVar) {
            this.f21336a = uVar;
        }

        /* renamed from: d */
        public void c(ed.b bVar, AtomicLongArray atomicLongArray) throws IOException {
            bVar.d();
            int length = atomicLongArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                this.f21336a.c(bVar, Long.valueOf(atomicLongArray.get(i10)));
            }
            bVar.p();
        }
    }

    static class f<T> extends k<T> {

        /* renamed from: a  reason: collision with root package name */
        private u<T> f21337a;

        f() {
        }

        private u<T> e() {
            u<T> uVar = this.f21337a;
            if (uVar != null) {
                return uVar;
            }
            throw new IllegalStateException("Delegate has not been set yet");
        }

        public void c(ed.b bVar, T t10) throws IOException {
            e().c(bVar, t10);
        }

        public u<T> d() {
            return e();
        }

        public void f(u<T> uVar) {
            if (this.f21337a == null) {
                this.f21337a = uVar;
                return;
            }
            throw new AssertionError();
        }
    }

    public e() {
        this(zc.d.f29088g, A, Collections.emptyMap(), false, false, false, true, false, false, false, true, q.DEFAULT, f21307z, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), B, C, Collections.emptyList());
    }

    private static u<AtomicLong> a(u<Number> uVar) {
        return new d(uVar).a();
    }

    private static u<AtomicLongArray> b(u<Number> uVar) {
        return new C0301e(uVar).a();
    }

    static void c(double d10) {
        if (Double.isNaN(d10) || Double.isInfinite(d10)) {
            throw new IllegalArgumentException(d10 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private u<Number> d(boolean z10) {
        if (z10) {
            return n.f19140v;
        }
        return new a();
    }

    private u<Number> e(boolean z10) {
        if (z10) {
            return n.f19139u;
        }
        return new b();
    }

    private static u<Number> i(q qVar) {
        if (qVar == q.DEFAULT) {
            return n.f19138t;
        }
        return new c();
    }

    public <T> u<T> f(dd.a<T> aVar) {
        Objects.requireNonNull(aVar, "type must not be null");
        u<T> uVar = this.f21309b.get(aVar);
        if (uVar != null) {
            return uVar;
        }
        Map map = this.f21308a.get();
        boolean z10 = false;
        if (map == null) {
            map = new HashMap();
            this.f21308a.set(map);
            z10 = true;
        }
        f fVar = (f) map.get(aVar);
        if (fVar != null) {
            return fVar;
        }
        try {
            f fVar2 = new f();
            map.put(aVar, fVar2);
            for (v a10 : this.f21312e) {
                u<T> a11 = a10.a(this, aVar);
                if (a11 != null) {
                    u<T> putIfAbsent = this.f21309b.putIfAbsent(aVar, a11);
                    if (putIfAbsent != null) {
                        a11 = putIfAbsent;
                    }
                    fVar2.f(a11);
                    return a11;
                }
            }
            throw new IllegalArgumentException("GSON (2.10) cannot handle " + aVar);
        } finally {
            map.remove(aVar);
            if (z10) {
                this.f21308a.remove();
            }
        }
    }

    public <T> u<T> g(Class<T> cls) {
        return f(dd.a.a(cls));
    }

    public <T> u<T> h(v vVar, dd.a<T> aVar) {
        if (!this.f21312e.contains(vVar)) {
            vVar = this.f21311d;
        }
        boolean z10 = false;
        for (v next : this.f21312e) {
            if (z10) {
                u<T> a10 = next.a(this, aVar);
                if (a10 != null) {
                    return a10;
                }
            } else if (next == vVar) {
                z10 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + aVar);
    }

    public void j(Object obj, Type type, ed.b bVar) throws j {
        u<?> f10 = f(dd.a.b(type));
        boolean E = bVar.E();
        bVar.g0(true);
        boolean D = bVar.D();
        bVar.f0(this.f21319l);
        boolean A2 = bVar.A();
        bVar.h0(this.f21316i);
        try {
            f10.c(bVar, obj);
            bVar.g0(E);
            bVar.f0(D);
            bVar.h0(A2);
        } catch (IOException e10) {
            throw new j((Throwable) e10);
        } catch (AssertionError e11) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON 2.10): " + e11.getMessage());
            assertionError.initCause(e11);
            throw assertionError;
        } catch (Throwable th2) {
            bVar.g0(E);
            bVar.f0(D);
            bVar.h0(A2);
            throw th2;
        }
    }

    public i k(Object obj) {
        if (obj == null) {
            return k.f21339a;
        }
        return l(obj, obj.getClass());
    }

    public i l(Object obj, Type type) {
        ad.f fVar = new ad.f();
        j(obj, type, fVar);
        return fVar.b1();
    }

    public String toString() {
        return "{serializeNulls:" + this.f21316i + ",factories:" + this.f21312e + ",instanceCreators:" + this.f21310c + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    e(zc.d dVar, d dVar2, Map<Type, f<?>> map, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, q qVar, String str, int i10, int i11, List<v> list, List<v> list2, List<v> list3, t tVar, t tVar2, List<r> list4) {
        Map<Type, f<?>> map2 = map;
        boolean z18 = z11;
        boolean z19 = z16;
        boolean z20 = z17;
        List<r> list5 = list4;
        this.f21308a = new ThreadLocal<>();
        this.f21309b = new ConcurrentHashMap();
        this.f21313f = dVar;
        this.f21314g = dVar2;
        this.f21315h = map2;
        zc.c cVar = new zc.c(map2, z20, list5);
        this.f21310c = cVar;
        this.f21316i = z10;
        this.f21317j = z18;
        this.f21318k = z12;
        this.f21319l = z13;
        this.f21320m = z14;
        this.f21321n = z15;
        this.f21322o = z19;
        this.f21323p = z20;
        this.f21327t = qVar;
        this.f21324q = str;
        this.f21325r = i10;
        this.f21326s = i11;
        this.f21328u = list;
        this.f21329v = list2;
        this.f21330w = tVar;
        this.f21331x = tVar2;
        this.f21332y = list5;
        ArrayList arrayList = new ArrayList();
        arrayList.add(n.W);
        arrayList.add(i.d(tVar));
        arrayList.add(dVar);
        arrayList.addAll(list3);
        arrayList.add(n.C);
        arrayList.add(n.f19131m);
        arrayList.add(n.f19125g);
        arrayList.add(n.f19127i);
        arrayList.add(n.f19129k);
        u<Number> i12 = i(qVar);
        arrayList.add(n.b(Long.TYPE, Long.class, i12));
        arrayList.add(n.b(Double.TYPE, Double.class, d(z19)));
        arrayList.add(n.b(Float.TYPE, Float.class, e(z19)));
        arrayList.add(h.d(tVar2));
        arrayList.add(n.f19133o);
        arrayList.add(n.f19135q);
        arrayList.add(n.a(AtomicLong.class, a(i12)));
        arrayList.add(n.a(AtomicLongArray.class, b(i12)));
        arrayList.add(n.f19137s);
        arrayList.add(n.f19142x);
        arrayList.add(n.E);
        arrayList.add(n.G);
        arrayList.add(n.a(BigDecimal.class, n.f19144z));
        arrayList.add(n.a(BigInteger.class, n.A));
        arrayList.add(n.a(zc.f.class, n.B));
        arrayList.add(n.I);
        arrayList.add(n.K);
        arrayList.add(n.O);
        arrayList.add(n.Q);
        arrayList.add(n.U);
        arrayList.add(n.M);
        arrayList.add(n.f19122d);
        arrayList.add(ad.c.f19059b);
        arrayList.add(n.S);
        if (cd.d.f20721a) {
            arrayList.add(cd.d.f20725e);
            arrayList.add(cd.d.f20724d);
            arrayList.add(cd.d.f20726f);
        }
        arrayList.add(ad.a.f19053c);
        arrayList.add(n.f19120b);
        arrayList.add(new ad.b(cVar));
        arrayList.add(new g(cVar, z18));
        ad.e eVar = new ad.e(cVar);
        this.f21311d = eVar;
        arrayList.add(eVar);
        arrayList.add(n.X);
        arrayList.add(new j(cVar, dVar2, dVar, eVar, list4));
        this.f21312e = Collections.unmodifiableList(arrayList);
    }
}
