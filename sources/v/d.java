package v;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import b.a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import e.m;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.c;
import r.o;
import r.v;
import r.w;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f15652a = new JSONObject();

    /* renamed from: b  reason: collision with root package name */
    public String f15653b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f15654c;

    /* renamed from: d  reason: collision with root package name */
    public String f15655d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f15656e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f15657f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f15658g;

    /* renamed from: h  reason: collision with root package name */
    public String f15659h;

    /* renamed from: i  reason: collision with root package name */
    public String f15660i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f15661j = false;

    /* renamed from: k  reason: collision with root package name */
    public String f15662k;

    /* renamed from: l  reason: collision with root package name */
    public String f15663l;

    /* renamed from: m  reason: collision with root package name */
    public w f15664m;

    /* renamed from: n  reason: collision with root package name */
    public v f15665n;

    /* renamed from: o  reason: collision with root package name */
    public OTPublishersHeadlessSDK f15666o;

    /* renamed from: p  reason: collision with root package name */
    public Context f15667p;

    public static void c(@NonNull JSONObject jSONObject, @NonNull TextView textView, @NonNull TextView textView2, @NonNull String str, @NonNull m mVar) {
        if (!jSONObject.getBoolean("IsIabPurpose") && f(jSONObject)) {
            if ("top".equalsIgnoreCase(str)) {
                textView2.setVisibility(0);
                textView = textView2;
            } else {
                textView.setVisibility(0);
            }
            textView.setText(mVar.f11019b);
        }
    }

    public static void d(c cVar, JSONObject jSONObject, JSONObject jSONObject2, String str) {
        String optString = jSONObject.optString("GroupNameMobile");
        if (b.c.o(optString)) {
            optString = jSONObject.optString("GroupName");
        }
        cVar.f14003e = optString;
        if (b.c.o(cVar.f14001c)) {
            cVar.f14001c = jSONObject2.optString(str);
        }
    }

    public static void e(o oVar, String str, JSONObject jSONObject, String str2) {
        if (b.c.o(oVar.f14064a.f14001c)) {
            c cVar = oVar.f14064a;
            String optString = jSONObject.optString(str2);
            if (!b.c.o(cVar.f14001c)) {
                optString = cVar.f14001c;
            }
            cVar.f14001c = optString;
        }
        if (b.c.o(oVar.f14064a.f14003e)) {
            oVar.f14064a.f14003e = str;
        }
    }

    public static boolean f(@NonNull JSONObject jSONObject) {
        boolean z10;
        boolean z11 = !a.c(jSONObject.optJSONArray("GeneralVendorsIds"));
        if (!jSONObject.has("SubGroups") && z11) {
            return true;
        }
        if (!jSONObject.has("SubGroups") || jSONObject.getBoolean("IsIabPurpose")) {
            z10 = false;
        } else {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            z10 = false;
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.getBoolean("IsIabPurpose")) {
                    return false;
                }
                if (!a.c(jSONObject2.optJSONArray("GeneralVendorsIds"))) {
                    z10 = true;
                }
            }
        }
        return z11 || z10;
    }

    public static boolean i(@NonNull JSONObject jSONObject) {
        if (jSONObject.has("ShowSDKListLink") && !jSONObject.getBoolean("ShowSDKListLink")) {
            return false;
        }
        if (!jSONObject.getBoolean("IsIabPurpose") && jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            return true;
        }
        if (jSONObject.has("SubGroups")) {
            JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (!jSONArray.getJSONObject(i10).getBoolean("IsIabPurpose")) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public Bundle a(@NonNull Map<String, String> map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.f15652a.getBoolean("IsIabPurpose") && !a.c(this.f15652a.getJSONArray("GeneralVendorsIds"))) {
                map.put(this.f15655d, this.f15653b);
            }
            if (this.f15652a.has("SubGroups")) {
                JSONArray jSONArray = this.f15652a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (!jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
        } catch (JSONException e10) {
            OTLogger.a(6, "PC Detail", "General vendor: error while setting filtered groups " + e10.getMessage());
        }
        return bundle;
    }

    @NonNull
    public JSONObject b() {
        return this.f15652a;
    }

    @NonNull
    public Bundle g(@NonNull Map<String, String> map) {
        Bundle bundle = new Bundle();
        try {
            if (!this.f15654c) {
                if (this.f15652a.getBoolean("IsIabPurpose")) {
                    map.put(this.f15655d, this.f15653b);
                }
            }
            if (this.f15652a.has("SubGroups")) {
                JSONArray jSONArray = this.f15652a.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i10);
                    if (jSONObject.getBoolean("IsIabPurpose")) {
                        map.put(jSONObject.getString("CustomGroupId"), jSONObject.getString("Type"));
                    }
                }
            }
            bundle.putBoolean("IS_FILTERED_VENDOR_LIST", true);
            bundle.putString("PURPOSE_MAP", map.toString());
        } catch (JSONException e10) {
            OTLogger.a(6, "PC Detail", "error in parsing vendorlist link on setCategoriesForVendorList: " + e10.getMessage());
        }
        return bundle;
    }

    public String h() {
        return this.f15663l;
    }

    public v j() {
        return this.f15665n;
    }

    public w k() {
        return this.f15664m;
    }

    public boolean l() {
        return this.f15658g;
    }

    public boolean m() {
        return this.f15657f;
    }

    public boolean n() {
        return this.f15656e;
    }
}
