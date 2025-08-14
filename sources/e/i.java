package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import h.f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class i {
    @VisibleForTesting
    public static int a(@NonNull JSONObject jSONObject, int i10, @NonNull JSONObject jSONObject2, boolean z10, @Nullable t tVar, @Nullable d dVar) {
        int i11;
        JSONObject jSONObject3 = jSONObject;
        JSONObject jSONObject4 = jSONObject2;
        JSONArray jSONArray = jSONObject2.getJSONArray("SubGroups");
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
            JSONObject jSONObject5 = jSONArray.getJSONObject(i14);
            if (jSONObject5.optString("Status", "").startsWith("always")) {
                i13++;
                i12++;
            } else {
                String optString = jSONObject5.optString("CustomGroupId", "-1");
                if (z10 && tVar != null && dVar != null) {
                    i11 = tVar.a(t.r(optString), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, dVar, false);
                } else if (jSONObject.has(optString)) {
                    i11 = jSONObject.getInt(optString);
                } else {
                    i11 = -1;
                }
                if (i11 == 0) {
                    return 0;
                }
                if (i11 < 0) {
                    i13++;
                }
            }
        }
        if (i12 > 0) {
            if (i12 == jSONArray.length()) {
                return i10;
            }
            return 1;
        } else if (i13 == jSONArray.length()) {
            return i10;
        } else {
            return 1;
        }
    }

    public static void d(@NonNull JSONObject jSONObject, @NonNull String str, int i10, int i11, @NonNull Context context) {
        boolean z10;
        if (i11 >= 0 && i11 != i10) {
            jSONObject.put(str, i10);
            OTLogger.a(3, "OneTrust", "setting consent status of " + str + " to " + i10 + "as per status configured for its subgroups");
            OTLogger.a(3, "OTT_CONSENT_STATUS", "Updating SDK status of the parent category.");
            z zVar = new z(context);
            boolean z11 = true;
            if (i10 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (zVar.f(str, z10)) {
                f fVar = null;
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    z11 = false;
                }
                if (z11) {
                    sharedPreferences = fVar;
                }
                zVar.g(sharedPreferences.getString("OT_INTERNAL_SDK_STATUS_MAP", ""));
            }
        }
    }

    public static boolean e(@Nullable JSONObject jSONObject, boolean z10) {
        return jSONObject != null ? jSONObject.getBoolean("PAllowLI") : z10;
    }

    public void b(@NonNull JSONArray jSONArray, @NonNull t tVar, @NonNull d dVar) {
        try {
            String string = dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
            JSONObject jSONObject = new JSONObject();
            if (!c.o(string)) {
                jSONObject = new JSONObject(string);
            }
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has("SubGroups")) {
                    String optString = jSONObject2.optString("CustomGroupId", "-1");
                    int a10 = tVar.a(t.r(optString), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, dVar, false);
                    int a11 = a(new JSONObject(), a10, jSONObject2, true, tVar, dVar);
                    if (jSONObject.has("purposeLegitimateInterests")) {
                        JSONObject jSONObject3 = jSONObject.getJSONObject("purposeLegitimateInterests");
                        if (a10 >= 0 && a10 != a11) {
                            jSONObject3.put(t.r(optString), a11);
                            jSONObject.put("purposeLegitimateInterests", jSONObject3);
                            OTLogger.a(3, "OneTrust", "setting LI status of " + optString + " to " + a11 + "as per status configured for its subgroups");
                        }
                    }
                }
            }
            dVar.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
        } catch (JSONException e10) {
            OTLogger.a(6, "OneTrust", "error while setting default LI status of parent category,err: " + e10.toString());
        }
    }

    public void c(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, @NonNull Context context) {
        int i10 = 0;
        while (i10 < jSONArray.length()) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has("SubGroups") && jSONObject2.has("CustomGroupId") && !jSONObject2.getString("Status").contains("always")) {
                    String string = jSONObject2.getString("CustomGroupId");
                    int i11 = jSONObject.getInt(string);
                    d(jSONObject, string, a(jSONObject, i11, jSONObject2, false, (t) null, (d) null), i11, context);
                }
                i10++;
            } catch (JSONException e10) {
                OTLogger.a(6, "OneTrust", "error while setting default consent status of parent category,err: " + e10.toString());
                return;
            }
        }
    }
}
