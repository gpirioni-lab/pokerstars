package gb;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.liveperson.infra.g;
import com.liveperson.infra.l;
import db.h;
import db.i;
import s9.a0;
import sa.j0;
import sa.r0;
import sa.z;
import x8.o;
import x8.p;

public class e {

    /* renamed from: a  reason: collision with root package name */
    protected String f25532a;

    /* renamed from: b  reason: collision with root package name */
    private long f25533b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25534c = true;

    /* renamed from: d  reason: collision with root package name */
    private w7.b f25535d;

    /* renamed from: e  reason: collision with root package name */
    private f f25536e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final j0 f25537f;

    /* renamed from: g  reason: collision with root package name */
    private db.c f25538g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f25539h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f25540i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f25541j = false;

    class a implements i {
        a() {
        }

        public b0 a() {
            return e.this.f25537f.f28013d;
        }

        public c3 b() {
            return e.this.f25537f.f28015f;
        }

        public sa.c c() {
            return e.this.f25537f;
        }

        public cb.a d() {
            return e.this.f25537f.f28011b;
        }

        public z0 e() {
            return e.this.f25537f.f28014e;
        }

        public cb.f f() {
            return e.this.f25537f.f28010a;
        }
    }

    class b implements h {
        b() {
        }

        public void a() {
            com.liveperson.infra.i.instance.unregisterToNetworkChanges();
        }

        public void b() {
            com.liveperson.infra.i.instance.registerToNetworkChanges();
        }

        public boolean c() {
            return l.a();
        }
    }

    class c implements db.f {
        c() {
        }

        public void a() {
            e.this.H();
        }

        public void b() {
            e.this.G();
        }

        public void c(r0 r0Var, z zVar, String str) {
            e.this.f25537f.f28021l.n(r0Var, str);
            e.this.f25537f.f28021l.t(zVar, str);
            a0.a("BROADCAST_CONNECTING_TO_SERVER_ERROR");
        }

        public void d() {
            u7.c cVar = u7.c.f17176a;
            u7.b bVar = u7.b.LOGIN;
            cVar.k("AmsConnection", bVar, "On connected for brand: " + e.this.f25532a);
            f.i();
        }

        public void e() {
            e.this.K();
            e.this.f25537f.f28012c.f25839n.e();
        }

        public void f(z zVar, String str) {
            e.this.f25537f.f28021l.t(zVar, str);
            a0.a("BROADCAST_CONNECTING_TO_SERVER_ERROR");
        }

        public void g() {
            e.this.K();
            f.z();
        }

        public void h() {
            a0.a("BROADCAST_START_CONNECTING");
            f.y();
            u7.c cVar = u7.c.f17176a;
            u7.b bVar = u7.b.LOGIN;
            cVar.k("AmsConnection", bVar, "Start connecting for brand: " + e.this.f25532a);
        }
    }

    class d implements g<Object, Throwable> {
        d() {
        }

        public void onError(Throwable th2) {
            u7.c.f17176a.l("AmsConnection", u7.b.LOGIN, "getUpdates - Error. ", th2);
            e.this.L();
        }

        public void onSuccess(Object obj) {
            u7.c.f17176a.k("AmsConnection", u7.b.LOGIN, "getUpdates - Socket connection updates Success");
            f.x();
            e.this.W(true);
        }
    }

