package w8;

import com.liveperson.infra.c;
import com.liveperson.infra.g;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s9.m0;
import z8.f;

public class d implements c {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public g<HashMap<String, String>, Exception> f18840a;

    /* renamed from: b  reason: collision with root package name */
    private String f18841b;

    /* renamed from: c  reason: collision with root package name */
    private String f18842c;

    /* renamed from: d  reason: collision with root package name */
    private List<String> f18843d;

    /* renamed from: e  reason: collision with root package name */
    private String f18844e;

    class a implements g<String, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f18845a;

        a(String str) {
            this.f18845a = str;
        }

        /* renamed from: a */
        public void onError(Exception exc) {
            u7.c cVar = u7.c.f17176a;
            cVar.q("CSDSRequest", "CSDS failed! url = " + this.f18845a + ". error: ", exc);
            d.this.f18840a.onError(exc);
        }

        /* renamed from: b */
        public void onSuccess(String str) {
            JSONArray jSONArray;
            if (!m0.a(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    if (jSONObject.has("baseURIs")) {
                        jSONArray = jSONObject.optJSONArray("baseURIs");
                    } else {
                        jSONArray = new JSONArray().put(jSONObject);
                    }
                    if (jSONArray.length() == 0) {
                        g a10 = d.this.f18840a;
                        a10.onError(new Exception("CSDS response: Brand not found. url = " + this.f18845a));
                        return;
                    }
                    d.this.f18840a.onSuccess(d.this.c(jSONArray));
                } catch (JSONException e10) {
                    d.this.f18840a.onError(e10);
                }
            } else {
                d.this.f18840a.onError(new Exception("CSDS response: csdsString is empty"));
            }
        }
    }

    public d(String str, String str2, List<String> list, g<HashMap<String, String>, Exception> gVar) {
        this(str, str2, "", list, gVar);
    }

    /* access modifiers changed from: private */
    public HashMap<String, String> c(JSONArray jSONArray) {
        HashMap<String, String> hashMap = new HashMap<>(jSONArray.length());
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i10);
            String optString = optJSONObject.optString("service");
            String optString2 = optJSONObject.optString("baseURI");
            u7.c cVar = u7.c.f17176a;
            cVar.a("CSDSRequest", "serviceName: " + optString + " : " + optString2);
            hashMap.put(optString, optString2);
        }
        return hashMap;
    }

    public void execute() {
        String str;
        if (m0.a(this.f18844e)) {
            str = String.format("https://%1$s/csdr/account/%2$s/service/baseURI.json?version=1.0", new Object[]{this.f18842c, this.f18841b});
        } else {
            str = String.format("https://%1$s/csdr/account/%2$s/service/%3$s/baseURI.json?version=1.0", new Object[]{this.f18842c, this.f18841b, this.f18844e});
        }
        v8.a aVar = new v8.a(str, f.CSDS_DOMAINS_REQ);
        aVar.p(30000);
        aVar.o(this.f18843d);
        aVar.n(new a(str));
        s8.c.d(aVar);
    }

    public d(String str, String str2, String str3, List<String> list, g<HashMap<String, String>, Exception> gVar) {
        this.f18840a = gVar;
        this.f18841b = str2;
        this.f18843d = list;
        this.f18842c = str;
        this.f18844e = str3;
    }
}
