package y9;

import aa.a;
import org.json.JSONException;
import org.json.JSONObject;

public class d extends b {

    /* renamed from: j  reason: collision with root package name */
    private int f28884j;

    public d(JSONObject jSONObject) throws JSONException {
        super(jSONObject, "replies");
        this.f28884j = jSONObject.optInt("itemsPerRow", 5);
    }

    public void a(a aVar) {
        aVar.f(this);
    }

    public int h() {
        return this.f28884j;
    }

    public String toString() {
        return null;
    }
}
