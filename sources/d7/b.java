package d7;

import com.liveperson.api.response.model.n;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class b {

    /* renamed from: c  reason: collision with root package name */
    private static final String f18335c = "d7.b";

    /* renamed from: a  reason: collision with root package name */
    public String f18336a;

    /* renamed from: b  reason: collision with root package name */
    public n f18337b;

    public b(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f18336a = jSONObject.optString("relativePath");
            this.f18337b = new n(jSONObject.getJSONObject("queryParams"));
            c cVar = c.f17176a;
            String str = f18335c;
            cVar.a(str, "RELATIVE_PATH:" + this.f18336a + " TEMP_URL:" + this.f18337b.f18051a + " EXPIRE_TIME:" + this.f18337b.f18052b);
        }
    }
}
