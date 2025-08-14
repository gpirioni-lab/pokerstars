package ib;

import android.net.Uri;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import lb.p;
import x8.r;
import z8.f;

public class l extends r implements c {

    /* renamed from: a  reason: collision with root package name */
    private final k f26154a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final b7.b f26155b;

    class a extends t8.c {
        a() {
        }

        /* renamed from: b */
        public String get() {
            l lVar = l.this;
            return lVar.a(lVar.f26155b);
        }

        public String getContentType() {
            return "application/json";
        }
    }

    class b implements g<String, Exception> {
        b() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("SendFileRequestRest", "Rest response: " + str);
        }
    }

    public l(k kVar, p pVar) {
        this.f26154a = kVar;
        this.f26155b = pVar;
    }

    public void execute() {
        Uri.Builder builder = new Uri.Builder();
        k kVar = this.f26154a;
        builder.path(String.format("https://%1$s/rest_api/account/%2$s/messaging/consumer/%3$s", new Object[]{kVar.f26151b, kVar.f26150a, kVar.f26152c}));
        v8.c cVar = new v8.c(builder.build().toString(), f.GENERATE_FILE);
        cVar.m(new a());
        cVar.o(this.f26154a.f26153d);
        cVar.p(30000);
        u7.c.f17176a.a("SendFileRequestRest", "Sending upload file to swift: ");
        cVar.n(new b());
        s8.c.d(cVar);
    }
}
