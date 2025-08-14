package b7;

import org.json.JSONException;
import org.json.JSONObject;

public class f extends c {

    /* renamed from: b  reason: collision with root package name */
    String f17236b;

    /* renamed from: c  reason: collision with root package name */
    int f17237c;

    public f(String str, int i10) {
        this.f17236b = str;
        this.f17237c = i10;
    }

    /* access modifiers changed from: protected */
    public String a() {
        return "ms.GenerateURLForUploadFile";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("fileType", this.f17236b);
        jSONObject2.put("fileSize", String.valueOf(this.f17237c));
        jSONObject.put("body", jSONObject2);
    }
}
