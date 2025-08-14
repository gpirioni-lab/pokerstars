package d9;

public class b extends i9.b {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final a f18372d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final c f18373e = new c("Initialized", "InfraStateMachine");
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final d f18374f = new d("Initializing", "InfraStateMachine");
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final f f18375g = new f("ShuttingDown", "InfraStateMachine");
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public final e f18376h = new e("Logout", "InfraStateMachine");

    class a extends a {
        public a(String str, String str2) {
            super(str, str2);
        }

        public void c(e9.a aVar) {
            b bVar = b.this;
            bVar.f(bVar.f18374f, aVar);
        }

        public void d(e9.b bVar) {
            b bVar2 = b.this;
            bVar2.f(bVar2.f18376h, bVar);
        }

        public void g(e9.e eVar) {
            u7.c.f17176a.a(this.f18370a, "shutDownEvent on init. ignore.");
        }
    }

    /* renamed from: d9.b$b  reason: collision with other inner class name */
    abstract class C0255b extends a {

        /* renamed from: c  reason: collision with root package name */
        e9.b f18378c = null;

        public C0255b(String str, String str2) {
            super(str, str2);
        }

        public void b() {
            this.f18378c = null;
        }

        public void c(e9.a aVar) {
            e9.b bVar = this.f18378c;
            if (bVar != null) {
                bVar.d(aVar);
                u7.c.f17176a.a(this.f18370a, "Logout event waiting, init after logout is NOT null ");
            }
        }

        public void d(e9.b bVar) {
            this.f18378c = bVar;
            bVar.d((e9.a) null);
            u7.c.f17176a.a(this.f18370a, "Logout event waiting, init after logout is null ");
        }

        public void g(e9.e eVar) {
            e9.b bVar = this.f18378c;
            if (bVar != null) {
                bVar.d((e9.a) null);
                u7.c.f17176a.a(this.f18370a, "Logout event waiting, init after logout is null ");
            }
        }
    }

    class c extends a {
        public c(String str, String str2) {
            super(str, str2);
        }

        public void c(e9.a aVar) {
            u7.c.f17176a.a(this.f18370a, "Initialized! calling onInitSucceed callback");
            aVar.b().a().a();
        }

        public void d(e9.b bVar) {
            bVar.e(true);
            b bVar2 = b.this;
            bVar2.f(bVar2.f18376h, bVar);
        }

        public void g(e9.e eVar) {
            b bVar = b.this;
            bVar.f(bVar.f18375g, eVar);
        }
    }

    class d extends C0255b {
        public d(String str, String str2) {
            super(str, str2);
        }

        public void c(e9.a aVar) {
            i9.c b10 = aVar.b();
            try {
                b10.b();
                u7.c.f17176a.a(this.f18370a, "Init finished Successfully! :) ");
                b bVar = b.this;
                bVar.f(bVar.f18373e, aVar);
            } catch (Exception e10) {
                u7.c cVar = u7.c.f17176a;
                String str = this.f18370a;
                r7.a aVar2 = r7.a.ERR_0000000C;
                cVar.e(str, aVar2, "Exception while visiting InitEvent: " + aVar, e10);
                b10.a().b(e10);
                b bVar2 = b.this;
                bVar2.e(bVar2.f18372d);
            }
        }
    }

    class e extends a {

        /* renamed from: c  reason: collision with root package name */
        private e9.a f18382c = null;

        /* renamed from: d  reason: collision with root package name */
        private e9.b f18383d;

        class a implements h9.a {
            a() {
            }

            public void a() {
                b.this.b(new e9.d());
            }
        }

        /* renamed from: d9.b$e$b  reason: collision with other inner class name */
        class C0256b implements g9.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ i9.d f18386a;

            C0256b(i9.d dVar) {
                this.f18386a = dVar;
            }

            public void a() {
                b.this.b(new e9.c());
            }

            public void b(Exception exc) {
                u7.c.f17176a.q(e.this.f18370a, "error while preLogoutFailed: ", exc);
                e.this.k(exc, this.f18386a);
            }
        }

        public e(String str, String str2) {
            super(str, str2);
        }

        private void i() {
            if (this.f18382c != null) {
                b bVar = b.this;
                bVar.f(bVar.f18372d, this.f18382c);
                return;
            }
            b bVar2 = b.this;
            bVar2.e(bVar2.f18372d);
        }

