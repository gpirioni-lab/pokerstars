package z;

import android.content.Context;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import y.d;
import y.f;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public Context f16340a;

    public a(@NonNull Context context) {
        this.f16340a = context;
    }

    @NonNull
    public static Map<String, Integer> a(@NonNull JSONObject jSONObject, JSONObject jSONObject2, @NonNull d dVar) {
        int i10;
        int i11 = 0;
        if (jSONObject.optBoolean("knownChildApplicable")) {
            int a10 = dVar.a(jSONObject2.optString("knownChildSell"));
            i11 = dVar.a(jSONObject2.optString("knownChildSharePI"));
            i10 = a10;
        } else {
            i10 = 0;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("knownChildSell", Integer.valueOf(i10));
        hashMap.put("knownChildShare", Integer.valueOf(i11));
        return hashMap;
    }

    public static void c(Map<String, Integer> map, StringBuilder sb2, String[] strArr) {
        for (String str : strArr) {
            Integer num = map.get(str);
            if (num != null) {
                sb2.append(f.a(num.intValue(), 2));
            }
        }
    }

    public void b() {
        try {
            d dVar = new d(this.f16340a);
            boolean z10 = true;
            if (!(!dVar.g("CPRA"))) {
                if (dVar.g("CCPA")) {
                    z10 = false;
                }
            }
            if (z10) {
                String d10 = d();
                OTLogger.a(4, "OneTrust", "Gpp - California/CPRA String : " + d10);
                if (!c.o(d10)) {
                    PreferenceManager.getDefaultSharedPreferences(this.f16340a).edit().putString(OTGppKeys.IAB_GPP_CALIFORNIA_STRING, d10).apply();
                }
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OneTrust", "compute California/CPRA String failed:" + e10);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x004d A[RETURN] */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String d() {
        /*
            r31 = this;
            r1 = r31
            android.content.Context r0 = r1.f16340a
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
            android.content.Context r3 = r1.f16340a
            r2.<init>(r3)
            java.lang.String r3 = "sharePI"
            java.lang.String r6 = r0.optString(r3)
            boolean r6 = r2.f(r6)
            java.lang.String r7 = "salePI"
            java.lang.String r8 = r0.optString(r7)
            boolean r8 = r2.f(r8)
            java.lang.String r7 = r0.optString(r7)
            int r7 = r2.a(r7)
            java.lang.String r3 = r0.optString(r3)
            int r3 = r2.a(r3)
            java.lang.String r9 = "personalData"
            java.lang.String r10 = r0.optString(r9)
            int r10 = r2.a(r10)
            java.util.Map r11 = a(r5, r0, r2)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "knownChildSell"
            java.lang.String r14 = "knownChildShare"
            java.lang.String[] r13 = new java.lang.String[]{r13, r14}
            c(r11, r12, r13)
            java.lang.String r11 = "sensitiveDataProcessApplicable"
            boolean r11 = r5.optBoolean(r11)
            if (r11 == 0) goto L_0x012a
            java.lang.String r11 = "sensitivePI"
            java.lang.String r11 = r0.optString(r11)
            int r11 = r2.a(r11)
            java.lang.String r14 = "sensitiveSI"
            java.lang.String r14 = r0.optString(r14)
            int r14 = r2.a(r14)
            java.lang.String r15 = "geolocation"
            java.lang.String r15 = r0.optString(r15)
            int r15 = r2.a(r15)
            java.lang.String r13 = "rrepInfo"
            java.lang.String r13 = r0.optString(r13)
            int r13 = r2.a(r13)
            java.lang.String r4 = "communication"
            java.lang.String r4 = r0.optString(r4)
            int r4 = r2.a(r4)
            java.lang.String r1 = "genetic"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r17 = r1
            java.lang.String r1 = "biometric"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r18 = r1
            java.lang.String r1 = "health"
            java.lang.String r1 = r0.optString(r1)
            int r1 = r2.a(r1)
            r19 = r1
            java.lang.String r1 = "sexualOrientation"
            java.lang.String r0 = r0.optString(r1)
            int r0 = r2.a(r0)
            r1 = r19
            r19 = r9
            goto L_0x0137
        L_0x012a:
            r19 = r9
            r0 = 0
            r1 = 0
            r4 = 0
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r17 = 0
            r18 = 0
        L_0x0137:
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r20 = r10
            java.lang.String r10 = "sdp1"
            r9.put(r10, r11)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r14)
            java.lang.String r11 = "sdp2"
            r9.put(r11, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r15)
            java.lang.String r11 = "sdp3"
            r9.put(r11, r10)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r13)
            java.lang.String r11 = "sdp4"
            r9.put(r11, r10)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            java.lang.String r10 = "sdp5"
            r9.put(r10, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.String r10 = "sdp6"
            r9.put(r10, r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r18)
            java.lang.String r10 = "sdp7"
            r9.put(r10, r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.String r4 = "sdp8"
            r9.put(r4, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "sdp9"
            r9.put(r1, r0)
            java.lang.String r21 = "sdp1"
            java.lang.String r22 = "sdp2"
            java.lang.String r23 = "sdp3"
            java.lang.String r24 = "sdp4"
            java.lang.String r25 = "sdp5"
            java.lang.String r26 = "sdp6"
            java.lang.String r27 = "sdp7"
            java.lang.String r28 = "sdp8"
            java.lang.String r29 = "sdp9"
            java.lang.String[] r0 = new java.lang.String[]{r21, r22, r23, r24, r25, r26, r27, r28, r29}
            java.lang.StringBuilder r0 = y.d.e(r9, r0)
            java.lang.String r1 = r0.toString()
            java.lang.String r4 = "1"
            boolean r1 = r1.contains(r4)
            java.lang.String r4 = "isMSPAEnabled"
            boolean r4 = r5.optBoolean(r4)
            int r9 = r2.c(r4)
            r10 = 1
            if (r4 == 0) goto L_0x01e1
            java.lang.String r4 = "mspaOptionMode"
            java.lang.String r4 = r5.optString(r4)
            boolean r5 = b.c.o(r4)
            if (r5 != 0) goto L_0x01e1
            java.lang.String r5 = "Opt-Out"
            boolean r4 = r5.equals(r4)
            int r13 = r2.c(r4)
            r4 = r4 ^ r10
            int r2 = r2.c(r4)
            r30 = r13
            r13 = r2
            r2 = r30
            goto L_0x01e3
        L_0x01e1:
            r2 = 0
            r13 = 0
        L_0x01e3:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r5 = 6
            java.lang.String r5 = y.f.a(r10, r5)
            java.lang.String r10 = "Version"
            r4.put(r10, r5)
            r5 = 2
            java.lang.String r8 = y.f.a(r8, r5)
            java.lang.String r10 = "saleOptOutNotice"
            r4.put(r10, r8)
            java.lang.String r6 = y.f.a(r6, r5)
            java.lang.String r8 = "sharingOptOutNotice"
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
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "sensitiveDataOptOut"
            r4.put(r1, r0)
            java.lang.String r0 = r12.toString()
            java.lang.String r1 = "knownChildApplicable"
            r4.put(r1, r0)
            r0 = r20
            java.lang.String r0 = y.f.a(r0, r5)
            r1 = r19
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r9, r5)
            java.lang.String r1 = "mspaCovered"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r2, r5)
            java.lang.String r1 = "mspaOptOutMode"
            r4.put(r1, r0)
            java.lang.String r0 = y.f.a(r13, r5)
            java.lang.String r1 = "mspaServiceProvMode"
            r4.put(r1, r0)
            java.lang.String r5 = "Version"
            java.lang.String r6 = "saleOptOutNotice"
            java.lang.String r7 = "sharingOptOutNotice"
            java.lang.String r8 = "sensitiveDataLimitNotice"
            java.lang.String r9 = "saleOptOut"
            java.lang.String r10 = "sharingOptOut"
            java.lang.String r11 = "sensitiveDataOptOut"
            java.lang.String r12 = "knownChildApplicable"
            java.lang.String r13 = "personalData"
            java.lang.String r14 = "mspaCovered"
            java.lang.String r15 = "mspaOptOutMode"
            java.lang.String r16 = "mspaServiceProvMode"
            java.lang.String[] r0 = new java.lang.String[]{r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16}
            java.lang.String r0 = y.e.a(r4, r0)
            java.lang.String r0 = y.a.a(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z.a.d():java.lang.String");
    }
}
