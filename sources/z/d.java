package z;

import android.content.Context;
import androidx.annotation.NonNull;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public Context f16343a;

    public d(@NonNull Context context) {
        this.f16343a = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0049, code lost:
        if ("USNATIONAL".equalsIgnoreCase(r0) == false) goto L_0x004b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
            r6 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OTT_DEFAULT_USER"
            java.lang.String r2 = "OneTrust"
            android.content.Context r3 = r6.f16343a     // Catch:{ Exception -> 0x0082 }
            h.d r4 = new h.d     // Catch:{ Exception -> 0x0082 }
            r4.<init>(r3, r1)     // Catch:{ Exception -> 0x0082 }
            h.d r5 = new h.d     // Catch:{ Exception -> 0x0082 }
            r5.<init>(r3, r1)     // Catch:{ Exception -> 0x0082 }
            y.b r1 = new y.b     // Catch:{ Exception -> 0x0082 }
            r1.<init>(r3)     // Catch:{ Exception -> 0x0082 }
            android.content.SharedPreferences r1 = r5.a()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "OT_GPP_IS_ENABLED"
            r5 = 0
            boolean r1 = r1.getBoolean(r3, r5)     // Catch:{ Exception -> 0x0082 }
            if (r1 == 0) goto L_0x004b
            android.content.SharedPreferences r1 = r4.a()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "OT_TEMPLATE_TYPE"
            java.lang.String r1 = r1.getString(r3, r0)     // Catch:{ Exception -> 0x0082 }
            boolean r3 = b.c.o(r1)     // Catch:{ Exception -> 0x0082 }
            if (r3 == 0) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r0 = r1
        L_0x0036:
            android.content.SharedPreferences r1 = r4.a()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "OT_USE_GPP_USNATIONAL"
            boolean r1 = r1.getBoolean(r3, r5)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "USNATIONAL"
            if (r1 == 0) goto L_0x0045
            r0 = r3
        L_0x0045:
            boolean r0 = r3.equalsIgnoreCase(r0)     // Catch:{ Exception -> 0x0082 }
            if (r0 != 0) goto L_0x004c
        L_0x004b:
            r5 = 1
        L_0x004c:
            if (r5 == 0) goto L_0x004f
            return
        L_0x004f:
            java.lang.String r0 = r6.b()     // Catch:{ Exception -> 0x0082 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0082 }
            r1.<init>()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "Gpp - US NATIONAL String : "
            r1.append(r3)     // Catch:{ Exception -> 0x0082 }
            r1.append(r0)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0082 }
            r3 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r1)     // Catch:{ Exception -> 0x0082 }
            boolean r1 = b.c.o(r0)     // Catch:{ Exception -> 0x0082 }
            if (r1 != 0) goto L_0x0098
            android.content.Context r1 = r6.f16343a     // Catch:{ Exception -> 0x0082 }
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)     // Catch:{ Exception -> 0x0082 }
            java.lang.String r3 = "IABGPP_7_String"
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ Exception -> 0x0082 }
            android.content.SharedPreferences$Editor r0 = r1.putString(r3, r0)     // Catch:{ Exception -> 0x0082 }
            r0.apply()     // Catch:{ Exception -> 0x0082 }
            goto L_0x0098
        L_0x0082:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "computeUSNationalString failed:"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0098:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.d.a():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x004d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r42 = this;
            r1 = r42
            android.content.Context r0 = r1.f16343a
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
            android.content.Context r3 = r1.f16343a
            r2.<init>(r3)
            java.lang.String r3 = "sharePI"
            java.lang.String r6 = r0.optString(r3)
            boolean r6 = r2.f(r6)
            java.lang.String r7 = "salePI"
            java.lang.String r8 = r0.optString(r7)
            boolean r8 = r2.f(r8)
            java.lang.String r9 = "targetedAd"
            java.lang.String r10 = r0.optString(r9)
            boolean r10 = r2.f(r10)
            java.lang.String r7 = r0.optString(r7)
            int r7 = r2.a(r7)
            java.lang.String r3 = r0.optString(r3)
            int r3 = r2.a(r3)
            java.lang.String r9 = r0.optString(r9)
            int r9 = r2.a(r9)
            java.lang.String r11 = "personalData"
            java.lang.String r12 = r0.optString(r11)
            int r12 = r2.a(r12)
            java.lang.String r13 = "knownChildApplicable"
            boolean r14 = r5.optBoolean(r13)
            if (r14 == 0) goto L_0x00d8
            java.lang.String r14 = "personalDataConsentAboveAge"
            java.lang.String r14 = r0.optString(r14)
            int r14 = r2.a(r14)
            java.lang.String r15 = "personalDataConsentBelowAge"
            java.lang.String r15 = r0.optString(r15)
            int r15 = r2.a(r15)
            goto L_0x00da
        L_0x00d8:
            r14 = 0
            r15 = 0
        L_0x00da:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            java.lang.String r1 = "knownChildSell"
            r4.put(r1, r14)
            java.lang.Integer r14 = java.lang.Integer.valueOf(r15)
            java.lang.String r15 = "knownChildShare"
            r4.put(r15, r14)
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String[] r1 = new java.lang.String[]{r1, r15}
            r18 = r13
            r15 = 0
        L_0x00fd:
            r13 = 2
            if (r15 >= r13) goto L_0x0120
            r13 = r1[r15]
            java.lang.Object r13 = r4.get(r13)
            java.lang.Integer r13 = (java.lang.Integer) r13
            if (r13 == 0) goto L_0x0119
            int r13 = r13.intValue()
            r20 = r1
            r1 = 2
            java.lang.String r1 = y.f.a(r13, r1)
            r14.append(r1)
            goto L_0x011b
        L_0x0119:
            r20 = r1
        L_0x011b:
            int r15 = r15 + 1
            r1 = r20
            goto L_0x00fd
        L_0x0120:
            java.lang.String r1 = "sensitiveDataProcessApplicable"
            boolean r1 = r5.optBoolean(r1)
            if (r1 == 0) goto L_0x01b5
            java.lang.String r1 = "race"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            java.lang.String r4 = "religion"
            java.lang.String r4 = r0.optString(r4)
            int r4 = r2.a(r4)
            java.lang.String r13 = "health"
            java.lang.String r13 = r0.optString(r13)
            int r13 = r2.a(r13)
            java.lang.String r15 = "sexualOrientation"
            java.lang.String r15 = r0.optString(r15)
            int r15 = r2.a(r15)
            r20 = r1
            java.lang.String r1 = "immigration"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r21 = r1
            java.lang.String r1 = "genetic"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r22 = r1
            java.lang.String r1 = "biometric"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r23 = r1
            java.lang.String r1 = "geolocation"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r24 = r1
            java.lang.String r1 = "sensitivePI"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r25 = r1
            java.lang.String r1 = "sensitiveSI"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r26 = r1
            java.lang.String r1 = "unionMembership"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r27 = r1
            java.lang.String r1 = "communication"
            java.lang.String r0 = r0.optString(r1)
            int r0 = r2.a(r0)
            r1 = r27
            r27 = r14
            goto L_0x01ca
        L_0x01b5:
            r27 = r14
            r0 = 0
            r1 = 0
            r4 = 0
            r13 = 0
            r15 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
        L_0x01ca:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            r28 = r11
            java.lang.Integer r11 = java.lang.Integer.valueOf(r20)
            r20 = r12
            java.lang.String r12 = "sdp1"
            r14.put(r12, r11)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r11 = "sdp2"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            java.lang.String r11 = "sdp3"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r15)
            java.lang.String r11 = "sdp4"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r21)
            java.lang.String r11 = "sdp5"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r22)
            java.lang.String r11 = "sdp6"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r23)
            java.lang.String r11 = "sdp7"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r24)
            java.lang.String r11 = "sdp8"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r25)
            java.lang.String r11 = "sdp9"
            r14.put(r11, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r26)
            java.lang.String r11 = "sdp10"
            r14.put(r11, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "sdp11"
            r14.put(r4, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "sdp12"
            r14.put(r1, r0)
            java.lang.String r29 = "sdp1"
            java.lang.String r30 = "sdp2"
            java.lang.String r31 = "sdp3"
            java.lang.String r32 = "sdp4"
            java.lang.String r33 = "sdp5"
            java.lang.String r34 = "sdp6"
            java.lang.String r35 = "sdp7"
            java.lang.String r36 = "sdp8"
            java.lang.String r37 = "sdp9"
            java.lang.String r38 = "sdp10"
            java.lang.String r39 = "sdp11"
            java.lang.String r40 = "sdp12"
            java.lang.String[] r0 = new java.lang.String[]{r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40}
            java.lang.StringBuilder r0 = y.d.e(r14, r0)
            java.lang.String r1 = r0.toString()
            java.lang.String r4 = "1"
            boolean r1 = r1.contains(r4)
            java.lang.String r4 = "isMSPAEnabled"
            boolean r4 = r5.optBoolean(r4)
            int r11 = r2.c(r4)
            r12 = 1
            if (r4 == 0) goto L_0x0297
            java.lang.String r4 = "mspaOptionMode"
            java.lang.String r4 = r5.optString(r4)
            boolean r5 = b.c.o(r4)
            if (r5 != 0) goto L_0x0297
            java.lang.String r5 = "Opt-Out"
            boolean r4 = r5.equals(r4)
            int r15 = r2.c(r4)
            r4 = r4 ^ r12
            int r2 = r2.c(r4)
            r41 = r15
            r15 = r2
            r2 = r41
            goto L_0x0299
        L_0x0297:
            r2 = 0
            r15 = 0
        L_0x0299:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r5 = 6
            java.lang.String r5 = y.f.a(r12, r5)
            java.lang.String r12 = "Version"
            r4.put(r12, r5)
            r5 = 2
            java.lang.String r12 = y.f.a(r6, r5)
            java.lang.String r13 = "sharingNotice"
            r4.put(r13, r12)
            java.lang.String r8 = y.f.a(r8, r5)
            java.lang.String r12 = "saleOptOutNotice"
            r4.put(r12, r8)
            java.lang.String r6 = y.f.a(r6, r5)
            java.lang.String r8 = "sharingOptOutNotice"
            r4.put(r8, r6)
            java.lang.String r6 = y.f.a(r10, r5)
            java.lang.String r8 = "targetingAdNotice"
            r4.put(r8, r6)
            java.lang.String r6 = y.f.a(r1, r5)
            java.lang.String r8 = "sensitiveDataProcessingNotice"
            r4.put(r8, r6)
            java.lang.String r1 = y.f.a(r1, r5)
            java.lang.String r6 = "sensitiveDataLimitNotice"
            r4.put(r6, r1)
            java.lang.String r1 = y.f.a(r7, r5)
            java.lang.String r6 = "saleOptOut"
            r4.put(r6, r1)
            java.lang.String r1 = y.f.a(r3, r5)
            java.lang.String r3 = "sharingOptOut"
            r4.put(r3, r1)
            java.lang.String r1 = y.f.a(r9, r5)
            java.lang.String r3 = "targetOptOut"
            r4.put(r3, r1)
            r1 = r20
            java.lang.String r1 = y.f.a(r1, r5)
            r3 = r28
            r4.put(r3, r1)
            java.lang.String r1 = r27.toString()
            r3 = r18
            r4.put(r3, r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "sensitiveDataOptOut"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r11, r5)
            java.lang.String r1 = "mspaCovered"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r2, r5)
            java.lang.String r1 = "mspaOptOutMode"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r15, r5)
            java.lang.String r1 = "mspaServiceProvMode"
            r4.put(r1, r0)
            java.lang.String r5 = "Version"
            java.lang.String r6 = "sharingNotice"
            java.lang.String r7 = "saleOptOutNotice"
            java.lang.String r8 = "sharingOptOutNotice"
            java.lang.String r9 = "targetingAdNotice"
            java.lang.String r10 = "sensitiveDataProcessingNotice"
            java.lang.String r11 = "sensitiveDataLimitNotice"
            java.lang.String r12 = "saleOptOut"
            java.lang.String r13 = "sharingOptOut"
            java.lang.String r14 = "targetOptOut"
            java.lang.String r15 = "sensitiveDataOptOut"
            java.lang.String r16 = "knownChildApplicable"
            java.lang.String r17 = "personalData"
            java.lang.String r18 = "mspaCovered"
            java.lang.String r19 = "mspaOptOutMode"
            java.lang.String r20 = "mspaServiceProvMode"
            java.lang.String[] r0 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20}
            java.lang.String r0 = y.e.a(r4, r0)
            java.lang.String r0 = y.a.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.d.b():java.lang.String");
    }
}
