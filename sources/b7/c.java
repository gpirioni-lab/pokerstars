package b7;

import d7.b;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class c extends a {

    public static class a extends d7.a<b> {

        /* renamed from: b  reason: collision with root package name */
        b f17226b;

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            this.f17226b = new b(jSONObject.getJSONObject("body"));
        }

        public b a() {
            return this.f17226b;
        }
    }
}
