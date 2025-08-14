package com.liveperson.messaging.background;

import android.net.Uri;
import com.liveperson.api.response.model.n;
import com.liveperson.infra.g;
import p7.e;
import sa.n0;
import ta.e;
import x8.o;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    private e f21094a;

    /* renamed from: b  reason: collision with root package name */
    protected ua.e f21095b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f21096c;

    /* renamed from: d  reason: collision with root package name */
    private e.a f21097d = e.a.NOT_STARTED;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public long f21098e;

    /* renamed from: com.liveperson.messaging.background.a$a  reason: collision with other inner class name */
    class C0288a implements g<Uri, Exception> {
        C0288a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (!a.this.l()) {
                if (s8.d.b(exc)) {
                    a.this.q(exc);
                    return;
                }
                a aVar = a.this;
                aVar.q(new Exception("failed to generate url. " + exc.toString()));
            }
        }

        /* renamed from: b */
        public void onSuccess(Uri uri) {
            String unused = a.this.f21096c = uri.getPath();
            n0.b().a().f28016g.k0(Long.valueOf(a.this.f21098e), a.this.f21096c);
            if (!a.this.l()) {
                a.this.i(new n(uri));
            }
        }
    }

    class b implements d7.c {
        b() {
        }

        public void a(String str) {
            if (!a.this.l()) {
                a aVar = a.this;
                aVar.q(new Exception("failed to generate url." + str));
            }
        }

        public void b(d7.b bVar) {
            u7.c.f17176a.a("DownloadFileTask" + Thread.currentThread(), "URL ready!!" + bVar.f18336a);
            String unused = a.this.f21096c = bVar.f18336a;
            n0.b().a().f28016g.k0(Long.valueOf(a.this.f21098e), a.this.f21096c);
            if (!a.this.l()) {
                a.this.i(bVar.f18337b);
            }
        }
    }

    class c implements g<byte[], Exception> {
        c() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(String str, Void voidR) {
            a.this.r(str);
        }

        /* renamed from: c */
        public void onError(Exception exc) {
            if (!a.this.l()) {
                u7.c.f17176a.q("DownloadFileTask", "failed to Download from swift ", exc);
                a.this.q(new d(exc));
            }
        }

        /* renamed from: d */
        public void onSuccess(byte[] bArr) {
            if (!a.this.l()) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("DownloadFileTask" + Thread.currentThread(), "Downloading from swift succeeded! saving file");
                String s10 = a.this.s(bArr);
                n0.b().a().f28016g.j0(a.this.f21098e, s10).g(new b(this, s10)).c();
            }
        }
    }

    public static class d extends Exception {
        public d(Throwable th2) {
            super(th2);
        }
    }

    public a(ua.e eVar) {
        this.f21095b = eVar;
        this.f21098e = eVar.r();
    }

    /* access modifiers changed from: private */
    public void i(n nVar) {
        u7.c cVar = u7.c.f17176a;
        cVar.a("DownloadFileTask" + Thread.currentThread(), "Downloading from swift..");
        u(e.a.DOWNLOADING);
        new ib.c(this.f21095b.v(), this.f21096c, nVar, this.f21095b.u().f26153d, new c()).execute();
    }

    private void j() {
        u(e.a.REQUESTING_URL);
        String t10 = this.f21095b.t();
        if (t10 == null || t10.isEmpty()) {
            u(e.a.FAILED);
            return;
        }
        if (t10.contains("/")) {
            t10 = t10.substring(t10.lastIndexOf("/") + 1);
        }
        new ib.e(n0.b().a(), this.f21095b.e(), this.f21095b.q(), t10, new C0288a()).execute();
    }

    private void k() {
        u(e.a.REQUESTING_URL);
        u7.c cVar = u7.c.f17176a;
        cVar.a("DownloadFileTask" + Thread.currentThread(), "generateUrlRunnable");
        o.c().j(new lb.g(n0.b().a(), this.f21095b.e(), this.f21095b.t(), new b()));
    }

    /* access modifiers changed from: private */
    public boolean l() {
        return this.f21097d == e.a.FAILED;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(Void[] voidArr) {
        n();
    }

    private void n() {
        n0.b().a().f28012c.e3(this.f21095b.s(), this.f21095b.r()).c();
    }

    /* access modifiers changed from: private */
    public void q(Throwable th2) {
        u7.c.f17176a.b("DownloadFileTask", "onDownloadFailed. ", th2);
        if (s8.d.b(th2)) {
            u(e.a.TOKEN_EXPIRED);
        } else {
            u(e.a.FAILED);
        }
        ta.e eVar = this.f21094a;
        if (eVar != null) {
            eVar.c(this, th2);
        }
    }

    /* access modifiers changed from: private */
    public void r(String str) {
        u(e.a.COMPLETED);
        ta.e eVar = this.f21094a;
        if (eVar != null) {
            eVar.b(str);
        }
    }

    public void o() {
        u7.c cVar = u7.c.f17176a;
        cVar.a("DownloadFileTask" + Thread.currentThread(), "onConnectionAvailable");
        if (this.f21097d == e.a.NOT_STARTED) {
            u(e.a.PROCESSING);
            this.f21094a.a();
        }
    }

    public void p() {
        q(new Exception("Failed to Download. connection unavailable"));
    }

    /* access modifiers changed from: protected */
    public abstract String s(byte[] bArr);

    public void t(ta.e eVar) {
        this.f21094a = eVar;
    }

    public void u(e.a aVar) {
        this.f21097d = aVar;
        u7.c.f17176a.a("DownloadFileTask" + Thread.currentThread(), "set file status: " + aVar + " mFileRowId = " + this.f21098e);
        if (this.f21098e != -1) {
            n0.b().a().f28016g.l0(this.f21098e, this.f21097d, new ta.d(this));
        } else {
            n();
        }
    }

    public void v(boolean z10) {
        if (z10) {
            j();
        } else {
            k();
        }
    }
}
