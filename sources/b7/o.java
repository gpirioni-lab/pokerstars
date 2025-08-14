package b7;

import org.json.JSONException;
import org.json.JSONObject;

public class o extends a {

    public static class a extends d7.a<C0248a> {

        /* renamed from: b  reason: collision with root package name */
        C0248a f17273b = new C0248a();

        /* renamed from: b7.o$a$a  reason: collision with other inner class name */
        public static class C0248a {

            /* renamed from: a  reason: collision with root package name */
            public String f17274a;

            public String toString() {
                return this.f17274a;
            }
        }

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            this.f17273b.f17274a = jSONObject2.getString("conversationId");
        }

        public C0248a a() {
            return this.f17273b;
        }

        public String toString() {
            return "{ response: { body: '" + a().toString() + "' } }";
        }
    }
}
