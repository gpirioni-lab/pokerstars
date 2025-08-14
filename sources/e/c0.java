package e;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.a;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.urbanairship.json.matchers.VersionMatcher;
import h.d;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c0 {

    /* renamed from: a  reason: collision with root package name */
    public d f10987a;

    /* renamed from: b  reason: collision with root package name */
    public a f10988b = new a();

    /* renamed from: c  reason: collision with root package name */
    public Context f10989c;

    /* renamed from: d  reason: collision with root package name */
    public JSONObject f10990d;

    /* renamed from: e  reason: collision with root package name */
    public JSONObject f10991e;

    /* renamed from: f  reason: collision with root package name */
    public JSONObject f10992f;

    public c0(@NonNull Context context) {
        this.f10989c = context;
        this.f10987a = new d(context, "OTT_DEFAULT_USER");
        e();
    }

    public static void m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        String str2;
        if (jSONObject2.has(str)) {
            jSONObject.put("userConsentStatus", jSONObject2.optJSONObject(str).optString("userConsentStatus"));
            str2 = jSONObject2.optJSONObject(str).optString("transactionType");
        } else {
            str2 = "OPT_OUT";
            jSONObject.put("userConsentStatus", str2);
        }
        jSONObject.put("transactionType", str2);
    }

    public int a(@NonNull String str, @NonNull String str2) {
        int a10 = x.a(this.f10992f, str.trim() + str2.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Topic id " + str + " : " + a10);
        return a10;
    }

    public int b(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        int a10 = x.a(this.f10991e, str.trim() + str2.trim() + str3.trim());
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Custom Preference Options id " + str + " : " + a10);
        return a10;
    }

    public JSONArray c(@NonNull String str) {
        String string = this.f10987a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i10 = 0; i10 < jSONObject.length(); i10++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i10).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP data by purpose  :" + e10.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Custom Prefs by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public JSONArray d(@NonNull JSONArray jSONArray, @NonNull String str, @NonNull JSONObject jSONObject, @Nullable JSONArray jSONArray2, int i10) {
        int i11 = i10;
        JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i11).toString());
        OTLogger.a(3, "UCPurposesDataHandler", "purposeObject :" + jSONObject2);
        String obj = jSONObject.names().get(i11).toString();
        JSONArray s10 = s(obj);
        JSONArray jSONArray3 = new JSONArray();
        JSONArray jSONArray4 = new JSONArray();
        JSONObject jSONObject3 = new JSONObject();
        for (int i12 = 0; i12 < s10.length(); i12++) {
            JSONObject jSONObject4 = s10.getJSONObject(i12);
            if (obj.equals(jSONObject4.optString("purposeId"))) {
                jSONObject3.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
                jSONArray4.put(jSONObject4);
                jSONObject3.put("options", jSONArray4);
            } else {
                String str2 = str;
                JSONObject jSONObject5 = new JSONObject();
                JSONArray jSONArray5 = new JSONArray();
                jSONObject2.put("topics", jSONArray5);
                JSONArray jSONArray6 = jSONArray5;
                jSONObject3 = jSONObject5;
                jSONArray3 = jSONArray6;
            }
        }
        if (jSONObject3.length() > 0) {
            jSONArray3.put(jSONObject3);
        }
        jSONObject2.put("topics", jSONArray3);
        JSONArray c10 = c(obj);
        JSONArray jSONArray7 = new JSONArray();
        JSONArray jSONArray8 = jSONArray2;
        for (int i13 = 0; i13 < c10.length(); i13++) {
            JSONObject jSONObject6 = c10.getJSONObject(i13);
            String optString = jSONObject6.optString(TtmlNode.ATTR_ID);
            JSONArray jSONArray9 = new JSONArray();
            if (obj.equals(jSONObject6.optString("purposeId"))) {
                if (!c.o(optString)) {
                    optString = jSONObject6.optString(TtmlNode.ATTR_ID);
                    jSONArray8 = n(optString);
                }
                if (jSONArray8 != null) {
                    for (int i14 = 0; i14 < jSONArray8.length(); i14++) {
                        JSONObject jSONObject7 = jSONArray8.getJSONObject(i14);
                        if (optString != null && optString.equals(jSONObject7.optString("customPreferenceId"))) {
                            jSONArray9.put(jSONObject7);
                            jSONObject6.put("customPreferenceOptions", jSONArray9);
                        }
                    }
                }
                jSONArray7.put(jSONObject6);
                jSONObject2.put("customPreferences", jSONArray7);
            } else {
                jSONArray7 = new JSONArray();
            }
        }
        jSONObject2.put("customPreferences", jSONArray7);
        jSONArray.put(jSONObject2);
        return jSONArray8;
    }

    public final void e() {
        String string = this.f10987a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "{}");
        String string2 = this.f10987a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "{}");
        String string3 = this.f10987a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "{}");
        try {
            this.f10990d = new JSONObject(string);
            this.f10991e = new JSONObject(string2);
            this.f10992f = new JSONObject(string3);
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in initializing user state object :" + e10.getMessage());
        }
    }

    public void f(@NonNull String str, @NonNull String str2, boolean z10) {
        JSONObject optJSONObject;
        try {
            if (this.f10991e.has(str2) && (optJSONObject = this.f10991e.optJSONObject(str2)) != null) {
                x.z(z10, optJSONObject, "OPT_IN", "OPT_OUT", str, optJSONObject.optString("customPreferenceId"));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated CustomPref options object : " + this.f10991e.optJSONObject(str2));
            x.r(this.f10987a, this.f10990d, this.f10992f, this.f10991e);
            r(this.f10991e);
            e();
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e10.getMessage());
        }
    }

    public void g(@NonNull String str, @NonNull String str2, boolean z10, @NonNull String str3) {
        try {
            if (this.f10991e.has(str2)) {
                JSONObject optJSONObject = this.f10991e.optJSONObject(str2);
                if (x.z(z10, optJSONObject, "OPT_IN", "OPT_OUT", str, optJSONObject.optString("customPreferenceId"))) {
                    OTLogger.a(3, "UCPurposesDataHandler", "Updated Custom Preference options: " + str3 + " of Custom Preference Id: " + str + " with status: " + z10);
                    return;
                }
            }
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update custom preference options");
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for CP options :" + e10.getMessage());
        }
    }

    public void h(@NonNull String str, boolean z10) {
        try {
            if (x.A(z10, this.f10990d.optJSONObject(str), "ACTIVE", "OPT_OUT", this.f10990d, str)) {
                OTLogger.a(3, "UCPurposesDataHandler", "Updated purpose id: " + str + " with status: " + z10);
                if (!z10) {
                    o(str, this.f10987a.a().getString("OT_UCP_PURPOSE_RELATION_DATA", "{}"));
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for purposes :" + e10.getMessage());
        }
    }

    public final void i(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i10) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
        String optString = jSONObject2.optString(TtmlNode.ATTR_ID);
        if (jSONObject2.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferences");
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
                this.f10988b.b(jSONObject3, jSONObject4, TtmlNode.ATTR_ID);
                this.f10988b.b(jSONObject3, jSONObject4, AppMeasurementSdk.ConditionalUserProperty.NAME);
                this.f10988b.b(jSONObject3, jSONObject4, OTUXParamsKeys.OT_UX_DESCRIPTION);
                this.f10988b.b(jSONObject3, jSONObject4, "selectionType");
                jSONObject3.put("selectionType", "MULTI_CHOICE");
                this.f10988b.b(jSONObject3, jSONObject4, "displayAs");
                this.f10988b.b(jSONObject3, jSONObject4, "required");
                jSONObject3.put("purposeId", optString);
                jSONObject.put(jSONObject4.optString(TtmlNode.ATTR_ID), jSONObject3);
            }
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefObjectToSave :" + jSONObject);
            this.f10987a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public void j(@NonNull JSONObject jSONObject) {
        JSONArray names;
        JSONObject jSONObject2 = jSONObject;
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject2.has(OTVendorListMode.GENERAL)) {
            jSONObject3.put(OTVendorListMode.GENERAL, jSONObject2.getJSONObject(OTVendorListMode.GENERAL));
        }
        if (jSONObject2.has(OTUXParamsKeys.OT_UX_DESCRIPTION)) {
            jSONObject3.put(OTUXParamsKeys.OT_UX_DESCRIPTION, jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_DESCRIPTION));
        }
        if (jSONObject2.has("title")) {
            jSONObject3.put("title", jSONObject2.getJSONObject("title"));
        }
        if (jSONObject2.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
            jSONObject3.put(OTUXParamsKeys.OT_UX_BUTTONS, jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS));
        }
        this.f10987a.a().edit().putString("OT_UC_PURPOSES_UI_SERVER_DATA", String.valueOf(jSONObject3)).apply();
        OTLogger.a(3, "UCPurposesDataHandler", "Saved server UCPurpose UI Data :" + this.f10987a.a().getString("OT_UC_PURPOSES_UI_SERVER_DATA", ""));
        JSONObject jSONObject4 = new JSONObject();
        JSONArray optJSONArray = jSONObject2.optJSONArray("purposes");
        JSONObject jSONObject5 = this.f10990d;
        if (optJSONArray != null) {
            int i10 = 0;
            while (i10 < optJSONArray.length()) {
                JSONObject jSONObject6 = new JSONObject();
                JSONObject jSONObject7 = optJSONArray.getJSONObject(i10);
                this.f10988b.b(jSONObject6, jSONObject7, TtmlNode.ATTR_ID);
                this.f10988b.b(jSONObject6, jSONObject7, VersionMatcher.ALTERNATE_VERSION_KEY);
                this.f10988b.b(jSONObject6, jSONObject7, "label");
                this.f10988b.b(jSONObject6, jSONObject7, OTUXParamsKeys.OT_UX_DESCRIPTION);
                this.f10988b.b(jSONObject6, jSONObject7, "status");
                this.f10988b.b(jSONObject6, jSONObject7, "newVersionAvailable");
                this.f10988b.b(jSONObject6, jSONObject7, "purposeType");
                this.f10988b.b(jSONObject6, jSONObject7, "consentLifeSpan");
                this.f10988b.b(jSONObject6, jSONObject7, "externalReference");
                this.f10988b.b(jSONObject6, jSONObject7, "order");
                m(jSONObject6, this.f10990d, jSONObject7.optString(TtmlNode.ATTR_ID));
                jSONObject6.put("defaultConsentStatus", "OPT_OUT");
                jSONObject5.put(jSONObject7.optString(TtmlNode.ATTR_ID), jSONObject6);
                i10++;
                optJSONArray = optJSONArray;
            }
            this.f10987a.a().edit().putString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", String.valueOf(jSONObject5)).apply();
            OTLogger.a(3, "UCPurposesDataHandler", "Saved UC Purpose Server Data :" + this.f10987a.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", ""));
        }
        JSONArray optJSONArray2 = jSONObject2.optJSONArray("purposes");
        JSONObject jSONObject8 = new JSONObject();
        if (optJSONArray2 != null) {
            for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                try {
                    q(optJSONArray2, jSONObject8, i11);
                } catch (JSONException e10) {
                    JSONException jSONException = e10;
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving topics data :" + jSONException.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Topic Data :" + this.f10987a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", ""));
            }
        }
        try {
            JSONArray optJSONArray3 = jSONObject2.optJSONArray("purposes");
            JSONObject jSONObject9 = new JSONObject();
            if (optJSONArray3 != null) {
                for (int i12 = 0; i12 < optJSONArray3.length(); i12++) {
                    i(optJSONArray3, jSONObject9, i12);
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref Data :" + this.f10987a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_SERVER_DATA", ""));
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in saving custom pref data :" + e11.getMessage());
        }
        JSONArray optJSONArray4 = jSONObject2.optJSONArray("purposes");
        JSONObject jSONObject10 = this.f10991e;
        if (optJSONArray4 != null) {
            for (int i13 = 0; i13 < optJSONArray4.length(); i13++) {
                try {
                    JSONObject jSONObject11 = optJSONArray4.getJSONObject(i13);
                    String optString = jSONObject11.optString(TtmlNode.ATTR_ID);
                    if (jSONObject11.has("customPreferences")) {
                        JSONArray jSONArray = jSONObject11.getJSONArray("customPreferences");
                        for (int i14 = 0; i14 < jSONArray.length(); i14++) {
                            k(jSONObject10, jSONArray, i14, optString);
                        }
                    }
                } catch (JSONException e12) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error in saving CP options data :" + e12.getMessage());
                }
                OTLogger.a(3, "UCPurposesDataHandler", "Saved server Custom Pref options Data :" + this.f10987a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", ""));
            }
        }
        e();
        JSONArray optJSONArray5 = jSONObject2.optJSONArray("purposes");
        if (optJSONArray5 != null) {
            for (int i15 = 0; i15 < optJSONArray5.length(); i15++) {
                try {
                    l(optJSONArray5.getJSONObject(i15), jSONObject4);
                } catch (JSONException e13) {
                    OTLogger.a(6, "UCPurposesDataHandler", "UCP: error while creating broadcasting object:" + e13.toString());
                }
            }
        }
        this.f10987a.a().edit().putString("OT_UCP_PURPOSE_RELATION_DATA", jSONObject4.toString()).apply();
        Context context = this.f10989c;
        if (!a.d(jSONObject4) && (names = jSONObject4.names()) != null) {
            int i16 = 0;
            while (i16 < names.length()) {
                try {
                    String string = names.getString(i16);
                    JSONObject jSONObject12 = jSONObject4.getJSONObject(string);
                    OTLogger.a(4, "OTConsentChanges", "UCP: Sending " + string + " broadcast, value = " + jSONObject12);
                    Intent intent = new Intent(string);
                    intent.putExtra(OTBroadcastServiceKeys.UCP_EVENT_STATUS, jSONObject12.toString());
                    intent.setPackage(context.getApplicationContext().getPackageName());
                    context.sendBroadcast(intent);
                    i16++;
                } catch (JSONException e14) {
                    OTLogger.a(6, "OTConsentChanges", "UCP: Failed to broadcast UCP consent changes," + e14.toString());
                    return;
                }
            }
        }
    }

    public final void k(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, int i10, @NonNull String str) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
        String optString = jSONObject2.optString(TtmlNode.ATTR_ID);
        if (jSONObject2.has("customPreferenceOptions")) {
            JSONArray jSONArray2 = jSONObject2.getJSONArray("customPreferenceOptions");
            OTLogger.a(3, "UCPurposesDataHandler", "customPrefArraylength() optionsArray :" + jSONArray2.length());
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = jSONArray2.getJSONObject(i11);
                String str2 = jSONObject4.optString(TtmlNode.ATTR_ID) + str + optString;
                this.f10988b.b(jSONObject3, jSONObject4, TtmlNode.ATTR_ID);
                this.f10988b.b(jSONObject3, jSONObject4, "label");
                jSONObject3.put("customPreferenceId", optString);
                jSONObject3.put("purposeOptionsId", str2);
                jSONObject3.put("purposeId", str);
                m(jSONObject3, this.f10991e, str2);
                jSONObject.put(str2, jSONObject3);
            }
            this.f10987a.a().edit().putString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", String.valueOf(jSONObject)).apply();
        }
    }

    public final void l(@NonNull JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        String optString = jSONObject.optString(TtmlNode.ATTR_ID);
        jSONObject3.put("status", u(optString));
        if (jSONObject.has("topics")) {
            JSONArray jSONArray = jSONObject.getJSONObject("topics").getJSONArray("options");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String optString2 = jSONArray.getJSONObject(i10).optString(TtmlNode.ATTR_ID, "");
                int a10 = a(optString2, optString);
                if (a10 == -1) {
                    a10 = 0;
                }
                jSONObject4.put(optString2, a10);
            }
        }
        jSONObject3.put("topics", jSONObject4);
        JSONObject jSONObject5 = new JSONObject();
        if (jSONObject.has("customPreferences")) {
            JSONArray jSONArray2 = jSONObject.getJSONArray("customPreferences");
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                JSONObject jSONObject6 = jSONArray2.getJSONObject(i11);
                String string = jSONObject6.getString(TtmlNode.ATTR_ID);
                JSONArray jSONArray3 = jSONObject6.getJSONArray("customPreferenceOptions");
                JSONObject jSONObject7 = new JSONObject();
                for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                    String string2 = jSONArray3.getJSONObject(i12).getString(TtmlNode.ATTR_ID);
                    int b10 = b(string2, optString, string);
                    if (b10 == -1) {
                        b10 = 0;
                    }
                    jSONObject7.put(string2, b10);
                }
                jSONObject5.put(string, jSONObject7);
            }
        }
        jSONObject3.put("custom_preferences", jSONObject5);
        jSONObject2.put(optString, jSONObject3);
    }

    public JSONArray n(@NonNull String str) {
        String string = this.f10987a.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i10 = 0; i10 < jSONObject.length(); i10++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i10).toString());
                if (str.equals(jSONObject2.optString("customPreferenceId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching CP options data by purposeCPId  :" + e10.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Options by Purpose and CustomPrefId :" + jSONArray);
        return jSONArray;
    }

    public final void o(@NonNull String str, @NonNull String str2) {
        JSONObject jSONObject = new JSONObject(str2);
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has("topics") && !a.d(jSONObject2.getJSONObject("topics"))) {
                JSONArray names = jSONObject2.getJSONObject("topics").names();
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    t(string.trim() + str.trim(), string, false);
                }
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("custom_preferences");
            if (!a.d(jSONObject3)) {
                for (int i11 = 0; i11 < jSONObject3.length(); i11++) {
                    String string2 = jSONObject3.names().getString(i11);
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(string2);
                    for (int i12 = 0; i12 < jSONObject4.length(); i12++) {
                        String string3 = jSONObject4.names().getString(i12);
                        g(string2, string3.trim() + str.trim() + string2.trim(), false, string3);
                    }
                }
            }
        }
    }

    public void p(@NonNull String str, @NonNull String str2, boolean z10) {
        try {
            if (this.f10992f.has(str)) {
                JSONObject optJSONObject = this.f10992f.optJSONObject(str);
                x.z(z10, optJSONObject, "OPT_IN", "OPT_OUT", str2, optJSONObject.optString(TtmlNode.ATTR_ID));
            }
            OTLogger.a(3, "UCPurposesDataHandler", "Updated topic object : " + this.f10992f.optJSONObject(str));
            x.r(this.f10987a, this.f10990d, this.f10992f, this.f10991e);
            r(this.f10992f);
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e10.getMessage());
        }
    }

    public final void q(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i10) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
        String optString = jSONObject2.optString(TtmlNode.ATTR_ID);
        if (jSONObject2.has("topics")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("topics");
            if (jSONObject3.has("options")) {
                JSONArray jSONArray2 = jSONObject3.getJSONArray("options");
                for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                    JSONObject jSONObject4 = new JSONObject();
                    JSONObject jSONObject5 = jSONArray2.getJSONObject(i11);
                    this.f10988b.b(jSONObject4, jSONObject5, TtmlNode.ATTR_ID);
                    this.f10988b.b(jSONObject4, jSONObject5, AppMeasurementSdk.ConditionalUserProperty.NAME);
                    this.f10988b.b(jSONObject4, jSONObject5, "integrationKey");
                    jSONObject4.put("purposeId", optString);
                    jSONObject4.put("purposeTopicId", jSONObject5.optString(TtmlNode.ATTR_ID) + optString);
                    JSONObject jSONObject6 = this.f10992f;
                    m(jSONObject4, jSONObject6, jSONObject5.optString(TtmlNode.ATTR_ID) + optString);
                    jSONObject.put(jSONObject5.optString(TtmlNode.ATTR_ID) + optString, jSONObject4);
                }
                this.f10987a.a().edit().putString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", String.valueOf(jSONObject)).apply();
            }
        }
    }

    public void r(@NonNull JSONObject jSONObject) {
        SharedPreferences.Editor edit;
        String valueOf;
        String str;
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            JSONObject optJSONObject = jSONObject.optJSONObject(keys.next());
            if (optJSONObject != null) {
                try {
                    optJSONObject.put("transactionType", optJSONObject.optString("userConsentStatus"));
                } catch (JSONException e10) {
                    OTLogger.a(6, "UCPurposesDataHandler", "Error while updating previous selection to latest selection :" + e10.getMessage());
                }
            }
        }
        if (jSONObject.equals(this.f10990d)) {
            edit = this.f10987a.a().edit();
            valueOf = String.valueOf(this.f10990d);
            str = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA";
        } else if (jSONObject.equals(this.f10992f)) {
            edit = this.f10987a.a().edit();
            valueOf = String.valueOf(this.f10992f);
            str = "OT_UC_PURPOSES_TOPIC_SERVER_DATA";
        } else if (jSONObject.equals(this.f10991e)) {
            edit = this.f10987a.a().edit();
            valueOf = String.valueOf(this.f10991e);
            str = "OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA";
        } else {
            return;
        }
        edit.putString(str, valueOf).apply();
    }

    public JSONArray s(@NonNull String str) {
        String string = this.f10987a.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject(string);
            for (int i10 = 0; i10 < jSONObject.length(); i10++) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(jSONObject.names().get(i10).toString());
                if (str.equals(jSONObject2.optString("purposeId"))) {
                    jSONArray.put(jSONObject2);
                }
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in fetching topics data by purpose :" + e10.getMessage());
        }
        OTLogger.a(3, "UCPurposesDataHandler", "Topics by PurposeId :" + jSONArray);
        return jSONArray;
    }

    public void t(@NonNull String str, @NonNull String str2, boolean z10) {
        try {
            if (this.f10992f.has(str)) {
                JSONObject optJSONObject = this.f10992f.optJSONObject(str);
                x.z(z10, optJSONObject, "OPT_IN", "OPT_OUT", str2, optJSONObject.optString(TtmlNode.ATTR_ID));
                OTLogger.a(3, "UCPurposesDataHandler", "Updated topic id: " + str2 + " with status: " + z10);
                return;
            }
            OTLogger.a(5, "UCPurposesDataHandler", "Invalid id passed to update topics");
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPurposesDataHandler", "Error in updating consent for topics :" + e10.getMessage());
        }
    }

    public int u(@NonNull String str) {
        int a10 = x.a(this.f10990d, str);
        OTLogger.a(4, "UCPurposesDataHandler", "UCP: Consent Status for Purpose id " + str + " : " + a10);
        return a10;
    }
}
