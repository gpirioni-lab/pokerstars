package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import b.a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import h.d;
import h.f;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.TimeZone;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y.b;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public Context f10986a;

    public c(@NonNull Context context) {
        this.f10986a = context;
    }

    public static void d(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull Object obj, @NonNull JSONObject jSONObject2) {
        if (str.equals(jSONObject2.optString("CustomGroupId", "")) && "COOKIE".equals(jSONObject2.getString("Type")) && !jSONObject2.getBoolean("IsIabPurpose")) {
            jSONObject.put(str, obj);
        }
    }

    @NonNull
    public String a(@NonNull String str, @NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject(str);
        OTLogger.a(3, "WebviewConsentHelper", "OTSDK consented group and status = " + str);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                Object obj = jSONObject.get(next);
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    if (jSONObject3.has("SubGroups")) {
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("SubGroups");
                        d(jSONObject2, next, obj, jSONObject3);
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            d(jSONObject2, next, obj, jSONArray2.getJSONObject(i11));
                        }
                    } else {
                        d(jSONObject2, next, obj, jSONObject3);
                    }
                }
                c(jSONObject2);
            } catch (JSONException e10) {
                OTLogger.a(6, "WebviewConsentHelper", "Error on parsing. Error msg = " + e10.getMessage());
            }
        }
        return jSONObject2.toString();
    }

    @NonNull
    public final String b(boolean z10) {
        String str;
        String str2;
        f fVar;
        boolean z11;
        f fVar2;
        boolean z12;
        boolean z13;
        f fVar3;
        JSONObject jSONObject = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f10986a);
        try {
            JSONObject preferenceCenterData = new OTPublishersHeadlessSDK(this.f10986a).getPreferenceCenterData();
            if (preferenceCenterData == null) {
                OTLogger.a(5, "WebviewConsentHelper", "Consent for WebView: No app data found, returning empty JSON.");
                str = "WebviewConsentHelper";
                String str3 = "var OTExternalConsent = " + jSONObject.toString();
                OTLogger.a(3, str, "ConsentForWebView :" + str3);
                return str3;
            }
            JSONArray jSONArray = preferenceCenterData.getJSONArray("Groups");
            Context context = this.f10986a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            String str4 = "";
            if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", str4));
                z11 = true;
            } else {
                z11 = false;
                fVar = null;
            }
            if (z11) {
                sharedPreferences = fVar;
            }
            jSONObject.put("groups", a(sharedPreferences.getString("OTT_CONSENT_STATUS", str4), jSONArray).replace(StyleConstants.SpecialSymbols.PLACEHOLDER_START, str4).replace(StyleConstants.SpecialSymbols.PLACEHOLDER_END, str4).replace("\"", str4));
            jSONObject.put("USPrivacy", defaultSharedPreferences.getString(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING, str4));
            if (z10) {
                Context context2 = this.f10986a;
                str2 = "WebviewConsentHelper";
                try {
                    SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                    String str5 = "gppString";
                    if (x.v(new d(context2, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                        fVar2 = new f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", str4));
                        z12 = true;
                    } else {
                        z12 = false;
                        fVar2 = null;
                    }
                    if (z12) {
                        sharedPreferences3 = fVar2;
                    }
                    Boolean bool2 = bool;
                    String str6 = "OT_ACTIVE_PROFILE_ID";
                    long longValue = Long.valueOf(sharedPreferences3.getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION)).longValue();
                    TimeZone timeZone = TimeZone.getTimeZone("GMT");
                    SimpleDateFormat z14 = b.c.z("EEE, dd MMM yyyy HH:mm:ss z");
                    z14.setTimeZone(timeZone);
                    Date date = new Date();
                    date.setTime(longValue);
                    jSONObject.put("consentedDate", z14.format(date));
                    jSONObject.put("addtlString", defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_ADD_TL_CONSENT, str4));
                    SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(this.f10986a);
                    String string = defaultSharedPreferences2.getString(OTGppKeys.IAB_GPP_TCFEU2_STRING, str4);
                    if (b.c.o(string)) {
                        string = defaultSharedPreferences2.getString(OTIABTCFKeys.IABTCF_TCSTRING, str4);
                    }
                    if (b.c.o(string)) {
                        string = str4;
                    }
                    jSONObject.put("tcString", string);
                    Context context3 = this.f10986a;
                    SharedPreferences sharedPreferences4 = context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                    if (x.v(new d(context3, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool2.toString()), false)) {
                        fVar3 = new f(context3, sharedPreferences4, sharedPreferences4.getString(str6, str4));
                        z13 = true;
                    } else {
                        fVar3 = null;
                        z13 = false;
                    }
                    new b(context3);
                    if (z13) {
                        sharedPreferences4 = fVar3;
                    }
                    if (sharedPreferences4.getBoolean("OT_GPP_IS_ENABLED", false)) {
                        str4 = defaultSharedPreferences.getString(OTGppKeys.IAB_GPP_HDR_GPP_STRING, str4);
                    }
                    jSONObject.put(str5, str4);
                } catch (JSONException e10) {
                    e = e10;
                    str = str2;
                    OTLogger.a(6, str, "Error on constructing webviewConsentObject. Error msg = " + e.getMessage());
                    String str32 = "var OTExternalConsent = " + jSONObject.toString();
                    OTLogger.a(3, str, "ConsentForWebView :" + str32);
                    return str32;
                }
            } else {
                str2 = "WebviewConsentHelper";
                jSONObject.put("consentedDate", str4);
                jSONObject.put("addtlString", str4);
                jSONObject.put("gppString", str4);
                jSONObject.put("tcString", str4);
            }
            str = str2;
            String str322 = "var OTExternalConsent = " + jSONObject.toString();
            OTLogger.a(3, str, "ConsentForWebView :" + str322);
            return str322;
        } catch (JSONException e11) {
            e = e11;
            str2 = "WebviewConsentHelper";
            str = str2;
            OTLogger.a(6, str, "Error on constructing webviewConsentObject. Error msg = " + e.getMessage());
            String str3222 = "var OTExternalConsent = " + jSONObject.toString();
            OTLogger.a(3, str, "ConsentForWebView :" + str3222);
            return str3222;
        }
    }

    @VisibleForTesting
    public void c(@NonNull JSONObject jSONObject) {
        f fVar;
        boolean z10;
        Context context = this.f10986a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z10 = true;
        } else {
            fVar = null;
            z10 = false;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        if (!b.c.o(string)) {
            JSONArray names = new JSONObject(string).names();
            if (!a.c(names)) {
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string2 = names.getString(i10);
                    if (!string2.startsWith("ISPV2") && !string2.startsWith("ISP2V2") && !string2.startsWith("IFEV2") && !string2.startsWith("IFE2V2")) {
                        jSONObject.put(string2, 1);
                    }
                }
            }
        }
    }
}
