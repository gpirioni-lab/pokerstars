package db;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.audio.MpegAudioUtil;
import eb.l;
import eb.m;
import eb.n;
import eb.o;
import eb.p;
import eb.q;
import eb.r;
import java.util.ArrayList;
import java.util.List;
import r8.a;
import sa.r0;
import sa.z;
import za.w;

public class c extends i9.b {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public int f24863d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f24864e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public List<bb.c> f24865f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public List<bb.c> f24866g;
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public h f24867h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public j f24868i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public g f24869j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public f f24870k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public d f24871l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public C0353c f24872m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public i f24873n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final i f24874o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final h f24875p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public final f f24876q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public final com.liveperson.infra.f f24877r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public final r8.a f24878s = new a.b().b(1).c(300000).d(MpegAudioUtil.MAX_RATE_BYTES_PER_SECOND).e(2.0d).a();
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public long f24879t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public long f24880u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public d f24881v;

    abstract class a extends a {

        /* renamed from: d  reason: collision with root package name */
        protected Runnable f24882d = null;

        public a(String str, String str2) {
            super(str, str2);
        }

        public Runnable w() {
            return this.f24882d;
        }
    }

    class b extends a {
        public b(String str, String str2) {
            super(str, str2);
        }

        private void x() {
            if (c.this.f24879t < 0) {
                long unused = c.this.f24880u = 0;
            }
            long unused2 = c.this.f24880u = System.currentTimeMillis() + c.this.f24879t;
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            cVar.a(str, "scheduleBackgroundConnectionTimeout: Setting background connection timeout for: " + c.this.f24879t);
            eb.b bVar = new eb.b();
            c cVar2 = c.this;
            this.f24882d = cVar2.j(bVar, cVar2.f24879t);
        }

        public void a() {
            super.a();
            u7.c.f17176a.a(this.f24844a, "actionOnExit: Canceling backgroundTimeoutEvent");
            c.this.d(this.f24882d);
            this.f24882d = null;
        }

        public void b() {
            super.b();
            x();
        }

        public void e(eb.a aVar) {
            super.e(aVar);
            u7.c cVar = u7.c.f17176a;
            cVar.a(this.f24844a, "BackgroundTimeoutEvent: Got a new background event");
            long currentTimeMillis = System.currentTimeMillis() + c.this.f24879t;
            if (currentTimeMillis > c.this.f24880u) {
                String str = this.f24844a;
                cVar.a(str, "BackgroundTimeoutEvent: new time for background is greater than the current (" + currentTimeMillis + " > " + c.this.f24880u + "). Cancel old and set new timeout");
                c.this.d(this.f24882d);
                x();
                return;
            }
            String str2 = this.f24844a;
            cVar.a(str2, "BackgroundTimeoutEvent: new time for background is smaller than the current (" + currentTimeMillis + " < " + c.this.f24880u + "). Do nothing");
        }

        public void f(eb.b bVar) {
            super.f(bVar);
            u7.c.f17176a.a(this.f24844a, "BackgroundTimeoutEvent: Timeout expired. Setting mBackgroundConnectionTimeoutEvent to null");
            this.f24882d = null;
        }

