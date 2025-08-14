package e;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import b.a;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b0 {

    /* renamed from: a  reason: collision with root package name */
    public Context f10983a;

    /* renamed from: b  reason: collision with root package name */
    public d f10984b;

    /* renamed from: c  reason: collision with root package name */
    public c0 f10985c;

    public b0(@NonNull Context context) {
        this.f10983a = context;
        this.f10984b = new d(context, "OTT_DEFAULT_USER");
        this.f10985c = new c0(context);
    }

    @VisibleForTesting
    public static void b(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject3, @NonNull JSONObject jSONObject4) {
        boolean z10;
        String str = "OPT_OUT";
        if ((!jSONObject.optString("userConsentStatus").equals("ACTIVE") || !jSONObject.optString("transactionType").equals(str)) && jSONObject.optString("userConsentStatus").equals("ACTIVE") && jSONObject.optString("transactionType").equals("ACTIVE")) {
            z10 = !jSONObject4.optString("userConsentStatus").equals(jSONObject4.optString("transactionType"));
        } else {
            z10 = false;
        }
        if (z10) {
            jSONObject2.put("TransactionType", "CHANGE_PREFERENCES");
            jSONObject3.put("OptionId", jSONObject4.optString(TtmlNode.ATTR_ID));
            if (jSONObject4.optString("userConsentStatus").equals("OPT_IN")) {
                str = "OPT_IN";
            }
            jSONObject3.put("TransactionType", str);
            jSONArray.put(jSONObject3);
        } else if (jSONObject.optString("userConsentStatus").equals("ACTIVE") && !jSONObject2.getString("TransactionType").equals("CHANGE_PREFERENCES")) {
            jSONObject2.put("TransactionType", "CONFIRMED");
            if (jSONObject4.getString("userConsentStatus").equals("OPT_IN")) {
                jSONArray2.put(jSONObject4.optString(TtmlNode.ATTR_ID));
            }
        }
    }

    public JSONArray a() {
        String string = this.f10984b.a().getString("OT_UC_PURPOSES_PURPOSE_SERVER_DATA", "");
        String string2 = this.f10984b.a().getString("OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA", "");
        String string3 = this.f10984b.a().getString("OT_UC_PURPOSES_TOPIC_SERVER_DATA", "");
        JSONArray jSONArray = new JSONArray();
        try {
            e(new JSONObject(string), new JSONObject(string2), new JSONObject(string3), jSONArray);
        } catch (JSONException e10) {
            OTLogger.a(6, "UCPConsentLoggingData", "Error in fetching saved ucp data :" + e10.getMessage());
        }
        OTLogger.a(3, "UCPConsentLoggingData", "UCP consent payload :" + jSONArray);
        return jSONArray;
    }

    public void c(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str, @NonNull String str2, @NonNull String str3) {
        if (!jSONObject3.optString("userConsentStatus").equals(jSONObject3.optString("transactionType"))) {
            jSONObject2.put("TopicId", str);
            jSONObject2.put("TransactionType", str2);
            jSONObject.put("TransactionType", str3);
        }
    }

    public void d(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str, @NonNull JSONArray jSONArray) {
        String str2;
        for (int i10 = 0; i10 < jSONObject.length(); i10++) {
            JSONObject jSONObject4 = new JSONObject();
            JSONObject optJSONObject = jSONObject.optJSONObject(jSONObject.getJSONObject(jSONObject.names().get(i10).toString()).optString("purposeTopicId"));
            String optString = optJSONObject.optString(TtmlNode.ATTR_ID);
            if (optJSONObject.optString("purposeId").equals(str)) {
                if ((!jSONObject3.optString("userConsentStatus").equals("ACTIVE") || !jSONObject3.optString("transactionType").equals("OPT_OUT") || !optJSONObject.optString("transactionType").equals("OPT_IN")) && (!jSONObject3.optString("userConsentStatus").equals("ACTIVE") || !jSONObject3.optString("transactionType").equals("OPT_OUT") || !optJSONObject.optString("userConsentStatus").equals("OPT_IN"))) {
                    if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && optJSONObject.optString("userConsentStatus").equals("OPT_IN")) {
                        str2 = "OPT_IN";
                    } else if (jSONObject3.optString("userConsentStatus").equals("ACTIVE") && jSONObject3.optString("transactionType").equals("ACTIVE") && optJSONObject.optString("userConsentStatus").equals("OPT_OUT")) {
                        str2 = "OPT_OUT";
                    }
                    c(jSONObject2, jSONObject4, optJSONObject, optString, str2, "CHANGE_PREFERENCES");
                } else {
                    jSONObject4.put("TopicId", optString);
                    jSONObject2.put("TransactionType", "CONFIRMED");
                }
                if (!jSONObject4.toString().equals("{}")) {
                    jSONArray.put(jSONObject4);
                }
            }
        }
        jSONObject2.put("Preferences", jSONArray);
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0155 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(@androidx.annotation.NonNull org.json.JSONObject r23, @androidx.annotation.NonNull org.json.JSONObject r24, @androidx.annotation.NonNull org.json.JSONObject r25, @androidx.annotation.NonNull org.json.JSONArray r26) {
        /*
            r22 = this;
            r7 = r22
            r8 = r23
            java.lang.String r9 = "UCPConsentLoggingData"
            java.lang.String r10 = "id"
            r0 = 0
            r1 = r0
            r12 = r1
            r13 = 0
        L_0x000c:
            int r0 = r23.length()
            if (r13 >= r0) goto L_0x0163
            org.json.JSONObject r15 = new org.json.JSONObject
            r15.<init>()
            r14 = 6
            org.json.JSONArray r0 = r23.names()     // Catch:{ JSONException -> 0x007f }
            java.lang.Object r0 = r0.get(r13)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x007f }
            org.json.JSONObject r0 = r8.getJSONObject(r0)     // Catch:{ JSONException -> 0x007f }
            java.lang.String r0 = r0.optString(r10)     // Catch:{ JSONException -> 0x007f }
            org.json.JSONObject r6 = r8.optJSONObject(r0)     // Catch:{ JSONException -> 0x007f }
            java.util.Objects.requireNonNull(r6)     // Catch:{ JSONException -> 0x0079 }
            r1 = r6
            org.json.JSONObject r1 = (org.json.JSONObject) r1     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r5 = r6.optString(r10)     // Catch:{ JSONException -> 0x0079 }
            r15.put(r10, r5)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r1 = "userConsentStatus"
            java.lang.String r1 = r6.optString(r1)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r2 = "ACTIVE"
            boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x0079 }
            java.lang.String r2 = "TransactionType"
            if (r1 == 0) goto L_0x0056
            java.lang.String r1 = "CONFIRMED"
            r15.put(r2, r1)     // Catch:{ JSONException -> 0x0053 }
            goto L_0x005b
        L_0x0053:
            r0 = move-exception
            r1 = r6
            goto L_0x0080
        L_0x0056:
            java.lang.String r1 = "OPT_OUT"
            r15.put(r2, r1)     // Catch:{ JSONException -> 0x0079 }
        L_0x005b:
            org.json.JSONArray r16 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0079 }
            r16.<init>()     // Catch:{ JSONException -> 0x0079 }
            r1 = r22
            r2 = r25
            r3 = r15
            r4 = r6
            r17 = r6
            r6 = r16
            r1.d(r2, r3, r4, r5, r6)     // Catch:{ JSONException -> 0x0077 }
            e.c0 r1 = r7.f10985c     // Catch:{ JSONException -> 0x0077 }
            org.json.JSONArray r0 = r1.c(r0)     // Catch:{ JSONException -> 0x0077 }
            r12 = r0
            r1 = r17
            goto L_0x0098
        L_0x0077:
            r0 = move-exception
            goto L_0x007c
        L_0x0079:
            r0 = move-exception
            r17 = r6
        L_0x007c:
            r1 = r17
            goto L_0x0080
        L_0x007f:
            r0 = move-exception
        L_0x0080:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error in constructing UCP purpose object :"
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r9, r0)
        L_0x0098:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            if (r12 == 0) goto L_0x0155
            r3 = 0
        L_0x00a0:
            int r0 = r12.length()
            if (r3 >= r0) goto L_0x0155
            org.json.JSONObject r0 = r12.getJSONObject(r3)     // Catch:{ JSONException -> 0x0130 }
            java.lang.String r0 = r0.optString(r10)     // Catch:{ JSONException -> 0x0130 }
            e.c0 r4 = r7.f10985c     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONArray r4 = r4.n(r0)     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONArray r5 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0130 }
            r5.<init>()     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch:{ JSONException -> 0x0130 }
            r6.<init>()     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONObject r11 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0130 }
            r11.<init>()     // Catch:{ JSONException -> 0x0130 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0130 }
            r7.<init>()     // Catch:{ JSONException -> 0x0130 }
            r8 = 0
        L_0x00c9:
            int r14 = r4.length()     // Catch:{ JSONException -> 0x0130 }
            if (r8 >= r14) goto L_0x00fc
            org.json.JSONObject r14 = r4.getJSONObject(r8)     // Catch:{ JSONException -> 0x00f8 }
            org.json.JSONObject r18 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00f8 }
            r18.<init>()     // Catch:{ JSONException -> 0x00f8 }
            r20 = r4
            java.lang.String r4 = "purposeOptionsId"
            java.lang.String r4 = r14.optString(r4)     // Catch:{ JSONException -> 0x00f8 }
            r14 = r24
            org.json.JSONObject r19 = r14.optJSONObject(r4)     // Catch:{ JSONException -> 0x00f8 }
            r4 = 6
            r14 = r1
            r21 = r15
            r16 = r5
            r17 = r6
            b(r14, r15, r16, r17, r18, r19)     // Catch:{ JSONException -> 0x012c }
            int r8 = r8 + 1
            r4 = r20
            r15 = r21
            goto L_0x00c9
        L_0x00f8:
            r0 = move-exception
            r4 = 6
            r5 = r15
            goto L_0x0133
        L_0x00fc:
            r21 = r15
            r4 = 6
            int r8 = r5.length()     // Catch:{ JSONException -> 0x012c }
            java.lang.String r14 = "Id"
            if (r8 <= 0) goto L_0x0110
            r11.put(r14, r0)     // Catch:{ JSONException -> 0x012c }
            java.lang.String r0 = "Choices"
            r11.put(r0, r5)     // Catch:{ JSONException -> 0x012c }
            goto L_0x011f
        L_0x0110:
            int r5 = r6.length()     // Catch:{ JSONException -> 0x012c }
            if (r5 <= 0) goto L_0x0122
            r7.put(r14, r0)     // Catch:{ JSONException -> 0x012c }
            java.lang.String r0 = "Options"
            r7.put(r0, r6)     // Catch:{ JSONException -> 0x012c }
            r11 = r7
        L_0x011f:
            r2.put(r11)     // Catch:{ JSONException -> 0x012c }
        L_0x0122:
            java.lang.String r0 = "CustomPreferences"
            r5 = r21
            r5.put(r0, r2)     // Catch:{ JSONException -> 0x012a }
            goto L_0x014b
        L_0x012a:
            r0 = move-exception
            goto L_0x0133
        L_0x012c:
            r0 = move-exception
            r5 = r21
            goto L_0x0133
        L_0x0130:
            r0 = move-exception
            r5 = r15
            r4 = 6
        L_0x0133:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Error in constructing UCP consent payload :"
            r6.append(r7)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r9, r0)
        L_0x014b:
            int r3 = r3 + 1
            r7 = r22
            r8 = r23
            r15 = r5
            r14 = 6
            goto L_0x00a0
        L_0x0155:
            r5 = r15
            r2 = r26
            r2.put(r5)
            int r13 = r13 + 1
            r7 = r22
            r8 = r23
            goto L_0x000c
        L_0x0163:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b0.e(org.json.JSONObject, org.json.JSONObject, org.json.JSONObject, org.json.JSONArray):void");
    }

    public final boolean f(@NonNull String str, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        boolean z10;
        int i10 = jSONObject.getInt("status");
        int u10 = this.f10985c.u(str);
        if (i10 != u10) {
            jSONObject.put("status", u10);
            z10 = true;
        } else {
            z10 = false;
        }
        JSONObject jSONObject3 = jSONObject.getJSONObject("topics");
        if (!a.d(jSONObject3)) {
            JSONArray names = jSONObject3.names();
            for (int i11 = 0; i11 < jSONObject3.length(); i11++) {
                String string = names.getString(i11);
                int i12 = jSONObject3.getInt(string);
                int a10 = this.f10985c.a(string, str);
                if (i12 != a10) {
                    jSONObject3.put(string, a10);
                    z10 = true;
                }
            }
        }
        JSONObject jSONObject4 = jSONObject.getJSONObject("custom_preferences");
        if (!a.d(jSONObject4)) {
            for (int i13 = 0; i13 < jSONObject4.length(); i13++) {
                String string2 = jSONObject4.names().getString(i13);
                z10 = g(str, z10, string2, jSONObject4.getJSONObject(string2));
            }
        }
        if (z10) {
            jSONObject2.put(str, jSONObject);
        }
        return z10;
    }

    public final boolean g(@NonNull String str, boolean z10, @NonNull String str2, @NonNull JSONObject jSONObject) {
        for (int i10 = 0; i10 < jSONObject.length(); i10++) {
            String string = jSONObject.names().getString(i10);
            int i11 = jSONObject.getInt(string);
            int b10 = this.f10985c.b(string, str, str2);
            if (i11 != b10) {
                jSONObject.put(string, b10);
                z10 = true;
            }
        }
        return z10;
    }
}
