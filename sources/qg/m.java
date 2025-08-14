package qg;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import eg.a;
import eg.d;
import eg.f;
import eg.h;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import lg.c;
import lg.e;
import lg.j;
import og.b;
import qg.x;
import sg.g;

public class m implements n {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f39537a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f39538b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final String f39539c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private x f39540d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private c f39541e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private s f39542f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private a0 f39543g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private v f39544h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private b f39545i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    private h f39546j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private d f39547k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private z f39548l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    private j f39549m = new j();
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    private u f39550n = new u();
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    private e f39551o = new e();
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    private pg.d f39552p = new pg.d();
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private ng.b f39553q = new ng.b();

    public m(@NonNull Context context, @NonNull String str, @NonNull eg.e eVar, @NonNull List<a> list) {
        Objects.requireNonNull(context);
        Objects.requireNonNull(eVar);
        Objects.requireNonNull(list);
        this.f39538b = str;
        this.f39537a = context;
        String packageName = context.getPackageName();
        this.f39539c = packageName;
        this.f39548l = new z(packageName);
        this.f39549m.f39265a = eVar;
        this.f39546j = new h(packageName);
        s(list);
        z zVar = this.f39548l;
        if (zVar.f39647t == null) {
            zVar.f39647t = new h(packageName);
        }
        g();
    }

    @NonNull
    private c m() {
        j jVar = this.f39549m;
        e eVar = this.f39551o;
        c.a o10 = new c.a().k(jVar.c()).g(jVar.b()).e(jVar.e()).f(jVar.a()).n(eVar.c()).l(eVar.a()).i(eVar.h()).c(eVar.f()).b(eVar.g()).p(eVar.d()).d(eVar.i()).h(eVar.b()).o(eVar.e());
        sg.c method = jVar.getMethod();
        if (method != null) {
            o10.j(method);
        }
        g protocol = jVar.getProtocol();
        if (protocol != null) {
            o10.m(protocol);
        }
        String d10 = jVar.d();
        if (d10 == null) {
            d10 = "";
        }
        c cVar = new c(this.f39537a, d10, o10);
        if (this.f39551o.f39251k) {
            cVar.n();
        }
        return cVar;
    }

    @NonNull
    private b n() {
        return new b(this);
    }

    @NonNull
    private s o() {
        return new s(this.f39537a, this.f39550n);
    }

    @NonNull
    private v p() {
        return new v(this);
    }

    @NonNull
    private x q() {
        androidx.core.util.a<ug.e> c10;
        c j10 = j();
        s f10 = f();
        z a10 = a();
        pg.d l10 = l();
        x.f r10 = new x.f(j10, this.f39538b, a10.C(), this.f39537a).q(f10).s(a10.d()).d(Boolean.valueOf(a10.x())).i(a10.getLogLevel()).k(a10.i()).m(a10.k()).p(a10.s()).a(a10.l()).l(Boolean.valueOf(a10.D())).e(Boolean.valueOf(a10.g())).n(Boolean.valueOf(a10.c())).o(Boolean.valueOf(a10.A())).j(Boolean.valueOf(a10.o())).h(a10.w()).b(Boolean.valueOf(a10.u())).r(Boolean.valueOf(a10.f()));
        vg.c a11 = l10.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        x.f t10 = r10.c(a11.a(timeUnit)).f(l10.b().a(timeUnit)).t(Boolean.valueOf(a10.z()));
        ng.b h10 = h();
        if (h10.f39379e != null) {
            t10.g(h10.a(), h10.c(), h10.d(), h10.b());
        }
        x xVar = new x(t10);
        d dVar = this.f39547k;
        if (dVar != null) {
            xVar.C(dVar.f38305a);
        }
        if (this.f39548l.f39648u) {
            xVar.u();
        }
        if (this.f39552p.f39451e) {
            xVar.v();
        }
        pg.b m10 = xVar.m();
        if (!(m10 == null || (c10 = this.f39552p.c()) == null)) {
            m10.f39446p = c10;
        }
        return xVar;
    }

    @NonNull
    private a0 r() {
        return new a0(this);
    }

    private void s(@NonNull List<a> list) {
        for (a next : list) {
            if (next instanceof eg.e) {
                this.f39549m.f39265a = (eg.e) next;
            } else if (next instanceof h) {
                this.f39548l.f39647t = (h) next;
            } else if (next instanceof eg.g) {
                this.f39550n.f39576k = (eg.g) next;
            } else if (next instanceof f) {
                this.f39552p.f39450d = (f) next;
            } else if (next instanceof eg.b) {
                this.f39551o.f39250j = (eg.b) next;
            } else if (next instanceof eg.c) {
                this.f39553q.f39379e = (eg.c) next;
            } else if (next instanceof d) {
                this.f39547k = (d) next;
            }
        }
    }

    private void u() {
        this.f39548l.f39647t = new h(this.f39539c);
        this.f39550n.f39576k = null;
        this.f39551o.f39250j = null;
        this.f39552p.f39450d = null;
        this.f39553q.f39379e = null;
    }

    private void v() {
        this.f39541e = null;
        this.f39542f = null;
        this.f39540d = null;
    }

    private void w() {
        x xVar = this.f39540d;
        if (xVar != null) {
            xVar.i();
        }
        c cVar = this.f39541e;
        if (cVar != null) {
            cVar.r();
        }
    }

    @NonNull
    public z a() {
        return this.f39548l;
    }

    @NonNull
    public Boolean b() {
        return Boolean.valueOf(this.f39540d != null);
    }

    @NonNull
    public u c() {
        return this.f39550n;
    }

    @NonNull
    public b d() {
        if (this.f39545i == null) {
            this.f39545i = n();
        }
        return this.f39545i;
    }

    @NonNull
    public v e() {
        if (this.f39544h == null) {
            this.f39544h = p();
        }
        return this.f39544h;
    }

    @NonNull
    public s f() {
        if (this.f39542f == null) {
            this.f39542f = o();
        }
        return this.f39542f;
    }

    @NonNull
    public x g() {
        if (this.f39540d == null) {
            this.f39540d = q();
        }
        return this.f39540d;
    }

    @NonNull
    public ng.b h() {
        return this.f39553q;
    }

    @NonNull
    public String i() {
        return this.f39538b;
    }

    @NonNull
    public c j() {
        if (this.f39541e == null) {
            this.f39541e = m();
        }
        return this.f39541e;
    }

    @NonNull
    public a0 k() {
        if (this.f39543g == null) {
            this.f39543g = r();
        }
        return this.f39543g;
    }

    @NonNull
    public pg.d l() {
        return this.f39552p;
    }

    public void t(@NonNull List<a> list) {
        w();
        u();
        s(list);
        v();
        g();
    }
}
