package p;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.a;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import e.x;
import h.d;
import org.json.JSONException;
import org.json.JSONObject;
import r.f;

public final class b {

    /* renamed from: w  reason: collision with root package name */
    public static b f13264w;

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f13265a;

    /* renamed from: b  reason: collision with root package name */
    public String f13266b = "On";

    /* renamed from: c  reason: collision with root package name */
    public String f13267c = "Off";

    /* renamed from: d  reason: collision with root package name */
    public String f13268d = "SUB-CATEGORIES";

    /* renamed from: e  reason: collision with root package name */
    public String f13269e = "";

    /* renamed from: f  reason: collision with root package name */
    public String f13270f = "";

    /* renamed from: g  reason: collision with root package name */
    public String f13271g = "";

    /* renamed from: h  reason: collision with root package name */
    public String f13272h = "";

    /* renamed from: i  reason: collision with root package name */
    public String f13273i = "";

    /* renamed from: j  reason: collision with root package name */
    public String f13274j = "";

    /* renamed from: k  reason: collision with root package name */
    public String f13275k = "";

    /* renamed from: l  reason: collision with root package name */
    public String f13276l = "";

    /* renamed from: m  reason: collision with root package name */
    public String f13277m = "";

    /* renamed from: n  reason: collision with root package name */
    public String f13278n = "";

    /* renamed from: o  reason: collision with root package name */
    public boolean f13279o;

    /* renamed from: p  reason: collision with root package name */
    public String f13280p = "";

    /* renamed from: q  reason: collision with root package name */
    public String f13281q = "";

    /* renamed from: r  reason: collision with root package name */
    public boolean f13282r = true;

    /* renamed from: s  reason: collision with root package name */
    public boolean f13283s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f13284t;

    /* renamed from: u  reason: collision with root package name */
    public f f13285u = new f();

    /* renamed from: v  reason: collision with root package name */
    public f f13286v = new f();

    public static synchronized b a() {
        b bVar;
        synchronized (b.class) {
            if (f13264w == null) {
                f13264w = new b();
            }
            bVar = f13264w;
        }
        return bVar;
    }

    @NonNull
    public static f b(@NonNull JSONObject jSONObject) {
        f fVar = new f();
        if (jSONObject.has("color")) {
            fVar.f14038b = jSONObject.getString("color");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            fVar.f14039c = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        return fVar;
    }

    public void c(@NonNull Context context) {
        String str;
        String str2;
        String str3;
        JSONObject optJSONObject;
        h.f fVar;
        boolean z10;
        h.f fVar2;
        Context context2 = context;
        try {
            JSONObject jSONObject = this.f13265a;
            if (jSONObject != null) {
                str3 = "showFilterIcon";
                str2 = OTVendorListMode.GENERAL;
                str = "vendorListData";
            } else {
                SharedPreferences sharedPreferences = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                str3 = "showFilterIcon";
                SharedPreferences a10 = new d(context2, "OTT_DEFAULT_USER", false).a();
                Boolean bool = Boolean.FALSE;
                boolean v10 = x.v(a10.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false);
                str2 = OTVendorListMode.GENERAL;
                if (v10) {
                    str = "vendorListData";
                    fVar = new h.f(context2, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z10 = true;
                } else {
                    str = "vendorListData";
                    z10 = false;
                    fVar = null;
                }
                new d(context2, "OTT_DEFAULT_USER");
                SharedPreferences sharedPreferences2 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                SharedPreferences sharedPreferences3 = sharedPreferences;
                if (x.v(new d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new h.f(context2, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                if (z10) {
                    fVar2 = fVar;
                } else {
                    fVar2 = sharedPreferences3;
                }
                String string = fVar2.getString("OT_OTT_DATA", (String) null);
                if (!c.o(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    jSONObject = null;
                }
            }
            this.f13265a = jSONObject;
            if (!a.d(jSONObject)) {
                JSONObject optJSONObject2 = this.f13265a.optJSONObject("preferenceCenterData");
                if (!(optJSONObject2 == null || !optJSONObject2.has("purposeList") || (optJSONObject = optJSONObject2.optJSONObject("purposeList")) == null)) {
                    this.f13266b = optJSONObject.optString("ActiveText");
                    this.f13267c = optJSONObject.optString("InactiveText");
                    this.f13268d = optJSONObject.optString("SubCategoryHeaderText");
                    this.f13279o = optJSONObject.optBoolean("InteractionChoiceIsConsentShow");
                    OTLogger.a(3, "OTTDataParser", "isInteractionChoiceIsConsent: " + this.f13279o);
                    this.f13280p = optJSONObject.optString("InteractionChoiceText");
                }
                JSONObject jSONObject2 = this.f13265a.getJSONObject("bannerData");
                d(jSONObject2, true);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                    if (jSONObject3.has(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES)) {
                        this.f13286v = b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_SHOW_PREFERENCES));
                    }
                    if (jSONObject3.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                        this.f13285u = b(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                    }
                }
                JSONObject jSONObject4 = this.f13265a.getJSONObject("preferenceCenterData");
                d(jSONObject4, false);
                if (jSONObject4.has("menu")) {
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("menu");
                    this.f13273i = jSONObject5.optString("color");
                    this.f13274j = jSONObject5.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
                    this.f13275k = jSONObject5.optString("focusColor");
                    this.f13276l = jSONObject5.optString("focusTextColor");
                    this.f13277m = jSONObject5.optString("activeColor");
                    this.f13278n = jSONObject5.optString("activeTextColor");
                }
                JSONObject jSONObject6 = this.f13265a;
                String str4 = str;
                if (jSONObject6.has(str4)) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject(str4);
                    String str5 = str2;
                    if (jSONObject7.has(str5)) {
                        JSONObject jSONObject8 = jSONObject7.getJSONObject(str5);
                        String str6 = str3;
                        if (jSONObject8.has(str6)) {
                            this.f13282r = jSONObject8.getBoolean(str6);
                        }
                    }
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "Error while parsing OTT data, error: " + e10.getMessage());
        }
    }

    public final void d(@NonNull JSONObject jSONObject, boolean z10) {
        if (jSONObject.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(OTVendorListMode.GENERAL);
            if (z10) {
                this.f13269e = jSONObject2.optString("buttonFocusColor");
                this.f13270f = jSONObject2.optString("buttonFocusTextColor");
                this.f13281q = jSONObject2.optString(TtmlNode.TAG_LAYOUT, TtmlNode.RIGHT);
                this.f13283s = jSONObject2.optBoolean("buttonBorderShow");
                return;
            }
            this.f13271g = jSONObject2.optString("buttonFocusColor");
            this.f13272h = jSONObject2.optString("buttonFocusTextColor");
            this.f13284t = jSONObject2.optBoolean("buttonBorderShow");
        }
    }
}
