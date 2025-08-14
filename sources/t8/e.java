package t8;

import org.json.JSONObject;

public class e extends c {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f18794a;

    public e(JSONObject jSONObject) {
        this.f18794a = jSONObject;
    }

    /* renamed from: b */
    public String get() {
        JSONObject jSONObject = this.f18794a;
        if (jSONObject != null) {
            return jSONObject.toString();
        }
        return "";
    }

    public String getContentType() {
        return "application/json";
    }
}
