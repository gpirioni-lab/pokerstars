package bj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bj.l;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ko.b;
import ko.c;
import ko.d;
import ko.e;
import ko.f;
import ko.g;
import ko.h;
import ko.i;
import ko.j;
import ko.k;
import ko.m;
import ko.o;
import ko.p;
import ko.r;
import ko.s;
import ko.t;
import ko.u;
import ko.v;
import ko.w;
import ko.x;
import ko.y;

class n implements l {

    /* renamed from: a  reason: collision with root package name */
    private final g f29300a;

    /* renamed from: b  reason: collision with root package name */
    private final q f29301b;

    /* renamed from: c  reason: collision with root package name */
    private final t f29302c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Class<? extends s>, l.c<? extends s>> f29303d;

    /* renamed from: e  reason: collision with root package name */
    private final l.a f29304e;

    static class a implements l.b {

        /* renamed from: a  reason: collision with root package name */
        private final Map<Class<? extends s>, l.c<? extends s>> f29305a = new HashMap();

        /* renamed from: b  reason: collision with root package name */
        private l.a f29306b;

        a() {
        }

        @NonNull
        public l a(@NonNull g gVar, @NonNull q qVar) {
            l.a aVar = this.f29306b;
            if (aVar == null) {
                aVar = new b();
            }
            return new n(gVar, qVar, new t(), Collections.unmodifiableMap(this.f29305a), aVar);
        }

        @NonNull
        public <N extends s> l.b b(@NonNull Class<N> cls, @Nullable l.c<? super N> cVar) {
            if (cVar == null) {
                this.f29305a.remove(cls);
            } else {
                this.f29305a.put(cls, cVar);
            }
            return this;
        }
    }

    n(@NonNull g gVar, @NonNull q qVar, @NonNull t tVar, @NonNull Map<Class<? extends s>, l.c<? extends s>> map, @NonNull l.a aVar) {
        this.f29300a = gVar;
        this.f29301b = qVar;
        this.f29302c = tVar;
        this.f29303d = map;
        this.f29304e = aVar;
    }

    private void H(@NonNull s sVar) {
        l.c cVar = this.f29303d.get(sVar.getClass());
        if (cVar != null) {
            cVar.a(this, sVar);
        } else {
            s(sVar);
        }
    }

    public void A(w wVar) {
        H(wVar);
    }

    public void B(o oVar) {
        H(oVar);
    }

    public void C(g gVar) {
        H(gVar);
    }

    public void D(ko.l lVar) {
        H(lVar);
    }

    public void E(t tVar) {
        H(tVar);
    }

    public void F(f fVar) {
        H(fVar);
    }

    public <N extends s> void G(@NonNull Class<N> cls, int i10) {
        s sVar = this.f29300a.c().get(cls);
        if (sVar != null) {
            b(i10, sVar.a(this.f29300a, this.f29301b));
        }
    }

    public void a(@NonNull s sVar) {
        this.f29304e.b(this, sVar);
    }

    public void b(int i10, @Nullable Object obj) {
        t tVar = this.f29302c;
        t.j(tVar, obj, i10, tVar.length());
    }

    @NonNull
    public t builder() {
        return this.f29302c;
    }

    public void c(b bVar) {
        H(bVar);
    }

    public void d(@NonNull s sVar) {
        this.f29304e.a(this, sVar);
    }

    public void e(c cVar) {
        H(cVar);
    }

    public void f(p pVar) {
        H(pVar);
    }

    public void g(ko.n nVar) {
        H(nVar);
    }

    public void h(x xVar) {
        H(xVar);
    }

    public void i(u uVar) {
        H(uVar);
    }

    public void j(k kVar) {
        H(kVar);
    }

    public void k(i iVar) {
        H(iVar);
    }

    public void l(m mVar) {
        H(mVar);
    }

    public int length() {
        return this.f29302c.length();
    }

    public boolean m(@NonNull s sVar) {
        return sVar.e() != null;
    }

    @NonNull
    public q n() {
        return this.f29301b;
    }

    public void o(j jVar) {
        H(jVar);
    }

    public void p(y yVar) {
        H(yVar);
    }

    public void q(e eVar) {
        H(eVar);
    }

    public void r(d dVar) {
        H(dVar);
    }

    public void s(@NonNull s sVar) {
        s c10 = sVar.c();
        while (c10 != null) {
            s e10 = c10.e();
            c10.a(this);
            c10 = e10;
        }
    }

    public <N extends s> void t(@NonNull N n10, int i10) {
        G(n10.getClass(), i10);
    }

    public void u(r rVar) {
        H(rVar);
    }

    @NonNull
    public g v() {
        return this.f29300a;
    }

    public void w() {
        this.f29302c.append(10);
    }

    public void x() {
        if (this.f29302c.length() > 0 && 10 != this.f29302c.h()) {
            this.f29302c.append(10);
        }
    }

    public void y(v vVar) {
        H(vVar);
    }

    public void z(h hVar) {
        H(hVar);
    }
}
