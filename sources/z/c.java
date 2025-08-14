package z;

import android.content.Context;
import androidx.annotation.NonNull;

public class c {

    /* renamed from: a  reason: collision with root package name */
    public Context f16342a;

    public c(@NonNull Context context) {
        this.f16342a = context;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004a, code lost:
        if ("CTDPA".equalsIgnoreCase(r0) == false) goto L_0x004c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a() {
        /*
            r7 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OTT_DEFAULT_USER"
            java.lang.String r2 = "OneTrust"
            android.content.Context r3 = r7.f16342a     // Catch:{ Exception -> 0x0083 }
            h.d r4 = new h.d     // Catch:{ Exception -> 0x0083 }
            r4.<init>(r3, r1)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r5 = "CTDPA"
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
            java.lang.String r3 = "Gpp - CTDPA (Connecticut) String : "
            r1.append(r3)     // Catch:{ Exception -> 0x0083 }
            r1.append(r0)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0083 }
            r3 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r1)     // Catch:{ Exception -> 0x0083 }
            boolean r1 = b.c.o(r0)     // Catch:{ Exception -> 0x0083 }
            if (r1 != 0) goto L_0x0099
            android.content.Context r1 = r7.f16342a     // Catch:{ Exception -> 0x0083 }
            android.content.SharedPreferences r1 = android.preference.PreferenceManager.getDefaultSharedPreferences(r1)     // Catch:{ Exception -> 0x0083 }
            java.lang.String r3 = "IABGPP_12_String"
            android.content.SharedPreferences$Editor r1 = r1.edit()     // Catch:{ Exception -> 0x0083 }
            android.content.SharedPreferences$Editor r0 = r1.putString(r3, r0)     // Catch:{ Exception -> 0x0083 }
            r0.apply()     // Catch:{ Exception -> 0x0083 }
            goto L_0x0099
        L_0x0083:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = "computeConnecticutString failed:"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: z.c.a():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x004d A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b() {
        /*
            r17 = this;
            r1 = r17
            android.content.Context r0 = r1.f16342a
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
            android.content.Context r3 = r1.f16342a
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
            java.util.Map r10 = z.a.a(r5, r0, r2)
            java.lang.String r11 = "knownChildApplicable"
            boolean r12 = r5.optBoolean(r11)
            java.lang.String r13 = "KNOWN_CHILD_PROCESS"
            if (r12 == 0) goto L_0x00ba
            java.lang.String r12 = r0.optString(r13)
            int r12 = r2.a(r12)
            goto L_0x00bb
        L_0x00ba:
            r12 = 0
        L_0x00bb:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r15 = r10
            java.util.HashMap r15 = (java.util.HashMap) r15
            r15.put(r13, r12)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r15 = "knownChildSell"
            java.lang.String r14 = "knownChildShare"
            java.lang.String[] r13 = new java.lang.String[]{r13, r15, r14}
            z.a.c(r10, r12, r13)
            java.lang.StringBuilder r0 = z.f.a(r5, r0, r2)
            java.lang.String r10 = "isMSPAEnabled"
            boolean r10 = r5.optBoolean(r10)
            int r13 = r2.c(r10)
            r14 = 1
            if (r10 == 0) goto L_0x0102
            java.lang.String r10 = "mspaOptionMode"
            java.lang.String r5 = r5.optString(r10)
            boolean r10 = b.c.o(r5)
            if (r10 != 0) goto L_0x0102
            java.lang.String r10 = "Opt-Out"
            boolean r5 = r10.equals(r5)
            int r10 = r2.c(r5)
            r5 = r5 ^ r14
            int r2 = r2.c(r5)
            goto L_0x0104
        L_0x0102:
            r2 = 0
            r10 = 0
        L_0x0104:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            java.lang.String r4 = y.f.a(r14, r4)
            java.lang.String r14 = "Version"
            r5.put(r14, r4)
            r4 = 2
            java.lang.String r9 = y.f.a(r9, r4)
            java.lang.String r14 = "sharingNotice"
            r5.put(r14, r9)
            java.lang.String r3 = y.f.a(r3, r4)
            java.lang.String r9 = "saleOptOutNotice"
            r5.put(r9, r3)
            java.lang.String r3 = y.f.a(r7, r4)
            java.lang.String r7 = "targetingAdNotice"
            r5.put(r7, r3)
            java.lang.String r3 = y.f.a(r6, r4)
            java.lang.String r6 = "saleOptOut"
            r5.put(r6, r3)
            java.lang.String r3 = y.f.a(r8, r4)
            java.lang.String r6 = "targetOptOut"
            r5.put(r6, r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "sensitiveDataOptOut"
            r5.put(r3, r0)
            java.lang.String r0 = r12.toString()
            r5.put(r11, r0)
            java.lang.String r0 = y.f.a(r13, r4)
            java.lang.String r3 = "mspaCovered"
            r5.put(r3, r0)
            java.lang.String r0 = y.f.a(r10, r4)
            java.lang.String r3 = "mspaOptOutMode"
            r5.put(r3, r0)
            java.lang.String r0 = y.f.a(r2, r4)
            java.lang.String r2 = "mspaServiceProvMode"
            r5.put(r2, r0)
            java.lang.String r6 = "Version"
            java.lang.String r7 = "sharingNotice"
            java.lang.String r8 = "saleOptOutNotice"
            java.lang.String r9 = "targetingAdNotice"
            java.lang.String r10 = "saleOptOut"
            java.lang.String r11 = "targetOptOut"
            java.lang.String r12 = "sensitiveDataOptOut"
            java.lang.String r13 = "knownChildApplicable"
            java.lang.String r14 = "mspaCovered"
            java.lang.String r15 = "mspaOptOutMode"
            java.lang.String r16 = "mspaServiceProvMode"
            java.lang.String[] r0 = new java.lang.String[]{r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            java.lang.String r0 = y.e.a(r5, r0)
            java.lang.String r0 = y.a.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.c.b():java.lang.String");
    }
}
