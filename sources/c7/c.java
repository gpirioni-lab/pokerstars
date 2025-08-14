package c7;

import c7.a;
import org.json.JSONObject;

public class c extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f17387a;

    /* renamed from: b  reason: collision with root package name */
    private String f17388b;

    /* renamed from: c  reason: collision with root package name */
    private String f17389c;

    /* renamed from: d  reason: collision with root package name */
    private JSONObject f17390d;

    public c(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17389c = jSONObject.optString("formId");
            this.f17388b = jSONObject.optString("invitationId");
            this.f17387a = jSONObject.optString("title");
            this.f17390d = jSONObject;
        }
    }

    public String a() {
        return b(this.f17390d.toString());
    }

    public a.C0250a c() {
        return a.C0250a.FORM_INVITATION;
    }

    public String d() {
        return this.f17389c;
    }

    public String e() {
        return this.f17387a;
    }

    public String f() {
        return this.f17388b;
    }

    /* renamed from: g */
    public JSONObject getMessage() {
        return this.f17390d;
    }
}
