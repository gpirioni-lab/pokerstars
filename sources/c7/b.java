package c7;

import c7.a;
import org.json.JSONException;
import org.json.JSONObject;
import u7.c;

public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private String f17383a;

    /* renamed from: b  reason: collision with root package name */
    private String f17384b;

    /* renamed from: c  reason: collision with root package name */
    private String f17385c;

    /* renamed from: d  reason: collision with root package name */
    private String f17386d;

    public b(String str, String str2, String str3, String str4) {
        this.f17383a = str;
        this.f17384b = str2;
        this.f17385c = str3;
        this.f17386d = str4;
    }

    public String a() {
        return b(this.f17383a);
    }

    public a.C0250a c() {
        return a.C0250a.FILE;
    }

    public String d() {
        return this.f17385c;
    }

    /* renamed from: e */
    public JSONObject getMessage() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("caption", this.f17383a);
            jSONObject.put("relativePath", this.f17384b);
            jSONObject.put("fileType", this.f17385c);
            jSONObject.put("preview", this.f17386d);
        } catch (JSONException unused) {
            c.f17176a.a("FilePublishMessage", "Can't create file message:");
        }
        return jSONObject;
    }

    public String f() {
        return this.f17386d;
    }

    public String g() {
        return this.f17384b;
    }

    public b(JSONObject jSONObject) {
        if (jSONObject != null) {
            String optString = jSONObject.optString("caption");
            this.f17383a = optString;
            this.f17383a = optString.trim();
            this.f17384b = jSONObject.optString("relativePath");
            this.f17385c = jSONObject.optString("fileType");
            this.f17386d = jSONObject.optString("preview");
        }
    }
}
