package c7;

import c7.a;
import org.json.JSONException;
import org.json.JSONObject;
import r7.a;
import u7.c;

public class d extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f17391a;

    /* renamed from: b  reason: collision with root package name */
    private String f17392b;

    /* renamed from: c  reason: collision with root package name */
    private JSONObject f17393c;

    public d(String str, String str2) {
        this.f17391a = str;
        this.f17392b = str2;
        JSONObject jSONObject = new JSONObject();
        this.f17393c = jSONObject;
        try {
            jSONObject.put("invitationId", this.f17391a);
            this.f17393c.put("submissionId", this.f17392b);
        } catch (JSONException e10) {
            c.f17176a.e("FormSubmissionPublishMessage", a.ERR_0000005C, "JSONException while building JSON Object.", e10);
        }
    }

    public String a() {
        return b(this.f17393c.toString());
    }

    public a.C0250a c() {
        return a.C0250a.FORM_SUBMISSION;
    }

    public String d() {
        return this.f17391a;
    }

    /* renamed from: e */
    public JSONObject getMessage() {
        return this.f17393c;
    }

    public String f() {
        return this.f17392b;
    }

    public d(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f17391a = jSONObject.optString("invitationId");
            this.f17392b = jSONObject.optString("submissionId");
            this.f17393c = jSONObject;
        }
    }
}
