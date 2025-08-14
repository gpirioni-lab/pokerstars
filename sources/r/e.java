package r;

import androidx.annotation.NonNull;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.urbanairship.json.matchers.VersionMatcher;
import java.util.ArrayList;
import m.b;
import m.c;
import m.d;
import org.json.JSONArray;
import org.json.JSONObject;

public class e {
    public static void a(@NonNull c cVar, @NonNull JSONObject jSONObject) {
        if (jSONObject.has("customPreferences")) {
            ArrayList<b> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("customPreferences");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                b bVar = new b();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has(TtmlNode.ATTR_ID)) {
                    bVar.f12138a = jSONObject2.optString(TtmlNode.ATTR_ID);
                }
                if (jSONObject2.has(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    bVar.f12139b = jSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
                    bVar.f12140c = jSONObject2.optString(OTUXParamsKeys.OT_UX_DESCRIPTION);
                }
                if (jSONObject2.has("selectionType")) {
                    bVar.f12141d = jSONObject2.optString("selectionType");
                }
                if (jSONObject2.has("purposeId")) {
                    jSONObject2.optString("purposeId");
                }
                if (jSONObject2.has("customPreferenceOptions")) {
                    ArrayList<d> arrayList2 = new ArrayList<>();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        d dVar = new d();
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                        if (jSONObject3.has(TtmlNode.ATTR_ID)) {
                            dVar.f12155a = jSONObject3.optString(TtmlNode.ATTR_ID);
                        }
                        if (jSONObject3.has("label")) {
                            dVar.f12159e = jSONObject3.optString("label");
                        }
                        if (jSONObject3.has("order")) {
                            dVar.f12160f = jSONObject3.optString("order");
                        }
                        if (jSONObject3.has("isDefault")) {
                            dVar.f12161g = jSONObject3.optString("isDefault");
                        }
                        if (jSONObject3.has("canDelete")) {
                            dVar.f12156b = jSONObject3.optString("canDelete");
                        }
                        if (jSONObject3.has("purposeOptionsId")) {
                            dVar.f12163i = jSONObject3.optString("purposeOptionsId");
                        }
                        if (jSONObject3.has("purposeId")) {
                            dVar.f12164j = jSONObject3.optString("purposeId");
                        }
                        if (jSONObject3.has("userConsentStatus")) {
                            dVar.f12162h = jSONObject3.optString("userConsentStatus");
                        }
                        if (jSONObject3.has("customPreferenceId")) {
                            dVar.f12165k = jSONObject3.optString("customPreferenceId");
                        }
                        arrayList2.add(dVar);
                    }
                    bVar.f12143f = arrayList2;
                }
                arrayList.add(bVar);
            }
            cVar.f12153j = arrayList;
        }
    }

    public static void b(@NonNull c cVar, @NonNull JSONObject jSONObject) {
        if (jSONObject.has("topics")) {
            ArrayList<m.e> arrayList = new ArrayList<>();
            JSONArray jSONArray = jSONObject.getJSONArray("topics");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                m.e eVar = new m.e();
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    eVar.f12167a = jSONObject2.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                }
                if (jSONObject2.has("options")) {
                    ArrayList<d> arrayList2 = new ArrayList<>();
                    JSONArray jSONArray2 = jSONObject2.getJSONArray("options");
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        d dVar = new d();
                        JSONObject jSONObject3 = jSONArray2.getJSONObject(i11);
                        if (jSONObject3.has(TtmlNode.ATTR_ID)) {
                            dVar.f12155a = jSONObject3.optString(TtmlNode.ATTR_ID);
                        }
                        if (jSONObject3.has(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                            dVar.f12157c = jSONObject3.optString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                        }
                        if (jSONObject3.has("integrationKey")) {
                            dVar.f12158d = jSONObject3.optString("integrationKey");
                        }
                        if (jSONObject3.has("customPreferenceId")) {
                            dVar.f12163i = jSONObject3.optString("customPreferenceId");
                        }
                        if (jSONObject3.has("purposeId")) {
                            dVar.f12164j = jSONObject3.optString("purposeId");
                        }
                        if (jSONObject3.has("userConsentStatus")) {
                            dVar.f12162h = jSONObject3.optString("userConsentStatus");
                        }
                        if (jSONObject3.has("purposeTopicId")) {
                            dVar.f12166l = jSONObject3.optString("purposeTopicId");
                        }
                        arrayList2.add(dVar);
                    }
                    eVar.f12168b = arrayList2;
                }
                arrayList.add(eVar);
            }
            cVar.f12152i = arrayList;
        }
    }

    public static void c(c cVar, JSONObject jSONObject) {
        if (jSONObject.has(TtmlNode.ATTR_ID)) {
            cVar.f12144a = jSONObject.optString(TtmlNode.ATTR_ID);
        }
        if (jSONObject.has("label")) {
            cVar.f12145b = jSONObject.optString("label");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
            cVar.f12146c = jSONObject.optString(OTUXParamsKeys.OT_UX_DESCRIPTION);
        }
        if (jSONObject.has("status")) {
            cVar.f12147d = jSONObject.optString("status");
        }
        if (jSONObject.has("newVersionAvailable")) {
            cVar.f12148e = jSONObject.optString("newVersionAvailable");
        }
        if (jSONObject.has(SessionDescription.ATTR_TYPE)) {
            cVar.f12149f = jSONObject.optString(SessionDescription.ATTR_TYPE);
        }
        if (jSONObject.has("consentLifeSpan")) {
            cVar.f12150g = jSONObject.optString("consentLifeSpan");
        }
        if (jSONObject.has(VersionMatcher.ALTERNATE_VERSION_KEY)) {
            cVar.f12151h = jSONObject.optString(VersionMatcher.ALTERNATE_VERSION_KEY);
        }
        if (jSONObject.has("userConsentStatus")) {
            cVar.f12154k = jSONObject.optString("userConsentStatus");
        }
    }
}