        private void j() {
            u7.c cVar = u7.c.f17176a;
            cVar.a(this.f18370a, "Stating logout process...");
            i9.d c10 = this.f18383d.c();
            try {
                if (!this.f18383d.f()) {
                    cVar.a(this.f18370a, "initForLogout...");
                    c10.b();
                }
                cVar.a(this.f18370a, "preLogout...");
                c10.d(new C0256b(c10));
            } catch (Exception e10) {
                u7.c.f17176a.q(this.f18370a, "error while logout: ", e10);
                k(e10, c10);
            }
        }

        /* access modifiers changed from: private */
        public void k(Exception exc, i9.d dVar) {
            dVar.a().b(exc);
            i();
        }

        private void l(i9.d dVar) {
            dVar.a().a();
            i();
        }

        public void b() {
            super.b();
            this.f18382c = null;
            this.f18383d = null;
        }

        public void c(e9.a aVar) {
            this.f18382c = aVar;
        }

        public void d(e9.b bVar) {
            if (this.f18383d == null) {
                this.f18383d = bVar;
                this.f18382c = bVar.b();
                j();
                return;
            }
            u7.c.f17176a.a(this.f18370a, "got logout event while processing logout.. ignoring event");
        }

        public void e(e9.c cVar) {
            u7.c.f17176a.a(this.f18370a, "shutDownForLogout...");
            this.f18383d.c().e(new a());
        }

        public void f(e9.d dVar) {
            u7.c.f17176a.a(this.f18370a, "logout...");
            i9.d c10 = this.f18383d.c();
            c10.c();
            l(c10);
        }

        public void g(e9.e eVar) {
            this.f18382c = null;
        }
    }

    class f extends C0255b {

        /* renamed from: e  reason: collision with root package name */
        private i9.e f18388e = null;

        /* renamed from: f  reason: collision with root package name */
        private e9.a f18389f = null;

        class a implements h9.a {
            a() {
            }

            public void a() {
                b.this.b(new e9.d());
            }
        }

        public f(String str, String str2) {
            super(str, str2);
        }

        public void b() {
            super.b();
            this.f18388e = null;
            this.f18389f = null;
        }

        public void c(e9.a aVar) {
            super.c(aVar);
            u7.c.f17176a.a(this.f18370a, "got init event while processing Shutting Down...");
            this.f18389f = aVar;
        }

        public void d(e9.b bVar) {
            super.d(bVar);
            u7.c.f17176a.a(this.f18370a, "Got logout event while processing Shutting Down... removing init waiting event");
            this.f18389f = null;
        }

        public void f(e9.d dVar) {
            u7.c cVar = u7.c.f17176a;
            cVar.a(this.f18370a, "Shut down finished successfully! :) ");
            if (this.f18378c != null) {
                cVar.a(this.f18370a, "Logout event waiting, logging out...");
                b bVar = b.this;
                bVar.f(bVar.f18376h, this.f18378c);
            } else if (this.f18389f != null) {
                cVar.a(this.f18370a, "Init event waiting, moving to initialized...");
                b bVar2 = b.this;
                bVar2.f(bVar2.f18374f, this.f18389f);
            } else {
                b bVar3 = b.this;
                bVar3.e(bVar3.f18372d);
            }
        }

        public void g(e9.e eVar) {
            super.g(eVar);
            if (this.f18388e == null) {
                i9.e b10 = eVar.b();
                this.f18388e = b10;
                b10.a(new a());
                return;
            }
            u7.c.f17176a.a(this.f18370a, "got shutDown event while processing Shutting Down... removing waiting init event if exists.");
            this.f18389f = null;
        }
    }

    public b() {
        super("InfraStateMachine");
        a aVar = new a("IdleState", "InfraStateMachine_Idle");
        this.f18372d = aVar;
        h(aVar);
    }

    public void r(i9.c cVar) {
        if (cVar == null) {
            u7.c.f17176a.d("InfraStateMachine", r7.a.ERR_00000009, "getInitProcess() is null!! error!");
        } else {
            b(new e9.a(cVar));
        }
    }

    public boolean s() {
        return a() != null && a().equals(this.f18373e);
    }

    public void t(i9.d dVar) {
        if (dVar == null) {
            u7.c.f17176a.d("InfraStateMachine", r7.a.ERR_0000000B, "logoutProcess is null!! error!");
        } else {
            b(new e9.b(dVar));
        }
    }

    public void u(i9.e eVar) {
        if (eVar == null) {
            u7.c.f17176a.d("InfraStateMachine", r7.a.ERR_0000000A, "getInitProcess() is null!! error!");
        } else {
            b(new e9.e(eVar));
        }
    }
}
