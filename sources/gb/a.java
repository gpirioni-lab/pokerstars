package gb;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f25443a;

    /* renamed from: b  reason: collision with root package name */
    private String f25444b;

    /* renamed from: c  reason: collision with root package name */
    private String f25445c;

    /* renamed from: d  reason: collision with root package name */
    private String f25446d;

    /* renamed from: e  reason: collision with root package name */
    private String f25447e;

    /* renamed from: f  reason: collision with root package name */
    private String f25448f;

    /* renamed from: g  reason: collision with root package name */
    private String f25449g;

    public a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f25443a = jSONObject.optString("pictureUrl");
            this.f25444b = jSONObject.optString("nickname");
            this.f25446d = "";
            this.f25447e = "";
            String optString = jSONObject.optString("fullName");
            this.f25445c = optString;
            if (!TextUtils.isEmpty(optString)) {
                String[] split = this.f25445c.split("\\s+");
                this.f25446d = split[0];
                if (split.length >= 2) {
                    this.f25447e = split[1];
                }
            }
            this.f25448f = jSONObject.optString("employeeId");
            this.f25449g = jSONObject.optString("email");
        } catch (JSONException e10) {
            c.f17176a.e("AcUserData", r7.a.ERR_000000D2, "JSONException", e10);
        }
    }

    public String a() {
        return this.f25449g;
    }

    public String b() {
        return this.f25448f;
    }

    public String c() {
        return this.f25446d;
    }

    public String d() {
        return this.f25447e;
    }

    public String e() {
        return this.f25444b;
    }

    public String f() {
        return this.f25443a;
    }
}
