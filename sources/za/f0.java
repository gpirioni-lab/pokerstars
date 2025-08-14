package za;

import com.liveperson.infra.c;
import com.liveperson.infra.g;
import x8.o;

public class f0 implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f28959a;

    /* renamed from: b  reason: collision with root package name */
    private String f28960b;

    /* renamed from: c  reason: collision with root package name */
    private String f28961c;

    /* renamed from: d  reason: collision with root package name */
    private String f28962d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public g<Object, Throwable> f28963e;

    class a implements g<Object, Throwable> {
        a() {
        }

        public void onError(Throwable th2) {
            u7.c.f17176a.q("SendGenUploadTokenCmd", "an error in parsing", th2);
            f0.this.f28963e.onError(th2);
        }

        public void onSuccess(Object obj) {
            f0.this.f28963e.onSuccess(obj);
            u7.c cVar = u7.c.f17176a;
            cVar.a("SendGenUploadTokenCmd", "onSuccess with value: " + obj);
        }
    }

    public f0(String str, String str2, String str3, String str4, g<Object, Throwable> gVar) {
        this.f28962d = str;
        this.f28959a = str3;
        this.f28960b = str2;
        this.f28961c = str4;
        this.f28963e = gVar;
    }

    public void execute() {
        b7.g gVar = new b7.g(this.f28962d, this.f28959a, this.f28960b, this.f28961c);
        gVar.m(new a());
        o.c().j(gVar);
    }
}
