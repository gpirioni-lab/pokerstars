package u5;

import a6.c;
import com.bumptech.glide.d;
import com.bumptech.glide.h;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r5.f;
import r5.k;
import r5.l;
import u5.h;
import v5.b;
import w5.a;
import y5.n;

final class g<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n.a<?>> f15421a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f15422b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private d f15423c;

    /* renamed from: d  reason: collision with root package name */
    private Object f15424d;

    /* renamed from: e  reason: collision with root package name */
    private int f15425e;

    /* renamed from: f  reason: collision with root package name */
    private int f15426f;

    /* renamed from: g  reason: collision with root package name */
    private Class<?> f15427g;

    /* renamed from: h  reason: collision with root package name */
    private h.e f15428h;

    /* renamed from: i  reason: collision with root package name */
    private r5.h f15429i;

    /* renamed from: j  reason: collision with root package name */
    private Map<Class<?>, l<?>> f15430j;

    /* renamed from: k  reason: collision with root package name */
    private Class<Transcode> f15431k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f15432l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f15433m;

    /* renamed from: n  reason: collision with root package name */
    private f f15434n;

    /* renamed from: o  reason: collision with root package name */
    private com.bumptech.glide.f f15435o;

    /* renamed from: p  reason: collision with root package name */
    private j f15436p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f15437q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f15438r;

    g() {
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f15423c = null;
        this.f15424d = null;
        this.f15434n = null;
        this.f15427g = null;
        this.f15431k = null;
        this.f15429i = null;
        this.f15435o = null;
        this.f15430j = null;
        this.f15436p = null;
        this.f15421a.clear();
        this.f15432l = false;
        this.f15422b.clear();
        this.f15433m = false;
    }

    /* access modifiers changed from: package-private */
    public b b() {
        return this.f15423c.b();
    }

    /* access modifiers changed from: package-private */
    public List<f> c() {
        if (!this.f15433m) {
            this.f15433m = true;
            this.f15422b.clear();
            List<n.a<?>> g10 = g();
            int size = g10.size();
            for (int i10 = 0; i10 < size; i10++) {
                n.a aVar = g10.get(i10);
                if (!this.f15422b.contains(aVar.f16297a)) {
                    this.f15422b.add(aVar.f16297a);
                }
                for (int i11 = 0; i11 < aVar.f16298b.size(); i11++) {
                    if (!this.f15422b.contains(aVar.f16298b.get(i11))) {
                        this.f15422b.add(aVar.f16298b.get(i11));
                    }
                }
            }
        }
        return this.f15422b;
    }

    /* access modifiers changed from: package-private */
    public a d() {
        return this.f15428h.a();
    }

    /* access modifiers changed from: package-private */
    public j e() {
        return this.f15436p;
    }

    /* access modifiers changed from: package-private */
    public int f() {
        return this.f15426f;
    }

    /* access modifiers changed from: package-private */
    public List<n.a<?>> g() {
        if (!this.f15432l) {
            this.f15432l = true;
            this.f15421a.clear();
            List i10 = this.f15423c.h().i(this.f15424d);
            int size = i10.size();
            for (int i11 = 0; i11 < size; i11++) {
                n.a b10 = ((n) i10.get(i11)).b(this.f15424d, this.f15425e, this.f15426f, this.f15429i);
                if (b10 != null) {
                    this.f15421a.add(b10);
                }
            }
        }
        return this.f15421a;
    }

    /* access modifiers changed from: package-private */
    public <Data> t<Data, ?, Transcode> h(Class<Data> cls) {
        return this.f15423c.h().h(cls, this.f15427g, this.f15431k);
    }

    /* access modifiers changed from: package-private */
    public Class<?> i() {
        return this.f15424d.getClass();
    }

    /* access modifiers changed from: package-private */
    public List<n<File, ?>> j(File file) throws h.c {
        return this.f15423c.h().i(file);
    }

    /* access modifiers changed from: package-private */
    public r5.h k() {
        return this.f15429i;
    }

    /* access modifiers changed from: package-private */
    public com.bumptech.glide.f l() {
        return this.f15435o;
    }

    /* access modifiers changed from: package-private */
    public List<Class<?>> m() {
        return this.f15423c.h().j(this.f15424d.getClass(), this.f15427g, this.f15431k);
    }

    /* access modifiers changed from: package-private */
    public <Z> k<Z> n(v<Z> vVar) {
        return this.f15423c.h().k(vVar);
    }

    /* access modifiers changed from: package-private */
    public f o() {
        return this.f15434n;
    }

    /* access modifiers changed from: package-private */
    public <X> r5.d<X> p(X x10) throws h.e {
        return this.f15423c.h().m(x10);
    }

    /* access modifiers changed from: package-private */
    public Class<?> q() {
        return this.f15431k;
    }

    /* access modifiers changed from: package-private */
    public <Z> l<Z> r(Class<Z> cls) {
        l<Z> lVar = this.f15430j.get(cls);
        if (lVar == null) {
            Iterator<Map.Entry<Class<?>, l<?>>> it = this.f15430j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry next = it.next();
                if (((Class) next.getKey()).isAssignableFrom(cls)) {
                    lVar = (l) next.getValue();
                    break;
                }
            }
        }
        if (lVar != null) {
            return lVar;
        }
        if (!this.f15430j.isEmpty() || !this.f15437q) {
            return c.c();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* access modifiers changed from: package-private */
    public int s() {
        return this.f15425e;
    }

    /* access modifiers changed from: package-private */
    public boolean t(Class<?> cls) {
        return h(cls) != null;
    }

    /* access modifiers changed from: package-private */
    public <R> void u(d dVar, Object obj, f fVar, int i10, int i11, j jVar, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar2, r5.h hVar, Map<Class<?>, l<?>> map, boolean z10, boolean z11, h.e eVar) {
        this.f15423c = dVar;
        this.f15424d = obj;
        this.f15434n = fVar;
        this.f15425e = i10;
        this.f15426f = i11;
        this.f15436p = jVar;
        this.f15427g = cls;
        this.f15428h = eVar;
        this.f15431k = cls2;
        this.f15435o = fVar2;
        this.f15429i = hVar;
        this.f15430j = map;
        this.f15437q = z10;
        this.f15438r = z11;
    }

    /* access modifiers changed from: package-private */
    public boolean v(v<?> vVar) {
        return this.f15423c.h().n(vVar);
    }

    /* access modifiers changed from: package-private */
    public boolean w() {
        return this.f15438r;
    }

    /* access modifiers changed from: package-private */
    public boolean x(f fVar) {
        List<n.a<?>> g10 = g();
        int size = g10.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (g10.get(i10).f16297a.equals(fVar)) {
                return true;
            }
        }
        return false;
    }
}
