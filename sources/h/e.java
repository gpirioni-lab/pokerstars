package h;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.a;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final d f11542a;

    /* renamed from: b  reason: collision with root package name */
    public b f11543b;

    public e(@NonNull Context context) {
        d dVar = new d(context, "OTT_DEFAULT_USER");
        this.f11542a = dVar;
        this.f11543b = new b(dVar);
    }

    public e(@NonNull d dVar) {
        this.f11542a = dVar;
        this.f11543b = new b(dVar);
    }

    public boolean A() {
        boolean z10 = this.f11542a.a().getBoolean("IS_IAB2_V2_TEMPLATE_FLAG", false);
        OTLogger.a(3, "IAB2V2Flow", "Is iab2V2TypeFlag = " + z10);
        return z10;
    }

    public boolean B() {
        try {
            JSONObject D = D();
            if (D != null) {
                boolean s10 = c.s(D.optString("IabType"));
                OTLogger.a(3, "IAB2V2Flow", "Is Iab2v2type = " + s10);
                return s10;
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "IAB2V2Flow", "Error on getting iab type : " + e10.getMessage());
        }
        OTLogger.a(3, "IAB2V2Flow", "Iab2v2type false.");
        return false;
    }

    public boolean C() {
        JSONObject j10 = j();
        if (!a.d(j10)) {
            return j10.optBoolean("IdentifiedReceiptsAllowed");
        }
        return false;
    }

    @Nullable
    public JSONObject D() {
        String string = this.f11542a.a().getString("OTT_PC_DATA", (String) null);
        if (!c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    public int a(@NonNull String str) {
        String str2;
        JSONObject jSONObject;
        if (g(str)) {
            return 1;
        }
        String string = this.f11542a.a().getString("OTT_CONSENT_STATUS", "");
        if (!c.o(string)) {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject(string.toLowerCase(locale));
            } catch (JSONException unused) {
                str2 = "error in json parsing for customGroup Value = " + jSONObject2;
                OTLogger.a(4, "OTSPUtils", str2);
                return -1;
            }
            try {
                if (jSONObject.has(lowerCase)) {
                    return jSONObject.getInt(lowerCase);
                }
                return -1;
            } catch (JSONException unused2) {
                jSONObject2 = jSONObject;
                str2 = "error in json parsing for customGroup Value = " + jSONObject2;
                OTLogger.a(4, "OTSPUtils", str2);
                return -1;
            }
        } else {
            str2 = "customGroup Value not set.";
            OTLogger.a(4, "OTSPUtils", str2);
            return -1;
        }
    }

    @Nullable
    public JSONObject b() {
        try {
            String string = this.f11542a.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", (String) null);
            if (!c.o(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while getting culture data json on getActiveGoogleVendors, err: " + e10.getMessage());
        }
        return null;
    }

    public void c(int i10) {
        this.f11542a.a().edit().putInt("OT_MIGRATION_STATUS", i10).apply();
    }

    public boolean d(@NonNull String str, @Nullable String str2) {
        String str3;
        JSONObject jSONObject;
        if (str2 == null || c.o(str2)) {
            str3 = "customGroup Value not set.";
        } else {
            Locale locale = Locale.ENGLISH;
            String lowerCase = str.toLowerCase(locale);
            JSONObject jSONObject2 = null;
            try {
                jSONObject = new JSONObject(str2.toLowerCase(locale));
            } catch (JSONException unused) {
                str3 = "error in json parsing for customGroup Value = " + jSONObject2;
                OTLogger.a(4, "OTSPUtils", str3);
                return false;
            }
            try {
                return jSONObject.has(lowerCase);
            } catch (JSONException unused2) {
                jSONObject2 = jSONObject;
                str3 = "error in json parsing for customGroup Value = " + jSONObject2;
                OTLogger.a(4, "OTSPUtils", str3);
                return false;
            }
        }
        OTLogger.a(4, "OTSPUtils", str3);
        return false;
    }

    public boolean e(@NonNull JSONObject jSONObject) {
        if (!a.d(jSONObject) && jSONObject.has("CookiesCategoryIds")) {
            JSONArray jSONArray = jSONObject.getJSONArray("CookiesCategoryIds");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (g(jSONArray.getString(i10).trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    @NonNull
    public JSONObject f() {
        String string = this.f11542a.a().getString("OTT_CULTURE_COMMON_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning common data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    public boolean g(@NonNull String str) {
        String string = this.f11542a.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (c.o(string)) {
            return false;
        }
        try {
            Locale locale = Locale.ENGLISH;
            return new JSONObject(string.toLowerCase(locale)).has(str.toLowerCase(locale));
        } catch (Exception e10) {
            OTLogger.a(6, "OTSPUtils", "Error in getting always active groups " + e10.getMessage());
            return false;
        }
    }

    public void h(@NonNull String str) {
        Date e10 = c.e(str, com.sumsub.sentry.e.f32806d);
        if (e10 != null) {
            this.f11542a.a().edit().putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", e10.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string Created date from profile sync value,Date = " + str + " , milliseconds = " + e10.getTime());
        }
    }

    public boolean i() {
        if (this.f11542a.a().contains("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED")) {
            return this.f11542a.a().getBoolean("OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED", false);
        }
        return false;
    }

    @Nullable
    public JSONObject j() {
        String string = this.f11542a.a().getString("OT_CONSENT_INTEGRATION_DATA", "");
        try {
            if (!c.o(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while returning consent integration data, err: " + e10.getMessage());
        }
        return null;
    }

    public void k(@NonNull String str) {
        Date e10 = c.e(str, com.sumsub.sentry.e.f32806d);
        if (e10 != null) {
            this.f11542a.a().edit().putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", e10.getTime()).apply();
            OTLogger.a(2, "TCStringDate", "Updating tc string updated date from profile sync value,Date = " + str + " , milliseconds = " + e10.getTime());
        }
    }

    @NonNull
    public JSONObject l() {
        String string = this.f11542a.a().getString("OTT_CULTURE_DOMAIN_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning culture domain data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    public void m(@NonNull String str) {
        OTLogger.a(4, "OTSPUtils", "Updating consent given time, timeStamp = " + str);
        this.f11542a.a().edit().putString("OTT_LAST_GIVEN_CONSENT", str).apply();
    }

    @NonNull
    public String n() {
        String string = this.f11542a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", "");
        return string == null ? "" : string;
    }

    public JSONObject o() {
        String string = this.f11542a.a().getString("OTT_DOMAIN_DATA", "");
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while returning domain data, err: " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    @NonNull
    public String p() {
        try {
            JSONObject l10 = l();
            return l10.length() > 0 ? l10.toString() : "";
        } catch (Exception e10) {
            OTLogger.a(3, "OneTrust", "empty data as SDK not yet initialized " + e10.getMessage());
            return "";
        }
    }

    @NonNull
    public String q() {
        return this.f11542a.a().getString("OT_IAB_PURPOSES_TRANSLATED", "");
    }

    @NonNull
    public String r() {
        return this.f11542a.a().getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION);
    }

    public int s() {
        return this.f11542a.a().getInt("OT_MIGRATION_STATUS", 5);
    }

    @NonNull
    public JSONObject t() {
        try {
            String string = this.f11542a.a().getString("OT_MOBILE_DATA", "");
            if (!c.o(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while getting mobile data json, err: " + e10.getMessage());
        }
        return new JSONObject();
    }

    @NonNull
    public JSONArray u() {
        JSONArray jSONArray = new JSONArray();
        String string = this.f11542a.a().getString("OTT_PC_DATA", (String) null);
        if (c.o(string)) {
            return jSONArray;
        }
        try {
            return new JSONObject(string).getJSONArray("Groups");
        } catch (JSONException e10) {
            OTLogger.a(6, "OTSPUtils", "Error on getting pc group array, message = " + e10.getMessage());
            return jSONArray;
        }
    }

    @NonNull
    public JSONObject v() {
        try {
            String string = this.f11542a.a().getString("OT_PROFILE_DATA", "");
            if (!c.o(string)) {
                return new JSONObject(string);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while getting profile data json, err: " + e10.getMessage());
        }
        return new JSONObject();
    }

    @NonNull
    public String w() {
        String string = this.f11542a.a().getString("OT_TEMPLATE_TYPE", "");
        return c.o(string) ? "" : string;
    }

    @Nullable
    public JSONObject x() {
        String string = this.f11542a.a().getString("OT_IAB_ACTIVE_VENDORLIST", (String) null);
        if (!c.o(string)) {
            return new JSONObject(string);
        }
        return null;
    }

    @NonNull
    public JSONObject y() {
        String string = this.f11542a.a().getString("OT_VENDOR_COUNT_FOR_CATEGORIES", "");
        OTLogger.a(3, "IAB2V2Flow", "Getting vendorCountForCategoryString = " + string);
        if (!c.o(string)) {
            try {
                return new JSONObject(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "OTSPUtils", "Error on getting vendor count for categories : " + e10.getMessage());
            }
        }
        return new JSONObject();
    }

    public boolean z() {
        return this.f11542a.a().getBoolean("OT_GOOGLE_VENDORS_ENABLED_STATE", false);
    }
}
