package z;

import android.content.Context;
import androidx.annotation.NonNull;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public Context f16344a;

    public e(@NonNull Context context) {
        this.f16344a = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004a, code lost:
        if ("UCPA".equalsIgnoreCase(r0) == false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OTT_DEFAULT_USER"
            java.lang.String r2 = "OneTrust"
            android.content.Context r3 = r7.f16344a     // Catch:{ Exception -> 0x0083 }
            h.d r4 = new h.d     // Catch:{ Exception -> 0x0083 }
            r4.<init>(r3, r1)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = "UCPA"
            h.d r6 = new h.d     // Catch:{ Exception -> 0x0083 }
            r6.<init>(r3, r1)     // Catch:{ Exception -> 0x0083 }
            y.b r1 = new y.b     // Catch:{ Exception -> 0x0083 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0083 }
            android.content.SharedPreferences r1 = r6.a()     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "OT_GPP_IS_ENABLED"
            r6 = 0
            boolean r1 = r1.getBoolean(r3, r6)     // Catch:{ Exception -> 0x0083 }
            if (r1 == 0) goto L_0x004c
            android.content.SharedPreferences r1 = r4.a()     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "OT_TEMPLATE_TYPE"
            java.lang.String r1 = r1.getString(r3, r0)     // Catch:{ Exception -> 0x0083 }
            boolean r3 = b.c.o(r1)     // Catch:{ Exception -> 0x0083 }
            if (r3 == 0) goto L_0x0037
            goto L_0x0038
        L_0x0037:
            r0 = r1
        L_0x0038:
            android.content.SharedPreferences r1 = r4.a()     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "OT_USE_GPP_USNATIONAL"
            boolean r1 = r1.getBoolean(r3, r6)     // Catch:{ Exception -> 0x0083 }
            if (r1 == 0) goto L_0x0046
            java.lang.String r0 = "USNATIONAL"
        L_0x0046:
            boolean r0 = r5.equalsIgnoreCase(r0)     // Catch:{ Exception -> 0x0083 }
            if (r0 != 0) goto L_0x004d
        L_0x004c:
            r6 = 1
        L_0x004d:
            if (r6 == 0) goto L_0x0050
            return
        L_0x0050:
            java.lang.String r0 = r7.b()     // Catch:{ Exception -> 0x0083 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0083 }
            r1.<init>()     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "Gpp - UCPA (Utah) String : "
            r1.append(r3)     // Catch:{ Exception -> 0x0083 }
            r1.append(r0)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0083 }
            r3 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r1)     // Catch:{ Exception -> 0x0083 }
            boolean r1 = b.c.o(r0)     // Catch:{ Exception -> 0x0083 }
            if (r1 != 0) goto L_0x0099
            android.content.Context r1 = r7.f16344a     // Catch:{ Exception -> 0x0083 }
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "IABGPP_11_String"
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ Exception -> 0x0083 }
            android.content.SharedPreferences$Editor r0 = r1.putString(r3, r0)     // Catch:{ Exception -> 0x0083 }
            r0.apply()     // Catch:{ Exception -> 0x0083 }
            goto L_0x0099
        L_0x0083:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "computeUtahString failed:"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.e.a():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x004d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r28 = this;
            r1 = r28
            android.content.Context r0 = r1.f16344a
            h.d r2 = new h.d
            java.lang.String r3 = "OTT_DEFAULT_USER"
            r2.<init>(r0, r3)
            y.b r3 = new y.b
            r3.<init>(r0)
            android.content.SharedPreferences r0 = r2.a()
            java.lang.String r2 = "OT_GPP_SERVER_DATA"
            java.lang.String r3 = ""
            java.lang.String r0 = r0.getString(r2, r3)
            boolean r2 = b.c.o(r0)
            r4 = 6
            if (r2 != 0) goto L_0x0040
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0029 }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x0029 }
            goto L_0x0045
        L_0x0029:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "GPPStringHandlergetGppData failed :"
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r2, r0)
        L_0x0040:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L_0x0045:
            java.lang.String r0 = "categoryIds"
            boolean r5 = r2.has(r0)
            if (r5 != 0) goto L_0x004e
            return r3
        L_0x004e:
            org.json.JSONObject r0 = r2.getJSONObject(r0)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r6 = "general"
            boolean r7 = r2.has(r6)
            if (r7 == 0) goto L_0x006d
            org.json.JSONObject r7 = r2.getJSONObject(r6)
            boolean r7 = b.a.d(r7)
            if (r7 != 0) goto L_0x006d
            org.json.JSONObject r5 = r2.getJSONObject(r6)
        L_0x006d:
            boolean r2 = b.a.d(r0)
            if (r2 == 0) goto L_0x0074
            return r3
        L_0x0074:
            y.d r2 = new y.d
            android.content.Context r3 = r1.f16344a
            r2.<init>(r3)
            java.lang.String r3 = "salePI"
            java.lang.String r6 = r0.optString(r3)
            java.lang.String r7 = "targetedAd"
            java.lang.String r8 = r0.optString(r7)
            int r9 = r2.b(r6, r8)
            java.lang.String r3 = r0.optString(r3)
            boolean r3 = r2.f(r3)
            java.lang.String r7 = r0.optString(r7)
            boolean r7 = r2.f(r7)
            int r6 = r2.a(r6)
            int r8 = r2.a(r8)
            java.lang.String r10 = "knownChildSell"
            java.lang.String r10 = r0.optString(r10)
            int r10 = r2.a(r10)
            java.lang.String r11 = "sensitiveDataProcessApplicable"
            boolean r11 = r5.optBoolean(r11)
            if (r11 == 0) goto L_0x010c
            java.lang.String r11 = "race"
            java.lang.String r11 = r0.optString(r11)
            int r11 = r2.a(r11)
            java.lang.String r13 = "religion"
            java.lang.String r13 = r0.optString(r13)
            int r13 = r2.a(r13)
            java.lang.String r14 = "sexualOrientation"
            java.lang.String r14 = r0.optString(r14)
            int r14 = r2.a(r14)
            java.lang.String r15 = "immigration"
            java.lang.String r15 = r0.optString(r15)
            int r15 = r2.a(r15)
            java.lang.String r12 = "health"
            java.lang.String r12 = r0.optString(r12)
            int r12 = r2.a(r12)
            java.lang.String r4 = "genetic"
            java.lang.String r4 = r0.optString(r4)
            int r4 = r2.a(r4)
            java.lang.String r1 = "biometric"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r17 = r1
            java.lang.String r1 = "geolocation"
            java.lang.String r0 = r0.optString(r1)
            int r0 = r2.a(r0)
            r1 = r17
            r17 = r10
            goto L_0x0116
        L_0x010c:
            r17 = r10
            r0 = 0
            r1 = 0
            r4 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
        L_0x0116:
            java.util.HashMap r10 = new java.util.HashMap
            r10.<init>()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r18 = r8
            java.lang.String r8 = "sdp1"
            r10.put(r8, r11)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r13)
            java.lang.String r11 = "sdp2"
            r10.put(r11, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r14)
            java.lang.String r11 = "sdp3"
            r10.put(r11, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r15)
            java.lang.String r11 = "sdp4"
            r10.put(r11, r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r12)
            java.lang.String r11 = "sdp5"
            r10.put(r11, r8)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r8 = "sdp6"
            r10.put(r8, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "sdp7"
            r10.put(r4, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "sdp8"
            r10.put(r1, r0)
            java.lang.String r19 = "sdp1"
            java.lang.String r20 = "sdp2"
            java.lang.String r21 = "sdp3"
            java.lang.String r22 = "sdp4"
            java.lang.String r23 = "sdp5"
            java.lang.String r24 = "sdp6"
            java.lang.String r25 = "sdp7"
            java.lang.String r26 = "sdp8"
            java.lang.String[] r0 = new java.lang.String[]{r19, r20, r21, r22, r23, r24, r25, r26}
            java.lang.StringBuilder r0 = y.d.e(r10, r0)
            java.lang.String r1 = r0.toString()
            java.lang.String r4 = "1"
            boolean r1 = r1.contains(r4)
            java.lang.String r4 = "isMSPAEnabled"
            boolean r4 = r5.optBoolean(r4)
            int r8 = r2.c(r4)
            r10 = 1
            if (r4 == 0) goto L_0x01b5
            java.lang.String r4 = "mspaOptionMode"
            java.lang.String r4 = r5.optString(r4)
            boolean r5 = b.c.o(r4)
            if (r5 != 0) goto L_0x01b5
            java.lang.String r5 = "Opt-Out"
            boolean r4 = r5.equals(r4)
            int r12 = r2.c(r4)
            r4 = r4 ^ r10
            int r2 = r2.c(r4)
            r27 = r12
            r12 = r2
            r2 = r27
            goto L_0x01b7
        L_0x01b5:
            r2 = 0
            r12 = 0
        L_0x01b7:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r5 = 6
            java.lang.String r5 = y.f.a(r10, r5)
            java.lang.String r10 = "Version"
            r4.put(r10, r5)
            r5 = 2
            java.lang.String r9 = y.f.a(r9, r5)
            java.lang.String r10 = "sharingNotice"
            r4.put(r10, r9)
            java.lang.String r3 = y.f.a(r3, r5)
            java.lang.String r9 = "saleOptOutNotice"
            r4.put(r9, r3)
            java.lang.String r3 = y.f.a(r7, r5)
            java.lang.String r7 = "targetingAdNotice"
            r4.put(r7, r3)
            java.lang.String r1 = y.f.a(r1, r5)
            java.lang.String r3 = "sensitiveDataProcessingNotice"
            r4.put(r3, r1)
            java.lang.String r1 = y.f.a(r6, r5)
            java.lang.String r3 = "saleOptOut"
            r4.put(r3, r1)
            r1 = r18
            java.lang.String r1 = y.f.a(r1, r5)
            java.lang.String r3 = "targetOptOut"
            r4.put(r3, r1)
            r1 = r17
            java.lang.String r1 = y.f.a(r1, r5)
            java.lang.String r3 = "knownChildApplicable"
            r4.put(r3, r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "sensitiveDataOptOut"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r8, r5)
            java.lang.String r1 = "mspaCovered"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r2, r5)
            java.lang.String r1 = "mspaOptOutMode"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r12, r5)
            java.lang.String r1 = "mspaServiceProvMode"
            r4.put(r1, r0)
            java.lang.String r5 = "Version"
            java.lang.String r6 = "sharingNotice"
            java.lang.String r7 = "saleOptOutNotice"
            java.lang.String r8 = "targetingAdNotice"
            java.lang.String r9 = "sensitiveDataProcessingNotice"
            java.lang.String r10 = "saleOptOut"
            java.lang.String r11 = "targetOptOut"
            java.lang.String r12 = "sensitiveDataOptOut"
            java.lang.String r13 = "knownChildApplicable"
            java.lang.String r14 = "mspaCovered"
            java.lang.String r15 = "mspaOptOutMode"
            java.lang.String r16 = "mspaServiceProvMode"
            java.lang.String[] r0 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            java.lang.String r0 = y.e.a(r4, r0)
            java.lang.String r0 = y.a.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.e.b():java.lang.String");
    }
}
