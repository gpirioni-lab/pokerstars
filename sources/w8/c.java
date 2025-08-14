package w8;

import android.text.TextUtils;
import com.liveperson.infra.g;
import java.util.List;
import z8.f;

public class c implements com.liveperson.infra.c {

    /* renamed from: a  reason: collision with root package name */
    private String f18835a;

    /* renamed from: b  reason: collision with root package name */
    private String f18836b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public g<String, Exception> f18837c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f18838d;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            if (exc != null) {
                if (c.this.c(exc.getMessage())) {
                    u7.c.f17176a.e("BadgeCounterRequest", r7.a.ERR_0000004B, "onError ", exc);
                }
                if (c.this.f18837c != null) {
                    c.this.f18837c.onError(exc);
                    return;
                }
            }
            if (c.this.f18837c != null) {
                c.this.f18837c.onError(new Exception("Error: request failed"));
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                u7.c cVar = u7.c.f17176a;
                cVar.i("BadgeCounterRequest", "onSuccess " + cVar.m(str));
                if (c.this.f18837c != null) {
                    c.this.f18837c.onSuccess(str);
                    return;
                }
            }
            if (c.this.f18837c != null) {
                c.this.f18837c.onError(new Exception("Error: empty response from the server"));
            }
        }
    }

    public c(String str, String str2, List<String> list, g<String, Exception> gVar) {
        this.f18835a = str;
        this.f18836b = str2;
        this.f18837c = gVar;
        this.f18838d = list;
    }

    /* access modifiers changed from: private */
    public boolean c(String str) {
        return !str.contains("\"statusCode\":404,\"internalCode\":23");
    }

    public void execute() {
        v8.a aVar = new v8.a(this.f18835a, f.PUSHER_UNREAD_MSG_COUNT_REQ);
        aVar.p(30000);
        aVar.a("authorization", "bearer " + this.f18836b);
        aVar.o(this.f18838d);
        u7.c cVar = u7.c.f17176a;
        cVar.i("BadgeCounterRequest", "Pusher url " + this.f18835a);
        aVar.n(new a());
        s8.c.d(aVar);
    }
}
