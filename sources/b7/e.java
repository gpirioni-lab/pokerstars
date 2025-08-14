package b7;

import org.json.JSONException;
import org.json.JSONObject;

public class e extends c {

    /* renamed from: b  reason: collision with root package name */
    String f17235b;

    public e(String str) {
        this.f17235b = str;
    }

    /* access modifiers changed from: protected */
    public String a() {
        return "ms.GenerateURLForDownloadFile";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("relativePath", this.f17235b);
        jSONObject.put("body", jSONObject2);
    }
}
