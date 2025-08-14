package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import h.d;
import h.e;
import h.f;
import org.json.JSONException;
import org.json.JSONObject;

public class j {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11007a;

    /* renamed from: b  reason: collision with root package name */
    public final SharedPreferences f11008b;

    public j(@NonNull Context context) {
        f fVar;
        this.f11007a = context;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f11008b = z10 ? fVar : sharedPreferences;
    }

    public void a(@NonNull JSONObject jSONObject, boolean z10) {
        String string = this.f11008b.getString("OTT_CONSENT_LOG_DATA", "");
        String string2 = this.f11008b.getString("OT_CL_DEFAULT_PAYLOAD", "");
        String str = "consentLogging not initialized.";
        if (!c.o(string)) {
            if (!z10 || !new OTPublishersHeadlessSDK(this.f11007a).shouldShowBanner()) {
                try {
                    JSONObject jSONObject2 = new JSONObject(string);
                    if (b(jSONObject2, jSONObject, z10)) {
                        d dVar = new d(this.f11007a, "OTT_DEFAULT_USER");
                        new e(dVar);
                        dVar.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject2.toString()).apply();
                        String string3 = jSONObject2.getString("consentApi");
                        String jSONObject3 = jSONObject2.getJSONObject("consentPayload").toString();
                        OTLogger.a(4, "ConsentLogging", "payloadObj" + jSONObject3);
                        OTLogger.a(4, "ConsentLogging", "consent obj" + jSONObject2);
                        new g.e(this.f11007a).f("https://cookies2-ds.dev.otdev.org/request/v1/", string3, jSONObject3, 1);
                        return;
                    }
                    return;
                } catch (JSONException e10) {
                    OTLogger.a(6, "ConsentLogging", "error in reading old consent data. error - " + e10.getMessage());
                    return;
                }
            } else {
                try {
                    if (!c.o(string2)) {
                        JSONObject jSONObject4 = new JSONObject(string2);
                        OTLogger.a(4, "ConsentLogging", "payloadObj default" + jSONObject4.getJSONObject("consentPayload"));
                        OTLogger.a(4, "ConsentLogging", "consent obj default" + jSONObject4);
                        new g.e(this.f11007a).f("https://cookies2-ds.dev.otdev.org/request/v1/", jSONObject4.getString("consentApi"), jSONObject4.getJSONObject("consentPayload").toString(), 1);
                        return;
                    }
                    OTLogger.a(5, "ConsentLogging", str);
                    return;
                } catch (JSONException e11) {
                    str = "Error while logging consent for default values." + e11.getMessage();
                }
            }
        }
        OTLogger.a(5, "ConsentLogging", str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0121  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0144 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(@androidx.annotation.NonNull org.json.JSONObject r20, @androidx.annotation.NonNull org.json.JSONObject r21, boolean r22) {
        /*
            r19 = this;
            r1 = r19
            r2 = r20
            r3 = r21
            java.lang.String r4 = "consentPayload"
            java.lang.String r0 = r2.optString(r4)
            boolean r5 = b.c.o(r0)
            r6 = 4
            java.lang.String r7 = "ConsentLogging"
            r8 = 0
            if (r5 == 0) goto L_0x001c
            java.lang.String r0 = "Created consent logging template contains no payload"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r7, r0)
            return r8
        L_0x001c:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>(r0)
            java.lang.String r9 = "purposes"
            java.lang.String r0 = r5.optString(r9)
            boolean r10 = b.c.o(r0)
            if (r10 == 0) goto L_0x0033
            java.lang.String r0 = "Created consent logging template contains no purpose"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r7, r0)
            return r8
        L_0x0033:
            android.content.SharedPreferences r6 = r1.f11008b
            java.lang.String r10 = "OTT_INTERNAL_PURPOSE_GROUP_MAP"
            java.lang.String r11 = ""
            java.lang.String r6 = r6.getString(r10, r11)
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>(r6)
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>(r0)
            if (r22 != 0) goto L_0x014f
            r13 = 0
        L_0x004a:
            int r0 = r6.length()
            if (r13 >= r0) goto L_0x014f
            org.json.JSONObject r0 = r6.getJSONObject(r13)
            java.lang.String r14 = "Id"
            java.lang.String r0 = r0.getString(r14)
            java.lang.String r14 = r10.optString(r0)
            boolean r0 = b.c.o(r14)
            if (r0 != 0) goto L_0x013b
            boolean r0 = r3.has(r14)
            java.lang.String r15 = "OPT_OUT"
            java.lang.String r16 = "CONFIRMED"
            java.lang.String r12 = "TransactionType"
            if (r0 == 0) goto L_0x0085
            org.json.JSONObject r0 = r6.getJSONObject(r13)
            int r14 = r3.getInt(r14)
            if (r14 > 0) goto L_0x007b
            goto L_0x007d
        L_0x007b:
            r15 = r16
        L_0x007d:
            r0.put(r12, r15)
            r18 = r10
            r10 = 0
            goto L_0x0144
        L_0x0085:
            android.content.Context r0 = r1.f11007a
            r17 = 0
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r3 = "com.onetrust.otpublishers.headless.preference"
            r8.append(r3)
            r18 = r10
            java.lang.String r10 = "OTT_DEFAULT_USER"
            r8.append(r10)
            java.lang.String r8 = r8.toString()
            r22 = r15
            r15 = 0
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r3)
            r15.append(r10)
            java.lang.String r3 = r15.toString()
            r10 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r10)
            java.lang.Boolean r15 = java.lang.Boolean.FALSE
            java.lang.String r15 = r15.toString()
            java.lang.String r2 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r2 = r3.getString(r2, r15)
            boolean r2 = e.x.v(r2, r10)
            if (r2 == 0) goto L_0x00da
            java.lang.String r2 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r2 = r8.getString(r2, r11)
            h.f r3 = new h.f
            r3.<init>(r0, r8, r2)
            r17 = r3
            r0 = 1
            goto L_0x00db
        L_0x00da:
            r0 = 0
        L_0x00db:
            if (r0 == 0) goto L_0x00df
            r8 = r17
        L_0x00df:
            java.lang.String r0 = "OTT_ALWAYS_ACTIVE_GROUPS"
            java.lang.String r0 = r8.getString(r0, r11)
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x011e
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x0102 }
            java.util.Locale r3 = java.util.Locale.ENGLISH     // Catch:{ Exception -> 0x0102 }
            java.lang.String r0 = r0.toLowerCase(r3)     // Catch:{ Exception -> 0x0102 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0102 }
            java.lang.String r0 = r14.toLowerCase(r3)     // Catch:{ Exception -> 0x0102 }
            boolean r0 = r2.has(r0)     // Catch:{ Exception -> 0x0102 }
            if (r0 == 0) goto L_0x011e
            r0 = 1
            goto L_0x011f
        L_0x0102:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error in getting always active groups "
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            java.lang.String r3 = "OTSPUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
        L_0x011e:
            r0 = 0
        L_0x011f:
            if (r0 != 0) goto L_0x0144
            org.json.JSONObject r0 = r6.getJSONObject(r13)
            h.e r2 = new h.e
            android.content.Context r3 = r1.f11007a
            r2.<init>((android.content.Context) r3)
            int r2 = r2.a(r14)
            if (r2 > 0) goto L_0x0135
            r15 = r22
            goto L_0x0137
        L_0x0135:
            r15 = r16
        L_0x0137:
            r0.put(r12, r15)
            goto L_0x0144
        L_0x013b:
            r18 = r10
            r10 = 0
            r0 = 3
            java.lang.String r2 = "always active purpose not updated"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r7, r2)
        L_0x0144:
            int r13 = r13 + 1
            r2 = r20
            r3 = r21
            r10 = r18
            r8 = 0
            goto L_0x004a
        L_0x014f:
            r5.put(r9, r6)
            r2 = r20
            r2.put(r4, r5)
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.j.b(org.json.JSONObject, org.json.JSONObject, boolean):boolean");
    }
}
