package b7;

import org.json.JSONException;
import org.json.JSONObject;

public class i extends a {

    public static class a extends d7.a<C0247a> {

        /* renamed from: c  reason: collision with root package name */
        public static String f17252c = "GetClockResponse";

        /* renamed from: b  reason: collision with root package name */
        public C0247a f17253b = new C0247a();

        /* renamed from: b7.i$a$a  reason: collision with other inner class name */
        public static class C0247a {

            /* renamed from: a  reason: collision with root package name */
            public long f17254a;
        }

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("body");
            this.f17253b.f17254a = jSONObject2.getLong("currentTime");
        }
    }

    public String a() {
        return "GetClock";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        jSONObject.put("body", new JSONObject());
    }
}
