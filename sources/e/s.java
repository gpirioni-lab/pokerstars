package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import h.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class s {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11029a;

    public s(@NonNull Context context) {
        this.f11029a = context;
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        JSONArray names = jSONObject2.names();
        if (names != null) {
            for (int i10 = 0; i10 < names.length(); i10++) {
                String string = names.getString(i10);
                JSONObject jSONObject3 = jSONObject2.getJSONObject(string);
                if (jSONObject.has(string)) {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, jSONObject.getJSONObject(string).getInt(OTVendorUtils.CONSENT_TYPE));
                } else {
                    jSONObject3.put(OTVendorUtils.CONSENT_TYPE, str);
                }
                jSONObject2.put(string, jSONObject3);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0048  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String a(@androidx.annotation.NonNull android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = ""
            h.d r1 = new h.d
            java.lang.String r2 = "OTT_DEFAULT_USER"
            r1.<init>(r4, r2)
            android.content.SharedPreferences r4 = r1.a()     // Catch:{ JSONException -> 0x001f }
            java.lang.String r1 = "OT_MOBILE_DATA"
            java.lang.String r4 = r4.getString(r1, r0)     // Catch:{ JSONException -> 0x001f }
            boolean r1 = b.c.o(r4)     // Catch:{ JSONException -> 0x001f }
            if (r1 != 0) goto L_0x003b
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x001f }
            r1.<init>(r4)     // Catch:{ JSONException -> 0x001f }
            goto L_0x0040
        L_0x001f:
            r4 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while getting mobile data json, err: "
            r1.append(r2)
            java.lang.String r4 = r4.getMessage()
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 6
            java.lang.String r2 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r4)
        L_0x003b:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L_0x0040:
            java.lang.String r4 = "preferenceCenterData"
            boolean r2 = r1.has(r4)
            if (r2 == 0) goto L_0x006b
            org.json.JSONObject r4 = r1.getJSONObject(r4)
            java.lang.String r1 = "googleVendors"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L_0x006b
            org.json.JSONObject r4 = r4.getJSONObject(r1)
            java.lang.String r1 = "general"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L_0x006b
            org.json.JSONObject r4 = r4.getJSONObject(r1)
            java.lang.String r0 = "text"
            java.lang.String r4 = r4.getString(r0)
            return r4
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e.s.a(android.content.Context):java.lang.String");
    }

    @NonNull
    public String b(@NonNull JSONObject jSONObject) {
        return jSONObject.has("PCIABVendorsText") ? jSONObject.getString("PCIABVendorsText") : jSONObject.has("PCenterVendorsListText") ? jSONObject.getString("PCenterVendorsListText") : "";
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x00a7 A[Catch:{ JSONException -> 0x00eb }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c4 A[Catch:{ JSONException -> 0x00eb }, LOOP:0: B:38:0x00c4->B:45:0x00e3, LOOP_START, PHI: r7 
      PHI: (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:37:0x00c2, B:45:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(@androidx.annotation.NonNull android.content.Context r11, @androidx.annotation.NonNull h.d r12, @androidx.annotation.NonNull org.json.JSONObject r13, @androidx.annotation.NonNull org.json.JSONObject r14) {
        /*
            r10 = this;
            java.lang.String r0 = "VendorConsentModel"
            java.lang.String r1 = "OTT_DEFAULT_USER"
            java.lang.String r2 = "GoogleVendorHelper"
            java.lang.String r3 = "vendors"
            java.lang.String r4 = "OverridenGoogleVendors"
            r5 = 6
            boolean r6 = r14.has(r3)     // Catch:{ JSONException -> 0x00eb }
            if (r6 == 0) goto L_0x00ea
            org.json.JSONObject r14 = r14.getJSONObject(r3)     // Catch:{ JSONException -> 0x00eb }
            r3 = 0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00eb }
            r6.<init>()     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r7 = "com.onetrust.otpublishers.headless.preference"
            r6.append(r7)     // Catch:{ JSONException -> 0x00eb }
            r6.append(r1)     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r6 = r6.toString()     // Catch:{ JSONException -> 0x00eb }
            r7 = 0
            android.content.SharedPreferences r6 = r11.getSharedPreferences(r6, r7)     // Catch:{ JSONException -> 0x00eb }
            h.d r8 = new h.d     // Catch:{ JSONException -> 0x00eb }
            r8.<init>(r11, r1, r7)     // Catch:{ JSONException -> 0x00eb }
            android.content.SharedPreferences r1 = r8.a()     // Catch:{ JSONException -> 0x00eb }
            java.lang.Boolean r8 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r9 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r1 = r1.getString(r9, r8)     // Catch:{ JSONException -> 0x00eb }
            boolean r1 = e.x.v(r1, r7)     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r8 = ""
            if (r1 == 0) goto L_0x0056
            java.lang.String r1 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r1 = r6.getString(r1, r8)     // Catch:{ JSONException -> 0x00eb }
            h.f r3 = new h.f     // Catch:{ JSONException -> 0x00eb }
            r3.<init>(r11, r6, r1)     // Catch:{ JSONException -> 0x00eb }
            r11 = 1
            goto L_0x0057
        L_0x0056:
            r11 = 0
        L_0x0057:
            if (r11 == 0) goto L_0x005a
            r6 = r3
        L_0x005a:
            java.lang.String r11 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r11 = r6.getString(r11, r8)     // Catch:{ JSONException -> 0x00eb }
            boolean r1 = b.c.o(r11)     // Catch:{ JSONException -> 0x00eb }
            if (r1 != 0) goto L_0x0087
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x006c }
            r1.<init>(r11)     // Catch:{ JSONException -> 0x006c }
            goto L_0x008c
        L_0x006c:
            r11 = move-exception
            java.lang.String r1 = "OneTrust"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00eb }
            r3.<init>()     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r6 = "error while returning culture domain data, err: "
            r3.append(r6)     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r11 = r11.getMessage()     // Catch:{ JSONException -> 0x00eb }
            r3.append(r11)     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r11 = r3.toString()     // Catch:{ JSONException -> 0x00eb }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r1, r11)     // Catch:{ JSONException -> 0x00eb }
        L_0x0087:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00eb }
            r1.<init>()     // Catch:{ JSONException -> 0x00eb }
        L_0x008c:
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00eb }
            r11.<init>()     // Catch:{ JSONException -> 0x00eb }
            boolean r3 = r1.has(r4)     // Catch:{ JSONException -> 0x00eb }
            if (r3 == 0) goto L_0x00a1
            boolean r3 = r1.isNull(r4)     // Catch:{ JSONException -> 0x00eb }
            if (r3 != 0) goto L_0x00a1
            org.json.JSONObject r11 = r1.getJSONObject(r4)     // Catch:{ JSONException -> 0x00eb }
        L_0x00a1:
            boolean r3 = r1.has(r0)     // Catch:{ JSONException -> 0x00eb }
            if (r3 == 0) goto L_0x00ab
            java.lang.String r8 = r1.getString(r0)     // Catch:{ JSONException -> 0x00eb }
        L_0x00ab:
            java.lang.String r0 = "opt-out"
            boolean r0 = r0.equals(r8)     // Catch:{ JSONException -> 0x00eb }
            if (r0 == 0) goto L_0x00b6
            java.lang.String r0 = "1"
            goto L_0x00b8
        L_0x00b6:
            java.lang.String r0 = "0"
        L_0x00b8:
            r1 = 3
            java.lang.String r3 = "domain id contains overridden vendors"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r3)     // Catch:{ JSONException -> 0x00eb }
            org.json.JSONArray r1 = r11.names()     // Catch:{ JSONException -> 0x00eb }
            if (r1 == 0) goto L_0x00e6
        L_0x00c4:
            int r3 = r1.length()     // Catch:{ JSONException -> 0x00eb }
            if (r7 >= r3) goto L_0x00e6
            java.lang.String r3 = r1.getString(r7)     // Catch:{ JSONException -> 0x00eb }
            boolean r4 = r14.has(r3)     // Catch:{ JSONException -> 0x00eb }
            if (r4 == 0) goto L_0x00e3
            org.json.JSONObject r4 = r11.getJSONObject(r3)     // Catch:{ JSONException -> 0x00eb }
            java.lang.String r6 = "active"
            boolean r4 = r4.getBoolean(r6)     // Catch:{ JSONException -> 0x00eb }
            if (r4 != 0) goto L_0x00e3
            r14.remove(r3)     // Catch:{ JSONException -> 0x00eb }
        L_0x00e3:
            int r7 = r7 + 1
            goto L_0x00c4
        L_0x00e6:
            f(r13, r14, r0)     // Catch:{ JSONException -> 0x00eb }
            goto L_0x0104
        L_0x00ea:
            return
        L_0x00eb:
            r11 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r0 = "error on parsing google vendors, error = "
            r13.append(r0)
            java.lang.String r11 = r11.getMessage()
            r13.append(r11)
            java.lang.String r11 = r13.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r2, r11)
        L_0x0104:
            android.content.SharedPreferences r11 = r12.a()
            java.lang.String r12 = r14.toString()
            java.lang.String r13 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            r10.e(r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.s.c(android.content.Context, h.d, org.json.JSONObject, org.json.JSONObject):void");
    }

    public void d(@NonNull Context context, @Nullable String str) {
        JSONObject jSONObject;
        OTLogger.a(3, "GoogleVendorHelper", "Parsing Google vendor list.");
        if (!c.o(str)) {
            d dVar = new d(context, "OTT_DEFAULT_USER");
            String string = dVar.a().getString("OT_GOOGLE_ACTIVE_VENDOR_LIST", (String) null);
            JSONObject jSONObject2 = new JSONObject();
            if (!c.o(string)) {
                try {
                    jSONObject2 = new JSONObject(string);
                } catch (JSONException e10) {
                    OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on savedGoogleActiveVendorList, error = " + e10.getMessage());
                }
            }
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject = new JSONObject(str);
                try {
                    e(dVar.a(), jSONObject.toString(), "OT_GOOGLE_GVL_COMPLETE_OBJECT");
                } catch (JSONException e11) {
                    e = e11;
                    jSONObject3 = jSONObject;
                }
            } catch (JSONException e12) {
                e = e12;
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on newGoogleActiveVendorList, error = " + e.getMessage());
                jSONObject = jSONObject3;
                c(context, dVar, jSONObject2, jSONObject);
            }
            c(context, dVar, jSONObject2, jSONObject);
        }
    }

    @VisibleForTesting
    public void e(@NonNull SharedPreferences sharedPreferences, @Nullable String str, @NonNull String str2) {
        sharedPreferences.edit().putString(str2, str).apply();
    }
}
