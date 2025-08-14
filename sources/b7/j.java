package b7;

import com.liveperson.api.response.model.q;
import org.json.JSONException;
import org.json.JSONObject;

public class j extends a {

    /* renamed from: b  reason: collision with root package name */
    private String f17255b;

    public static class a extends d7.a<q> {

        /* renamed from: b  reason: collision with root package name */
        q f17256b;

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            this.f17256b = new q(jSONObject.getJSONObject("body"));
        }

        public q a() {
            return this.f17256b;
        }
    }

    public j(String str) {
        this.f17255b = str;
    }

    public String a() {
        return "userprofile.GetUserProfile";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("body", this.f17255b);
    }
}
