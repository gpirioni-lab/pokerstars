package x9;

import aa.a;
import org.json.JSONException;
import org.json.JSONObject;
import w9.d;

public class e extends d {

    /* renamed from: h  reason: collision with root package name */
    private String f28832h;

    /* renamed from: i  reason: collision with root package name */
    private b f28833i;

    public e(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        this.f28832h = jSONObject.getString("text");
        this.f28833i = new b(jSONObject.optJSONObject(TtmlNode.TAG_STYLE));
    }

    public void a(a aVar) {
        aVar.b(this);
    }

    public b g() {
        return this.f28833i;
    }

    public String h() {
        return this.f28832h;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + " - " + this.f28832h + "\n");
        return sb2.toString();
    }
}
