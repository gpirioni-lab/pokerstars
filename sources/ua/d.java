package ua;

import com.liveperson.infra.g;
import ib.m;
import lb.h;
import p7.e;
import sa.n0;
import ta.n;
import x8.o;
import za.d0;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    protected d0 f28482a;

    /* renamed from: b  reason: collision with root package name */
    protected long f28483b = -1;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public long f28484c = -1;

    /* renamed from: d  reason: collision with root package name */
    private e.a f28485d = e.a.NOT_STARTED;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public String f28486e;

    /* renamed from: f  reason: collision with root package name */
    protected byte[] f28487f = null;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public n f28488g;

    /* renamed from: h  reason: collision with root package name */
    private int f28489h = 30000;

    class a implements d0.b {
        a() {
        }

        public void a() {
            d.this.j();
        }

        public void b(long j10, long j11, boolean z10) {
            d dVar = d.this;
            dVar.f28483b = j11;
            long unused = dVar.f28484c = j10;
            if (d.this.f28488g != null) {
                d.this.f28488g.b(z10);
            }
        }
    }

    class b implements d7.c {
        b() {
        }

        public void a(String str) {
            if (!d.this.r()) {
                d dVar = d.this;
                dVar.x(new Exception("failed to generate url." + str));
            }
        }

        public void b(d7.b bVar) {
            u7.c.f17176a.a("BaseUploadTask" + Thread.currentThread(), "URL ready!!" + bVar.f18336a);
            String unused = d.this.f28486e = bVar.f18336a;
            n0.b().a().f28016g.k0(Long.valueOf(d.this.f28483b), d.this.f28486e);
            if (!d.this.r()) {
                d.this.D(bVar.f18337b);
            }
        }
    }

    class c implements g<Object, Throwable> {
        c() {
        }

        public void onError(Throwable th2) {
            if (!d.this.r()) {
                d dVar = d.this;
                dVar.x(new Exception("failed to upload to swift " + th2.getMessage()));
            }
        }

        public void onSuccess(Object obj) {
            if (!d.this.r()) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("BaseUploadTask" + Thread.currentThread(), "uploading to swift succeeded!");
                d.this.B(e.a.COMPLETED);
                if (d.this.f28488g != null) {
                    d.this.f28488g.a(d.this);
                }
            }
        }
    }

    public d(Integer num) {
        if (num != null) {
            this.f28489h = num.intValue();
        }
    }

    /* access modifiers changed from: private */
    public void D(com.liveperson.api.response.model.n nVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("BaseUploadTask" + Thread.currentThread(), "uploading to swift..");
        B(e.a.UPLOADING);
        new m(p().t(), this.f28486e, nVar, p().s().f26153d, new c(), l(), Integer.valueOf(this.f28489h)).execute();
    }

    /* access modifiers changed from: private */
    public void j() {
        B(e.a.REQUESTING_URL);
        u7.c cVar = u7.c.f17176a;
        cVar.a("BaseUploadTask" + Thread.currentThread(), "generateUrlRunnable");
        o.c().j(new h(n0.b().a(), p().e(), l().length, p().p(), new b()));
    }

    /* access modifiers changed from: private */
    public boolean r() {
        return this.f28485d == e.a.FAILED;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s(Void[] voidArr) {
        u();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f28482a.A();
    }

    private void u() {
        n0.b().a().f28012c.e3(this.f28484c, this.f28483b).c();
    }

    /* access modifiers changed from: protected */
    public void A() {
        this.f28482a.M(new a());
    }

    public void B(e.a aVar) {
        this.f28485d = aVar;
        u7.c.f17176a.a("BaseUploadTask" + Thread.currentThread(), "set file status: " + aVar + " mFileRowId = " + this.f28483b);
        if (this.f28483b != -1) {
            n0.b().a().f28016g.l0(this.f28483b, this.f28485d, new b(this));
        } else {
            u();
        }
    }

    public void C() {
        if (this.f28482a != null) {
            o7.g.b(new c(this));
        }
    }

    public String k() {
        d0 d0Var = this.f28482a;
        if (d0Var != null) {
            return d0Var.o();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public abstract byte[] l();

    public long m() {
        return this.f28484c;
    }

    public abstract int n();

    public abstract String o();

    /* access modifiers changed from: protected */
    public abstract i p();

    public boolean q() {
        return this.f28485d == e.a.COMPLETED;
    }

    public void v() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("BaseUploadTask" + Thread.currentThread(), "onConnectionAvailable");
        if (this.f28485d == e.a.NOT_STARTED) {
            B(e.a.PROCESSING);
            this.f28482a.P();
        }
    }

    public void w() {
        x(new Exception("Failed to upload. connection unavailable"));
    }

    /* access modifiers changed from: protected */
    public void x(Throwable th2) {
        u7.c.f17176a.b("BaseUploadTask", "onUploadFailed. ", th2);
        d0 d0Var = this.f28482a;
        if (d0Var != null) {
            d0Var.E();
        }
        B(e.a.FAILED);
        n nVar = this.f28488g;
        if (nVar != null) {
            nVar.c(this, th2);
        }
    }

    public void y(boolean z10) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("BaseUploadTask" + Thread.currentThread(), "sending PublishImage request..");
        this.f28482a.N(this.f28486e, p().p(), o());
        this.f28482a.O(z10, p().s());
        this.f28482a.execute();
    }

    public void z(n nVar) {
        this.f28488g = nVar;
    }
}
