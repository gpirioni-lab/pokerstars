package p;

import android.content.Context;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import e.x;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.d0;
import r.f;
import r.r;

public final class d {

    /* renamed from: h  reason: collision with root package name */
    public static d f13306h;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f13307a;

    /* renamed from: b  reason: collision with root package name */
    public String f13308b;

    /* renamed from: c  reason: collision with root package name */
    public String f13309c;

    /* renamed from: d  reason: collision with root package name */
    public String f13310d;

    /* renamed from: e  reason: collision with root package name */
    public String f13311e = "";

    /* renamed from: f  reason: collision with root package name */
    public d0 f13312f;

    /* renamed from: g  reason: collision with root package name */
    public f f13313g;

    public static void c(@NonNull JSONArray jSONArray, JSONArray jSONArray2, int i10, JSONObject jSONObject) {
        if (!jSONArray.getJSONObject(i10).has("ShowSDKListLink") || jSONArray.getJSONObject(i10).getBoolean("ShowSDKListLink")) {
            if (jSONArray.getJSONObject(i10).getString("Type").equals("COOKIE") && jSONArray.getJSONObject(i10).getJSONArray("FirstPartyCookies").length() > 0) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                String optString = jSONObject2.optString("GroupNameMobile");
                if (c.o(optString)) {
                    optString = jSONObject2.optString("GroupName");
                }
                jSONObject.put("GroupName", optString);
                jSONObject.put("CustomGroupId", jSONArray.getJSONObject(i10).optString("CustomGroupId", ""));
                jSONArray2.put(jSONObject);
            }
            if (jSONArray.getJSONObject(i10).has("SubGroups")) {
                JSONArray jSONArray3 = jSONArray.getJSONObject(i10).getJSONArray("SubGroups");
                for (int i11 = 0; i11 < jSONArray3.length(); i11++) {
                    JSONObject jSONObject3 = new JSONObject();
                    if (jSONArray3.getJSONObject(i11).getString("Type").equals("COOKIE") && jSONArray3.getJSONObject(i11).getJSONArray("FirstPartyCookies").length() > 0) {
                        JSONObject jSONObject4 = jSONArray3.getJSONObject(i11);
                        String optString2 = jSONObject4.optString("GroupNameMobile");
                        if (c.o(optString2)) {
                            optString2 = jSONObject4.optString("GroupName");
                        }
                        jSONObject3.put("GroupName", optString2);
                        jSONObject3.put("CustomGroupId", jSONArray3.getJSONObject(i11).optString("CustomGroupId", ""));
                        jSONArray2.put(jSONObject3);
                    }
                }
            }
        }
    }

    public static synchronized d d() {
        d dVar;
        synchronized (d.class) {
            if (f13306h == null) {
                f13306h = new d();
            }
            dVar = f13306h;
        }
        return dVar;
    }

    @NonNull
    public JSONArray a() {
        JSONArray j10 = x.j(this.f13307a);
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < j10.length()) {
            try {
                c(j10, jSONArray, i10, new JSONObject());
                i10++;
            } catch (JSONException e10) {
                OTLogger.a(6, "TVDataUtils", "Error on parsing Categories list. Error msg = " + e10.getMessage());
            }
        }
        return jSONArray;
    }

    public JSONObject b(@NonNull Context context) {
        JSONObject jSONObject = this.f13307a;
        if (jSONObject != null) {
            return jSONObject;
        }
        String string = new h.d(context, "OTT_DEFAULT_USER").a().getString("OTT_PC_DATA", (String) null);
        if (!c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    public void e(@NonNull Context context) {
        try {
            JSONObject b10 = b(context);
            this.f13307a = b10;
            if (b10 != null) {
                this.f13308b = b10.optString("PcTextColor");
                if (this.f13307a.has("LegIntSettings") && !c.o("LegIntSettings")) {
                    this.f13307a.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
                }
                String optString = this.f13307a.optString("PCenterVendorsListText");
                this.f13309c = this.f13307a.optString("PCenterApplyFiltersText");
                this.f13310d = this.f13307a.optString("PCenterClearFiltersText");
                this.f13311e = this.f13307a.optString("ThirdPartyCookieListText");
                d0 k10 = new r(context).k(22);
                this.f13312f = k10;
                if (k10 != null) {
                    if (c.o(k10.f14034r.f14153a.f14003e)) {
                        this.f13312f.f14034r.f14153a.f14003e = optString;
                    }
                    this.f13313g = new f();
                    if (b.a().f13282r) {
                        this.f13313g.b(0);
                    } else {
                        this.f13313g.b(8);
                    }
                    if (c.o(this.f13312f.f14022f)) {
                        this.f13312f.f14022f = this.f13307a.optString("PcButtonColor");
                    }
                    f fVar = this.f13313g;
                    d0 d0Var = this.f13312f;
                    fVar.f14039c = d0Var.f14022f;
                    if (c.o(d0Var.f14023g)) {
                        this.f13312f.f14023g = this.f13307a.optString("PcTextColor");
                    }
                    f fVar2 = this.f13313g;
                    fVar2.f14038b = this.f13312f.f14023g;
                    fVar2.f14045i = b.a().f13271g;
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while parsing PC data for VL rendering, error: " + e10.getMessage());
        }
    }

    @NonNull
    public JSONArray f() {
        return x.j(this.f13307a);
    }

    @NonNull
    public String g() {
        String str;
        d0 d0Var = this.f13312f;
        if (d0Var == null || (str = d0Var.f14034r.f14153a.f14003e) == null) {
            return "";
        }
        return str;
    }
}
