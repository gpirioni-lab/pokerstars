package e;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0011, code lost:
        if (r3.has(r1) != false) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
        if (r3.has(r1) != false) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        r1 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(@androidx.annotation.NonNull android.content.Context r1, @androidx.annotation.NonNull h.d r2, @androidx.annotation.NonNull org.json.JSONObject r3) {
        /*
            h.e r0 = new h.e
            r0.<init>((android.content.Context) r1)
            boolean r1 = r0.B()
            if (r1 == 0) goto L_0x0014
            java.lang.String r1 = "Iab2V2Data"
            boolean r0 = r3.has(r1)
            if (r0 == 0) goto L_0x0021
            goto L_0x001c
        L_0x0014:
            java.lang.String r1 = "IabV2Data"
            boolean r0 = r3.has(r1)
            if (r0 == 0) goto L_0x0021
        L_0x001c:
            org.json.JSONObject r1 = r3.optJSONObject(r1)
            goto L_0x0022
        L_0x0021:
            r1 = 0
        L_0x0022:
            if (r1 == 0) goto L_0x0045
            java.lang.String r3 = "vendorListVersion"
            boolean r0 = r1.has(r3)
            if (r0 == 0) goto L_0x0045
            java.lang.String r1 = r1.optString(r3)
            int r1 = java.lang.Integer.parseInt(r1)
            android.content.SharedPreferences r2 = r2.a()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "OT_DOMAIN_DATA_IAB_VENDOR_LIST_VERSION"
            android.content.SharedPreferences$Editor r1 = r2.putInt(r3, r1)
            r1.apply()
        L_0x0045:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a.c(android.content.Context, h.d, org.json.JSONObject):void");
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        String str2;
        OTLogger.a(2, "VendorUtils", "getting details of " + str + "from GVL");
        JSONArray jSONArray = new JSONArray();
        if (str.equals("legIntPurposes") || str.equals("flexiblePurposes")) {
            OTLogger.a(2, "VendorUtils", "contains legIntPurposes/flexiblePurposes details");
            str2 = "purposes";
        } else {
            str2 = str;
        }
        for (int i10 = 0; i10 < jSONObject2.getJSONArray(str).length(); i10++) {
            jSONArray.put(jSONObject.getJSONObject(str2).get(jSONObject2.getJSONArray(str).get(i10).toString()));
        }
        jSONObject2.put(str, jSONArray);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x00d5  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00e9 A[SYNTHETIC, Splitter:B:17:0x00e9] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0198  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.json.JSONObject a(@androidx.annotation.NonNull android.content.Context r21, int r22, @androidx.annotation.NonNull org.json.JSONObject r23) {
        /*
            r20 = this;
            r1 = r20
            r2 = r22
            java.lang.String r0 = "flexiblePurposes"
            java.lang.String r3 = "features"
            java.lang.String r4 = "specialPurposes"
            java.lang.String r5 = "specialFeatures"
            java.lang.String r6 = "purposes"
            java.lang.String r7 = " : "
            java.lang.String r8 = "legIntPurposes"
            org.json.JSONObject r9 = new org.json.JSONObject
            java.lang.String r10 = r23.toString()
            r9.<init>(r10)
            h.e r10 = new h.e
            r11 = r21
            r10.<init>((android.content.Context) r11)
            java.lang.String r11 = r10.q()
            org.json.JSONObject r12 = r10.l()
            boolean r12 = r1.g(r12)
            h.d r13 = r10.f11542a
            android.content.SharedPreferences r13 = r13.a()
            java.lang.String r14 = "OT_DATA_DECLARATION_CATEGORIES"
            java.lang.String r15 = ""
            java.lang.String r13 = r13.getString(r14, r15)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "Getting getDataDeclarationCategories = "
            r14.append(r15)
            r14.append(r13)
            java.lang.String r14 = r14.toString()
            r15 = 3
            r16 = r7
            java.lang.String r7 = "IAB2V2Flow"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r7, r14)
            boolean r7 = b.c.o(r13)
            if (r7 != 0) goto L_0x00c9
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>(r13)
            java.lang.String r13 = "dataDeclaration"
            boolean r14 = r9.has(r13)
            if (r14 == 0) goto L_0x00c9
            org.json.JSONArray r14 = r9.getJSONArray(r13)
            int r14 = r14.length()
            if (r14 <= 0) goto L_0x00c9
            org.json.JSONArray r14 = new org.json.JSONArray
            r14.<init>()
            r15 = 0
        L_0x0078:
            org.json.JSONArray r17 = r9.getJSONArray(r13)
            int r2 = r17.length()
            if (r15 >= r2) goto L_0x00bf
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r17 = r0
            org.json.JSONArray r0 = r9.getJSONArray(r13)
            int r0 = r0.getInt(r15)
            r18 = r3
            java.lang.String r3 = java.lang.String.valueOf(r0)
            r19 = r4
            java.lang.String r4 = "id"
            r2.put(r4, r3)
            java.lang.String r0 = java.lang.String.valueOf(r0)
            org.json.JSONObject r0 = r7.getJSONObject(r0)
            java.lang.String r3 = "Name"
            java.lang.String r0 = r0.optString(r3)
            java.lang.String r3 = "name"
            r2.put(r3, r0)
            r14.put(r2)
            int r15 = r15 + 1
            r2 = r22
            r0 = r17
            r3 = r18
            r4 = r19
            goto L_0x0078
        L_0x00bf:
            r17 = r0
            r18 = r3
            r19 = r4
            r9.put(r13, r14)
            goto L_0x00cf
        L_0x00c9:
            r17 = r0
            r18 = r3
            r19 = r4
        L_0x00cf:
            boolean r0 = b.c.o(r11)
            if (r0 == 0) goto L_0x00e0
            org.json.JSONObject r0 = r10.l()
            r1.e(r0, r10)
            java.lang.String r11 = r10.q()
        L_0x00e0:
            boolean r0 = b.c.o(r11)
            r2 = 0
            java.lang.String r3 = "VendorUtils"
            if (r0 != 0) goto L_0x0198
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0173 }
            r0.<init>(r11)     // Catch:{ Exception -> 0x0173 }
            org.json.JSONArray r4 = r9.getJSONArray(r6)     // Catch:{ Exception -> 0x0173 }
            int r4 = r4.length()     // Catch:{ Exception -> 0x0173 }
            if (r4 <= 0) goto L_0x00fb
            f(r0, r9, r6)     // Catch:{ Exception -> 0x0173 }
        L_0x00fb:
            org.json.JSONArray r4 = r9.getJSONArray(r8)     // Catch:{ Exception -> 0x0173 }
            int r4 = r4.length()     // Catch:{ Exception -> 0x0173 }
            if (r4 <= 0) goto L_0x010b
            if (r12 == 0) goto L_0x010b
            f(r0, r9, r8)     // Catch:{ Exception -> 0x0173 }
            goto L_0x0115
        L_0x010b:
            if (r12 != 0) goto L_0x0115
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch:{ Exception -> 0x0173 }
            r4.<init>()     // Catch:{ Exception -> 0x0173 }
            r9.put(r8, r4)     // Catch:{ Exception -> 0x0173 }
        L_0x0115:
            org.json.JSONArray r4 = r9.getJSONArray(r5)     // Catch:{ Exception -> 0x0173 }
            int r4 = r4.length()     // Catch:{ Exception -> 0x0173 }
            if (r4 <= 0) goto L_0x0122
            f(r0, r9, r5)     // Catch:{ Exception -> 0x0173 }
        L_0x0122:
            r4 = r19
            org.json.JSONArray r5 = r9.getJSONArray(r4)     // Catch:{ Exception -> 0x0173 }
            int r5 = r5.length()     // Catch:{ Exception -> 0x0173 }
            if (r5 <= 0) goto L_0x0131
            f(r0, r9, r4)     // Catch:{ Exception -> 0x0173 }
        L_0x0131:
            r4 = r18
            org.json.JSONArray r5 = r9.getJSONArray(r4)     // Catch:{ Exception -> 0x0173 }
            int r5 = r5.length()     // Catch:{ Exception -> 0x0173 }
            if (r5 <= 0) goto L_0x0140
            f(r0, r9, r4)     // Catch:{ Exception -> 0x0173 }
        L_0x0140:
            r4 = r17
            org.json.JSONArray r5 = r9.getJSONArray(r4)     // Catch:{ Exception -> 0x0173 }
            int r5 = r5.length()     // Catch:{ Exception -> 0x0173 }
            if (r5 <= 0) goto L_0x014f
            f(r0, r9, r4)     // Catch:{ Exception -> 0x0173 }
        L_0x014f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0173 }
            r0.<init>()     // Catch:{ Exception -> 0x0173 }
            java.lang.String r4 = "Vendor details for ID "
            r0.append(r4)     // Catch:{ Exception -> 0x0173 }
            r4 = r22
            r0.append(r4)     // Catch:{ Exception -> 0x0171 }
            r5 = r16
            r0.append(r5)     // Catch:{ Exception -> 0x016f }
            r0.append(r9)     // Catch:{ Exception -> 0x016f }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x016f }
            r6 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r3, r0)     // Catch:{ Exception -> 0x016f }
            return r9
        L_0x016f:
            r0 = move-exception
            goto L_0x0178
        L_0x0171:
            r0 = move-exception
            goto L_0x0176
        L_0x0173:
            r0 = move-exception
            r4 = r22
        L_0x0176:
            r5 = r16
        L_0x0178:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Could not fetch Vendor details for ID "
            r6.append(r7)
            r6.append(r4)
            r6.append(r5)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r3, r0)
            return r2
        L_0x0198:
            r0 = 5
            java.lang.String r4 = "Empty Vendor List to fetch Details"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.a.a(android.content.Context, int, org.json.JSONObject):org.json.JSONObject");
    }

    @NonNull
    public JSONObject b(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2) {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(TtmlNode.ATTR_ID, str);
        jSONObject2.put(AppMeasurementSdk.ConditionalUserProperty.NAME, str2);
        jSONObject.put(str, jSONObject2);
        return jSONObject;
    }

    public void d(@NonNull e eVar, @NonNull JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject jSONObject6 = jSONArray.getJSONObject(i10);
            if (jSONObject6.getBoolean("IsIabPurpose")) {
                String r10 = t.r(jSONObject6.optString("CustomGroupId", "-1"));
                String string = jSONObject6.getString("Type");
                String string2 = jSONObject6.getString("GroupName");
                if (string.equals("IAB2_PURPOSE") || string.equals("IAB2V2_PURPOSE")) {
                    jSONObject4 = b(jSONObject4, r10, string2);
                }
                if (string.equals("IAB2_FEATURE") || string.equals("IAB2V2_FEATURE")) {
                    jSONObject2 = b(jSONObject2, r10, string2);
                }
                if (string.equals("IAB2_SPL_PURPOSE") || string.equals("IAB2V2_SPL_PURPOSE")) {
                    jSONObject5 = b(jSONObject5, r10, string2);
                }
                if (string.equals("IAB2_SPL_FEATURE") || string.equals("IAB2V2_SPL_FEATURE")) {
                    jSONObject3 = b(jSONObject3, r10, string2);
                }
            }
        }
        jSONObject.put("features", jSONObject2);
        jSONObject.put("purposes", jSONObject4);
        jSONObject.put("specialFeatures", jSONObject3);
        jSONObject.put("specialPurposes", jSONObject5);
        eVar.f11542a.a().edit().putString("OT_IAB_PURPOSES_TRANSLATED", jSONObject.toString()).apply();
    }

    public void e(@Nullable JSONObject jSONObject, @NonNull e eVar) {
        if (jSONObject.length() != 0) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("Groups");
                if (!b.a.c(jSONArray)) {
                    d(eVar, jSONArray);
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "VendorUtils", "error while constructing IAB purposes object, err:" + e10.toString());
            }
        }
    }

    public boolean g(@NonNull JSONObject jSONObject) {
        if (jSONObject.isNull("LegIntSettings") || !jSONObject.getJSONObject("LegIntSettings").has("PAllowLI")) {
            return true;
        }
        return jSONObject.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
    }
}
