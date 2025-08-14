package c7;

import c7.a;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class e extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f17394a;

    /* renamed from: b  reason: collision with root package name */
    private String f17395b;

    /* renamed from: c  reason: collision with root package name */
    private String f17396c;

    /* renamed from: d  reason: collision with root package name */
    private String f17397d;

    /* renamed from: e  reason: collision with root package name */
    private String f17398e;

    /* renamed from: f  reason: collision with root package name */
    private String f17399f;

    public e(String str, String str2) {
        this.f17394a = str.trim();
        this.f17398e = str2.trim();
    }

    public String a() {
        return b(this.f17394a);
    }

    public a.C0250a c() {
        return a.C0250a.JSON;
    }

    /* renamed from: d */
    public String getMessage() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", this.f17395b);
            jSONObject.put(OTUXParamsKeys.OT_UX_DESCRIPTION, this.f17396c);
            jSONObject.put("image_url", this.f17397d);
            jSONObject.put("original_message", this.f17394a);
            jSONObject.put("original_url_to_parse", this.f17398e);
            jSONObject.put("site_name_url_to_parse", this.f17399f);
        } catch (JSONException unused) {
            c.f17176a.a("JsonPublishMessage", "getMessage - Can't create URL message:");
        }
        return jSONObject.toString();
    }
}
