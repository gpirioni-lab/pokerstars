package x9;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w9.b;

public class a extends b {

    /* renamed from: k  reason: collision with root package name */
    private b f28817k;

    /* renamed from: l  reason: collision with root package name */
    private String f28818l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f28819m;

    /* renamed from: n  reason: collision with root package name */
    private String f28820n = "text";

    public a(JSONObject jSONObject) throws JSONException {
        super(jSONObject);
        JSONArray optJSONArray;
        this.f28818l = (String) jSONObject.get("title");
        if (jSONObject.has("class")) {
            this.f28820n = jSONObject.getString("class");
        }
        this.f28817k = new b(jSONObject.optJSONObject(TtmlNode.TAG_STYLE));
        JSONObject optJSONObject = jSONObject.optJSONObject("click");
        if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("actions")) != null) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                if ("link".equals(optJSONArray.getJSONObject(i10).getString(SessionDescription.ATTR_TYPE))) {
                    this.f28819m = true;
                    return;
                }
            }
        }
    }

    public void a(aa.a aVar) {
        aVar.g(this);
    }

    public String o() {
        return this.f28820n;
    }

    public b p() {
        return this.f28817k;
    }

    public String q() {
        return this.f28818l;
    }

    public boolean r() {
        return this.f28819m;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName() + " - " + this.f28818l + "\n");
        return sb2.toString();
    }
}
