package e;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import b.a;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class f {
    public static JSONArray b(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray) {
        return jSONObject.has("consentPayload") ? jSONObject.getJSONObject("consentPayload").getJSONArray("purposes") : jSONArray;
    }

    @RequiresApi
    public static void e(@NonNull String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        try {
            JSONArray jSONArray = new JSONArray();
            JSONArray jSONArray2 = new JSONArray();
            JSONArray b10 = b(jSONObject, jSONArray);
            JSONArray b11 = b(jSONObject2, jSONArray2);
            for (int i10 = 0; i10 < b10.length(); i10++) {
                Locale locale = Locale.ENGLISH;
                if (str.toLowerCase(locale).equals(b10.getJSONObject(i10).getString("Id").toLowerCase(locale))) {
                    b10.remove(i10);
                }
                if (str.toLowerCase(locale).equals(b11.getJSONObject(i10).getString("Id").toLowerCase(locale))) {
                    b11.remove(i10);
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Consent data" + e10.toString());
        }
    }

    @RequiresApi
    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str, @NonNull JSONArray jSONArray) {
        if (jSONObject2.has(str)) {
            String string = jSONObject2.getString(str);
            jSONObject2.remove(str);
            if (jSONObject.has(string)) {
                jSONObject.remove(string);
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (string.equals(jSONArray.getString(i10))) {
                    jSONArray.remove(i10);
                }
            }
        }
    }

    public static boolean g(@NonNull String str) {
        return "IAB2".equalsIgnoreCase(str) || "IAB2V2".equalsIgnoreCase(str);
    }

    public static boolean i(JSONObject jSONObject, String str) {
        if (!c.o(str)) {
            try {
                JSONArray names = new JSONObject(str).names();
                if (names == null) {
                    return true;
                }
                for (int i10 = 0; i10 < names.length(); i10++) {
                    jSONObject.put(names.getString(i10).toLowerCase(), -1);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "AppDataUtils", "checkAndUpdateConsentMap: " + e10);
            }
        }
        return false;
    }

    public static boolean j(@NonNull JSONObject jSONObject, boolean z10) {
        if (!jSONObject.optBoolean("IsIabPurpose") || !jSONObject.optString("Status", "").contains("always")) {
            return !z10 ? jSONObject.optBoolean("HasConsentOptOut") : jSONObject.optBoolean("HasConsentOptOut") || jSONObject.optBoolean("HasLegIntOptOut");
        }
        return true;
    }

    @NonNull
    public String a(@NonNull d dVar) {
        String string = dVar.a().getString("OT_TEMPLATE_TYPE", "");
        return c.o(string) ? "" : string;
    }

    @RequiresApi
    public void c(SharedPreferences sharedPreferences, boolean z10, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, boolean z11) {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        JSONArray jSONArray3 = jSONArray;
        if (!z10 || !z11 || a.c(jSONArray)) {
            OTLogger.a(3, "OneTrust", "No changes in purpose toggle configurations found");
            return;
        }
        String string = sharedPreferences2.getString("OTT_CONSENT_STATUS", "{}");
        String string2 = sharedPreferences2.getString("OTT_INTERNAL_PURPOSE_GROUP_MAP", "{}");
        String string3 = sharedPreferences2.getString("OTT_CONSENTABLE_PARENT_GROUPS", "{}");
        String string4 = sharedPreferences2.getString("OTT_CONSENT_LOG_DATA", "{}");
        String string5 = sharedPreferences2.getString("OT_CL_DEFAULT_PAYLOAD", "{}");
        try {
            JSONObject jSONObject = new JSONObject(string);
            JSONObject jSONObject2 = new JSONObject(string2);
            JSONArray jSONArray4 = new JSONArray(string3);
            JSONObject jSONObject3 = new JSONObject(string4);
            JSONObject jSONObject4 = new JSONObject(string5);
            int i10 = 0;
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                String string6 = jSONArray3.getString(i11);
                f(jSONObject, jSONObject2, string6, jSONArray4);
                e(string6, jSONObject3, jSONObject4);
            }
            while (i10 < jSONArray2.length()) {
                String string7 = jSONArray3.getString(i10);
                f(jSONObject, jSONObject2, string7, jSONArray4);
                try {
                    d(string7, jSONObject3);
                    i10++;
                } catch (JSONException e10) {
                    e = e10;
                }
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString("OTT_CONSENT_STATUS", jSONObject.toString());
            edit.putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject2.toString());
            edit.putString("OTT_PARENT_GROUPS", jSONArray4.toString());
            edit.putString("OTT_CONSENT_LOG_DATA", jSONObject3.toString());
            edit.putString("OT_CL_DEFAULT_PAYLOAD", jSONObject4.toString());
            edit.apply();
        } catch (JSONException e11) {
            e = e11;
            OTLogger.a(6, "OneTrust", "exception while removing no toggle purposes from saved Data " + e.toString());
        }
    }

    @VisibleForTesting
    public void d(@NonNull String str, @NonNull JSONObject jSONObject) {
        try {
            JSONArray b10 = b(jSONObject, new JSONArray());
            for (int i10 = 0; i10 < b10.length(); i10++) {
                if (str.equalsIgnoreCase(b10.getJSONObject(i10).getString("Id"))) {
                    b10.getJSONObject(i10).put("TransactionType", "OPT_OUT");
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "exception while changing no  LI toggle purposes from saved Consent data" + e10.toString());
        }
    }

    public boolean h(@NonNull JSONObject jSONObject) {
        String optString = jSONObject.optString("IabType");
        return "IAB2".equalsIgnoreCase(optString) || "IAB2V2".equalsIgnoreCase(optString);
    }

    public boolean k(@NonNull d dVar) {
        String a10 = a(dVar);
        return "IAB2".equalsIgnoreCase(a10) || "IAB2V2".equalsIgnoreCase(a10);
    }
}
