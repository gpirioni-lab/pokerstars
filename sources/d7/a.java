package d7;

import org.json.JSONObject;

public abstract class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public int f18334a;

    public a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f18334a = jSONObject.optInt("code", 200);
        }
    }
}
