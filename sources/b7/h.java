package b7;

import org.json.JSONException;
import org.json.JSONObject;

public class h extends c {

    /* renamed from: b  reason: collision with root package name */
    private String f17244b;

    /* renamed from: c  reason: collision with root package name */
    private String f17245c;

    /* renamed from: d  reason: collision with root package name */
    private String f17246d;

    public static class a extends d7.a<C0246a> {

        /* renamed from: c  reason: collision with root package name */
        public static String f17247c = "ms.UploadToken";

        /* renamed from: b  reason: collision with root package name */
        public C0246a f17248b = new C0246a();

        /* renamed from: b7.h$a$a  reason: collision with other inner class name */
        public static class C0246a {

            /* renamed from: a  reason: collision with root package name */
            public String f17249a;

            /* renamed from: b  reason: collision with root package name */
            public String f17250b;

            /* renamed from: c  reason: collision with root package name */
            public String f17251c;
        }

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject("body").getJSONObject("token");
            this.f17248b.f17249a = jSONObject2.getString(SessionDescription.ATTR_TYPE);
            this.f17248b.f17250b = jSONObject2.getString("readOtk");
            this.f17248b.f17251c = jSONObject2.getString("writeOtk");
        }

        public C0246a a() {
            return this.f17248b;
        }
    }

    public h(String str, String str2, String str3) {
        this.f17244b = str;
        this.f17245c = str2;
        this.f17246d = str3;
    }

    public String a() {
        return "ms.GenerateUploadToken";
    }

    /* access modifiers changed from: protected */
    public void b(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(SessionDescription.ATTR_TYPE, "ms.GenerateUploadToken");
        jSONObject2.put(SessionDescription.ATTR_TYPE, "SecureForm");
        jSONObject2.put("dialogId", this.f17244b);
        jSONObject2.put("formId", this.f17245c);
        jSONObject2.put("invitationId", this.f17246d);
        this.f17224a.put("uploadable", jSONObject2);
        jSONObject.put("body", this.f17224a);
    }
}
