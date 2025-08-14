package ib;

import android.net.Uri;
import com.liveperson.api.response.model.n;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.List;
import v8.d;
import z8.f;

public class m implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f26158a;

    /* renamed from: b  reason: collision with root package name */
    private n f26159b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public g<Object, Throwable> f26160c;

    /* renamed from: d  reason: collision with root package name */
    private String f26161d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public byte[] f26162e;

    /* renamed from: f  reason: collision with root package name */
    private List<String> f26163f;

    /* renamed from: g  reason: collision with root package name */
    private int f26164g = 30000;

    class a extends t8.a {
        a() {
        }

        /* renamed from: b */
        public byte[] get() {
            return m.this.f26162e;
        }

        public String getContentType() {
            return "text/plain";
        }
    }

    class b implements g<String, Exception> {
        b() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            m.this.f26160c.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            m.this.f26160c.onSuccess(str);
        }
    }

    public m(String str, String str2, n nVar, List<String> list, g<Object, Throwable> gVar, byte[] bArr, Integer num) {
        this.f26158a = str2;
        this.f26159b = nVar;
        this.f26160c = gVar;
        this.f26161d = str;
        this.f26162e = bArr;
        this.f26163f = list;
        if (num != null) {
            this.f26164g = num.intValue();
        }
    }

    public void execute() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https");
        builder.path(this.f26161d + this.f26158a);
        this.f26159b.a(builder);
        d dVar = new d(builder.build().toString(), f.PUSHER_CLEAR_BADGE_COUNT_REQ);
        dVar.m(new a());
        dVar.o(this.f26163f);
        dVar.p(this.f26164g);
        u7.c cVar = u7.c.f17176a;
        cVar.a("UploadFileRequest", "Sending upload file to swift with timeout: " + this.f26164g);
        dVar.n(new b());
        s8.c.d(dVar);
    }
}
