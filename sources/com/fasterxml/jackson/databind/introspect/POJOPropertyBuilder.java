package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.annotation.q;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.urbanairship.channel.AttributeMutation;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class POJOPropertyBuilder extends j implements Comparable<POJOPropertyBuilder> {

    /* renamed from: m  reason: collision with root package name */
    private static final AnnotationIntrospector.a f10045m = AnnotationIntrospector.a.e("");

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f10046b;

    /* renamed from: c  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.cfg.e<?> f10047c;

    /* renamed from: d  reason: collision with root package name */
    protected final AnnotationIntrospector f10048d;

    /* renamed from: e  reason: collision with root package name */
    protected final n f10049e;

    /* renamed from: f  reason: collision with root package name */
    protected final n f10050f;

    /* renamed from: g  reason: collision with root package name */
    protected k<c> f10051g;

    /* renamed from: h  reason: collision with root package name */
    protected k<g> f10052h;

    /* renamed from: i  reason: collision with root package name */
    protected k<e> f10053i;

    /* renamed from: j  reason: collision with root package name */
    protected k<e> f10054j;

    /* renamed from: k  reason: collision with root package name */
    protected transient com.fasterxml.jackson.databind.m f10055k;

    /* renamed from: l  reason: collision with root package name */
    protected transient AnnotationIntrospector.a f10056l;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10057a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.fasterxml.jackson.annotation.q$a[] r0 = com.fasterxml.jackson.annotation.q.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f10057a = r0
                com.fasterxml.jackson.annotation.q$a r1 = com.fasterxml.jackson.annotation.q.a.READ_ONLY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f10057a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.annotation.q$a r1 = com.fasterxml.jackson.annotation.q.a.READ_WRITE     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f10057a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.annotation.q$a r1 = com.fasterxml.jackson.annotation.q.a.WRITE_ONLY     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f10057a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.annotation.q$a r1 = com.fasterxml.jackson.annotation.q.a.AUTO     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder.a.<clinit>():void");
        }
    }

    class b implements m<Class<?>[]> {
        b() {
        }

        /* renamed from: b */
        public Class<?>[] a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.Y(dVar);
        }
    }

    class c implements m<AnnotationIntrospector.a> {
        c() {
        }

        /* renamed from: b */
        public AnnotationIntrospector.a a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.K(dVar);
        }
    }

    class d implements m<Boolean> {
        d() {
        }

        /* renamed from: b */
        public Boolean a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.k0(dVar);
        }
    }

    class e implements m<Boolean> {
        e() {
        }

        /* renamed from: b */
        public Boolean a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.h0(dVar);
        }
    }

    class f implements m<String> {
        f() {
        }

        /* renamed from: b */
        public String a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.F(dVar);
        }
    }

    class g implements m<Integer> {
        g() {
        }

        /* renamed from: b */
        public Integer a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.I(dVar);
        }
    }

    class h implements m<String> {
        h() {
        }

        /* renamed from: b */
        public String a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.E(dVar);
        }
    }

    class i implements m<o> {
        i() {
        }

        /* renamed from: b */
        public o a(d dVar) {
            o x10 = POJOPropertyBuilder.this.f10048d.x(dVar);
            if (x10 != null) {
                return POJOPropertyBuilder.this.f10048d.y(dVar, x10);
            }
            return x10;
        }
    }

    class j implements m<q.a> {
        j() {
        }

        /* renamed from: b */
        public q.a a(d dVar) {
            return POJOPropertyBuilder.this.f10048d.B(dVar);
        }
    }

    protected static final class k<T> {

        /* renamed from: a  reason: collision with root package name */
        public final T f10067a;

        /* renamed from: b  reason: collision with root package name */
        public final k<T> f10068b;

        /* renamed from: c  reason: collision with root package name */
        public final n f10069c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f10070d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f10071e;

        /* renamed from: f  reason: collision with root package name */
        public final boolean f10072f;

        public k(T t10, k<T> kVar, n nVar, boolean z10, boolean z11, boolean z12) {
            n nVar2;
            this.f10067a = t10;
            this.f10068b = kVar;
            if (nVar == null || nVar.h()) {
                nVar2 = null;
            } else {
                nVar2 = nVar;
            }
            this.f10069c = nVar2;
            if (z10) {
                if (nVar2 == null) {
                    throw new IllegalArgumentException("Cannot pass true for 'explName' if name is null/empty");
                } else if (!nVar.e()) {
                    z10 = false;
                }
            }
            this.f10070d = z10;
            this.f10071e = z11;
            this.f10072f = z12;
        }

        /* access modifiers changed from: protected */
        public k<T> a(k<T> kVar) {
            k<T> kVar2 = this.f10068b;
            if (kVar2 == null) {
                return c(kVar);
            }
            return c(kVar2.a(kVar));
        }

        public k<T> b() {
            k<T> kVar = this.f10068b;
            if (kVar == null) {
                return this;
            }
            k<T> b10 = kVar.b();
            if (this.f10069c != null) {
                if (b10.f10069c == null) {
                    return c((k) null);
                }
                return c(b10);
            } else if (b10.f10069c != null) {
                return b10;
            } else {
                boolean z10 = this.f10071e;
                if (z10 == b10.f10071e) {
                    return c(b10);
                }
                if (z10) {
                    return c((k) null);
                }
                return b10;
            }
        }

        public k<T> c(k<T> kVar) {
            if (kVar == this.f10068b) {
                return this;
            }
            return new k(this.f10067a, kVar, this.f10069c, this.f10070d, this.f10071e, this.f10072f);
        }

        public k<T> d(T t10) {
            if (t10 == this.f10067a) {
                return this;
            }
            return new k(t10, this.f10068b, this.f10069c, this.f10070d, this.f10071e, this.f10072f);
        }

        public k<T> e() {
            k<T> e10;
            if (this.f10072f) {
                k<T> kVar = this.f10068b;
                if (kVar == null) {
                    return null;
                }
                return kVar.e();
            }
            k<T> kVar2 = this.f10068b;
            if (kVar2 == null || (e10 = kVar2.e()) == this.f10068b) {
                return this;
            }
            return c(e10);
        }

        public k<T> f() {
            if (this.f10068b == null) {
                return this;
            }
            return new k(this.f10067a, (k) null, this.f10069c, this.f10070d, this.f10071e, this.f10072f);
        }

        public k<T> g() {
            k<T> kVar;
            k<T> kVar2 = this.f10068b;
            if (kVar2 == null) {
                kVar = null;
            } else {
                kVar = kVar2.g();
            }
            if (this.f10071e) {
                return c(kVar);
            }
            return kVar;
        }

        public String toString() {
            String format = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", new Object[]{this.f10067a.toString(), Boolean.valueOf(this.f10071e), Boolean.valueOf(this.f10072f), Boolean.valueOf(this.f10070d)});
            if (this.f10068b == null) {
                return format;
            }
            return format + ", " + this.f10068b.toString();
        }
    }

    protected static class l<T extends d> implements Iterator<T> {

        /* renamed from: a  reason: collision with root package name */
        private k<T> f10073a;

        public l(k<T> kVar) {
            this.f10073a = kVar;
        }

        /* renamed from: a */
        public T next() {
            k<T> kVar = this.f10073a;
            if (kVar != null) {
                T t10 = (d) kVar.f10067a;
                this.f10073a = kVar.f10068b;
                return t10;
            }
            throw new NoSuchElementException();
        }

        public boolean hasNext() {
            return this.f10073a != null;
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private interface m<T> {
        T a(d dVar);
    }

    public POJOPropertyBuilder(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotationIntrospector annotationIntrospector, boolean z10, n nVar) {
        this(eVar, annotationIntrospector, z10, nVar, nVar);
    }

    private <T> boolean _anyExplicitNames(k<T> kVar) {
        while (kVar != null) {
            if (kVar.f10069c != null && kVar.f10070d) {
                return true;
            }
            kVar = kVar.f10068b;
        }
        return false;
    }

    private <T> boolean _anyExplicits(k<T> kVar) {
        while (kVar != null) {
            n nVar = kVar.f10069c;
            if (nVar != null && nVar.e()) {
                return true;
            }
            kVar = kVar.f10068b;
        }
        return false;
    }

    private <T> boolean _anyIgnorals(k<T> kVar) {
        while (kVar != null) {
            if (kVar.f10072f) {
                return true;
            }
            kVar = kVar.f10068b;
        }
        return false;
    }

    private <T> boolean _anyVisible(k<T> kVar) {
        while (kVar != null) {
            if (kVar.f10071e) {
                return true;
            }
            kVar = kVar.f10068b;
        }
        return false;
    }

    private <T extends d> k<T> _applyAnnotations(k<T> kVar, AnnotationMap annotationMap) {
        d dVar = (d) ((d) kVar.f10067a).p(annotationMap);
        k<T> kVar2 = kVar.f10068b;
        if (kVar2 != null) {
            kVar = kVar.c(_applyAnnotations(kVar2, annotationMap));
        }
        return kVar.d(dVar);
    }

    private void _explode(Collection<n> collection, Map<n, POJOPropertyBuilder> map, k<?> kVar) {
        for (k kVar2 = kVar; kVar2 != null; kVar2 = kVar2.f10068b) {
            n nVar = kVar2.f10069c;
            if (kVar2.f10070d && nVar != null) {
                POJOPropertyBuilder pOJOPropertyBuilder = map.get(nVar);
                if (pOJOPropertyBuilder == null) {
                    pOJOPropertyBuilder = new POJOPropertyBuilder(this.f10047c, this.f10048d, this.f10046b, this.f10050f, nVar);
                    map.put(nVar, pOJOPropertyBuilder);
                }
                if (kVar == this.f10051g) {
                    pOJOPropertyBuilder.f10051g = kVar2.c(pOJOPropertyBuilder.f10051g);
                } else if (kVar == this.f10053i) {
                    pOJOPropertyBuilder.f10053i = kVar2.c(pOJOPropertyBuilder.f10053i);
                } else if (kVar == this.f10054j) {
                    pOJOPropertyBuilder.f10054j = kVar2.c(pOJOPropertyBuilder.f10054j);
                } else if (kVar == this.f10052h) {
                    pOJOPropertyBuilder.f10052h = kVar2.c(pOJOPropertyBuilder.f10052h);
                } else {
                    throw new IllegalStateException("Internal error: mismatched accessors, property: " + this);
                }
            } else if (kVar2.f10071e) {
                throw new IllegalStateException("Conflicting/ambiguous property name definitions (implicit name '" + this.f10049e + "'): found multiple explicit names: " + collection + ", but also implicit accessor: " + kVar2);
            }
        }
    }

    private Set<n> _findExplicitNames(k<? extends d> kVar, Set<n> set) {
        k<T> kVar2;
        while (kVar2 != null) {
            if (kVar2.f10070d && kVar2.f10069c != null) {
                if (set == null) {
                    set = new HashSet<>();
                }
                set.add(kVar2.f10069c);
            }
            k<T> kVar3 = kVar2.f10068b;
            kVar2 = kVar;
            kVar2 = kVar3;
        }
        return set;
    }

    private <T extends d> AnnotationMap _getAllAnnotations(k<T> kVar) {
        AnnotationMap j10 = ((d) kVar.f10067a).j();
        k<T> kVar2 = kVar.f10068b;
        if (kVar2 != null) {
            return AnnotationMap.d(j10, _getAllAnnotations(kVar2));
        }
        return j10;
    }

    private AnnotationMap _mergeAnnotations(int i10, k<? extends d>... kVarArr) {
        AnnotationMap _getAllAnnotations = _getAllAnnotations(kVarArr[i10]);
        do {
            i10++;
            if (i10 >= kVarArr.length) {
                return _getAllAnnotations;
            }
        } while (kVarArr[i10] == null);
        return AnnotationMap.d(_getAllAnnotations, _mergeAnnotations(i10, kVarArr));
    }

    private <T> k<T> _removeIgnored(k<T> kVar) {
        return kVar == null ? kVar : kVar.e();
    }

    private <T> k<T> _removeNonVisible(k<T> kVar) {
        return kVar == null ? kVar : kVar.g();
    }

    private <T> k<T> _trimByVisibility(k<T> kVar) {
        return kVar == null ? kVar : kVar.b();
    }

    private static <T> k<T> a0(k<T> kVar, k<T> kVar2) {
        return kVar == null ? kVar2 : kVar2 == null ? kVar : kVar.a(kVar2);
    }

    public JavaType A() {
        if (this.f10046b) {
            e w10 = w();
            if (w10 != null) {
                return w10.f();
            }
            c v10 = v();
            if (v10 == null) {
                return TypeFactory.q();
            }
            return v10.f();
        }
        a t10 = t();
        if (t10 == null) {
            e C = C();
            if (C != null) {
                return C.w(0);
            }
            t10 = v();
        }
        if (t10 == null && (t10 = w()) == null) {
            return TypeFactory.q();
        }
        return t10.f();
    }

    public Class<?> B() {
        return A().p();
    }

    public e C() {
        k<e> kVar = this.f10054j;
        if (kVar == null) {
            return null;
        }
        k<T> kVar2 = kVar.f10068b;
        if (kVar2 == null) {
            return (e) kVar.f10067a;
        }
        while (kVar2 != null) {
            Class<?> k10 = ((e) kVar.f10067a).k();
            Class<?> k11 = ((e) kVar2.f10067a).k();
            if (k10 != k11) {
                if (!k10.isAssignableFrom(k11)) {
                    if (k11.isAssignableFrom(k10)) {
                        continue;
                        kVar2 = kVar2.f10068b;
                    }
                }
                kVar = kVar2;
                kVar2 = kVar2.f10068b;
            }
            e eVar = (e) kVar2.f10067a;
            e eVar2 = (e) kVar.f10067a;
            int _setterPriority = _setterPriority(eVar);
            int _setterPriority2 = _setterPriority(eVar2);
            if (_setterPriority != _setterPriority2) {
                if (_setterPriority >= _setterPriority2) {
                    kVar2 = kVar2.f10068b;
                }
                kVar = kVar2;
                kVar2 = kVar2.f10068b;
            } else {
                AnnotationIntrospector annotationIntrospector = this.f10048d;
                if (annotationIntrospector != null) {
                    e o02 = annotationIntrospector.o0(this.f10047c, eVar2, eVar);
                    if (o02 != eVar2) {
                        if (o02 != eVar) {
                        }
                        kVar = kVar2;
                        kVar2 = kVar2.f10068b;
                    } else {
                        continue;
                        kVar2 = kVar2.f10068b;
                    }
                }
                throw new IllegalArgumentException(String.format("Conflicting setter definitions for property \"%s\": %s vs %s", new Object[]{getName(), ((e) kVar.f10067a).l(), ((e) kVar2.f10067a).l()}));
            }
        }
        this.f10054j = kVar.f();
        return (e) kVar.f10067a;
    }

    public n D() {
        AnnotationIntrospector annotationIntrospector;
        d z10 = z();
        if (z10 == null || (annotationIntrospector = this.f10048d) == null) {
            return null;
        }
        return annotationIntrospector.Z(z10);
    }

    public boolean E() {
        return this.f10052h != null;
    }

    public boolean F() {
        return this.f10051g != null;
    }

    public boolean G(n nVar) {
        return this.f10049e.equals(nVar);
    }

    public boolean H() {
        return this.f10054j != null;
    }

    public boolean I() {
        if (_anyExplicits(this.f10051g) || _anyExplicits(this.f10053i) || _anyExplicits(this.f10054j) || _anyExplicitNames(this.f10052h)) {
            return true;
        }
        return false;
    }

    public boolean J() {
        if (_anyExplicitNames(this.f10051g) || _anyExplicitNames(this.f10053i) || _anyExplicitNames(this.f10054j) || _anyExplicitNames(this.f10052h)) {
            return true;
        }
        return false;
    }

    public boolean K() {
        Boolean bool = (Boolean) W(new d());
        if (bool == null || !bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public void L(POJOPropertyBuilder pOJOPropertyBuilder) {
        this.f10051g = a0(this.f10051g, pOJOPropertyBuilder.f10051g);
        this.f10052h = a0(this.f10052h, pOJOPropertyBuilder.f10052h);
        this.f10053i = a0(this.f10053i, pOJOPropertyBuilder.f10053i);
        this.f10054j = a0(this.f10054j, pOJOPropertyBuilder.f10054j);
    }

    public void M(g gVar, n nVar, boolean z10, boolean z11, boolean z12) {
        this.f10052h = new k(gVar, this.f10052h, nVar, z10, z11, z12);
    }

    public void N(c cVar, n nVar, boolean z10, boolean z11, boolean z12) {
        this.f10051g = new k(cVar, this.f10051g, nVar, z10, z11, z12);
    }

    public void O(e eVar, n nVar, boolean z10, boolean z11, boolean z12) {
        this.f10053i = new k(eVar, this.f10053i, nVar, z10, z11, z12);
    }

    public void P(e eVar, n nVar, boolean z10, boolean z11, boolean z12) {
        this.f10054j = new k(eVar, this.f10054j, nVar, z10, z11, z12);
    }

    public boolean Q() {
        if (_anyIgnorals(this.f10051g) || _anyIgnorals(this.f10053i) || _anyIgnorals(this.f10054j) || _anyIgnorals(this.f10052h)) {
            return true;
        }
        return false;
    }

    public boolean R() {
        if (_anyVisible(this.f10051g) || _anyVisible(this.f10053i) || _anyVisible(this.f10054j) || _anyVisible(this.f10052h)) {
            return true;
        }
        return false;
    }

    /* renamed from: S */
    public int compareTo(POJOPropertyBuilder pOJOPropertyBuilder) {
        if (this.f10052h != null) {
            if (pOJOPropertyBuilder.f10052h == null) {
                return -1;
            }
        } else if (pOJOPropertyBuilder.f10052h != null) {
            return 1;
        }
        return getName().compareTo(pOJOPropertyBuilder.getName());
    }

    public Collection<POJOPropertyBuilder> T(Collection<n> collection) {
        HashMap hashMap = new HashMap();
        _explode(collection, hashMap, this.f10051g);
        _explode(collection, hashMap, this.f10053i);
        _explode(collection, hashMap, this.f10054j);
        _explode(collection, hashMap, this.f10052h);
        return hashMap.values();
    }

    public q.a U() {
        return (q.a) X(new j(), q.a.AUTO);
    }

    public Set<n> V() {
        Set<n> _findExplicitNames = _findExplicitNames(this.f10052h, _findExplicitNames(this.f10054j, _findExplicitNames(this.f10053i, _findExplicitNames(this.f10051g, (Set<n>) null))));
        if (_findExplicitNames == null) {
            return Collections.emptySet();
        }
        return _findExplicitNames;
    }

    /* access modifiers changed from: protected */
    public <T> T W(m<T> mVar) {
        k<c> kVar;
        k<e> kVar2;
        T t10 = null;
        if (this.f10048d == null) {
            return null;
        }
        if (this.f10046b) {
            k<e> kVar3 = this.f10053i;
            if (kVar3 != null) {
                t10 = mVar.a((d) kVar3.f10067a);
            }
        } else {
            k<g> kVar4 = this.f10052h;
            if (kVar4 != null) {
                t10 = mVar.a((d) kVar4.f10067a);
            }
            if (t10 == null && (kVar2 = this.f10054j) != null) {
                t10 = mVar.a((d) kVar2.f10067a);
            }
        }
        if (t10 != null || (kVar = this.f10051g) == null) {
            return t10;
        }
        return mVar.a((d) kVar.f10067a);
    }

    /* access modifiers changed from: protected */
    public <T> T X(m<T> mVar, T t10) {
        T a10;
        T a11;
        T a12;
        T a13;
        T a14;
        T a15;
        T a16;
        T a17;
        if (this.f10048d == null) {
            return null;
        }
        if (this.f10046b) {
            k<e> kVar = this.f10053i;
            if (kVar != null && (a17 = mVar.a((d) kVar.f10067a)) != null && a17 != t10) {
                return a17;
            }
            k<c> kVar2 = this.f10051g;
            if (kVar2 != null && (a16 = mVar.a((d) kVar2.f10067a)) != null && a16 != t10) {
                return a16;
            }
            k<g> kVar3 = this.f10052h;
            if (kVar3 != null && (a15 = mVar.a((d) kVar3.f10067a)) != null && a15 != t10) {
                return a15;
            }
            k<e> kVar4 = this.f10054j;
            if (kVar4 == null || (a14 = mVar.a((d) kVar4.f10067a)) == null || a14 == t10) {
                return null;
            }
            return a14;
        }
        k<g> kVar5 = this.f10052h;
        if (kVar5 != null && (a13 = mVar.a((d) kVar5.f10067a)) != null && a13 != t10) {
            return a13;
        }
        k<e> kVar6 = this.f10054j;
        if (kVar6 != null && (a12 = mVar.a((d) kVar6.f10067a)) != null && a12 != t10) {
            return a12;
        }
        k<c> kVar7 = this.f10051g;
        if (kVar7 != null && (a11 = mVar.a((d) kVar7.f10067a)) != null && a11 != t10) {
            return a11;
        }
        k<e> kVar8 = this.f10053i;
        if (kVar8 == null || (a10 = mVar.a((d) kVar8.f10067a)) == null || a10 == t10) {
            return null;
        }
        return a10;
    }

    public String Y() {
        return this.f10050f.c();
    }

    public boolean Z() {
        return this.f10053i != null;
    }

    /* access modifiers changed from: protected */
    public String _findDefaultValue() {
        return (String) W(new h());
    }

    /* access modifiers changed from: protected */
    public String _findDescription() {
        return (String) W(new f());
    }

    /* access modifiers changed from: protected */
    public Integer _findIndex() {
        return (Integer) W(new g());
    }

    /* access modifiers changed from: protected */
    public Boolean _findRequired() {
        return (Boolean) W(new e());
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.m _getSetterInfo(com.fasterxml.jackson.databind.m r8) {
        /*
            r7 = this;
            com.fasterxml.jackson.databind.introspect.d r0 = r7.z()
            com.fasterxml.jackson.databind.introspect.d r1 = r7.s()
            r2 = 0
            r3 = 0
            r4 = 1
            if (r0 == 0) goto L_0x0077
            com.fasterxml.jackson.databind.AnnotationIntrospector r5 = r7.f10048d
            if (r5 == 0) goto L_0x0039
            if (r1 == 0) goto L_0x0028
            java.lang.Boolean r5 = r5.s(r0)
            if (r5 == 0) goto L_0x0028
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L_0x0027
            com.fasterxml.jackson.databind.m$a r4 = com.fasterxml.jackson.databind.m.a.b(r1)
            com.fasterxml.jackson.databind.m r8 = r8.g(r4)
        L_0x0027:
            r4 = 0
        L_0x0028:
            com.fasterxml.jackson.databind.AnnotationIntrospector r5 = r7.f10048d
            com.fasterxml.jackson.annotation.JsonSetter$Value r0 = r5.S(r0)
            if (r0 == 0) goto L_0x0039
            com.fasterxml.jackson.annotation.c0 r3 = r0.e()
            com.fasterxml.jackson.annotation.c0 r0 = r0.d()
            goto L_0x003a
        L_0x0039:
            r0 = r3
        L_0x003a:
            if (r4 != 0) goto L_0x0040
            if (r3 == 0) goto L_0x0040
            if (r0 != 0) goto L_0x0075
        L_0x0040:
            java.lang.Class r5 = r7.B()
            com.fasterxml.jackson.databind.cfg.e<?> r6 = r7.f10047c
            com.fasterxml.jackson.databind.cfg.b r5 = r6.j(r5)
            com.fasterxml.jackson.annotation.JsonSetter$Value r6 = r5.h()
            if (r6 == 0) goto L_0x005c
            if (r3 != 0) goto L_0x0056
            com.fasterxml.jackson.annotation.c0 r3 = r6.e()
        L_0x0056:
            if (r0 != 0) goto L_0x005c
            com.fasterxml.jackson.annotation.c0 r0 = r6.d()
        L_0x005c:
            if (r4 == 0) goto L_0x0075
            if (r1 == 0) goto L_0x0075
            java.lang.Boolean r5 = r5.g()
            if (r5 == 0) goto L_0x0075
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L_0x0079
            com.fasterxml.jackson.databind.m$a r4 = com.fasterxml.jackson.databind.m.a.c(r1)
            com.fasterxml.jackson.databind.m r8 = r8.g(r4)
            goto L_0x0079
        L_0x0075:
            r2 = r4
            goto L_0x0079
        L_0x0077:
            r0 = r3
            r2 = 1
        L_0x0079:
            if (r2 != 0) goto L_0x007f
            if (r3 == 0) goto L_0x007f
            if (r0 != 0) goto L_0x00ab
        L_0x007f:
            com.fasterxml.jackson.databind.cfg.e<?> r4 = r7.f10047c
            com.fasterxml.jackson.annotation.JsonSetter$Value r4 = r4.r()
            if (r3 != 0) goto L_0x008b
            com.fasterxml.jackson.annotation.c0 r3 = r4.e()
        L_0x008b:
            if (r0 != 0) goto L_0x0091
            com.fasterxml.jackson.annotation.c0 r0 = r4.d()
        L_0x0091:
            if (r2 == 0) goto L_0x00ab
            com.fasterxml.jackson.databind.cfg.e<?> r2 = r7.f10047c
            java.lang.Boolean r2 = r2.n()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = r4.equals(r2)
            if (r2 == 0) goto L_0x00ab
            if (r1 == 0) goto L_0x00ab
            com.fasterxml.jackson.databind.m$a r1 = com.fasterxml.jackson.databind.m.a.a(r1)
            com.fasterxml.jackson.databind.m r8 = r8.g(r1)
        L_0x00ab:
            if (r3 != 0) goto L_0x00af
            if (r0 == 0) goto L_0x00b3
        L_0x00af:
            com.fasterxml.jackson.databind.m r8 = r8.h(r3, r0)
        L_0x00b3:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder._getSetterInfo(com.fasterxml.jackson.databind.m):com.fasterxml.jackson.databind.m");
    }

    /* access modifiers changed from: protected */
    public int _getterPriority(e eVar) {
        String d10 = eVar.d();
        if (d10.startsWith("get") && d10.length() > 3) {
            return 1;
        }
        if (!d10.startsWith("is") || d10.length() <= 2) {
            return 3;
        }
        return 2;
    }

    /* access modifiers changed from: protected */
    public int _setterPriority(e eVar) {
        String d10 = eVar.d();
        if (!d10.startsWith(AttributeMutation.ATTRIBUTE_ACTION_SET) || d10.length() <= 3) {
            return 2;
        }
        return 1;
    }

    public void b0(boolean z10) {
        if (z10) {
            k<e> kVar = this.f10053i;
            if (kVar != null) {
                this.f10053i = _applyAnnotations(this.f10053i, _mergeAnnotations(0, kVar, this.f10051g, this.f10052h, this.f10054j));
                return;
            }
            k<c> kVar2 = this.f10051g;
            if (kVar2 != null) {
                this.f10051g = _applyAnnotations(this.f10051g, _mergeAnnotations(0, kVar2, this.f10052h, this.f10054j));
                return;
            }
            return;
        }
        k<g> kVar3 = this.f10052h;
        if (kVar3 != null) {
            this.f10052h = _applyAnnotations(this.f10052h, _mergeAnnotations(0, kVar3, this.f10054j, this.f10051g, this.f10053i));
            return;
        }
        k<e> kVar4 = this.f10054j;
        if (kVar4 != null) {
            this.f10054j = _applyAnnotations(this.f10054j, _mergeAnnotations(0, kVar4, this.f10051g, this.f10053i));
            return;
        }
        k<c> kVar5 = this.f10051g;
        if (kVar5 != null) {
            this.f10051g = _applyAnnotations(this.f10051g, _mergeAnnotations(0, kVar5, this.f10053i));
        }
    }

    public void c0() {
        this.f10052h = null;
    }

    public n d() {
        return this.f10049e;
    }

    public void d0() {
        this.f10051g = _removeIgnored(this.f10051g);
        this.f10053i = _removeIgnored(this.f10053i);
        this.f10054j = _removeIgnored(this.f10054j);
        this.f10052h = _removeIgnored(this.f10052h);
    }

    public q.a e0(boolean z10) {
        q.a U = U();
        if (U == null) {
            U = q.a.AUTO;
        }
        int i10 = a.f10057a[U.ordinal()];
        if (i10 == 1) {
            this.f10054j = null;
            this.f10052h = null;
            if (!this.f10046b) {
                this.f10051g = null;
            }
        } else if (i10 != 2) {
            if (i10 != 3) {
                this.f10053i = _removeNonVisible(this.f10053i);
                this.f10052h = _removeNonVisible(this.f10052h);
                if (!z10 || this.f10053i == null) {
                    this.f10051g = _removeNonVisible(this.f10051g);
                    this.f10054j = _removeNonVisible(this.f10054j);
                }
            } else {
                this.f10053i = null;
                if (this.f10046b) {
                    this.f10051g = null;
                }
            }
        }
        return U;
    }

    public void f0() {
        this.f10051g = _trimByVisibility(this.f10051g);
        this.f10053i = _trimByVisibility(this.f10053i);
        this.f10054j = _trimByVisibility(this.f10054j);
        this.f10052h = _trimByVisibility(this.f10052h);
    }

    public POJOPropertyBuilder g0(n nVar) {
        return new POJOPropertyBuilder(this, nVar);
    }

    public com.fasterxml.jackson.databind.m getMetadata() {
        if (this.f10055k == null) {
            Boolean _findRequired = _findRequired();
            String _findDescription = _findDescription();
            Integer _findIndex = _findIndex();
            String _findDefaultValue = _findDefaultValue();
            if (_findRequired == null && _findIndex == null && _findDefaultValue == null) {
                com.fasterxml.jackson.databind.m mVar = com.fasterxml.jackson.databind.m.f10173j;
                if (_findDescription != null) {
                    mVar = mVar.f(_findDescription);
                }
                this.f10055k = mVar;
            } else {
                this.f10055k = com.fasterxml.jackson.databind.m.a(_findRequired, _findDescription, _findIndex, _findDefaultValue);
            }
            if (!this.f10046b) {
                this.f10055k = _getSetterInfo(this.f10055k);
            }
        }
        return this.f10055k;
    }

    public String getName() {
        n nVar = this.f10049e;
        if (nVar == null) {
            return null;
        }
        return nVar.c();
    }

    public POJOPropertyBuilder h0(String str) {
        n j10 = this.f10049e.j(str);
        if (j10 == this.f10049e) {
            return this;
        }
        return new POJOPropertyBuilder(this, j10);
    }

    public boolean l() {
        return (this.f10052h == null && this.f10054j == null && this.f10051g == null) ? false : true;
    }

    public boolean m() {
        return (this.f10053i == null && this.f10051g == null) ? false : true;
    }

    public n.b n() {
        n.b bVar;
        d s10 = s();
        AnnotationIntrospector annotationIntrospector = this.f10048d;
        if (annotationIntrospector == null) {
            bVar = null;
        } else {
            bVar = annotationIntrospector.H(s10);
        }
        if (bVar == null) {
            return n.b.c();
        }
        return bVar;
    }

    public o o() {
        return (o) W(new i());
    }

    public AnnotationIntrospector.a q() {
        AnnotationIntrospector.a aVar;
        AnnotationIntrospector.a aVar2 = this.f10056l;
        if (aVar2 == null) {
            AnnotationIntrospector.a aVar3 = (AnnotationIntrospector.a) W(new c());
            if (aVar3 == null) {
                aVar = f10045m;
            } else {
                aVar = aVar3;
            }
            this.f10056l = aVar;
            return aVar3;
        } else if (aVar2 == f10045m) {
            return null;
        } else {
            return aVar2;
        }
    }

    public Class<?>[] r() {
        return (Class[]) W(new b());
    }

    public g t() {
        k kVar = this.f10052h;
        if (kVar == null) {
            return null;
        }
        while (!(((g) kVar.f10067a).r() instanceof b)) {
            kVar = kVar.f10068b;
            if (kVar == null) {
                return (g) this.f10052h.f10067a;
            }
        }
        return (g) kVar.f10067a;
    }

    public String toString() {
        return "[Property '" + this.f10049e + "'; ctors: " + this.f10052h + ", field(s): " + this.f10051g + ", getter(s): " + this.f10053i + ", setter(s): " + this.f10054j + "]";
    }

    public Iterator<g> u() {
        k<g> kVar = this.f10052h;
        if (kVar == null) {
            return ClassUtil.j();
        }
        return new l(kVar);
    }

    public c v() {
        k<c> kVar = this.f10051g;
        if (kVar == null) {
            return null;
        }
        c cVar = (c) kVar.f10067a;
        k<T> kVar2 = kVar.f10068b;
        while (kVar2 != null) {
            c cVar2 = (c) kVar2.f10067a;
            Class<?> k10 = cVar.k();
            Class<?> k11 = cVar2.k();
            if (k10 != k11) {
                if (k10.isAssignableFrom(k11)) {
                    cVar = cVar2;
                } else if (k11.isAssignableFrom(k10)) {
                }
                kVar2 = kVar2.f10068b;
            }
            throw new IllegalArgumentException("Multiple fields representing property \"" + getName() + "\": " + cVar.l() + " vs " + cVar2.l());
        }
        return cVar;
    }

    public e w() {
        k<e> kVar = this.f10053i;
        if (kVar == null) {
            return null;
        }
        k<T> kVar2 = kVar.f10068b;
        if (kVar2 == null) {
            return (e) kVar.f10067a;
        }
        while (kVar2 != null) {
            Class<?> k10 = ((e) kVar.f10067a).k();
            Class<?> k11 = ((e) kVar2.f10067a).k();
            if (k10 != k11) {
                if (!k10.isAssignableFrom(k11)) {
                    if (k11.isAssignableFrom(k10)) {
                        continue;
                        kVar2 = kVar2.f10068b;
                    }
                }
                kVar = kVar2;
                kVar2 = kVar2.f10068b;
            }
            int _getterPriority = _getterPriority((e) kVar2.f10067a);
            int _getterPriority2 = _getterPriority((e) kVar.f10067a);
            if (_getterPriority != _getterPriority2) {
                if (_getterPriority >= _getterPriority2) {
                    kVar2 = kVar2.f10068b;
                }
                kVar = kVar2;
                kVar2 = kVar2.f10068b;
            } else {
                throw new IllegalArgumentException("Conflicting getter definitions for property \"" + getName() + "\": " + ((e) kVar.f10067a).l() + " vs " + ((e) kVar2.f10067a).l());
            }
        }
        this.f10053i = kVar.f();
        return (e) kVar.f10067a;
    }

    public d z() {
        if (this.f10046b) {
            return s();
        }
        d x10 = x();
        if (x10 == null) {
            return s();
        }
        return x10;
    }

    protected POJOPropertyBuilder(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotationIntrospector annotationIntrospector, boolean z10, com.fasterxml.jackson.databind.n nVar, com.fasterxml.jackson.databind.n nVar2) {
        this.f10047c = eVar;
        this.f10048d = annotationIntrospector;
        this.f10050f = nVar;
        this.f10049e = nVar2;
        this.f10046b = z10;
    }

    protected POJOPropertyBuilder(POJOPropertyBuilder pOJOPropertyBuilder, com.fasterxml.jackson.databind.n nVar) {
        this.f10047c = pOJOPropertyBuilder.f10047c;
        this.f10048d = pOJOPropertyBuilder.f10048d;
        this.f10050f = pOJOPropertyBuilder.f10050f;
        this.f10049e = nVar;
        this.f10051g = pOJOPropertyBuilder.f10051g;
        this.f10052h = pOJOPropertyBuilder.f10052h;
        this.f10053i = pOJOPropertyBuilder.f10053i;
        this.f10054j = pOJOPropertyBuilder.f10054j;
        this.f10046b = pOJOPropertyBuilder.f10046b;
    }
}
