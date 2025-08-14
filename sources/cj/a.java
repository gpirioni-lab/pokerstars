package cj;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import bj.j;
import bj.l;
import bj.q;
import bj.s;
import cj.b;
import java.util.ArrayList;
import java.util.List;
import ko.r;
import ko.t;
import ko.u;
import ko.v;
import ko.w;
import ko.x;
import ko.y;

public class a extends bj.a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final List<p> f30374a = new ArrayList(0);

    /* renamed from: cj.a$a  reason: collision with other inner class name */
    class C0471a implements l.c<y> {
        C0471a() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull y yVar) {
            lVar.d(yVar);
            int length = lVar.length();
            lVar.builder().append(160);
            lVar.t(yVar, length);
            lVar.a(yVar);
        }
    }

    class b implements l.c<ko.j> {
        b() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.j jVar) {
            lVar.d(jVar);
            int length = lVar.length();
            lVar.s(jVar);
            b.f30379d.d(lVar.n(), Integer.valueOf(jVar.n()));
            lVar.t(jVar, length);
            lVar.a(jVar);
        }
    }

    class c implements l.c<v> {
        c() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull v vVar) {
            lVar.builder().append(' ');
        }
    }

    class d implements l.c<ko.i> {
        d() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.i iVar) {
            lVar.x();
        }
    }

    class e implements l.c<u> {
        e() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull u uVar) {
            boolean c10 = a.o(uVar);
            if (!c10) {
                lVar.d(uVar);
            }
            int length = lVar.length();
            lVar.s(uVar);
            b.f30381f.d(lVar.n(), Boolean.valueOf(c10));
            lVar.t(uVar, length);
            if (!c10) {
                lVar.a(uVar);
            }
        }
    }

    class f implements l.c<ko.o> {
        f() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.o oVar) {
            int length = lVar.length();
            lVar.s(oVar);
            b.f30380e.d(lVar.n(), oVar.m());
            lVar.t(oVar, length);
        }
    }

    class g implements l.c<x> {
        g() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull x xVar) {
            String m10 = xVar.m();
            lVar.builder().d(m10);
            if (!a.this.f30374a.isEmpty()) {
                int length = lVar.length() - m10.length();
                for (p a10 : a.this.f30374a) {
                    a10.a(lVar, m10, length);
                }
            }
        }
    }

    class h implements l.c<w> {
        h() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull w wVar) {
            int length = lVar.length();
            lVar.s(wVar);
            lVar.t(wVar, length);
        }
    }

    class i implements l.c<ko.g> {
        i() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.g gVar) {
            int length = lVar.length();
            lVar.s(gVar);
            lVar.t(gVar, length);
        }
    }

    class j implements l.c<ko.b> {
        j() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.b bVar) {
            lVar.d(bVar);
            int length = lVar.length();
            lVar.s(bVar);
            lVar.t(bVar, length);
            lVar.a(bVar);
        }
    }

    class k implements l.c<ko.d> {
        k() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.d dVar) {
            int length = lVar.length();
            lVar.builder().append(160).d(dVar.m()).append(160);
            lVar.t(dVar, length);
        }
    }

    class l implements l.c<ko.h> {
        l() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.h hVar) {
            a.y(lVar, hVar.q(), hVar.r(), hVar);
        }
    }

    class m implements l.c<ko.n> {
        m() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.n nVar) {
            a.y(lVar, (String) null, nVar.n(), nVar);
        }
    }

    class n implements l.c<ko.m> {
        n() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull ko.m mVar) {
            s sVar = lVar.v().c().get(ko.m.class);
            if (sVar == null) {
                lVar.s(mVar);
                return;
            }
            int length = lVar.length();
            lVar.s(mVar);
            if (length == lVar.length()) {
                lVar.builder().append(65532);
            }
            bj.g v10 = lVar.v();
            String b10 = v10.a().b(mVar.m());
            q n10 = lVar.n();
            lj.c.f39281a.d(n10, b10);
            lj.c.f39282b.d(n10, Boolean.valueOf(mVar.f() instanceof ko.o));
            lj.c.f39283c.d(n10, null);
            lVar.b(length, sVar.a(v10, n10));
        }
    }

    class o implements l.c<r> {
        o() {
        }

        /* renamed from: b */
        public void a(@NonNull bj.l lVar, @NonNull r rVar) {
            int length = lVar.length();
            lVar.s(rVar);
            ko.a m10 = rVar.f();
            if (m10 instanceof t) {
                t tVar = (t) m10;
                int q10 = tVar.q();
                b.f30376a.d(lVar.n(), b.a.ORDERED);
                b.f30378c.d(lVar.n(), Integer.valueOf(q10));
                tVar.s(tVar.q() + 1);
            } else {
                b.f30376a.d(lVar.n(), b.a.BULLET);
                b.f30377b.d(lVar.n(), Integer.valueOf(a.r(rVar)));
            }
            lVar.t(rVar, length);
            if (lVar.m(rVar)) {
                lVar.x();
            }
        }
    }

    public interface p {
        void a(@NonNull bj.l lVar, @NonNull String str, int i10);
    }

    protected a() {
    }

    private static void e(@NonNull l.b bVar) {
        bVar.b(ko.b.class, new j());
    }

    private static void f(@NonNull l.b bVar) {
        bVar.b(ko.c.class, new d());
    }

    private static void g(@NonNull l.b bVar) {
        bVar.b(ko.d.class, new k());
    }

    @NonNull
    public static a h() {
        return new a();
    }

    private static void i(@NonNull l.b bVar) {
        bVar.b(ko.g.class, new i());
    }

    private static void j(@NonNull l.b bVar) {
        bVar.b(ko.h.class, new l());
    }

    private static void k(@NonNull l.b bVar) {
        bVar.b(ko.i.class, new d());
    }

    private static void l(@NonNull l.b bVar) {
        bVar.b(ko.j.class, new b());
    }

    private static void m(l.b bVar) {
        bVar.b(ko.m.class, new n());
    }

    private static void n(@NonNull l.b bVar) {
        bVar.b(ko.n.class, new m());
    }

    /* access modifiers changed from: private */
    public static boolean o(@NonNull u uVar) {
        ko.a m10 = uVar.f();
        if (m10 == null) {
            return false;
        }
        ko.s f10 = m10.f();
        if (f10 instanceof ko.q) {
            return ((ko.q) f10).n();
        }
        return false;
    }

    private static void p(@NonNull l.b bVar) {
        bVar.b(ko.o.class, new f());
    }

    private static void q(@NonNull l.b bVar) {
        bVar.b(r.class, new o());
    }

    /* access modifiers changed from: private */
    public static int r(@NonNull ko.s sVar) {
        int i10 = 0;
        for (ko.s f10 = sVar.f(); f10 != null; f10 = f10.f()) {
            if (f10 instanceof r) {
                i10++;
            }
        }
        return i10;
    }

    private static void s(@NonNull l.b bVar) {
        bVar.b(t.class, new d());
    }

    private static void t(@NonNull l.b bVar) {
        bVar.b(u.class, new e());
    }

    private static void u(@NonNull l.b bVar) {
        bVar.b(v.class, new c());
    }

    private static void v(@NonNull l.b bVar) {
        bVar.b(w.class, new h());
    }

    private void w(@NonNull l.b bVar) {
        bVar.b(x.class, new g());
    }

    private static void x(@NonNull l.b bVar) {
        bVar.b(y.class, new C0471a());
    }

    @VisibleForTesting
    static void y(@NonNull bj.l lVar, @Nullable String str, @NonNull String str2, @NonNull ko.s sVar) {
        lVar.d(sVar);
        int length = lVar.length();
        lVar.builder().append(160).append(10).append(lVar.v().d().a(str, str2));
        lVar.x();
        lVar.builder().append(160);
        b.f30382g.d(lVar.n(), str);
        lVar.t(sVar, length);
        lVar.a(sVar);
    }

    public void configureSpansFactory(@NonNull j.a aVar) {
        dj.b bVar = new dj.b();
        aVar.a(w.class, new dj.h()).a(ko.g.class, new dj.d()).a(ko.b.class, new dj.a()).a(ko.d.class, new dj.c()).a(ko.h.class, bVar).a(ko.n.class, bVar).a(r.class, new dj.g()).a(ko.j.class, new dj.e()).a(ko.o.class, new dj.f()).a(y.class, new dj.i());
    }

    public void configureVisitor(@NonNull l.b bVar) {
        w(bVar);
        v(bVar);
        i(bVar);
        e(bVar);
        g(bVar);
        j(bVar);
        n(bVar);
        m(bVar);
        f(bVar);
        s(bVar);
        q(bVar);
        x(bVar);
        l(bVar);
        u(bVar);
        k(bVar);
        t(bVar);
        p(bVar);
    }

    @NonNull
    public a d(@NonNull p pVar) {
        this.f30374a.add(pVar);
        return this;
    }
}
