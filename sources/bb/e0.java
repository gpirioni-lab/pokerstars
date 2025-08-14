package bb;

import com.liveperson.infra.i;
import gb.f;
import javax.net.ssl.SSLPeerUnverifiedException;
import n8.c;
import s9.k;
import sa.r0;
import sa.z;
import w8.g;

public class e0 extends c {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final cb.a f20446d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public k f20447e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f20448f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public g f20449g = null;

    class a implements com.liveperson.infra.g<c, Exception> {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b() {
            e0.this.f20449g.execute();
        }

        /* renamed from: c */
        public void onError(Exception exc) {
            f.p();
            if (exc instanceof SSLPeerUnverifiedException) {
                e0.this.f20439b.b(r0.INVALID_CERTIFICATE, z.INVALID_CERTIFICATE, exc);
            } else {
                e0.this.f20439b.b(r0.CSDS, z.CSDS, exc);
            }
        }

        /* renamed from: d */
        public void onSuccess(c cVar) {
            if (cVar == null) {
                u7.c.f17176a.a("LptagTask", "onSuccess: No AutoMessages feature received from LPTag");
                f.p();
                e0.this.f20439b.a();
            } else if (cVar.a() <= 0) {
                db.g f10 = e0.this.f20446d.f(e0.this.f20451a);
                if (f10 != null) {
                    f10.h(cVar.c());
                }
                u7.c cVar2 = u7.c.f17176a;
                cVar2.a("LptagTask", "onSuccess: Got AutoMessages feature: " + cVar.c());
                f.p();
                e0.this.f20439b.a();
            } else if (e0.this.f20448f < cVar.a()) {
                u7.c cVar3 = u7.c.f17176a;
                cVar3.a("LptagTask", "onSuccess: Need retry. MaxRetries = " + cVar.a() + ", current retry = " + e0.this.f20448f + ", RetryTimeout = " + cVar.b());
                e0.j(e0.this);
                e0.this.f20447e.k(new d0(this), (long) cVar.b());
            } else {
                u7.c.f17176a.a("LptagTask", "Done all retries but still didn't get reply. AutoMessages is off. Return success");
                e0.this.f20439b.a();
            }
        }
    }

    public e0(cb.a aVar) {
        this.f20446d = aVar;
    }

    static /* synthetic */ int j(e0 e0Var) {
        int i10 = e0Var.f20448f;
        e0Var.f20448f = i10 + 1;
        return i10;
    }

    public String d() {
        return "LptagTask";
    }

    public void execute() {
        u7.c.f17176a.a("LptagTask", "Running LPTag task...");
        f.q();
        this.f20447e = new k("Lptag");
        this.f20448f = 0;
        g gVar = new g(i.instance.getLptagEnvironment().a(), this.f20451a, this.f20446d.d(this.f20451a), new a());
        this.f20449g = gVar;
        gVar.execute();
    }
}
