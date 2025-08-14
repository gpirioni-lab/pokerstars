package w8;

import android.text.TextUtils;
import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.List;
import z8.f;

public class i implements c {

    /* renamed from: a  reason: collision with root package name */
    private String f18876a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public g<String, Exception> f18877b;

    /* renamed from: c  reason: collision with root package name */
    private String f18878c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f18879d;

    class a implements g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.b("SiteSettingsRequest", "Exception: ", exc);
            i.this.f18877b.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            if (!TextUtils.isEmpty(str)) {
                u7.c cVar = u7.c.f17176a;
                cVar.a("SiteSettingsRequest", "siteSettingsRequest - onCompleted " + str);
                i.this.f18877b.onSuccess(str);
                return;
            }
            u7.c.f17176a.d("SiteSettingsRequest", r7.a.ERR_0000004C, "onSuccess: site settings string is empty");
            i.this.f18877b.onError(new Exception("site settings string is empty"));
        }
    }

    public i(String str, String str2, List<String> list, g<String, Exception> gVar) {
        this.f18876a = str;
        this.f18877b = gVar;
        this.f18878c = str2;
        this.f18879d = list;
    }

    public void execute() {
        v8.a aVar = new v8.a(String.format("https://%s/api/account/%s/configuration/setting/accountproperties", new Object[]{this.f18876a, this.f18878c}), f.ACCDN_SETTINGS_REQ);
        aVar.p(30000);
        aVar.o(this.f18879d);
        aVar.n(new a());
        s8.c.d(aVar);
    }
}
