package b7;

import d7.a;
import org.json.JSONException;
import org.json.JSONObject;

public class n extends a<String> {

    /* renamed from: b  reason: collision with root package name */
    String f17272b;

    public n(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f17272b = jSONObject.getString("body");
    }

    public String a() {
        return this.f17272b;
    }

    public String toString() {
        return a();
    }
}
