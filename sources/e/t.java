package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import h.d;
import h.e;
import h.f;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class t {

    /* renamed from: a  reason: collision with root package name */
    public Context f11030a;

    public t(@NonNull Context context) {
        this.f11030a = context;
    }

    @NonNull
    public static JSONArray h(@NonNull JSONArray jSONArray, int i10) {
        jSONArray.remove(i10);
        return jSONArray;
    }

    public static void l(@NonNull d dVar, @NonNull JSONObject jSONObject) {
        if (c.o(dVar.a().getString("OT_IAB_DEFAULT_AVL", ""))) {
            dVar.a().edit().putString("OT_IAB_DEFAULT_AVL", jSONObject.toString()).apply();
        }
    }

    public static void o(@NonNull String str, @NonNull JSONObject jSONObject) {
        OTLogger.a(4, "IABHelper", str);
        JSONArray names = jSONObject.names();
        if (names != null) {
            for (int i10 = 0; i10 < names.length(); i10++) {
                try {
                    String string = names.getString(i10);
                    OTLogger.a(4, "IABHelper", string + ": " + jSONObject.getString(string));
                } catch (JSONException e10) {
                    OTLogger.a(5, "IABHelper", "error while logging IAB encoder details : " + e10.getMessage());
                }
            }
        }
    }

    public static void p(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str2);
        if (jSONObject2.has(str3)) {
            JSONArray jSONArray = jSONObject2.getJSONArray(str3);
            if (c.b(jSONArray, Integer.parseInt(str)) == -1) {
                jSONArray.put(str);
                jSONObject2.put(str3, jSONArray);
                jSONObject.put(str2, jSONObject2);
            }
        }
    }

    @NonNull
    public static String r(@NonNull String str) {
        try {
            return str.contains("_") ? str.split("_")[1] : "";
        } catch (Exception e10) {
            OTLogger.a(6, "IABHelper", "error while getting the iab group id " + e10.getMessage());
            return "";
        }
    }

    @NonNull
    public static String w(@NonNull JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        String str = "en";
        if (!jSONObject.has("Language") || jSONObject.isNull("Language")) {
            return str;
        }
        try {
            jSONObject2 = jSONObject.getJSONObject("Language");
        } catch (JSONException e10) {
            OTLogger.a(6, "IABHelper", "Error while getting lang, err" + e10.toString());
        }
        if (!c.o(jSONObject2.optString("Culture"))) {
            str = jSONObject2.optString("Culture");
        }
        if (str.length() <= 2 || !str.contains("-")) {
            return str;
        }
        return str.split("-")[0].toLowerCase(Locale.ENGLISH);
    }

    @NonNull
    public static JSONObject x(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (!jSONObject.has("publisher")) {
            return jSONObject2;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("publisher");
        return jSONObject3.has("restrictions") ? jSONObject3.getJSONObject("restrictions") : jSONObject2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x008a A[Catch:{ JSONException -> 0x0099 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0095  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int a(@androidx.annotation.NonNull java.lang.String r7, @androidx.annotation.NonNull java.lang.String r8, @androidx.annotation.NonNull java.lang.String r9, @androidx.annotation.NonNull h.d r10, boolean r11) {
        /*
            r6 = this;
            java.lang.String r0 = "IABHelper"
            android.content.SharedPreferences r10 = r10.a()
            java.lang.String r1 = "OTT_IAB_CONSENTABLE_PURPOSES"
            java.lang.String r2 = ""
            java.lang.String r10 = r10.getString(r1, r2)
            android.content.Context r1 = r6.f11030a
            h.d r3 = new h.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r1, r4)
            android.content.SharedPreferences r1 = r3.a()
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r1 = r1.getString(r3, r2)
            boolean r2 = b.c.o(r1)
            if (r2 != 0) goto L_0x0049
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x002d }
            r2.<init>(r1)     // Catch:{ JSONException -> 0x002d }
            goto L_0x004e
        L_0x002d:
            r1 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error while returning culture domain data, err: "
            r2.append(r3)
            java.lang.String r1 = r1.getMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r2 = 6
            java.lang.String r3 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r1)
        L_0x0049:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L_0x004e:
            r1 = 0
            r3 = 3
            f.d r4 = new f.d     // Catch:{ JSONException -> 0x005c }
            android.content.Context r5 = r6.f11030a     // Catch:{ JSONException -> 0x005c }
            r4.<init>(r5)     // Catch:{ JSONException -> 0x005c }
            boolean r1 = r4.c(r2)     // Catch:{ JSONException -> 0x005c }
            goto L_0x0075
        L_0x005c:
            r2 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "error on checking reconsent for IAB status, "
            r4.append(r5)
            java.lang.String r2 = r2.toString()
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r2)
        L_0x0075:
            java.lang.String r2 = "active"
            boolean r9 = r2.equalsIgnoreCase(r9)
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0099 }
            r2.<init>(r10)     // Catch:{ JSONException -> 0x0099 }
            org.json.JSONObject r10 = r2.getJSONObject(r8)     // Catch:{ JSONException -> 0x0099 }
            boolean r10 = r10.has(r7)     // Catch:{ JSONException -> 0x0099 }
            if (r10 == 0) goto L_0x0095
            if (r1 != 0) goto L_0x00b2
            org.json.JSONObject r8 = r2.getJSONObject(r8)     // Catch:{ JSONException -> 0x0099 }
            int r9 = r8.getInt(r7)     // Catch:{ JSONException -> 0x0099 }
            goto L_0x00b2
        L_0x0095:
            if (r11 != 0) goto L_0x00b2
            r9 = -1
            goto L_0x00b2
        L_0x0099:
            r7 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "unable to get iab consent status"
            r8.append(r10)
            java.lang.String r7 = r7.toString()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r0, r7)
        L_0x00b2:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.a(java.lang.String, java.lang.String, java.lang.String, h.d, boolean):int");
    }

    public String b() {
        f fVar;
        String str;
        Context context = this.f11030a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
        if (!c.o(string)) {
            str = "Saved IAB Active Vendor List : " + string;
        } else {
            str = "Vendor List is empty";
        }
        OTLogger.a(3, "IABHelper", str);
        return string;
    }

    @NonNull
    public final String c(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull Map<String, String> map) {
        JSONObject vendorsByPurpose = !map.isEmpty() ? oTPublishersHeadlessSDK.getOtVendorUtils().getVendorsByPurpose(map, oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB)) : oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        return vendorsByPurpose != null ? String.valueOf(vendorsByPurpose.length()) : "";
    }

    @NonNull
    public String d(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        boolean z10;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            if (jSONObject.optString("Type").equalsIgnoreCase("IAB2_STACK") || jSONObject.optString("Type").equalsIgnoreCase("IAB2V2_STACK")) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (jSONObject.getBoolean("IsIabPurpose")) {
                    hashMap.put(jSONObject.optString("CustomGroupId"), jSONObject.optString("Type", ""));
                }
            }
            if (jSONObject.has("SubGroups")) {
                JSONArray jSONArray = jSONObject.getJSONArray("SubGroups");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    if (jSONObject3.getBoolean("IsIabPurpose")) {
                        hashMap.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                        hashMap2.put(jSONObject3.getString("CustomGroupId"), jSONObject3.getString("Type"));
                    }
                }
            }
            if (!hashMap2.isEmpty()) {
                for (Map.Entry entry : hashMap2.entrySet()) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put((String) entry.getKey(), (String) entry.getValue());
                    jSONObject2.put((String) entry.getKey(), c(oTPublishersHeadlessSDK, hashMap3));
                }
            }
            return c(oTPublishersHeadlessSDK, hashMap);
        } catch (JSONException e10) {
            OTLogger.a(6, "IABHelper", "error in parsing vendor list link on setCategoriesForVendorList, returning empty string." + e10.getMessage());
            return "";
        }
    }

    @NonNull
    public Date e(@NonNull d dVar) {
        Date f10 = c.f((Date) null);
        SharedPreferences.Editor edit = dVar.a().edit();
        edit.putString("OT_IAB_TCStr_LastUpdated", f10.toString());
        edit.putLong("OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS", f10.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string updating date timestamp = " + f10.getTime());
        return f10;
    }

    @NonNull
    public Date f(@NonNull d dVar, @Nullable Date date) {
        SharedPreferences.Editor edit = dVar.a().edit();
        edit.putString("OT_IAB_TCStr_Created", date.toString());
        edit.putLong("OT_IAB_TC_STR_CREATED_IN_MILLISECONDS", date.getTime()).apply();
        OTLogger.a(3, "IABHelper", "Tc string Created date timestamp = " + date.getTime());
        return date;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x00a2 A[Catch:{ Exception -> 0x0104 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0149  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONArray g(@androidx.annotation.NonNull java.lang.String r13) {
        /*
            r12 = this;
            java.lang.String r0 = "IABHelper"
            org.json.JSONArray r1 = new org.json.JSONArray
            r1.<init>()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            android.content.Context r3 = r12.f11030a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r4.append(r5)
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r6 = 0
            android.content.SharedPreferences r4 = r3.getSharedPreferences(r4, r6)
            h.d r7 = new h.d
            r7.<init>(r3, r5, r6)
            android.content.SharedPreferences r5 = r7.a()
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r5 = r5.getString(r8, r7)
            boolean r5 = e.x.v(r5, r6)
            java.lang.String r7 = ""
            r8 = 1
            if (r5 == 0) goto L_0x0051
            java.lang.String r5 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r5 = r4.getString(r5, r7)
            h.f r9 = new h.f
            r9.<init>(r3, r4, r5)
            r3 = 1
            goto L_0x0053
        L_0x0051:
            r9 = 0
            r3 = 0
        L_0x0053:
            if (r3 == 0) goto L_0x0056
            r4 = r9
        L_0x0056:
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r3 = r4.getString(r3, r7)
            boolean r4 = b.c.o(r3)
            r5 = 6
            if (r4 != 0) goto L_0x0084
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0069 }
            r4.<init>(r3)     // Catch:{ JSONException -> 0x0069 }
            goto L_0x0089
        L_0x0069:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "error while returning culture domain data, err: "
            r4.append(r7)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            java.lang.String r4 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r4, r3)
        L_0x0084:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
        L_0x0089:
            e.a r3 = new e.a     // Catch:{ Exception -> 0x0104 }
            r3.<init>()     // Catch:{ Exception -> 0x0104 }
            boolean r3 = r3.g(r4)     // Catch:{ Exception -> 0x0104 }
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0104 }
            java.lang.String r7 = r12.b()     // Catch:{ Exception -> 0x0104 }
            r4.<init>(r7)     // Catch:{ Exception -> 0x0104 }
            r7 = 0
        L_0x009c:
            int r9 = r4.length()     // Catch:{ Exception -> 0x0104 }
            if (r7 >= r9) goto L_0x011d
            org.json.JSONArray r9 = r4.names()     // Catch:{ Exception -> 0x0104 }
            java.lang.Object r9 = r9.get(r7)     // Catch:{ Exception -> 0x0104 }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x0104 }
            org.json.JSONObject r10 = r4.getJSONObject(r9)     // Catch:{ Exception -> 0x0104 }
            boolean r11 = b.c.o(r13)     // Catch:{ Exception -> 0x0104 }
            if (r11 == 0) goto L_0x00c6
            java.lang.String r11 = "consent"
            int r10 = r10.getInt(r11)     // Catch:{ Exception -> 0x0104 }
            if (r10 != r8) goto L_0x0101
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ Exception -> 0x0104 }
            r10 = r1
            goto L_0x00fe
        L_0x00c6:
            java.lang.String r11 = "legIntStatus"
            int r11 = r10.getInt(r11)     // Catch:{ Exception -> 0x0104 }
            if (r11 == r8) goto L_0x00f9
            java.lang.String r11 = "purposes"
            org.json.JSONArray r11 = r10.getJSONArray(r11)     // Catch:{ Exception -> 0x0104 }
            int r11 = r11.length()     // Catch:{ Exception -> 0x0104 }
            if (r11 != 0) goto L_0x00f6
            java.lang.String r11 = "legIntPurposes"
            org.json.JSONArray r11 = r10.getJSONArray(r11)     // Catch:{ Exception -> 0x0104 }
            int r11 = r11.length()     // Catch:{ Exception -> 0x0104 }
            if (r11 != 0) goto L_0x00f6
            java.lang.String r11 = "specialPurposes"
            org.json.JSONArray r10 = r10.getJSONArray(r11)     // Catch:{ Exception -> 0x0104 }
            int r10 = r10.length()     // Catch:{ Exception -> 0x0104 }
            if (r10 <= 0) goto L_0x00f6
            if (r3 == 0) goto L_0x00f6
            r10 = 1
            goto L_0x00f7
        L_0x00f6:
            r10 = 0
        L_0x00f7:
            if (r10 == 0) goto L_0x0101
        L_0x00f9:
            int r9 = java.lang.Integer.parseInt(r9)     // Catch:{ Exception -> 0x0104 }
            r10 = r2
        L_0x00fe:
            r10.put(r9)     // Catch:{ Exception -> 0x0104 }
        L_0x0101:
            int r7 = r7 + 1
            goto L_0x009c
        L_0x0104:
            r3 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r6 = "error in getting vendor ids : "
            r4.append(r6)
            java.lang.String r3 = r3.getMessage()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r0, r3)
        L_0x011d:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "vendor consent "
            r3.append(r4)
            java.lang.String r4 = r1.toString()
            r3.append(r4)
            java.lang.String r4 = "vendor legInt "
            r3.append(r4)
            java.lang.String r4 = r2.toString()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r4 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r0, r3)
            boolean r13 = b.c.o(r13)
            if (r13 == 0) goto L_0x0149
            goto L_0x014a
        L_0x0149:
            r1 = r2
        L_0x014a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.g(java.lang.String):org.json.JSONArray");
    }

    public JSONArray i(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < jSONObject.length()) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i10).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i10).toString()));
                }
                i10++;
            } catch (Exception e10) {
                OTLogger.a(6, "IABHelper", "error in getting purpose ids : " + e10.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "purposes consent " + jSONArray.toString());
        return jSONArray;
    }

    public JSONObject j(@NonNull Context context) {
        String str;
        boolean z10;
        f fVar;
        Context context2 = context;
        try {
            d dVar = new d(context2, "OTT_DEFAULT_USER");
            int i10 = dVar.a().getInt("OT_IAB_TCFPOLICY_VERSION", 0);
            int i11 = dVar.a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
            int i12 = dVar.a().getInt("OT_IAB_PURPOSEONETREATMENT", 1);
            Date e10 = e(dVar);
            Date f10 = f(dVar, e10);
            JSONObject jSONObject = new JSONObject(dVar.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", ""));
            e eVar = new e(context2);
            String str2 = "IABHelper";
            try {
                JSONObject o10 = eVar.o();
                if (i11 == 0) {
                    a.c(context2, dVar, o10);
                    i11 = dVar.a().getInt("OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION", 0);
                }
                JSONObject l10 = eVar.l();
                String w10 = w(l10);
                JSONObject x10 = x(l10);
                boolean B = eVar.B();
                JSONObject jSONObject2 = x10;
                String c10 = c.c(B);
                boolean z11 = B;
                JSONObject jSONObject3 = new JSONObject();
                String str3 = "OTT_DEFAULT_USER";
                String str4 = "UseNonStandardStacks";
                jSONObject3.put("Version", 2);
                jSONObject3.put("Created", f10);
                jSONObject3.put("LastUpdated", e10);
                jSONObject3.put("CmpId", Integer.parseInt(o10.getJSONObject(c10).getString("cmpId")));
                jSONObject3.put("CmpVersion", Integer.parseInt(o10.getJSONObject(c10).getString("cmpVersion")));
                jSONObject3.put("ConsentScreen", Integer.parseInt(o10.getJSONObject(c10).getString("consentScreen")));
                jSONObject3.put("ConsentLanguage", w10);
                jSONObject3.put("PublisherCC", l10.optString("PublisherCC"));
                jSONObject3.put("VendorListVersion", i11);
                jSONObject3.put("TcfPolicyVersion", i10);
                jSONObject3.put("PurposesConsent", i(jSONObject.getJSONObject("purposes")));
                jSONObject3.put("PurposesLITransparency", s(jSONObject.getJSONObject("purposeLegitimateInterests")));
                jSONObject3.put("SpecialFeatureOptins", u(jSONObject.getJSONObject("special_feature_opt_ins")));
                jSONObject3.put("VendorConsents", g(""));
                jSONObject3.put("VendorLegitimateInterest", g("legInt"));
                jSONObject3.put("OOBVendorsAllowed", new JSONArray());
                jSONObject3.put("DisclosedVendors", new JSONArray());
                jSONObject3.put("AllowedVendors", new JSONArray());
                jSONObject3.put("NumCustomPurposes", 0);
                jSONObject3.put("CustomPurposesConsent", new JSONArray());
                jSONObject3.put("CustomPurposesLITransparency", new JSONArray());
                jSONObject3.put("PurposeOneTreatment", i12);
                jSONObject3.put("IsServiceSpecific", 1);
                String str5 = str4;
                jSONObject3.put(str5, l10.optBoolean(str5) ? 1 : 0);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("com.onetrust.otpublishers.headless.preference");
                String str6 = str3;
                sb2.append(str6);
                Context context3 = context;
                JSONObject jSONObject4 = jSONObject2;
                SharedPreferences sharedPreferences = context3.getSharedPreferences(sb2.toString(), 0);
                if (x.v(new d(context3, str6, false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
                    fVar = new f(context3, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z10 = true;
                } else {
                    fVar = null;
                    z10 = false;
                }
                if (z10) {
                    sharedPreferences = fVar;
                }
                jSONObject3.put("gdprApplies", sharedPreferences.getBoolean("IS_IAB2_TEMPLATE", false) ? 1 : 0);
                str = str2;
                try {
                    OTLogger.a(4, str, "PublisherRestrictions = " + jSONObject4);
                    jSONObject3.put("PublisherRestrictions", jSONObject4);
                    int v10 = v(b());
                    OTLogger.a(4, str, "maxVendorIDFromVendorList = " + v10);
                    jSONObject3.put("maxVendorIDFromVendorList", v10);
                    o("IAB Encoder Input : ", jSONObject3);
                    String f11 = a0.b(z11).f(jSONObject3, context3);
                    OTLogger.a(4, str, "IAB Encoded String : " + f11);
                    o("IAB Encoded Output : ", a0.b(z11).h(context3));
                    return null;
                } catch (Exception e11) {
                    e = e11;
                    OTLogger.a(6, str, "error while constructing IAB encoder input " + e.getMessage());
                    return null;
                }
            } catch (Exception e12) {
                e = e12;
                str = str2;
                OTLogger.a(6, str, "error while constructing IAB encoder input " + e.getMessage());
                return null;
            }
        } catch (Exception e13) {
            e = e13;
            str = "IABHelper";
            OTLogger.a(6, str, "error while constructing IAB encoder input " + e.getMessage());
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00f8 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0104 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0116 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x011d A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0165 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0250 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0286 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0288 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x0292 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0295 A[Catch:{ Exception -> 0x02e5 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02d6 A[Catch:{ Exception -> 0x02e5 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void k(@androidx.annotation.NonNull android.content.Context r25, @androidx.annotation.NonNull java.lang.String r26) {
        /*
            r24 = this;
            r1 = r25
            java.lang.String r2 = " "
            java.lang.String r3 = "LegIntSettings"
            java.lang.String r4 = ""
            r5 = 3
            java.lang.String r6 = "IABHelper"
            java.lang.String r0 = "parsing vendor list"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r0)
            h.d r14 = new h.d
            java.lang.String r0 = "OTT_DEFAULT_USER"
            r14.<init>(r1, r0)
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ Exception -> 0x02e5 }
            r7 = r26
            r13.<init>(r7)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r7 = "tcfPolicyVersion"
            r12 = 1
            int r11 = r13.optInt(r7, r12)     // Catch:{ Exception -> 0x02e5 }
            h.e r7 = new h.e     // Catch:{ Exception -> 0x02e5 }
            r7.<init>((android.content.Context) r1)     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r8 = r7.o()     // Catch:{ Exception -> 0x02e5 }
            e.a.c(r1, r14, r8)     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ Exception -> 0x02e5 }
            r8.<init>()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r9 = "vendors"
            org.json.JSONObject r9 = r13.getJSONObject(r9)     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences r10 = r14.a()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r12 = "OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION"
            r5 = 0
            int r10 = r10.getInt(r12, r5)     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x02e5 }
            r12.<init>()     // Catch:{ Exception -> 0x02e5 }
            boolean r7 = r7.B()     // Catch:{ Exception -> 0x02e5 }
            if (r7 == 0) goto L_0x0055
            java.lang.String r7 = "iab2V2GVLVersion"
            goto L_0x0057
        L_0x0055:
            java.lang.String r7 = "iab2GVLVersion"
        L_0x0057:
            int r15 = r9.length()     // Catch:{ Exception -> 0x02e5 }
            if (r5 >= r15) goto L_0x00a4
            org.json.JSONArray r15 = r9.names()     // Catch:{ Exception -> 0x02e5 }
            java.lang.Object r15 = r15.get(r5)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r15 = r15.toString()     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r15 = r9.getJSONObject(r15)     // Catch:{ Exception -> 0x02e5 }
            r17 = r8
            java.lang.String r8 = "0"
            java.lang.String r8 = r15.optString(r7, r8)     // Catch:{ Exception -> 0x02e5 }
            int r8 = java.lang.Integer.parseInt(r8)     // Catch:{ Exception -> 0x02e5 }
            if (r8 > r10) goto L_0x007d
            r8 = 1
            goto L_0x007e
        L_0x007d:
            r8 = 0
        L_0x007e:
            if (r8 == 0) goto L_0x009f
            org.json.JSONArray r8 = r9.names()     // Catch:{ Exception -> 0x02e5 }
            java.lang.Object r8 = r8.get(r5)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r8 = r8.toString()     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONArray r15 = r9.names()     // Catch:{ Exception -> 0x02e5 }
            java.lang.Object r15 = r15.get(r5)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r15 = r15.toString()     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r15 = r9.getJSONObject(r15)     // Catch:{ Exception -> 0x02e5 }
            r12.put(r8, r15)     // Catch:{ Exception -> 0x02e5 }
        L_0x009f:
            int r5 = r5 + 1
            r8 = r17
            goto L_0x0057
        L_0x00a4:
            r17 = r8
            android.content.SharedPreferences r5 = r14.a()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r7 = "OT_IAB_ACTIVE_VENDORLIST"
            java.lang.String r5 = r5.getString(r7, r4)     // Catch:{ Exception -> 0x02e5 }
            h.d r7 = new h.d     // Catch:{ Exception -> 0x02e5 }
            r7.<init>(r1, r0)     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences r0 = r7.a()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r7 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r0.getString(r7, r4)     // Catch:{ Exception -> 0x02e5 }
            boolean r7 = b.c.o(r0)     // Catch:{ Exception -> 0x02e5 }
            if (r7 != 0) goto L_0x00e7
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00cb }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x00cb }
            goto L_0x00ec
        L_0x00cb:
            r0 = move-exception
            java.lang.String r7 = "OneTrust"
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02e5 }
            r8.<init>()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r9 = "error while returning culture domain data, err: "
            r8.append(r9)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x02e5 }
            r8.append(r0)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r0 = r8.toString()     // Catch:{ Exception -> 0x02e5 }
            r8 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r7, r0)     // Catch:{ Exception -> 0x02e5 }
        L_0x00e7:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x02e5 }
            r7.<init>()     // Catch:{ Exception -> 0x02e5 }
        L_0x00ec:
            boolean r0 = r7.has(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r0 == 0) goto L_0x0104
            boolean r0 = r7.isNull(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r0 != 0) goto L_0x0104
            org.json.JSONObject r0 = r7.getJSONObject(r3)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "PAllowLI"
            boolean r0 = r0.getBoolean(r3)     // Catch:{ Exception -> 0x02e5 }
            r9 = r0
            goto L_0x0105
        L_0x0104:
            r9 = 0
        L_0x0105:
            boolean r0 = b.c.o(r5)     // Catch:{ Exception -> 0x02e5 }
            if (r0 != 0) goto L_0x011d
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = new com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK     // Catch:{ Exception -> 0x02e5 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x02e5 }
            boolean r0 = r0.shouldShowBanner()     // Catch:{ Exception -> 0x02e5 }
            if (r0 != 0) goto L_0x011d
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x02e5 }
            r0.<init>(r5)     // Catch:{ Exception -> 0x02e5 }
            r10 = r0
            goto L_0x0130
        L_0x011d:
            android.content.SharedPreferences r0 = r14.a()     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "OT_IAB_DEFAULT_AVL"
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r4)     // Catch:{ Exception -> 0x02e5 }
            r0.apply()     // Catch:{ Exception -> 0x02e5 }
            r10 = r17
        L_0x0130:
            java.lang.String r0 = "OverriddenVendors"
            org.json.JSONObject r0 = r7.getJSONObject(r0)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "VendorConsentModel"
            java.lang.String r3 = r7.optString(r3, r4)     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONObject r5 = x(r7)     // Catch:{ Exception -> 0x02e5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02e5 }
            r7.<init>()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r8 = "IAB TCF Active Vendor list : "
            r7.append(r8)     // Catch:{ Exception -> 0x02e5 }
            int r8 = r12.length()     // Catch:{ Exception -> 0x02e5 }
            r7.append(r8)     // Catch:{ Exception -> 0x02e5 }
            r7.append(r2)     // Catch:{ Exception -> 0x02e5 }
            r7.append(r12)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x02e5 }
            r8 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r6, r7)     // Catch:{ Exception -> 0x02e5 }
            int r7 = r5.length()     // Catch:{ Exception -> 0x02e5 }
            if (r7 <= 0) goto L_0x01e3
            java.lang.String r7 = "domain id contains publisher restriction."
            r15 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r6, r7)     // Catch:{ Exception -> 0x02e5 }
            org.json.JSONArray r7 = r5.names()     // Catch:{ Exception -> 0x02e5 }
            if (r7 == 0) goto L_0x01e3
            r15 = 0
        L_0x0172:
            int r8 = r7.length()     // Catch:{ Exception -> 0x02e5 }
            if (r15 >= r8) goto L_0x01e3
            java.lang.String r8 = r7.getString(r15)     // Catch:{ Exception -> 0x02e5 }
            r18 = r7
            org.json.JSONObject r7 = r5.getJSONObject(r8)     // Catch:{ Exception -> 0x02e5 }
            int r19 = r7.length()     // Catch:{ Exception -> 0x02e5 }
            if (r19 != 0) goto L_0x0191
            r23 = r4
            r19 = r5
        L_0x018c:
            r20 = r11
            r21 = r13
            goto L_0x01d6
        L_0x0191:
            r19 = r5
            org.json.JSONArray r5 = r7.names()     // Catch:{ Exception -> 0x02e5 }
            if (r5 != 0) goto L_0x019c
            r23 = r4
            goto L_0x018c
        L_0x019c:
            r20 = r11
            r21 = r13
            r11 = 0
        L_0x01a1:
            int r13 = r5.length()     // Catch:{ Exception -> 0x02e5 }
            if (r11 >= r13) goto L_0x01d4
            java.lang.String r13 = r5.getString(r11)     // Catch:{ Exception -> 0x02e5 }
            r22 = r5
            int r5 = r7.getInt(r13)     // Catch:{ Exception -> 0x02e5 }
            r23 = r4
            if (r5 != 0) goto L_0x01b6
            goto L_0x01cd
        L_0x01b6:
            r4 = 1
            if (r5 != r4) goto L_0x01c5
            boolean r5 = r12.has(r13)     // Catch:{ Exception -> 0x02e5 }
            if (r5 == 0) goto L_0x01cd
            java.lang.String r5 = "purposes"
            p(r12, r8, r13, r5)     // Catch:{ Exception -> 0x02e5 }
            goto L_0x01cd
        L_0x01c5:
            r4 = 2
            if (r5 != r4) goto L_0x01cd
            java.lang.String r4 = "legIntPurposes"
            p(r12, r8, r13, r4)     // Catch:{ Exception -> 0x02e5 }
        L_0x01cd:
            int r11 = r11 + 1
            r5 = r22
            r4 = r23
            goto L_0x01a1
        L_0x01d4:
            r23 = r4
        L_0x01d6:
            int r15 = r15 + 1
            r7 = r18
            r5 = r19
            r11 = r20
            r13 = r21
            r4 = r23
            goto L_0x0172
        L_0x01e3:
            r23 = r4
            r20 = r11
            r21 = r13
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02e5 }
            r4.<init>()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r5 = "IAB TCF Active Vendor list,  applied publisher restriction : "
            r4.append(r5)     // Catch:{ Exception -> 0x02e5 }
            int r5 = r12.length()     // Catch:{ Exception -> 0x02e5 }
            r4.append(r5)     // Catch:{ Exception -> 0x02e5 }
            r4.append(r2)     // Catch:{ Exception -> 0x02e5 }
            r4.append(r12)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r2 = r4.toString()     // Catch:{ Exception -> 0x02e5 }
            r4 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r6, r2)     // Catch:{ Exception -> 0x02e5 }
            r7 = r24
            r8 = r14
            r2 = r20
            r11 = r12
            r4 = 1
            r12 = r0
            r5 = r21
            r13 = r3
            r7.m(r8, r9, r10, r11, r12, r13)     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences r0 = r14.a()     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "OT_IAB_GLOBAL_VENDORLIST"
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r5)     // Catch:{ Exception -> 0x02e5 }
            r0.apply()     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences r0 = r14.a()     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "OT_IAB_TCFPOLICY_VERSION"
            android.content.SharedPreferences$Editor r0 = r0.putInt(r3, r2)     // Catch:{ Exception -> 0x02e5 }
            r0.apply()     // Catch:{ Exception -> 0x02e5 }
            h.e r0 = new h.e     // Catch:{ Exception -> 0x02e5 }
            r0.<init>((h.d) r14)     // Catch:{ Exception -> 0x02e5 }
            e.u r2 = new e.u     // Catch:{ Exception -> 0x02e5 }
            r2.<init>(r1)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = r0.w()     // Catch:{ Exception -> 0x02e5 }
            boolean r3 = r2.g(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r3 == 0) goto L_0x0288
            h.e r3 = r2.f11033c     // Catch:{ Exception -> 0x02e5 }
            h.d r3 = r3.f11542a     // Catch:{ Exception -> 0x02e5 }
            android.content.SharedPreferences r3 = r3.a()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r5 = "OT_SYNC_GROUP_ID"
            r7 = r23
            java.lang.String r3 = r3.getString(r5, r7)     // Catch:{ Exception -> 0x02e5 }
            boolean r5 = b.c.o(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r5 == 0) goto L_0x0267
            r3 = r7
        L_0x0267:
            boolean r5 = b.c.o(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r5 == 0) goto L_0x026e
            goto L_0x0283
        L_0x026e:
            org.json.JSONObject r5 = r2.i()     // Catch:{ Exception -> 0x02e5 }
            boolean r8 = r5.has(r3)     // Catch:{ Exception -> 0x02e5 }
            if (r8 == 0) goto L_0x0283
            org.json.JSONObject r3 = r5.getJSONObject(r3)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r5 = "tcStringV2Decoded"
            boolean r3 = r3.has(r5)     // Catch:{ Exception -> 0x02e5 }
            goto L_0x0284
        L_0x0283:
            r3 = 0
        L_0x0284:
            if (r3 == 0) goto L_0x028a
            r12 = 1
            goto L_0x028b
        L_0x0288:
            r7 = r23
        L_0x028a:
            r12 = 0
        L_0x028b:
            int r3 = r0.s()     // Catch:{ Exception -> 0x02e5 }
            r5 = 6
            if (r3 != r5) goto L_0x0295
            r16 = 1
            goto L_0x0297
        L_0x0295:
            r16 = 0
        L_0x0297:
            boolean r3 = r0.i()     // Catch:{ Exception -> 0x02e5 }
            if (r12 == 0) goto L_0x029f
            if (r3 == 0) goto L_0x02a1
        L_0x029f:
            if (r16 == 0) goto L_0x02d9
        L_0x02a1:
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r25)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r3 = "IABTCF_VendorConsents"
            java.lang.String r3 = r1.getString(r3, r7)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r4 = "IABTCF_VendorLegitimateInterests"
            java.lang.String r1 = r1.getString(r4, r7)     // Catch:{ Exception -> 0x02e5 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x02e5 }
            r4.<init>()     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r5 = "Updating vendor array with status, vendorConsent = "
            r4.append(r5)     // Catch:{ Exception -> 0x02e5 }
            r4.append(r3)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r5 = " , vendorLegitimateConsent = "
            r4.append(r5)     // Catch:{ Exception -> 0x02e5 }
            r4.append(r1)     // Catch:{ Exception -> 0x02e5 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x02e5 }
            r5 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r4)     // Catch:{ Exception -> 0x02e5 }
            r2.c(r3, r1)     // Catch:{ Exception -> 0x02e5 }
            r2.b()     // Catch:{ Exception -> 0x02e5 }
            if (r16 == 0) goto L_0x02d9
            r0.c(r5)     // Catch:{ Exception -> 0x02e5 }
        L_0x02d9:
            org.json.JSONArray r1 = r0.u()     // Catch:{ Exception -> 0x02e5 }
            r2 = r24
            r2.n(r0, r1)     // Catch:{ Exception -> 0x02e3 }
            goto L_0x0301
        L_0x02e3:
            r0 = move-exception
            goto L_0x02e8
        L_0x02e5:
            r0 = move-exception
            r2 = r24
        L_0x02e8:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "error while parsing Global vendor list : "
            r1.append(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r6, r0)
        L_0x0301:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.k(android.content.Context, java.lang.String):void");
    }

    public final void m(@NonNull d dVar, boolean z10, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) {
        String str2;
        boolean z11;
        boolean z12;
        boolean z13;
        JSONObject jSONObject4 = jSONObject2;
        if (jSONObject3.length() > 0) {
            OTLogger.a(3, "IABHelper", "domain id contains overridden vendors");
            JSONArray names = jSONObject3.names();
            if (names != null) {
                for (int i10 = 0; i10 < names.length(); i10++) {
                    String string = names.getString(i10);
                    if (jSONObject4.has(string)) {
                        JSONObject jSONObject5 = jSONObject3.getJSONObject(string);
                        if (!jSONObject5.getBoolean(AppMeasurementSdk.ConditionalUserProperty.ACTIVE)) {
                            jSONObject4.remove(string);
                        } else {
                            JSONObject jSONObject6 = jSONObject4.getJSONObject(string);
                            if (!jSONObject5.has("disabledCP") || !jSONObject6.has("purposes")) {
                                z11 = false;
                            } else {
                                JSONArray jSONArray = jSONObject5.getJSONArray("disabledCP");
                                JSONArray jSONArray2 = jSONObject6.getJSONArray("purposes");
                                z11 = false;
                                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                    int b10 = c.b(jSONArray2, jSONArray.getInt(i11));
                                    if (b10 > -1) {
                                        jSONArray2 = h(jSONArray2, b10);
                                        z11 = true;
                                    }
                                }
                                if (z11) {
                                    jSONObject6.put("purposes", jSONArray2);
                                }
                            }
                            if (!jSONObject5.has("disabledLIP") || !jSONObject6.has("legIntPurposes")) {
                                z12 = false;
                            } else {
                                JSONArray jSONArray3 = jSONObject5.getJSONArray("disabledLIP");
                                JSONArray jSONArray4 = jSONObject6.getJSONArray("legIntPurposes");
                                z12 = false;
                                for (int i12 = 0; i12 < jSONArray3.length(); i12++) {
                                    int b11 = c.b(jSONArray4, jSONArray3.getInt(i12));
                                    if (b11 > -1) {
                                        jSONArray4 = h(jSONArray4, b11);
                                        z12 = true;
                                    }
                                }
                                if (z12) {
                                    jSONObject6.put("legIntPurposes", jSONArray4);
                                }
                            }
                            if (z11 || z12) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                jSONObject4.put(string, jSONObject6);
                            }
                        }
                    } else {
                        JSONObject jSONObject7 = jSONObject3;
                    }
                }
                JSONObject jSONObject8 = jSONObject3;
                q(jSONObject2, jSONObject, jSONObject3, str, z10);
            }
            OTLogger.a(4, "IABHelper", "IAB TCF Active Vendor list, applied overridden  vendors rules : " + jSONObject2.length() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject4);
            str2 = "IAB TCF Active Vendor list,  applied toggle state : " + jSONObject2.length() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject4;
        } else {
            JSONObject jSONObject9 = jSONObject3;
            OTLogger.a(3, "IABHelper", "domain id using global vendor list");
            q(jSONObject2, jSONObject, jSONObject3, str, z10);
            str2 = "IAB TCF Active Vendor list : " + jSONObject2.length() + StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + jSONObject2.toString();
        }
        OTLogger.a(4, "IABHelper", str2);
        dVar.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", jSONObject2.toString()).apply();
        l(dVar, jSONObject4);
    }

    @VisibleForTesting
    public void n(@NonNull e eVar, @NonNull JSONArray jSONArray) {
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(this.f11030a);
        JSONObject jSONObject = new JSONObject();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                jSONObject.put(jSONObject2.getString("CustomGroupId"), d(oTPublishersHeadlessSDK, jSONObject2, jSONObject));
            } catch (JSONException e10) {
                OTLogger.a(6, "IAB2V2Flow", "Error on parsing vendor count for categories : " + e10.getMessage());
            }
        }
        JSONObject vendorListUI = oTPublishersHeadlessSDK.getVendorListUI(OTVendorListMode.IAB);
        if (vendorListUI != null) {
            try {
                jSONObject.put("activeIabVendorsCount", String.valueOf(vendorListUI.length()));
            } catch (JSONException e11) {
                OTLogger.a(6, "IAB2V2Flow", "Error on setting active vendors count : " + e11.getMessage());
            }
        }
        OTLogger.a(3, "IAB2V2Flow", "Setting vendorCountForCategoryString = " + jSONObject);
        eVar.f11542a.a().edit().putString("OT_VENDOR_COUNT_FOR_CATEGORIES", jSONObject.toString()).apply();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x009c, code lost:
        if (r0.getJSONObject(r5).getJSONArray("legIntPurposes").length() > 0) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00dd, code lost:
        if (r0.getJSONObject(r5).getJSONArray("legIntPurposes").length() > 0) goto L_0x00df;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0126, code lost:
        if (r0.getJSONObject(r5).getJSONArray("legIntPurposes").length() > 0) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x016d, code lost:
        if (r0.getJSONObject(r5).getJSONArray("legIntPurposes").length() > 0) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x017e, code lost:
        if (r0.getJSONObject(r5).getJSONArray("legIntPurposes").length() > 0) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0181, code lost:
        r11 = -1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x018b  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0193  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(@androidx.annotation.NonNull org.json.JSONObject r17, @androidx.annotation.NonNull org.json.JSONObject r18, @androidx.annotation.NonNull org.json.JSONObject r19, @androidx.annotation.NonNull java.lang.String r20, boolean r21) {
        /*
            r16 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "saved vendors"
            r4.append(r5)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r5 = 4
            java.lang.String r6 = "IABHelper"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r7 = "overridden vendors"
            r4.append(r7)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r6, r4)
            r4 = 0
        L_0x0034:
            int r5 = r17.length()
            if (r4 >= r5) goto L_0x019e
            org.json.JSONArray r5 = r17.names()
            if (r5 != 0) goto L_0x0041
            return
        L_0x0041:
            java.lang.Object r5 = r5.get(r4)
            java.lang.String r5 = r5.toString()
            boolean r7 = r2.has(r5)
            java.lang.String r8 = "opt-out"
            java.lang.String r9 = "purposes"
            java.lang.String r10 = "legIntPurposes"
            java.lang.String r12 = "legIntStatus"
            java.lang.String r13 = "consent"
            r14 = -1
            if (r7 == 0) goto L_0x00fa
            r7 = 3
            java.lang.String r15 = "adding toggle status "
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r15)
            boolean r7 = r1.has(r5)
            java.lang.String r15 = "legInt"
            if (r7 != 0) goto L_0x009f
            boolean r7 = r3.equals(r8)
            org.json.JSONObject r11 = r2.getJSONObject(r5)
            boolean r11 = r11.getBoolean(r13)
            if (r11 == 0) goto L_0x0085
            org.json.JSONObject r11 = r0.getJSONObject(r5)
            org.json.JSONArray r11 = r11.getJSONArray(r9)
            int r11 = r11.length()
            if (r11 <= 0) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r7 = -1
        L_0x0086:
            org.json.JSONObject r11 = r2.getJSONObject(r5)
            boolean r11 = r11.getBoolean(r15)
            if (r11 == 0) goto L_0x00e1
            org.json.JSONObject r11 = r0.getJSONObject(r5)
            org.json.JSONArray r11 = r11.getJSONArray(r10)
            int r11 = r11.length()
            if (r11 <= 0) goto L_0x00e1
            goto L_0x00df
        L_0x009f:
            org.json.JSONObject r7 = r2.getJSONObject(r5)
            boolean r7 = r7.getBoolean(r13)
            if (r7 == 0) goto L_0x00b2
            org.json.JSONObject r7 = r1.getJSONObject(r5)
            int r7 = r7.getInt(r13)
            goto L_0x00b3
        L_0x00b2:
            r7 = -1
        L_0x00b3:
            org.json.JSONObject r11 = r2.getJSONObject(r5)
            boolean r11 = r11.getBoolean(r15)
            if (r11 == 0) goto L_0x00e1
            org.json.JSONObject r11 = r1.getJSONObject(r5)
            int r11 = r11.getInt(r12)
            if (r14 != r11) goto L_0x00e2
            org.json.JSONObject r11 = r2.getJSONObject(r5)
            boolean r11 = r11.getBoolean(r15)
            if (r11 == 0) goto L_0x00e1
            org.json.JSONObject r11 = r0.getJSONObject(r5)
            org.json.JSONArray r11 = r11.getJSONArray(r10)
            int r11 = r11.length()
            if (r11 <= 0) goto L_0x00e1
        L_0x00df:
            r11 = 1
            goto L_0x00e2
        L_0x00e1:
            r11 = -1
        L_0x00e2:
            org.json.JSONObject r15 = r0.getJSONObject(r5)
            r15.put(r13, r7)
            if (r21 == 0) goto L_0x00f3
            org.json.JSONObject r7 = r0.getJSONObject(r5)
            r7.put(r12, r11)
            goto L_0x00fa
        L_0x00f3:
            org.json.JSONObject r7 = r0.getJSONObject(r5)
            r7.put(r12, r14)
        L_0x00fa:
            boolean r7 = r2.has(r5)
            if (r7 != 0) goto L_0x019a
            boolean r7 = r3.equals(r8)
            boolean r8 = r1.has(r5)
            if (r8 != 0) goto L_0x012a
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            org.json.JSONArray r8 = r8.getJSONArray(r9)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0119
            goto L_0x011a
        L_0x0119:
            r7 = -1
        L_0x011a:
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            org.json.JSONArray r8 = r8.getJSONArray(r10)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0181
        L_0x0128:
            r11 = 1
            goto L_0x0182
        L_0x012a:
            org.json.JSONObject r8 = r1.getJSONObject(r5)
            boolean r8 = r8.has(r13)
            if (r8 == 0) goto L_0x013d
            org.json.JSONObject r7 = r1.getJSONObject(r5)
            int r7 = r7.getInt(r13)
            goto L_0x014d
        L_0x013d:
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            org.json.JSONArray r8 = r8.getJSONArray(r9)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x014c
            goto L_0x014d
        L_0x014c:
            r7 = -1
        L_0x014d:
            org.json.JSONObject r8 = r1.getJSONObject(r5)
            boolean r8 = r8.has(r12)
            if (r8 == 0) goto L_0x0172
            org.json.JSONObject r8 = r1.getJSONObject(r5)
            int r8 = r8.getInt(r12)
            if (r14 != r8) goto L_0x0170
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            org.json.JSONArray r8 = r8.getJSONArray(r10)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0181
            goto L_0x0180
        L_0x0170:
            r11 = r8
            goto L_0x0182
        L_0x0172:
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            org.json.JSONArray r8 = r8.getJSONArray(r10)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0181
        L_0x0180:
            goto L_0x0128
        L_0x0181:
            r11 = -1
        L_0x0182:
            org.json.JSONObject r8 = r0.getJSONObject(r5)
            r8.put(r13, r7)
            if (r21 == 0) goto L_0x0193
            org.json.JSONObject r5 = r0.getJSONObject(r5)
            r5.put(r12, r11)
            goto L_0x019a
        L_0x0193:
            org.json.JSONObject r5 = r0.getJSONObject(r5)
            r5.put(r12, r14)
        L_0x019a:
            int r4 = r4 + 1
            goto L_0x0034
        L_0x019e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.t.q(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, java.lang.String, boolean):void");
    }

    public JSONArray s(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < jSONObject.length()) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i10).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i10).toString()));
                }
                i10++;
            } catch (Exception e10) {
                OTLogger.a(6, "IABHelper", "error in getting legInt ids : " + e10.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "legInt consent " + jSONArray.toString());
        return jSONArray;
    }

    @Nullable
    public String t(@NonNull String str) {
        f fVar;
        Context context = this.f11030a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OT_IAB_PURPOSE_TYPES", ""));
            if (jSONObject.has(str)) {
                OTLogger.a(3, "IABHelper", "IAB type of " + str + ": " + jSONObject.getString(str));
                return jSONObject.getString(str);
            }
        } catch (JSONException e10) {
            OTLogger.a(6, "IABHelper", "Error while getting IAB type of updated group : " + e10.getMessage());
        }
        return "";
    }

    public JSONArray u(@NonNull JSONObject jSONObject) {
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < jSONObject.length()) {
            try {
                if (jSONObject.getInt(jSONObject.names().get(i10).toString()) != 0) {
                    jSONArray.put(Integer.parseInt(jSONObject.names().get(i10).toString()));
                }
                i10++;
            } catch (Exception e10) {
                OTLogger.a(6, "IABHelper", "error in getting specialFeatureOptIns ids : " + e10.getMessage());
            }
        }
        OTLogger.a(3, "IABHelper", "specialFeatureOptIns consent " + jSONArray.toString());
        return jSONArray;
    }

    @VisibleForTesting
    public int v(@Nullable String str) {
        OTLogger.a(3, "IABHelper", "active vendorList = " + str);
        int i10 = 0;
        if (c.o(str)) {
            return 0;
        }
        JSONArray names = new JSONObject(str).names();
        if (names != null) {
            int i11 = 0;
            while (i10 < names.length()) {
                int parseInt = Integer.parseInt(names.getString(i10));
                if (parseInt > i11) {
                    i11 = parseInt;
                }
                i10++;
            }
            i10 = i11;
        }
        OTLogger.a(4, "IABHelper", "maximumVendorId = " + i10);
        return i10;
    }

    public boolean y(@NonNull String str) {
        boolean z10 = false;
        if (!c.o(t(str)) && (t(str).equals("purposes") || t(str).equals("special_feature_opt_ins"))) {
            z10 = true;
        }
        OTLogger.a(3, "IABHelper", "IAB group " + str + " : " + z10);
        return z10;
    }
}