    /* renamed from: gb.e$e  reason: collision with other inner class name */
    static /* synthetic */ class C0368e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f25546a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                x8.p[] r0 = x8.p.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f25546a = r0
                x8.p r1 = x8.p.ERROR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f25546a     // Catch:{ NoSuchFieldError -> 0x001d }
                x8.p r1 = x8.p.CLOSED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f25546a     // Catch:{ NoSuchFieldError -> 0x0028 }
                x8.p r1 = x8.p.OPEN     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.e.C0368e.<clinit>():void");
        }
    }

    public class f implements y8.b {

        /* renamed from: a  reason: collision with root package name */
        private bb.b f25547a;

        /* renamed from: b  reason: collision with root package name */
        private z8.c f25548b;

        public f() {
        }

        public void a(p pVar) {
            u7.c cVar = u7.c.f17176a;
            u7.b bVar = u7.b.LOGIN;
            cVar.k("AmsConnection", bVar, "onStateChanged with state " + pVar.name());
            int i10 = C0368e.f25546a[pVar.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (this.f25547a != null) {
                    cVar.k("AmsConnection", bVar, "Notify error to task callback");
                    bb.b bVar2 = this.f25547a;
                    r0 r0Var = r0.OPEN_SOCKET;
                    z zVar = z.SOCKET;
                    bVar2.b(r0Var, zVar, new Exception("Open Socket - " + pVar.name()));
                    this.f25547a = null;
                } else {
                    cVar.i("AmsConnection", "Notify socket closed to state machine");
                    e.this.L();
                }
                z8.c cVar2 = this.f25548b;
                if (cVar2 != null) {
                    cVar2.b();
                    this.f25548b = null;
                }
            } else if (i10 == 3) {
                if (this.f25547a != null) {
                    cVar.k("AmsConnection", bVar, "Notify socket open successfully to task callback");
                    f.r();
                    this.f25547a.a();
                    this.f25547a = null;
                } else {
                    cVar.d("AmsConnection", r7.a.ERR_00000145, "Notify socket open successfully but callback is null - CHECK THIS OUT!");
                }
                z8.c cVar3 = this.f25548b;
                if (cVar3 != null) {
                    cVar3.c();
                    this.f25548b = null;
                }
                a0.a("BROADCAST_SOCKET_OPEN_ACTION");
                e.this.p();
            }
        }

        public void b(bb.b bVar) {
            this.f25547a = bVar;
        }

        public void c(z8.c cVar) {
            this.f25548b = cVar;
        }

        public void onDisconnected(String str, int i10) {
            u7.c cVar = u7.c.f17176a;
            u7.b bVar = u7.b.LOGIN;
            cVar.k("AmsConnection", bVar, "onDisconnected, reason " + str + " code " + i10);
            if (i10 != 0) {
                if (i10 == 4407 || i10 == 4401) {
                    e.this.Z();
                    e.this.G();
                } else if (i10 == 1200) {
                    e.this.Z();
                    e.this.F(str);
                } else {
                    cVar.k("AmsConnection", bVar, "on disconnect:  code " + i10 + ", Notify socket closed to state machine");
                    e.this.L();
                }
            }
        }
    }

    public e(j0 j0Var, String str) {
        this.f25537f = j0Var;
        this.f25535d = w7.b.e();
        this.f25532a = str;
        this.f25536e = new f();
        s();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(mb.i iVar) {
        iVar.h(true);
        o3 v10 = this.f25537f.f28014e.I0().v(this.f25532a);
        if (!iVar.i() || v10 == null) {
            iVar.t();
            return;
        }
        iVar.w(0).c();
        iVar.B(v10);
    }

    /* access modifiers changed from: private */
    public void F(String str) {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, this.f25532a + ": notifying host app invalid certificate");
        this.f25537f.f28021l.n(r0.INVALID_CERTIFICATE, str);
        a0.a("BROADCAST_CONNECTING_TO_SERVER_ERROR");
    }

    /* access modifiers changed from: private */
    public void G() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, this.f25532a + ": notifying host app token expired!");
        a0.a("BROADCAST_AMS_TOKEN_EXPIRED");
        this.f25537f.f28021l.onTokenExpired();
    }

    /* access modifiers changed from: private */
    public void H() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, this.f25532a + ": notifying host app user expired!");
        this.f25537f.f28021l.v();
    }

    private void I(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString("BROADCAST_KEY_BRAND_ID", this.f25532a);
        bundle.putBoolean("BROADCAST_AMS_CONNECTION_UPDATE_EXTRA", z10);
        a0.b("BROADCAST_AMS_CONNECTION_UPDATE_ACTION", bundle);
        this.f25537f.f28021l.f(z10);
    }

    /* access modifiers changed from: private */
    public void K() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, this.f25532a + ": disconnected!");
        W(false);
        U(false);
        a0();
        this.f25537f.O().e();
    }

    /* access modifiers changed from: private */
    public void L() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "onSocketProblem for brand " + this.f25532a);
        this.f25538g.Z();
    }

    private void M(boolean z10) {
        mb.i P = this.f25537f.P();
        if (z10) {
            this.f25537f.f28020k.d(this.f25532a);
            o7.g.b(new d(this, P));
            return;
        }
        P.h(false);
        P.g(this.f25539h);
    }

    private void O() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("BROADCAST_KEY_SOCKET_READY_EXTRA", y());
        bundle.putString("BROADCAST_KEY_BRAND_ID", this.f25532a);
        a0.b("BROADCAST_KEY_SOCKET_READY_ACTION", bundle);
    }

    /* access modifiers changed from: private */
    public void W(boolean z10) {
        this.f25541j = z10;
        O();
    }

    /* access modifiers changed from: private */
    public void Z() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "startDisconnecting for brand " + this.f25532a);
        this.f25538g.h0();
    }

    private void a0() {
        String g10 = this.f25537f.f28011b.g(this.f25532a);
        String h10 = this.f25537f.f28011b.h(this.f25532a);
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.c("AmsConnection", bVar, "Unregister socket for brand " + this.f25532a + ", connectionUrl = " + h10);
        o.c().m(g10, this.f25536e);
    }

    @NonNull
    private db.f k() {
        return new c();
    }

    @NonNull
    private h l() {
        return new b();
    }

    @NonNull
    private i m() {
        return new a();
    }

    /* access modifiers changed from: private */
    public void p() {
        u7.c.f17176a.i("AmsConnection", "Socket open - starting updating data...");
        r();
    }

    private void r() {
        new za.g(this.f25537f, this.f25532a, new d()).execute();
    }

    private void s() {
        db.f k10 = k();
        db.c cVar = new db.c(m(), l(), com.liveperson.infra.e.b(), this.f25532a, k10);
        this.f25538g = cVar;
        cVar.k(new i9.f(cVar.g(), this.f25538g));
    }

    public void B(long j10) {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "moveToBackground for brand " + this.f25532a);
        this.f25538g.R(j10);
    }

    public void C() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "moveToForeground for brand " + this.f25532a);
        this.f25538g.S();
    }

    public void D() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.c("AmsConnection", bVar, "networkAvailable: brand " + this.f25532a);
        this.f25538g.T();
    }

    public void E() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.c("AmsConnection", bVar, "networkLost: brand " + this.f25532a);
        this.f25538g.U();
    }

    public void J(z zVar, Throwable th2) {
        this.f25538g.X(zVar, th2);
    }

    public f N() {
        String g10 = this.f25537f.f28011b.g(this.f25532a);
        String h10 = this.f25537f.f28011b.h(this.f25532a);
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.c("AmsConnection", bVar, "Register socket for brand " + this.f25532a + ", connectionUrl = " + h10);
        o.c().i(g10, this.f25536e);
        return this.f25536e;
    }

    public void P() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "serviceStarted for brand " + this.f25532a);
        this.f25538g.c0();
    }

    public void Q() {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "serviceStopped for brand " + this.f25532a);
        this.f25538g.d0();
    }

    public void R(boolean z10) {
        this.f25540i = z10;
    }

    public void S(long j10) {
        this.f25533b = j10;
    }

    public void T(boolean z10) {
        this.f25534c = z10;
    }

    public void U(boolean z10) {
        if (z10 != this.f25539h) {
            u7.c cVar = u7.c.f17176a;
            u7.b bVar = u7.b.LOGIN;
            cVar.c("AmsConnection", bVar, this.f25532a + ": setIsUpdated = " + z10);
            this.f25539h = z10;
            I(z10);
            M(z10);
        }
    }

    public void V(long j10) {
        this.f25535d.m("KEY_PREF_LAST_UPDATE_TIME", this.f25532a, j10);
    }

    public void X(h9.a aVar) {
        this.f25538g.f0(aVar);
    }

    public void Y(boolean z10) {
        u7.c cVar = u7.c.f17176a;
        u7.b bVar = u7.b.LOGIN;
        cVar.k("AmsConnection", bVar, "startConnecting for brand, connectInBackground = " + z10);
        this.f25538g.g0(z10);
    }

    public long n() {
        return this.f25533b;
    }

    public long o() {
        return this.f25535d.g("KEY_PREF_LAST_UPDATE_TIME", this.f25532a, 0);
    }

    public void q() {
        if (!this.f25538g.i()) {
            db.c cVar = this.f25538g;
            cVar.k(new i9.f(cVar.g(), this.f25538g));
        }
    }

    public boolean t() {
        return this.f25540i;
    }

    public boolean u() {
        return this.f25538g.Q();
    }

    public boolean v() {
        return this.f25534c;
    }

    public boolean w() {
        return this.f25535d.g("KEY_PREF_LAST_UPDATE_TIME", this.f25532a, 0) == 0;
    }

    public boolean x() {
        boolean P;
        synchronized (this) {
            P = this.f25538g.P();
        }
        return P;
    }

    public boolean y() {
        return this.f25541j;
    }

    public boolean z() {
        return this.f25539h;
    }
}
