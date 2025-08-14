package w8;

import android.text.TextUtils;
import com.liveperson.infra.c;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import org.json.JSONException;
import org.json.JSONObject;
import z8.f;

public class g implements c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public com.liveperson.infra.g<n8.c, Exception> f18859a;

    /* renamed from: b  reason: collision with root package name */
    private String f18860b;

    /* renamed from: c  reason: collision with root package name */
    private String f18861c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f18862d;

    class a implements com.liveperson.infra.g<String, Exception> {
        a() {
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c.f17176a.q("LptagRequest", "LPTag failed! Received error. AutoMessage is Off. Return success", exc);
            if (exc instanceof SSLPeerUnverifiedException) {
                g.this.f18859a.onError(exc);
            } else {
                g.this.f18859a.onSuccess(new n8.c());
            }
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            u7.c cVar = u7.c.f17176a;
            cVar.a("LptagRequest", "onSuccess: received response: " + str);
            n8.c cVar2 = new n8.c();
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject optJSONObject = jSONObject.optJSONObject("features");
                    if (optJSONObject == null) {
                        JSONObject optJSONObject2 = jSONObject.optJSONObject("retry");
                        if (optJSONObject2 != null) {
                            cVar.a("LptagRequest", "onSuccess: Received Retry json. Parse and return");
                            g.this.e(cVar2, optJSONObject2);
                        }
                        g.this.f18859a.onSuccess(cVar2);
                        return;
                    }
                    cVar.a("LptagRequest", "onSuccess: Received Features json. Parse and return");
                    g.this.d(cVar2, optJSONObject);
                    g.this.f18859a.onSuccess(cVar2);
                } catch (JSONException e10) {
                    u7.c.f17176a.q("LptagRequest", "Error parsing LPTag data. AutoMessage is Off. Return success", e10);
                    g.this.f18859a.onSuccess(cVar2);
                }
            } else {
                cVar.p("LptagRequest", "LPTag failed! lptagString is empty. AutoMessage is Off. Return success");
                g.this.f18859a.onSuccess(cVar2);
            }
        }
    }

    public g(String str, String str2, List<String> list, com.liveperson.infra.g<n8.c, Exception> gVar) {
        this.f18859a = gVar;
        this.f18860b = str2;
        this.f18861c = str;
        this.f18862d = list;
    }

    /* access modifiers changed from: private */
    public void d(n8.c cVar, JSONObject jSONObject) {
        cVar.d(jSONObject.optBoolean("Messaging.Auto_Messages"));
        cVar.f(0);
        cVar.e(0);
    }

    /* access modifiers changed from: private */
    public void e(n8.c cVar, JSONObject jSONObject) {
        cVar.f(jSONObject.optInt("timeout", 0));
        cVar.e(jSONObject.optInt("maxRetries", 0));
        cVar.d(false);
    }

    public void execute() {
        v8.a aVar = new v8.a(String.format("https://%1$s/lptag/api/account/%2$s/configuration/applications/taglets/?v=2.0&scp=mb", new Object[]{this.f18861c, this.f18860b}), f.LP_TAG_REQ);
        aVar.p(30000);
        aVar.o(this.f18862d);
        aVar.n(new a());
        s8.c.d(aVar);
    }
}