        public void j(eb.f fVar) {
            super.j(fVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void k(eb.g gVar) {
            super.k(gVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void o(eb.k kVar) {
            super.o(kVar);
            u7.c.f17176a.a(this.f24844a, "BackgroundParentState: actionOnEntry: Sending BACKGROUND state (if conversation active)");
            c.this.f24874o.c().a(c.this.f24864e, c.this.f24864e, p8.b.BACKGROUND);
        }

        public void s(o oVar) {
            super.s(oVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }
    }

    /* renamed from: db.c$c  reason: collision with other inner class name */
    class C0353c extends e {
        public C0353c(a aVar, String str, String str2) {
            super(aVar, str, str2);
        }

        public void e(eb.a aVar) {
            super.e(aVar);
        }

        public void i(eb.e eVar) {
            super.i(eVar);
            c cVar = c.this;
            cVar.f(cVar.f24870k, new eb.k());
        }

        public void o(eb.k kVar) {
            super.o(kVar);
        }

        public void p(l lVar) {
            if (((a) this.f24846c).w() != null) {
                c cVar = c.this;
                cVar.e(cVar.f24871l);
                return;
            }
            c cVar2 = c.this;
            cVar2.e(cVar2.f24868i);
        }
    }

    class d extends e {
        public d(a aVar, String str, String str2) {
            super(aVar, str, str2);
        }

        public void e(eb.a aVar) {
            super.e(aVar);
        }

        public void f(eb.b bVar) {
            super.f(bVar);
            u7.c.f17176a.a(this.f24844a, "BackgroundTimeoutEvent. We're in background without service. Disconnecting...");
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void i(eb.e eVar) {
            super.i(eVar);
            c cVar = c.this;
            cVar.f(cVar.f24869j, new eb.k());
        }

        public void o(eb.k kVar) {
            super.o(kVar);
        }

        public void q(m mVar) {
            super.q(mVar);
            c cVar = c.this;
            cVar.e(cVar.f24872m);
        }
    }

    abstract class e extends a {
        public e(a aVar, String str, String str2) {
            super(aVar, str, str2);
        }

        public boolean c() {
            return true;
        }

        public void h(eb.d dVar) {
            super.h(dVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void k(eb.g gVar) {
            super.k(gVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void r(n nVar) {
            super.r(nVar);
            c cVar = c.this;
            cVar.f(cVar.f24868i, nVar);
        }
    }

    class f extends e {
        public f(a aVar, String str, String str2) {
            super(aVar, str, str2);
        }

        public void e(eb.a aVar) {
            super.e(aVar);
            c cVar = c.this;
            cVar.f(cVar.f24872m, new eb.k());
        }

        public void o(eb.k kVar) {
            super.o(kVar);
        }

        public void p(l lVar) {
            super.p(lVar);
            c cVar = c.this;
            cVar.e(cVar.f24869j);
        }
    }

    class g extends e {
        public g(a aVar, String str, String str2) {
            super(aVar, str, str2);
        }

        public void b() {
            super.b();
            c.this.f24876q.d();
        }

        public void e(eb.a aVar) {
            super.e(aVar);
            c cVar = c.this;
            cVar.f(cVar.f24871l, new eb.k());
        }

        public void o(eb.k kVar) {
            super.o(kVar);
        }

        public void q(m mVar) {
            super.q(mVar);
            c cVar = c.this;
            cVar.e(cVar.f24870k);
        }
    }

    class h extends a {

        /* renamed from: d  reason: collision with root package name */
        boolean f24890d = false;

        /* renamed from: e  reason: collision with root package name */
        boolean f24891e = false;

        /* renamed from: f  reason: collision with root package name */
        private Runnable f24892f = null;

        /* renamed from: g  reason: collision with root package name */
        private n f24893g = null;

        /* renamed from: h  reason: collision with root package name */
        private boolean f24894h = false;

        public h(String str, String str2) {
            super(str, str2);
        }

        private boolean w() {
            if (this.f24893g != null) {
                u7.c.f17176a.a(this.f24844a, "Disconnected event is waiting. running disconnect flow");
                c cVar = c.this;
                cVar.f(cVar.f24868i, this.f24893g);
                return true;
            } else if (!this.f24890d && !this.f24891e) {
                return false;
            } else {
                u7.c.f17176a.a(this.f24844a, "ShutDown-Disconnect event is waiting. running disconnect flow with ShutDown flow");
                c cVar2 = c.this;
                cVar2.e(cVar2.f24868i);
                return true;
            }
        }

        public void a() {
            super.a();
            if (this.f24892f != null) {
                u7.c.f17176a.a(this.f24844a, "Clearing waiting delayed tasks.");
                c.this.d(this.f24892f);
                this.f24892f = null;
            }
        }

        public void b() {
            boolean z10;
            super.b();
            c.this.f24876q.h();
            g f10 = c.this.f24874o.d().f(c.this.f24864e);
            if (f10 == null || (!f10.c() && !f10.g())) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (c.this.f24874o.d().o(c.this.f24864e) || z10) {
                u7.c.f17176a.c(this.f24844a, u7.b.LOGIN, "ConnectingState actionOnEntry: CSDS data is missing from persistence OR version wasn't compatible on last connection or full flow required.");
                c cVar = c.this;
                List unused = cVar.f24865f = cVar.f24881v.i();
                this.f24894h = false;
            } else {
                u7.c.f17176a.c(this.f24844a, u7.b.LOGIN, "ConnectingState actionOnEntry: Persistence has CSDS data. Start short connection process");
                c cVar2 = c.this;
                List unused2 = cVar2.f24865f = cVar2.f24881v.j();
                this.f24894h = true;
            }
            int unused3 = c.this.f24863d = 0;
            c.this.f24878s.g();
            this.f24890d = false;
            this.f24891e = false;
            this.f24893g = null;
            c.this.c(new eb.h());
        }

        public boolean d() {
            return true;
        }

        public void e(eb.a aVar) {
            super.e(aVar);
            u7.c.f17176a.a(this.f24844a, "Got BackgroundEvent. Disconnecting...");
            this.f24891e = true;
            if (this.f24892f != null) {
                c cVar = c.this;
                cVar.e(cVar.f24868i);
            }
        }

        public void g(eb.c cVar) {
            super.g(cVar);
            u7.c.f17176a.a(this.f24844a, "Already Connecting");
            this.f24890d = false;
        }

        public void h(eb.d dVar) {
            super.h(dVar);
            u7.c.f17176a.a(this.f24844a, "Got DisconnectEvent...");
            c.this.f24874o.d().c(c.this.f24864e).n();
            this.f24890d = true;
            if (this.f24892f != null) {
                c cVar = c.this;
                cVar.e(cVar.f24868i);
            }
        }

        public void i(eb.e eVar) {
            super.i(eVar);
            u7.c.f17176a.a(this.f24844a, "Cancel any background waiting event");
            this.f24891e = false;
        }

        public void k(eb.g gVar) {
            super.k(gVar);
            c cVar = c.this;
            cVar.e(cVar.f24868i);
        }

        public void l(eb.h hVar) {
            this.f24892f = null;
            if (!w()) {
                boolean a10 = c.this.f24877r.a(c.this.f24864e);
                if (c.this.f24863d < c.this.f24865f.size()) {
                    bb.c cVar = (bb.c) c.this.f24865f.get(c.this.f24863d);
                    if (!cVar.e() || a10) {
                        cVar.b(c.this.f24864e);
                        cVar.h(false);
                        u7.c cVar2 = u7.c.f17176a;
                        String str = this.f24844a;
                        cVar2.a(str, "Running task: " + cVar.getClass().getSimpleName() + " Retry #" + c.this.f24878s.e() + ", After delay: " + c.this.f24878s.c());
                        cVar.execute();
                        return;
                    }
                    c.J(c.this);
                    c.this.c(hVar);
                    return;
                }
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a(this.f24844a, "Connected flow finished successfully! :)");
                if (this.f24894h) {
                    cVar3.a(this.f24844a, "RunTaskEvent: initiate the secondary connection flow");
                    if (a10) {
                        c cVar4 = c.this;
                        cVar4.f(cVar4.f24869j, new eb.i());
                        return;
                    }
                    c cVar5 = c.this;
                    cVar5.e(cVar5.f24868i);
                    return;
                }
                c cVar6 = c.this;
                cVar6.e0(cVar6.f24864e, false);
                if (a10) {
                    c cVar7 = c.this;
                    cVar7.e(cVar7.f24869j);
                    return;
                }
                c cVar8 = c.this;
                cVar8.e(cVar8.f24868i);
            }
        }

        public void n(eb.j jVar) {
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            cVar.a(str, "Ignoring SecondaryTaskSuccessEvent: " + jVar);
        }

        public void r(n nVar) {
            u7.c.f17176a.a(this.f24844a, "Got ShutDownEvent");
            this.f24893g = nVar;
        }

        public void t(p pVar) {
            String str;
            super.t(pVar);
            if (pVar.b() == null) {
                str = "--no exception--";
            } else {
                str = pVar.b().getMessage();
            }
            u7.c cVar = u7.c.f17176a;
            String str2 = this.f24844a;
            r7.a aVar = r7.a.ERR_000000A4;
            cVar.e(str2, aVar, "Connection task " + pVar.f() + " failed.", pVar.b());
            r0 f10 = pVar.f();
            r0 r0Var = r0.IDP;
            if (f10 == r0Var && pVar.c() == p8.a.USER_EXPIRED) {
                cVar.d(this.f24844a, r7.a.ERR_000000A5, "User expired! reconnecting with new User");
                c.this.a0();
                c.this.f24878s.g();
            } else if (pVar.f() == r0Var && pVar.c() == p8.a.TOKEN_EXPIRED) {
                c.this.f24874o.b().S(c.this.f24864e);
                c.this.f24876q.b();
                c cVar2 = c.this;
                cVar2.e(cVar2.f24873n);
                c.this.f24878s.g();
            } else if (pVar.f() == r0Var && pVar.c() == p8.a.INVALID_CERTIFICATE) {
                c.this.W(r0.INVALID_CERTIFICATE, z.INVALID_CERTIFICATE, str);
            } else {
                c.this.f24878s.a();
            }
            if (pVar.f() == r0Var || c.this.f24878s.c() == -1) {
                String str3 = this.f24844a;
                cVar.p(str3, "Connection task " + pVar.f() + " failed. Finishing connecting flow.");
                c.this.W(pVar.f(), pVar.d(), str);
                c cVar3 = c.this;
                cVar3.e(cVar3.f24873n);
                c cVar4 = c.this;
                cVar4.e0(cVar4.f24864e, true);
                if (c.this.f24874o.d().c(c.this.f24864e) != null) {
                    c.this.f24874o.d().c(c.this.f24864e).n();
                }
            } else if (!w()) {
                String str4 = this.f24844a;
                cVar.a(str4, "Scheduling Task " + pVar.e() + " in " + c.this.f24878s.c() + " millis. retry number = " + c.this.f24878s.e());
                c cVar5 = c.this;
                this.f24892f = cVar5.j(new eb.h(cVar5.f24863d, c.this.f24878s.e()), c.this.f24878s.c());
            }
        }

        public void u(q qVar) {
            super.u(qVar);
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            cVar.a(str, "Task " + qVar.b() + " finished successfully");
            if (!w()) {
                c.J(c.this);
                c.this.f24878s.g();
                cVar.a(this.f24844a, "Running next task...");
                c cVar2 = c.this;
                cVar2.j(new eb.h(cVar2.f24863d, c.this.f24878s.e()), c.this.f24878s.c());
            }
        }
    }

    class i extends a {
        public i(String str, String str2) {
            super(str, str2);
        }

        private void w() {
            if (!c.this.f24877r.a(c.this.f24864e)) {
                u7.c.f17176a.a(this.f24844a, "Unregister to network changes");
                c.this.f24875p.a();
            } else if (!c.this.f24875p.c()) {
                u7.c.f17176a.a(this.f24844a, "Register to network changes");
                c.this.f24875p.b();
            }
        }

        public void a() {
            super.a();
            c.this.f24875p.b();
        }

        public void b() {
            super.b();
            c.this.f24876q.e();
            w();
        }

        public void e(eb.a aVar) {
            w();
        }

        public void g(eb.c cVar) {
            if (c.this.f24875p == null || !c.this.f24875p.c() || c.this.f24874o.c().b(c.this.f24864e) || (!c.this.f24877r.a(c.this.f24864e) && !cVar.b())) {
                u7.c.f17176a.a(this.f24844a, "ignoring ConnectEvent (either no connection or already connected or in bg");
                return;
            }
            c cVar2 = c.this;
            cVar2.e(cVar2.f24867h);
        }

        public void h(eb.d dVar) {
            u7.c.f17176a.a(this.f24844a, "ignoring DisconnectEvent (already connected");
        }

        public void i(eb.e eVar) {
            boolean z10;
            w();
            boolean b10 = c.this.f24874o.c().b(c.this.f24864e);
            if (c.this.f24875p == null || !c.this.f24875p.c()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10 || b10) {
                u7.c cVar = u7.c.f17176a;
                String str = this.f24844a;
                cVar.a(str, "ignoring ForegroundEvent (either no connection or already connected) network: " + z10 + "is socket open = " + b10);
                return;
            }
            c cVar2 = c.this;
            cVar2.e(cVar2.f24867h);
        }

        public void j(eb.f fVar) {
            if (c.this.f24877r.a(c.this.f24864e)) {
                c cVar = c.this;
                cVar.e(cVar.f24867h);
                return;
            }
            u7.c.f17176a.a(this.f24844a, "ignoring NetworkAvailableEvent (conversation is not in the foreground)");
        }

        public void r(n nVar) {
            c.this.Y(nVar);
        }
    }

    class j extends a {

        /* renamed from: d  reason: collision with root package name */
        private boolean f24897d = false;

        /* renamed from: e  reason: collision with root package name */
        private n f24898e = null;

        /* renamed from: f  reason: collision with root package name */
        private Runnable f24899f = null;

        public j(String str, String str2) {
            super(str, str2);
        }

        private void w() {
            if (!this.f24897d || !c.this.f24877r.a(c.this.f24864e)) {
                c.J(c.this);
                u7.c.f17176a.a(this.f24844a, "Running Next Task......");
                c cVar = c.this;
                cVar.j(new eb.h(cVar.f24863d, c.this.f24878s.e()), c.this.f24878s.c());
                return;
            }
            u7.c.f17176a.a(this.f24844a, "runNextTask: Connected event is waiting and we're in foreground. Running connect flow...");
            c cVar2 = c.this;
            cVar2.e(cVar2.f24867h);
        }

        private void x(bb.c cVar) {
            this.f24899f = c.this.j(new r(cVar, r0.CLOSING_SOCKET), ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
            u7.c cVar2 = u7.c.f17176a;
            String str = this.f24844a;
            cVar2.a(str, "scheduling TimeOut for currentTask = [" + cVar.d() + "]");
        }

        public void a() {
            c.this.d(this.f24899f);
            this.f24899f = null;
            this.f24897d = false;
            c.this.f24878s.g();
        }

        public void b() {
            super.b();
            u7.c.f17176a.a(this.f24844a, "DisconnectingState actionOnEntry: Start disconnecting");
            c.this.f24876q.g();
            int unused = c.this.f24863d = 0;
            c.this.f24878s.g();
            this.f24898e = null;
            this.f24899f = null;
            c.this.c(new eb.h());
        }

        public void g(eb.c cVar) {
            u7.c.f17176a.a(this.f24844a, "Got ConnectEvent...");
            this.f24897d = true;
        }

        public void h(eb.d dVar) {
            u7.c.f17176a.a(this.f24844a, "Already Disconnecting");
            this.f24897d = false;
        }

        public void i(eb.e eVar) {
            u7.c.f17176a.a(this.f24844a, "Got ForegroundEvent...");
            this.f24897d = true;
        }

        public void j(eb.f fVar) {
            u7.c.f17176a.a(this.f24844a, "NetworkAvailableEvent. Currently disconnecting, set pending connection");
            this.f24897d = true;
        }

        public void k(eb.g gVar) {
            u7.c.f17176a.a(this.f24844a, "Network lost. Remove the pending connection");
            this.f24897d = false;
        }

        public void l(eb.h hVar) {
            if (this.f24897d && c.this.f24877r.a(c.this.f24864e)) {
                u7.c.f17176a.a(this.f24844a, "RunTaskEvent: Connected event is waiting and we're in foreground. Running connect flow...");
                c cVar = c.this;
                cVar.e(cVar.f24867h);
            } else if (c.this.f24863d < c.this.f24866g.size()) {
                bb.c cVar2 = (bb.c) c.this.f24866g.get(c.this.f24863d);
                cVar2.b(c.this.f24864e);
                u7.c cVar3 = u7.c.f17176a;
                String str = this.f24844a;
                cVar3.a(str, "Running task: " + cVar2.getClass().getSimpleName() + " Retry #" + c.this.f24878s.e() + ", After delay: " + c.this.f24878s.c());
                cVar2.execute();
                x(cVar2);
            } else {
                u7.c.f17176a.a(this.f24844a, "Disconnected flow finished successfully! :)");
                c cVar4 = c.this;
                cVar4.e(cVar4.f24873n);
                n nVar = this.f24898e;
                if (nVar != null) {
                    c.this.Y(nVar);
                }
            }
        }

        public void r(n nVar) {
            u7.c.f17176a.a(this.f24844a, "Got ShutDownEvent, Disconnecting...");
            this.f24898e = nVar;
        }

        public void t(p pVar) {
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            r7.a aVar = r7.a.ERR_00000146;
            cVar.d(str, aVar, "Task " + pVar.e() + " failed");
            w();
        }

        public void u(q qVar) {
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            cVar.a(str, "Task " + qVar.b() + " finished successfully");
            c.this.d(this.f24899f);
            c.this.f24878s.g();
            w();
        }

        public void v(r rVar) {
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            r7.a aVar = r7.a.ERR_00000147;
            cVar.d(str, aVar, "Timeout expired for task " + rVar.c() + ". failing this task.");
            rVar.b();
        }
    }

    class k extends a {

        /* renamed from: d  reason: collision with root package name */
        private List<bb.c> f24901d = new ArrayList(4);

        public k(String str, String str2) {
            super(str, str2);
        }

        public void g(eb.c cVar) {
            super.g(cVar);
            c.this.b0();
        }

        public void j(eb.f fVar) {
            super.j(fVar);
            u7.c.f17176a.a(this.f24844a, "visit: We're in the foreground and got NetworkAvailable. Connect...");
            c.this.b0();
        }

        public void l(eb.h hVar) {
            if (c.this.f24863d < this.f24901d.size()) {
                bb.c cVar = this.f24901d.get(c.this.f24863d);
                cVar.b(c.this.f24864e);
                cVar.h(true);
                u7.c cVar2 = u7.c.f17176a;
                String str = this.f24844a;
                cVar2.a(str, "Running task: " + cVar.getClass().getSimpleName() + " Retry #" + c.this.f24878s.e() + ", After delay: " + c.this.f24878s.c());
                cVar.execute();
                return;
            }
            u7.c.f17176a.a(this.f24844a, "Secondary connection flow finished successfully! :)");
        }

        public void m(eb.i iVar) {
            super.m(iVar);
            this.f24901d = c.this.f24881v.k();
            int unused = c.this.f24863d = 0;
            c.this.f24878s.g();
            c.this.c(new eb.h());
        }

        public void n(eb.j jVar) {
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            cVar.a(str, "Task " + jVar.b() + " finished successfully");
            c.J(c.this);
            c.this.f24878s.g();
            cVar.a(this.f24844a, "Running next task...");
            c cVar2 = c.this;
            cVar2.j(new eb.h(cVar2.f24863d, c.this.f24878s.e()), c.this.f24878s.c());
        }

        public void o(eb.k kVar) {
            super.o(kVar);
            u7.c.f17176a.a(this.f24844a, "ForegroundParentState: SendStateEvent: Sending ACTIVE state (if conversation active)");
            c.this.f24874o.c().a(c.this.f24864e, c.this.f24864e, p8.b.ACTIVE);
        }

        public void s(o oVar) {
            super.s(oVar);
            c.this.b0();
        }

        public void t(p pVar) {
            super.t(pVar);
            u7.c cVar = u7.c.f17176a;
            String str = this.f24844a;
            r7.a aVar = r7.a.ERR_000000A6;
            cVar.e(str, aVar, "Secondary Connection task " + pVar.f() + " failed.", pVar.b());
            if (pVar.f() == r0.VERSION) {
                c cVar2 = c.this;
                cVar2.e(cVar2.f24868i);
            } else if (pVar.f() == r0.CSDS) {
                c cVar3 = c.this;
                cVar3.e0(cVar3.f24864e, true);
                c.this.b0();
            } else {
                c.this.f24878s.a();
                if (c.this.f24878s.c() == -1) {
                    String str2 = this.f24844a;
                    cVar.p(str2, "Connection task " + pVar.f() + " failed. max retries achieved. Finishing connecting flow.");
                    c cVar4 = c.this;
                    cVar4.e0(cVar4.f24864e, true);
                }
            }
        }
    }

    public c(i iVar, h hVar, com.liveperson.infra.f fVar, String str, f fVar2) {
        super("ConnectionStateMachine");
        this.f24874o = iVar;
        this.f24864e = str;
        d dVar = new d(this, iVar, str);
        this.f24881v = dVar;
        this.f24866g = dVar.h();
        O(g());
        h(this.f24873n);
        this.f24875p = hVar;
        this.f24877r = fVar;
        this.f24876q = fVar2;
    }

    static /* synthetic */ int J(c cVar) {
        int i10 = cVar.f24863d;
        cVar.f24863d = i10 + 1;
        return i10;
    }

    private void O(String str) {
        k kVar = new k("ForegroundParentState", str + "_ForegroundParentState");
        b bVar = new b("BackgroundParentState", str + "_BackgroundParentState");
        this.f24867h = new h("ConnectingState", str + "_ConnectingState");
        this.f24868i = new j("DisconnectingState", str + "_DisconnectingState");
        this.f24869j = new g(kVar, "ConnectedForegroundState", str + "_ConnectedForegroundState");
        this.f24870k = new f(kVar, "ConnectedForegroundServiceState", str + "_ConnectedForegroundServiceState");
        this.f24871l = new d(bVar, "ConnectedBackgroundState", str + "_ConnectedBackgroundState");
        this.f24872m = new C0353c(bVar, "ConnectedBackgroundServiceState", str + "_ConnectedBackgroundServiceState");
        this.f24873n = new i("DisconnectedState", str + "_DisconnectedState");
    }

    private void V(z zVar, String str) {
        f fVar = this.f24876q;
        if (fVar != null) {
            fVar.f(zVar, str);
        }
    }

    /* access modifiers changed from: private */
    public void W(r0 r0Var, z zVar, String str) {
        f fVar = this.f24876q;
        if (fVar != null) {
            fVar.c(r0Var, zVar, str);
        }
    }

    /* access modifiers changed from: private */
    public void Y(n nVar) {
        nVar.b().a();
        u7.c.f17176a.a("ConnectionStateMachine", "ShutDown completed!");
        super.l();
    }

    /* access modifiers changed from: private */
    public void a0() {
        w wVar = new w(this.f24874o.a(), this.f24864e, (String) null);
        wVar.f(true);
        wVar.execute();
        this.f24874o.b().S(this.f24864e);
        this.f24876q.a();
    }

    /* access modifiers changed from: private */
    public void b0() {
        h hVar = this.f24875p;
        if (hVar == null || !hVar.c()) {
            e(this.f24873n);
        } else {
            f(this.f24868i, new eb.c());
        }
    }

    /* access modifiers changed from: private */
    public void e0(String str, boolean z10) {
        g f10 = this.f24874o.d().f(str);
        if (f10 != null) {
            f10.d(z10);
            return;
        }
        u7.c cVar = u7.c.f17176a;
        cVar.a("ConnectionStateMachine", "Failed to get connection params cache - brandId = " + str + " - isFullConnectionFlowRequired = " + z10);
    }

    public boolean P() {
        return ((a) a()).c();
    }

    public boolean Q() {
        return ((a) a()).d();
    }

    public void R(long j10) {
        this.f24879t = j10;
        b(new eb.a());
    }

    public void S() {
        b(new eb.e());
    }

    public void T() {
        b(new eb.f());
    }

    public void U() {
        b(new eb.g());
    }

    public void X(z zVar, Throwable th2) {
        V(zVar, th2.getMessage());
    }

    public void Z() {
        b(new o());
    }

    public void c0() {
        b(new m());
    }

    public void d0() {
        b(new l());
    }

    public void f0(h9.a aVar) {
        b(new n(aVar));
    }

    public void g0(boolean z10) {
        b(new eb.c(z10));
    }

    public void h0() {
        b(new eb.d());
    }
}
