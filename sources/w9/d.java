package w9;

import org.json.JSONException;
import org.json.JSONObject;

public abstract class d extends c {

    /* renamed from: g  reason: collision with root package name */
    private String f28559g;

    public d(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f28559g = jSONObject.optString("tooltip");
    }

    public String f() {
        return this.f28559g;
    }
}
