package e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class q {
    @VisibleForTesting
    @NonNull
    public static JSONArray b(@NonNull JSONObject jSONObject, @NonNull String str) {
        JSONArray jSONArray = new JSONArray();
        if (jSONObject.has("purposeID")) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(TtmlNode.ATTR_ID, jSONObject.getString("purposeID"));
                jSONObject2.put("TransactionType", str);
                jSONArray.put(jSONObject2);
            } catch (JSONException e10) {
                OTLogger.a(6, "GoogleAdInfo", "Error on getting Google Ad purposeID. Error = " + e10.getMessage());
            }
        }
        return jSONArray;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0088 A[Catch:{ Exception -> 0x008c }] */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(android.content.Context r8, org.json.JSONObject r9) {
        /*
            r7 = this;
            java.lang.String r0 = "OT_IS_LIMIT_AD_TRACKING_ENABLED"
            r1 = 4
            java.lang.String r2 = "GoogleAdInfo"
            java.lang.String r3 = "Getting AdvertisingIdClient info in BG thread"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r3)
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r3 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r8)     // Catch:{ Exception -> 0x008c }
            boolean r3 = r3.isLimitAdTrackingEnabled()     // Catch:{ Exception -> 0x008c }
            h.d r4 = new h.d     // Catch:{ Exception -> 0x008c }
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r4.<init>(r8, r5)     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences r5 = r4.a()     // Catch:{ Exception -> 0x008c }
            java.lang.String r6 = ""
            java.lang.String r5 = r5.getString(r0, r6)     // Catch:{ Exception -> 0x008c }
            boolean r6 = b.c.o(r5)     // Catch:{ Exception -> 0x008c }
            if (r6 == 0) goto L_0x0051
            java.lang.String r5 = java.lang.Boolean.toString(r3)     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences r4 = r4.a()     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences$Editor r0 = r4.putString(r0, r5)     // Catch:{ Exception -> 0x008c }
            r0.apply()     // Catch:{ Exception -> 0x008c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008c }
            r0.<init>()     // Catch:{ Exception -> 0x008c }
            java.lang.String r4 = "Saving Google Ad isLimitAdTrackingEnabled, value = "
            r0.append(r4)     // Catch:{ Exception -> 0x008c }
            r0.append(r3)     // Catch:{ Exception -> 0x008c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x008c }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)     // Catch:{ Exception -> 0x008c }
            goto L_0x007e
        L_0x0051:
            boolean r5 = java.lang.Boolean.parseBoolean(r5)     // Catch:{ Exception -> 0x008c }
            if (r5 == r3) goto L_0x0080
            java.lang.String r5 = java.lang.Boolean.toString(r3)     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences r4 = r4.a()     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch:{ Exception -> 0x008c }
            android.content.SharedPreferences$Editor r0 = r4.putString(r0, r5)     // Catch:{ Exception -> 0x008c }
            r0.apply()     // Catch:{ Exception -> 0x008c }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008c }
            r0.<init>()     // Catch:{ Exception -> 0x008c }
            java.lang.String r4 = "Updating Google Ad isLimitAdTrackingEnabled, value = "
            r0.append(r4)     // Catch:{ Exception -> 0x008c }
            r0.append(r3)     // Catch:{ Exception -> 0x008c }
            java.lang.String r0 = r0.toString()     // Catch:{ Exception -> 0x008c }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)     // Catch:{ Exception -> 0x008c }
        L_0x007e:
            r0 = 1
            goto L_0x0086
        L_0x0080:
            java.lang.String r0 = "Google Ad isLimitAdTrackingEnabled status not changed."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)     // Catch:{ Exception -> 0x008c }
            r0 = 0
        L_0x0086:
            if (r0 == 0) goto L_0x00a6
            r7.d(r8, r9, r3)     // Catch:{ Exception -> 0x008c }
            goto L_0x00a6
        L_0x008c:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "Error on saveAndConsentLogGooglePermissionState. Error = "
            r9.append(r0)
            java.lang.String r8 = r8.getMessage()
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            r9 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r2, r8)
        L_0x00a6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.q.c(android.content.Context, org.json.JSONObject):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0081  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0145  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0181  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void d(@androidx.annotation.NonNull android.content.Context r21, @androidx.annotation.NonNull org.json.JSONObject r22, boolean r23) {
        /*
            r20 = this;
            r1 = r21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "com.onetrust.otpublishers.headless.preference"
            r0.append(r2)
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r4 = 0
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r0, r4)
            h.d r5 = new h.d
            r5.<init>(r1, r3, r4)
            android.content.SharedPreferences r5 = r5.a()
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r5 = r5.getString(r7, r6)
            boolean r5 = e.x.v(r5, r4)
            java.lang.String r8 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r10 = ""
            if (r5 == 0) goto L_0x0044
            java.lang.String r5 = r0.getString(r8, r10)
            h.f r11 = new h.f
            r11.<init>(r1, r0, r5)
            r5 = 1
            goto L_0x0046
        L_0x0044:
            r5 = 0
            r11 = 0
        L_0x0046:
            if (r5 == 0) goto L_0x0049
            r0 = r11
        L_0x0049:
            java.lang.String r5 = "OTT_CULTURE_COMMON_DATA"
            java.lang.String r0 = r0.getString(r5, r10)
            boolean r5 = b.c.o(r0)
            r11 = 6
            if (r5 != 0) goto L_0x0077
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x005c }
            r5.<init>(r0)     // Catch:{ JSONException -> 0x005c }
            goto L_0x007c
        L_0x005c:
            r0 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r12 = "error while returning common data, err: "
            r5.append(r12)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r5 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r5, r0)
        L_0x0077:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L_0x007c:
            if (r23 == 0) goto L_0x0081
            java.lang.String r0 = "OPT_OUT"
            goto L_0x0083
        L_0x0081:
            java.lang.String r0 = "CONFIRMED"
        L_0x0083:
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            java.lang.String r14 = "ConsentIntegration"
            boolean r15 = r5.has(r14)
            java.lang.String r6 = "consentApi"
            java.lang.String r9 = "consentPayload"
            java.lang.String r11 = "GoogleAdInfo"
            if (r15 == 0) goto L_0x0145
            org.json.JSONObject r5 = r5.optJSONObject(r14)
            if (r5 == 0) goto L_0x00ae
            java.lang.String r14 = "RequestInformation"
            java.lang.String r14 = r5.optString(r14)
            java.lang.String r15 = "ConsentApi"
            java.lang.String r5 = r5.optString(r15)
            goto L_0x00b0
        L_0x00ae:
            r5 = 0
            r14 = 0
        L_0x00b0:
            java.lang.String r15 = "identifier"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0124 }
            r4.<init>()     // Catch:{ JSONException -> 0x0124 }
            r4.append(r2)     // Catch:{ JSONException -> 0x0124 }
            r4.append(r3)     // Catch:{ JSONException -> 0x0124 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x0124 }
            r19 = r2
            r2 = 0
            android.content.SharedPreferences r4 = r1.getSharedPreferences(r4, r2)     // Catch:{ JSONException -> 0x0122 }
            h.d r2 = new h.d     // Catch:{ JSONException -> 0x0122 }
            r23 = r11
            r11 = 0
            r2.<init>(r1, r3, r11)     // Catch:{ JSONException -> 0x0120 }
            android.content.SharedPreferences r2 = r2.a()     // Catch:{ JSONException -> 0x0120 }
            java.lang.Boolean r18 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x0120 }
            java.lang.String r11 = r18.toString()     // Catch:{ JSONException -> 0x0120 }
            java.lang.String r2 = r2.getString(r7, r11)     // Catch:{ JSONException -> 0x0120 }
            r11 = 0
            boolean r2 = e.x.v(r2, r11)     // Catch:{ JSONException -> 0x0120 }
            if (r2 == 0) goto L_0x00f3
            java.lang.String r2 = r4.getString(r8, r10)     // Catch:{ JSONException -> 0x0120 }
            h.f r11 = new h.f     // Catch:{ JSONException -> 0x0120 }
            r11.<init>(r1, r4, r2)     // Catch:{ JSONException -> 0x0120 }
            r17 = r11
            r16 = 1
            goto L_0x00f7
        L_0x00f3:
            r16 = 0
            r17 = 0
        L_0x00f7:
            if (r16 == 0) goto L_0x00fb
            r4 = r17
        L_0x00fb:
            java.lang.String r2 = "OTT_DATA_SUBJECT_IDENTIFIER"
            java.lang.String r2 = r4.getString(r2, r10)     // Catch:{ JSONException -> 0x0120 }
            if (r2 != 0) goto L_0x0104
            r2 = r10
        L_0x0104:
            r12.put(r15, r2)     // Catch:{ JSONException -> 0x0120 }
            java.lang.String r2 = "purposes"
            r4 = r22
            org.json.JSONArray r0 = b(r4, r0)     // Catch:{ JSONException -> 0x0120 }
            r12.put(r2, r0)     // Catch:{ JSONException -> 0x0120 }
            java.lang.String r0 = "requestInformation"
            r12.put(r0, r14)     // Catch:{ JSONException -> 0x0120 }
            r13.put(r6, r5)     // Catch:{ JSONException -> 0x0120 }
            r13.put(r9, r12)     // Catch:{ JSONException -> 0x0120 }
            r2 = r23
            goto L_0x0148
        L_0x0120:
            r0 = move-exception
            goto L_0x0129
        L_0x0122:
            r0 = move-exception
            goto L_0x0127
        L_0x0124:
            r0 = move-exception
            r19 = r2
        L_0x0127:
            r23 = r11
        L_0x0129:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Error in creating Google Ad CL payload :"
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = r23
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r2, r0)
            goto L_0x0148
        L_0x0145:
            r19 = r2
            r2 = r11
        L_0x0148:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r4 = r19
            r0.append(r4)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r5 = 0
            android.content.SharedPreferences r0 = r1.getSharedPreferences(r0, r5)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r4)
            r11.append(r3)
            java.lang.String r3 = r11.toString()
            android.content.SharedPreferences r3 = r1.getSharedPreferences(r3, r5)
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            java.lang.String r4 = r4.toString()
            java.lang.String r3 = r3.getString(r7, r4)
            boolean r3 = e.x.v(r3, r5)
            if (r3 == 0) goto L_0x01aa
            java.lang.String r3 = r0.getString(r8, r10)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r4.append(r5)
            i.e r5 = new i.e
            r5.<init>(r1)
            java.lang.String r3 = r5.p(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r4 = 0
            android.content.SharedPreferences r3 = r1.getSharedPreferences(r3, r4)
            r0.edit()
            r3.edit()
        L_0x01aa:
            g.e r0 = new g.e     // Catch:{ JSONException -> 0x01df }
            r0.<init>(r1)     // Catch:{ JSONException -> 0x01df }
            java.lang.String r1 = "https://cookies2-ds.dev.otdev.org/request/v1/"
            java.lang.String r3 = r13.getString(r6)     // Catch:{ JSONException -> 0x01df }
            org.json.JSONObject r4 = r13.getJSONObject(r9)     // Catch:{ JSONException -> 0x01df }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x01df }
            r5 = 3
            r0.f(r1, r3, r4, r5)     // Catch:{ JSONException -> 0x01df }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01df }
            r0.<init>()     // Catch:{ JSONException -> 0x01df }
            java.lang.String r1 = "GoogleAd consent obj"
            r0.append(r1)     // Catch:{ JSONException -> 0x01df }
            org.json.JSONObject r1 = r13.getJSONObject(r9)     // Catch:{ JSONException -> 0x01df }
            java.lang.String r1 = r1.toString()     // Catch:{ JSONException -> 0x01df }
            r0.append(r1)     // Catch:{ JSONException -> 0x01df }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x01df }
            r1 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)     // Catch:{ JSONException -> 0x01df }
            goto L_0x01f9
        L_0x01df:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "Error while logging consent for GoogleAd."
            r1.append(r3)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x01f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.q.d(android.content.Context, org.json.JSONObject, boolean):void");
    }

    public void e(@NonNull Context context, @NonNull JSONObject jSONObject) {
        new Thread(new p(this, context, jSONObject)).start();
    }
}
