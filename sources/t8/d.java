package t8;

import org.json.JSONArray;

public class d extends c {

    /* renamed from: a  reason: collision with root package name */
    private JSONArray f18793a;

    public d(JSONArray jSONArray) {
        this.f18793a = jSONArray;
    }

    /* renamed from: b */
    public String get() {
        JSONArray jSONArray = this.f18793a;
        if (jSONArray != null) {
            return jSONArray.toString();
        }
        return "";
    }

    public String getContentType() {
        return "application/json";
    }
}
