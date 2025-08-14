package x9;

import aa.a;
import org.json.JSONException;
import org.json.JSONObject;
import w9.b;

public class d extends b {

    /* renamed from: k  reason: collision with root package name */
    private float f28830k;

    /* renamed from: l  reason: collision with root package name */
    private float f28831l;

    public d(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        String string = jSONObject.getString("la");
        String string2 = jSONObject.getString("lo");
        this.f28830k = fa.b.f(string, 0.0f);
        this.f28831l = fa.b.f(string2, 0.0f);
    }

    public void a(a aVar) {
        aVar.d(this);
    }

    public float o() {
        return this.f28830k;
    }

    public float p() {
        return this.f28831l;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + " - " + this.f28830k + " : " + this.f28831l + " \n");
        return sb2.toString();
    }
}
