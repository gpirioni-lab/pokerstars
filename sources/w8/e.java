package w8;

import android.text.TextUtils;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.List;
import z8.f;

public class e implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f18847a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public g<String, Exception> f18848b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f18849c;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.b("ConfigurationRequest", "Exception: ", exc);
            e.this.f18848b.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("ConfigurationRequest", "configurationRequest - onCompleted " + str);
                e.this.f18848b.onSuccess(str);
                return;
            }
            u7.c.f17176a.d("ConfigurationRequest", r7.a.ERR_0000004E, "onSuccess: configuration string is empty");
            e.this.f18848b.onError(new Exception("Configuration string is empty"));
        }
    }

    public e(String str, List<String> list, g<String, Exception> gVar) {
        this.f18847a = str;
        this.f18849c = list;
        this.f18848b = gVar;
    }

    public void execute() {
        v8.a aVar = new v8.a(String.format("https://%s/mobile/configuration/androidConfig.json", new Object[]{this.f18847a}), f.LPCDN_SETTINGS_REQ);
        aVar.p(30000);
        aVar.o(this.f18849c);
        aVar.n(new a());
        s8.c.d(aVar);
    }
}
