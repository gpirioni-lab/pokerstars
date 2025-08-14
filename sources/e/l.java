package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import h.d;
import h.e;
import h.f;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y.b;

public class l {

    /* renamed from: a  reason: collision with root package name */
    public Context f11011a;

    /* renamed from: b  reason: collision with root package name */
    public JSONObject f11012b = new JSONObject();

    /* renamed from: c  reason: collision with root package name */
    public JSONObject f11013c = new JSONObject();

    /* renamed from: d  reason: collision with root package name */
    public SharedPreferences f11014d;

    /* renamed from: e  reason: collision with root package name */
    public e f11015e;

    /* renamed from: f  reason: collision with root package name */
    public String f11016f;

    /* renamed from: g  reason: collision with root package name */
    public z f11017g;

    public l(@NonNull Context context) {
        f fVar;
        this.f11011a = context;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f11014d = z10 ? fVar : sharedPreferences;
        this.f11015e = new e(context);
        this.f11017g = new z(context);
    }

    @NonNull
    public final String a() {
        String string = this.f11015e.f11542a.a().getString("OTT_PARENT_CHILD_GROUPS", "");
        String string2 = this.f11014d.getString("OTT_CONSENT_STATUS", "");
        String string3 = this.f11015e.f11542a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        if (!c.o(string3)) {
            JSONObject jSONObject3 = new JSONObject(string3);
            if (jSONObject3.has("purposes")) {
                jSONObject = jSONObject3.getJSONObject("purposes");
            }
            if (jSONObject3.has("special_feature_opt_ins")) {
                jSONObject2 = jSONObject3.getJSONObject("special_feature_opt_ins");
            }
        }
        JSONObject jSONObject4 = new JSONObject();
        if (!c.o(string)) {
            jSONObject4 = new JSONObject(string);
        }
        JSONObject jSONObject5 = new JSONObject();
        Iterator<String> keys = jSONObject4.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONArray jSONArray = jSONObject4.getJSONArray(next);
            JSONArray jSONArray2 = new JSONArray();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string4 = jSONArray.getString(i10);
                if (this.f11015e.d(string4, string2) && n(jSONObject, jSONObject2, string4)) {
                    jSONArray2.put(string4);
                }
            }
            jSONObject5.put(next, jSONArray2);
        }
        return jSONObject5.toString();
    }

    @Nullable
    public String b(@NonNull String str) {
        JSONObject jSONObject = new JSONObject(this.f11015e.f11542a.a().getString("DOMAIN_PARENT_ID_MAP", ""));
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }

    @VisibleForTesting
    public void c(@NonNull t tVar, @NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        for (int i10 = 0; i10 < jSONObject2.length(); i10++) {
            String string = jSONObject2.names().getString(i10);
            if (tVar.y(string)) {
                jSONObject.getJSONObject(tVar.t(string)).put(t.r(string), jSONObject2.getInt(string));
            }
        }
        OTLogger.a(3, "CustomGroupDetails", "IAB purposes updated : " + jSONObject);
    }

    public void d(@NonNull String str, @NonNull String str2, boolean z10, @NonNull OTVendorUtils oTVendorUtils, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        f fVar;
        boolean z11;
        f fVar2;
        Context context = this.f11011a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z11 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            fVar2 = fVar;
        } else {
            fVar2 = sharedPreferences;
        }
        if (fVar2.getBoolean("OT_GENERAL_VENDORS_CONFIGURED", false)) {
            if (z11) {
                sharedPreferences = fVar;
            }
            if (sharedPreferences.getBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", false)) {
                if (c.o(this.f11016f)) {
                    try {
                        this.f11016f = a();
                    } catch (JSONException unused) {
                        OTLogger.a(6, "CustomGroupDetails", "Error on creating valid consent able parent child map.");
                    }
                }
                oTVendorUtils.updateVendorConsentStatusBasedOnCategoryStatus(str, str2, this.f11016f, z10, oTPublishersHeadlessSDK);
                return;
            }
        }
        OTLogger.a(5, "GeneralVendors", "Cannot update consent for the Vendor ID:General Vendor data with opt-out not found in template settings");
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x01a2 A[Catch:{ JSONException -> 0x01fd }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(@androidx.annotation.NonNull java.lang.String r18, @androidx.annotation.Nullable org.json.JSONObject r19, boolean r20) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            java.lang.String r2 = "vendorListVersion"
            java.lang.String r3 = "OTT_IAB_CONSENTABLE_PURPOSES"
            java.lang.String r4 = ""
            java.lang.String r5 = "CustomGroupDetails"
            r8 = 4
            r9 = 0
            if (r20 == 0) goto L_0x00f3
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "updated IAB user choices"
            r10.append(r11)
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r5, r10)
            android.content.SharedPreferences r10 = r1.f11014d
            android.content.SharedPreferences$Editor r10 = r10.edit()
            android.content.SharedPreferences$Editor r0 = r10.putString(r3, r0)
            r0.apply()
            if (r19 == 0) goto L_0x0046
            android.content.SharedPreferences r0 = r1.f11014d
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r3 = r19.toString()
            java.lang.String r10 = "OT_IAB_ACTIVE_VENDORLIST"
            android.content.SharedPreferences$Editor r0 = r0.putString(r10, r3)
            r0.apply()
        L_0x0046:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "is IAB enabled : "
            r0.append(r3)
            android.content.Context r3 = r1.f11011a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "com.onetrust.otpublishers.headless.preference"
            r10.append(r11)
            java.lang.String r12 = "OTT_DEFAULT_USER"
            r10.append(r12)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r3.getSharedPreferences(r10, r9)
            h.d r13 = new h.d
            r13.<init>(r3, r12, r9)
            android.content.SharedPreferences r13 = r13.a()
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            java.lang.String r15 = r14.toString()
            java.lang.String r6 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r13 = r13.getString(r6, r15)
            boolean r13 = e.x.v(r13, r9)
            java.lang.String r15 = "OT_ACTIVE_PROFILE_ID"
            if (r13 == 0) goto L_0x0091
            java.lang.String r13 = r10.getString(r15, r4)
            h.f r7 = new h.f
            r7.<init>(r3, r10, r13)
            r3 = 1
            goto L_0x0093
        L_0x0091:
            r3 = 0
            r7 = 0
        L_0x0093:
            if (r3 == 0) goto L_0x0096
            r10 = r7
        L_0x0096:
            java.lang.String r3 = "IS_IAB2_TEMPLATE"
            boolean r7 = r10.getBoolean(r3, r9)
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r5, r0)
            android.content.Context r0 = r1.f11011a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r11)
            r5.append(r12)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r9)
            h.d r7 = new h.d
            r7.<init>(r0, r12, r9)
            android.content.SharedPreferences r7 = r7.a()
            java.lang.String r10 = r14.toString()
            java.lang.String r6 = r7.getString(r6, r10)
            boolean r6 = e.x.v(r6, r9)
            if (r6 == 0) goto L_0x00dd
            java.lang.String r6 = r5.getString(r15, r4)
            h.f r7 = new h.f
            r7.<init>(r0, r5, r6)
            r0 = 1
            goto L_0x00df
        L_0x00dd:
            r0 = 0
            r7 = 0
        L_0x00df:
            if (r0 == 0) goto L_0x00e2
            r5 = r7
        L_0x00e2:
            boolean r0 = r5.getBoolean(r3, r9)
            if (r0 == 0) goto L_0x0125
            e.t r0 = new e.t
            android.content.Context r3 = r1.f11011a
            r0.<init>(r3)
            r0.j(r3)
            goto L_0x0125
        L_0x00f3:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "updated IAB user choices "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r5, r6)
            android.content.SharedPreferences r5 = r1.f11014d
            android.content.SharedPreferences$Editor r5 = r5.edit()
            android.content.SharedPreferences$Editor r0 = r5.putString(r3, r0)
            r0.apply()
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r1.f11013c = r0
            e.t r0 = new e.t
            android.content.Context r3 = r1.f11011a
            r0.<init>(r3)
            r0.j(r3)
        L_0x0125:
            android.content.Context r3 = r1.f11011a
            h.e r0 = r1.f11015e
            boolean r5 = r0.z()
            if (r5 == 0) goto L_0x0216
            org.json.JSONObject r5 = r0.b()
            r6 = 6
            h.d r0 = r0.f11542a     // Catch:{ JSONException -> 0x014f }
            android.content.SharedPreferences r0 = r0.a()     // Catch:{ JSONException -> 0x014f }
            java.lang.String r7 = "OT_GOOGLE_VENDOR_DATA"
            r10 = 0
            java.lang.String r0 = r0.getString(r7, r10)     // Catch:{ JSONException -> 0x014d }
            boolean r7 = b.c.o(r0)     // Catch:{ JSONException -> 0x014d }
            if (r7 != 0) goto L_0x016b
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x014d }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x014d }
            goto L_0x016c
        L_0x014d:
            r0 = move-exception
            goto L_0x0151
        L_0x014f:
            r0 = move-exception
            r10 = 0
        L_0x0151:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r11 = "error while getting culture data json on getGoogleVendorsData, err: "
            r7.append(r11)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            java.lang.String r7 = "OneTrust"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r7, r0)
        L_0x016b:
            r7 = r10
        L_0x016c:
            java.lang.String r10 = "GoogleVendorHelper"
            if (r5 != 0) goto L_0x0178
            java.lang.String r0 = "Google additional string not generated: Google vendor data is null"
            r2 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r10, r0)     // Catch:{ JSONException -> 0x01fd }
            goto L_0x0216
        L_0x0178:
            java.lang.String r0 = "1"
            if (r7 == 0) goto L_0x0187
            boolean r11 = r7.has(r2)     // Catch:{ JSONException -> 0x01fd }
            if (r11 == 0) goto L_0x0187
            java.lang.String r2 = r7.getString(r2)     // Catch:{ JSONException -> 0x01fd }
            goto L_0x0188
        L_0x0187:
            r2 = r0
        L_0x0188:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01fd }
            r7.<init>()     // Catch:{ JSONException -> 0x01fd }
            r7.append(r4)     // Catch:{ JSONException -> 0x01fd }
            r7.append(r2)     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r2 = "~"
            r7.append(r2)     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r2 = r7.toString()     // Catch:{ JSONException -> 0x01fd }
            org.json.JSONArray r4 = r5.names()     // Catch:{ JSONException -> 0x01fd }
            if (r4 == 0) goto L_0x01d7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01fd }
            r7.<init>(r2)     // Catch:{ JSONException -> 0x01fd }
            r2 = 0
            r16 = 1
        L_0x01aa:
            int r11 = r4.length()     // Catch:{ JSONException -> 0x01fd }
            if (r2 >= r11) goto L_0x01d3
            java.lang.String r11 = r4.getString(r2)     // Catch:{ JSONException -> 0x01fd }
            org.json.JSONObject r12 = r5.getJSONObject(r11)     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r13 = "consent"
            java.lang.String r12 = r12.getString(r13)     // Catch:{ JSONException -> 0x01fd }
            boolean r12 = r0.equalsIgnoreCase(r12)     // Catch:{ JSONException -> 0x01fd }
            if (r12 == 0) goto L_0x01d0
            if (r16 != 0) goto L_0x01cb
            java.lang.String r12 = "."
            r7.append(r12)     // Catch:{ JSONException -> 0x01fd }
        L_0x01cb:
            r7.append(r11)     // Catch:{ JSONException -> 0x01fd }
            r16 = 0
        L_0x01d0:
            int r2 = r2 + 1
            goto L_0x01aa
        L_0x01d3:
            java.lang.String r2 = r7.toString()     // Catch:{ JSONException -> 0x01fd }
        L_0x01d7:
            android.content.SharedPreferences r0 = android.preference.PreferenceManager.getDefaultSharedPreferences(r3)     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r3 = "IABTCF_AddtlConsent"
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x01fd }
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)     // Catch:{ JSONException -> 0x01fd }
            r0.apply()     // Catch:{ JSONException -> 0x01fd }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x01fd }
            r0.<init>()     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r3 = "Google consent string, IABTCF_AddtlConsent = "
            r0.append(r3)     // Catch:{ JSONException -> 0x01fd }
            r0.append(r2)     // Catch:{ JSONException -> 0x01fd }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x01fd }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r10, r0)     // Catch:{ JSONException -> 0x01fd }
            goto L_0x0216
        L_0x01fd:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error on parsing google vendor status.Error message = "
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r10, r0)
        L_0x0216:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.l.e(java.lang.String, org.json.JSONObject, boolean):void");
    }

    public final void f(boolean z10) {
        String str;
        Context context = this.f11011a;
        d dVar = new d(context, "OTT_DEFAULT_USER");
        new b(context);
        if (dVar.a().getBoolean("OT_GPP_IS_ENABLED", false)) {
            str = OTGppKeys.IAB_GPP_GDPRAPPLIES;
        } else {
            str = OTIABTCFKeys.IABTCF_GDPRAPPLIES;
        }
        PreferenceManager.getDefaultSharedPreferences(this.f11011a).edit().putInt(str, z10 ? 1 : 0).apply();
        OTLogger.a(4, "CustomGroupDetails", "Setting gdprApplies value to 0.");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:95:0x02b3, code lost:
        if (0 == r23) goto L_0x02bb;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x039e  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x03a9  */
    /* JADX WARNING: Removed duplicated region for block: B:128:0x03ad  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x03cc  */
    /* JADX WARNING: Removed duplicated region for block: B:136:0x03fb A[Catch:{ JSONException -> 0x043d }] */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x03fd A[Catch:{ JSONException -> 0x043d }] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x04e8  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x0527 A[Catch:{ JSONException -> 0x0545 }] */
    /* JADX WARNING: Removed duplicated region for block: B:177:0x0573 A[Catch:{ Exception -> 0x05a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0575 A[Catch:{ Exception -> 0x05a9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x05a2  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x05fc  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0607  */
    /* JADX WARNING: Removed duplicated region for block: B:194:0x060b  */
    /* JADX WARNING: Removed duplicated region for block: B:197:0x0614  */
    /* JADX WARNING: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x01b1  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0241  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void g(boolean r26, boolean r27) {
        /*
            r25 = this;
            r1 = r25
            r2 = r26
            java.lang.String r3 = "OTConsentChanges"
            java.lang.String r4 = "LastReconsentDate"
            android.content.SharedPreferences r0 = r1.f11014d
            java.lang.String r5 = "OTT_CONSENT_STATUS"
            java.lang.String r6 = ""
            java.lang.String r5 = r0.getString(r5, r6)
            android.content.SharedPreferences r0 = r1.f11014d
            java.lang.String r7 = "OT_INTERNAL_SDK_STATUS_MAP"
            java.lang.String r7 = r0.getString(r7, r6)
            f.d r8 = new f.d
            android.content.Context r0 = r1.f11011a
            r8.<init>(r0)
            r10 = 6
            if (r5 != 0) goto L_0x0026
        L_0x0024:
            r11 = 0
            goto L_0x0051
        L_0x0026:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x002d }
            r0.<init>(r5)     // Catch:{ JSONException -> 0x002d }
            r11 = r0
            goto L_0x0051
        L_0x002d:
            r0 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Error in converting stringJSONObjectValue : "
            r11.append(r12)
            r11.append(r5)
            java.lang.String r12 = " to JSONObject. Error msg = "
            r11.append(r12)
            java.lang.String r0 = r0.getMessage()
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            java.lang.String r11 = "OTUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r11, r0)
            goto L_0x0024
        L_0x0051:
            boolean r12 = r1.k(r8)
            android.content.Context r0 = r1.f11011a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "com.onetrust.otpublishers.headless.preference"
            r13.append(r14)
            java.lang.String r15 = "OTT_DEFAULT_USER"
            r13.append(r15)
            java.lang.String r13 = r13.toString()
            r9 = 0
            android.content.SharedPreferences r13 = r0.getSharedPreferences(r13, r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r14)
            r10.append(r15)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r0.getSharedPreferences(r10, r9)
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r9 = r16.toString()
            r16 = r8
            java.lang.String r8 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r9 = r10.getString(r8, r9)
            r10 = 0
            boolean r9 = e.x.v(r9, r10)
            java.lang.String r10 = "OT_ACTIVE_PROFILE_ID"
            r17 = r4
            if (r9 == 0) goto L_0x00a6
            java.lang.String r9 = r13.getString(r10, r6)
            h.f r4 = new h.f
            r4.<init>(r0, r13, r9)
            r0 = 1
            goto L_0x00a8
        L_0x00a6:
            r0 = 0
            r4 = 0
        L_0x00a8:
            if (r0 == 0) goto L_0x00ab
            r13 = r4
        L_0x00ab:
            java.lang.String r4 = "IS_IAB2_TEMPLATE"
            r9 = 0
            boolean r0 = r13.getBoolean(r4, r9)
            java.lang.String r13 = "CustomGroupDetails"
            if (r0 == 0) goto L_0x0191
            if (r27 != 0) goto L_0x0191
            e.t r0 = new e.t
            android.content.Context r9 = r1.f11011a
            r0.<init>(r9)
            android.content.SharedPreferences r9 = r1.f11014d
            r18 = r4
            java.lang.String r4 = "OTT_IAB_CONSENTABLE_PURPOSES"
            java.lang.String r4 = r9.getString(r4, r6)
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            r19 = r9
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0167 }
            r9.<init>(r4)     // Catch:{ JSONException -> 0x0167 }
            org.json.JSONObject r4 = r1.f11012b     // Catch:{ JSONException -> 0x015d }
            int r4 = r4.length()     // Catch:{ JSONException -> 0x015d }
            if (r4 <= 0) goto L_0x00e5
            org.json.JSONObject r4 = r1.f11012b     // Catch:{ JSONException -> 0x015d }
            r1.c(r0, r9, r4)     // Catch:{ JSONException -> 0x015d }
            r20 = r3
            goto L_0x00ed
        L_0x00e5:
            java.lang.String r4 = "No IAB groups are updated"
            r20 = r3
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r13, r4)     // Catch:{ JSONException -> 0x015b }
        L_0x00ed:
            org.json.JSONObject r3 = r1.f11013c     // Catch:{ JSONException -> 0x015b }
            int r3 = r3.length()     // Catch:{ JSONException -> 0x015b }
            if (r3 <= 0) goto L_0x013b
            r3 = 0
        L_0x00f6:
            org.json.JSONObject r4 = r1.f11013c     // Catch:{ JSONException -> 0x015b }
            int r4 = r4.length()     // Catch:{ JSONException -> 0x015b }
            if (r3 >= r4) goto L_0x013b
            org.json.JSONObject r4 = r1.f11013c     // Catch:{ JSONException -> 0x015b }
            org.json.JSONArray r4 = r4.names()     // Catch:{ JSONException -> 0x015b }
            java.lang.String r4 = r4.getString(r3)     // Catch:{ JSONException -> 0x015b }
            boolean r19 = r0.y(r4)     // Catch:{ JSONException -> 0x015b }
            if (r19 == 0) goto L_0x012c
            r21 = r0
            java.lang.String r0 = "purposeLegitimateInterests"
            org.json.JSONObject r0 = r9.getJSONObject(r0)     // Catch:{ JSONException -> 0x015b }
            r22 = r9
            java.lang.String r9 = e.t.r(r4)     // Catch:{ JSONException -> 0x0128 }
            r23 = r6
            org.json.JSONObject r6 = r1.f11013c     // Catch:{ JSONException -> 0x0159 }
            int r4 = r6.getInt(r4)     // Catch:{ JSONException -> 0x0159 }
            r0.put(r9, r4)     // Catch:{ JSONException -> 0x0159 }
            goto L_0x0132
        L_0x0128:
            r0 = move-exception
            r23 = r6
            goto L_0x0164
        L_0x012c:
            r21 = r0
            r23 = r6
            r22 = r9
        L_0x0132:
            int r3 = r3 + 1
            r0 = r21
            r9 = r22
            r6 = r23
            goto L_0x00f6
        L_0x013b:
            r23 = r6
            r22 = r9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0159 }
            r0.<init>()     // Catch:{ JSONException -> 0x0159 }
            java.lang.String r3 = "Saved Purpose Legitimate Interests Changes: "
            r0.append(r3)     // Catch:{ JSONException -> 0x0159 }
            org.json.JSONObject r3 = r1.f11013c     // Catch:{ JSONException -> 0x0159 }
            r0.append(r3)     // Catch:{ JSONException -> 0x0159 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0159 }
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r13, r0)     // Catch:{ JSONException -> 0x0159 }
            r9 = r22
            goto L_0x0187
        L_0x0159:
            r0 = move-exception
            goto L_0x0164
        L_0x015b:
            r0 = move-exception
            goto L_0x0160
        L_0x015d:
            r0 = move-exception
            r20 = r3
        L_0x0160:
            r23 = r6
            r22 = r9
        L_0x0164:
            r9 = r22
            goto L_0x016e
        L_0x0167:
            r0 = move-exception
            r20 = r3
            r23 = r6
            r9 = r19
        L_0x016e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Error while updating IAB group consent object "
            r3.append(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r13, r0)
        L_0x0187:
            java.lang.String r0 = r9.toString()
            r3 = 0
            r4 = 0
            r1.e(r0, r3, r4)
            goto L_0x0198
        L_0x0191:
            r20 = r3
            r18 = r4
            r23 = r6
            r3 = 0
        L_0x0198:
            if (r27 != 0) goto L_0x01a5
            boolean r0 = b.c.o(r7)
            if (r0 != 0) goto L_0x01a5
            e.z r0 = r1.f11017g
            r0.g(r7)
        L_0x01a5:
            org.json.JSONObject r0 = r1.f11012b
            int r0 = r0.length()
            r4 = 2
            java.lang.String r6 = "0"
            r9 = 4
            if (r0 <= 0) goto L_0x0241
            org.json.JSONObject r7 = r1.f11012b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r11 = "saved consent changes = "
            r0.append(r11)
            org.json.JSONObject r11 = r1.f11012b
            java.lang.String r11 = r11.toString()
            r0.append(r11)
            java.lang.String r11 = ". resetting keys."
            r0.append(r11)
            java.lang.String r0 = r0.toString()
            r11 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r13, r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            r1.f11012b = r0
            org.json.JSONObject r11 = new org.json.JSONObject
            r11.<init>()
            boolean r0 = r1.l(r5, r7, r11)     // Catch:{ JSONException -> 0x01e4 }
            goto L_0x0200
        L_0x01e4:
            r0 = move-exception
            r5 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "Error while updating consents, e: "
            r0.append(r3)
            java.lang.String r3 = r5.toString()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r13, r0)
            r0 = 0
        L_0x0200:
            e.j r3 = new e.j
            android.content.Context r5 = r1.f11011a
            r3.<init>(r5)
            r3.a(r7, r2)
            if (r12 == 0) goto L_0x0216
            e.g r0 = new e.g     // Catch:{ Exception -> 0x0214 }
            android.content.Context r2 = r1.f11011a     // Catch:{ Exception -> 0x0214 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0214 }
            goto L_0x0220
        L_0x0214:
            r0 = move-exception
            goto L_0x0224
        L_0x0216:
            if (r0 == 0) goto L_0x023d
            e.g r0 = new e.g     // Catch:{ Exception -> 0x0214 }
            android.content.Context r2 = r1.f11011a     // Catch:{ Exception -> 0x0214 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x0214 }
            r7 = r11
        L_0x0220:
            r0.b(r7)     // Catch:{ Exception -> 0x0214 }
            goto L_0x023d
        L_0x0224:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error while getting domaindata, err : "
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)
        L_0x023d:
            r3 = r23
            goto L_0x0365
        L_0x0241:
            if (r11 == 0) goto L_0x035d
            e.j r0 = new e.j
            android.content.Context r3 = r1.f11011a
            r0.<init>(r3)
            r0.a(r11, r2)
            if (r12 != 0) goto L_0x02b9
            android.content.Context r0 = r1.f11011a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r3 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r3)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r14)
            r5.append(r15)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r3)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.String r12 = r12.toString()
            java.lang.String r5 = r5.getString(r8, r12)
            boolean r5 = e.x.v(r5, r3)
            if (r5 == 0) goto L_0x0295
            r3 = r23
            java.lang.String r5 = r2.getString(r10, r3)
            h.f r12 = new h.f
            r12.<init>(r0, r2, r5)
            r0 = 1
            goto L_0x0299
        L_0x0295:
            r3 = r23
            r0 = 0
            r12 = 0
        L_0x0299:
            if (r0 == 0) goto L_0x029c
            r2 = r12
        L_0x029c:
            java.lang.String r0 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r0 = r2.getString(r0, r6)
            boolean r2 = b.c.o(r0)
            r21 = 0
            if (r2 == 0) goto L_0x02ad
            r23 = r21
            goto L_0x02b1
        L_0x02ad:
            long r23 = java.lang.Long.parseLong(r0)
        L_0x02b1:
            int r0 = (r21 > r23 ? 1 : (r21 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x02b6
            goto L_0x02bb
        L_0x02b6:
            r2 = 6
            goto L_0x0356
        L_0x02b9:
            r3 = r23
        L_0x02bb:
            e.g r0 = new e.g
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.b(r11)
            android.content.Context r0 = r1.f11011a     // Catch:{ JSONException -> 0x0350 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0350 }
            r2.<init>(r7)     // Catch:{ JSONException -> 0x0350 }
            boolean r5 = b.a.d(r2)     // Catch:{ JSONException -> 0x0350 }
            if (r5 == 0) goto L_0x02d3
            goto L_0x02b6
        L_0x02d3:
            java.util.Iterator r5 = r2.keys()     // Catch:{ JSONException -> 0x0326 }
        L_0x02d7:
            boolean r7 = r5.hasNext()     // Catch:{ JSONException -> 0x0326 }
            if (r7 == 0) goto L_0x02b6
            java.lang.Object r7 = r5.next()     // Catch:{ JSONException -> 0x0326 }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ JSONException -> 0x0326 }
            int r11 = r2.getInt(r7)     // Catch:{ JSONException -> 0x0326 }
            if (r4 != r11) goto L_0x02ea
            r11 = 1
        L_0x02ea:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0326 }
            r12.<init>()     // Catch:{ JSONException -> 0x0326 }
            java.lang.String r4 = "Sending "
            r12.append(r4)     // Catch:{ JSONException -> 0x0326 }
            r12.append(r7)     // Catch:{ JSONException -> 0x0326 }
            java.lang.String r4 = " broadcast, value = "
            r12.append(r4)     // Catch:{ JSONException -> 0x0326 }
            r12.append(r11)     // Catch:{ JSONException -> 0x0326 }
            java.lang.String r4 = r12.toString()     // Catch:{ JSONException -> 0x0326 }
            r12 = r20
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r12, r4)     // Catch:{ JSONException -> 0x0324 }
            android.content.Intent r4 = new android.content.Intent     // Catch:{ JSONException -> 0x0324 }
            r4.<init>(r7)     // Catch:{ JSONException -> 0x0324 }
            java.lang.String r7 = "OTT_EVENT_STATUS"
            r4.putExtra(r7, r11)     // Catch:{ JSONException -> 0x0324 }
            android.content.Context r7 = r0.getApplicationContext()     // Catch:{ JSONException -> 0x0324 }
            java.lang.String r7 = r7.getPackageName()     // Catch:{ JSONException -> 0x0324 }
            r4.setPackage(r7)     // Catch:{ JSONException -> 0x0324 }
            r0.sendBroadcast(r4)     // Catch:{ JSONException -> 0x0324 }
            r20 = r12
            r4 = 2
            goto L_0x02d7
        L_0x0324:
            r0 = move-exception
            goto L_0x0329
        L_0x0326:
            r0 = move-exception
            r12 = r20
        L_0x0329:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0350 }
            r4.<init>()     // Catch:{ JSONException -> 0x0350 }
            java.lang.String r5 = "error in broadcasting SDK status. err = "
            r4.append(r5)     // Catch:{ JSONException -> 0x0350 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x0350 }
            r4.append(r0)     // Catch:{ JSONException -> 0x0350 }
            java.lang.String r0 = " changedConsents = "
            r4.append(r0)     // Catch:{ JSONException -> 0x0350 }
            java.lang.String r0 = r2.toString()     // Catch:{ JSONException -> 0x0350 }
            r4.append(r0)     // Catch:{ JSONException -> 0x0350 }
            java.lang.String r0 = r4.toString()     // Catch:{ JSONException -> 0x0350 }
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r12, r0)     // Catch:{ JSONException -> 0x0350 }
            goto L_0x02b6
        L_0x0350:
            java.lang.String r0 = "Error while broadcasting SDK without any modification"
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)
        L_0x0356:
            r0 = 5
            java.lang.String r4 = "save consent status called without modifying anything"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r13, r4)
            goto L_0x0365
        L_0x035d:
            r3 = r23
            r2 = 6
            java.lang.String r0 = "Empty consent object "
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)
        L_0x0365:
            android.content.Context r0 = r1.f11011a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r4 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r4)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r14)
            r5.append(r15)
            java.lang.String r5 = r5.toString()
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r4)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r7 = r7.toString()
            java.lang.String r5 = r5.getString(r8, r7)
            boolean r5 = e.x.v(r5, r4)
            if (r5 == 0) goto L_0x03a9
            java.lang.String r4 = r2.getString(r10, r3)
            h.f r5 = new h.f
            r5.<init>(r0, r2, r4)
            r0 = 1
            goto L_0x03ab
        L_0x03a9:
            r0 = 0
            r5 = 0
        L_0x03ab:
            if (r0 == 0) goto L_0x03ae
            r2 = r5
        L_0x03ae:
            android.content.SharedPreferences$Editor r0 = r2.edit()
            java.lang.String r2 = "OTT_USER_CONSENT_STATUS"
            r4 = 1
            android.content.SharedPreferences$Editor r0 = r0.putInt(r2, r4)
            r0.apply()
            h.e r0 = r1.f11015e
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r2 = "isServiceSpecific"
            boolean r0 = r0.getBoolean(r2, r4)
            if (r0 != 0) goto L_0x03d9
            android.content.SharedPreferences r0 = r1.f11014d
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r2, r4)
            r0.apply()
        L_0x03d9:
            android.content.SharedPreferences r0 = r1.f11014d
            java.lang.String r2 = "OT_UI_VALID_GROUP_IDS"
            java.lang.String r5 = "{}"
            java.lang.String r0 = r0.getString(r2, r5)
            android.content.SharedPreferences r2 = r1.f11014d
            java.lang.String r7 = "OT_ALL_CONSENTED_GROUPS"
            java.lang.String r2 = r2.getString(r7, r5)
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ JSONException -> 0x043d }
            r5.<init>(r2)     // Catch:{ JSONException -> 0x043d }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x043d }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x043d }
            boolean r0 = b.a.d(r5)     // Catch:{ JSONException -> 0x043d }
            if (r0 == 0) goto L_0x03fd
            r5 = r2
            goto L_0x042b
        L_0x03fd:
            int r0 = r5.length()     // Catch:{ JSONException -> 0x043d }
            if (r0 <= 0) goto L_0x042b
            boolean r0 = b.a.d(r2)     // Catch:{ JSONException -> 0x043d }
            if (r0 != 0) goto L_0x042b
            org.json.JSONArray r0 = r2.names()     // Catch:{ JSONException -> 0x043d }
            boolean r2 = b.a.c(r0)     // Catch:{ JSONException -> 0x043d }
            if (r2 != 0) goto L_0x042b
            r2 = 0
        L_0x0414:
            int r11 = r0.length()     // Catch:{ JSONException -> 0x043d }
            if (r2 >= r11) goto L_0x042b
            java.lang.String r11 = r0.getString(r2)     // Catch:{ JSONException -> 0x043d }
            boolean r12 = r5.has(r11)     // Catch:{ JSONException -> 0x043d }
            if (r12 != 0) goto L_0x0428
            r12 = -1
            r5.put(r11, r12)     // Catch:{ JSONException -> 0x043d }
        L_0x0428:
            int r2 = r2 + 1
            goto L_0x0414
        L_0x042b:
            android.content.SharedPreferences r0 = r1.f11014d     // Catch:{ JSONException -> 0x043d }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x043d }
            java.lang.String r2 = r5.toString()     // Catch:{ JSONException -> 0x043d }
            android.content.SharedPreferences$Editor r0 = r0.putString(r7, r2)     // Catch:{ JSONException -> 0x043d }
            r0.apply()     // Catch:{ JSONException -> 0x043d }
            goto L_0x0453
        L_0x043d:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "updateHasGroupConfigChangedFlag:"
            r2.append(r5)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)
        L_0x0453:
            r25.q()
            h.e r0 = r1.f11015e
            long r11 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = java.lang.String.valueOf(r11)
            r0.m(r2)
            z.d r0 = new z.d
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.a()
            z.a r0 = new z.a
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.b()
            z.f r0 = new z.f
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.b()
            z.b r0 = new z.b
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.a()
            z.c r0 = new z.c
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.a()
            z.e r0 = new z.e
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.a()
            y.c r0 = new y.c
            android.content.Context r2 = r1.f11011a
            r0.<init>(r2)
            r0.d()
            h.e r0 = r1.f11015e
            java.lang.String r0 = r0.p()
            android.content.Context r2 = r1.f11011a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r14)
            r5.append(r15)
            java.lang.String r5 = r5.toString()
            r7 = 0
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r7)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r14)
            r11.append(r15)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r2.getSharedPreferences(r11, r7)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.String r12 = r12.toString()
            java.lang.String r11 = r11.getString(r8, r12)
            boolean r11 = e.x.v(r11, r7)
            if (r11 == 0) goto L_0x0511
            java.lang.String r7 = r5.getString(r10, r3)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r11.append(r12)
            i.e r12 = new i.e
            r12.<init>(r2)
            java.lang.String r7 = r12.p(r7)
            r11.append(r7)
            java.lang.String r7 = r11.toString()
            r11 = 0
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r7, r11)
            r5.edit()
            r2.edit()
        L_0x0511:
            if (r0 == 0) goto L_0x0560
            boolean r2 = b.c.o(r0)
            if (r2 == 0) goto L_0x051a
            goto L_0x0560
        L_0x051a:
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0545 }
            r2.<init>(r0)     // Catch:{ JSONException -> 0x0545 }
            r5 = r17
            boolean r0 = r2.has(r5)     // Catch:{ JSONException -> 0x0545 }
            if (r0 == 0) goto L_0x0560
            boolean r0 = r2.isNull(r5)     // Catch:{ JSONException -> 0x0545 }
            if (r0 != 0) goto L_0x0536
            java.lang.Object r0 = r2.get(r5)     // Catch:{ JSONException -> 0x0545 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0545 }
            goto L_0x0537
        L_0x0536:
            r0 = r3
        L_0x0537:
            boolean r7 = b.c.o(r0)     // Catch:{ JSONException -> 0x0545 }
            if (r7 == 0) goto L_0x0543
            boolean r2 = r2.isNull(r5)     // Catch:{ JSONException -> 0x0545 }
            if (r2 != 0) goto L_0x0560
        L_0x0543:
            r6 = r0
            goto L_0x0560
        L_0x0545:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Error on get re-consent date, msg = "
            r2.append(r5)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "ShowBanner"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r2, r0)
        L_0x0560:
            r2 = r16
            r2.b(r6)
            e.o r0 = new e.o     // Catch:{ Exception -> 0x05a9 }
            android.content.Context r2 = r1.f11011a     // Catch:{ Exception -> 0x05a9 }
            r0.<init>(r2)     // Catch:{ Exception -> 0x05a9 }
            r2 = 2
            com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel r2 = r0.a(r2)     // Catch:{ Exception -> 0x05a9 }
            if (r2 != 0) goto L_0x0575
            r0 = 0
            goto L_0x05a0
        L_0x0575:
            java.lang.String r5 = r2.country     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r6 = r2.state     // Catch:{ Exception -> 0x05a9 }
            r7 = 3
            r0.b(r7, r5, r6)     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r0 = "GLDataHandler"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x05a9 }
            r5.<init>()     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r6 = "Consent given location saved as country:"
            r5.append(r6)     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r6 = r2.country     // Catch:{ Exception -> 0x05a9 }
            r5.append(r6)     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r6 = " state:"
            r5.append(r6)     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r2 = r2.state     // Catch:{ Exception -> 0x05a9 }
            r5.append(r2)     // Catch:{ Exception -> 0x05a9 }
            java.lang.String r2 = r5.toString()     // Catch:{ Exception -> 0x05a9 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r0, r2)     // Catch:{ Exception -> 0x05a9 }
            r0 = 1
        L_0x05a0:
            if (r0 != 0) goto L_0x05c3
            java.lang.String r0 = "Consented location update failed, data downloaded location is empty."
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)     // Catch:{ Exception -> 0x05a9 }
            goto L_0x05c3
        L_0x05a9:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "Error on saving consented location. Error msg = "
            r2.append(r5)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r13, r0)
        L_0x05c3:
            android.content.Context r0 = r1.f11011a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r14)
            r2.append(r15)
            java.lang.String r2 = r2.toString()
            r5 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r14)
            r6.append(r15)
            java.lang.String r6 = r6.toString()
            android.content.SharedPreferences r6 = r0.getSharedPreferences(r6, r5)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            java.lang.String r7 = r7.toString()
            java.lang.String r6 = r6.getString(r8, r7)
            boolean r6 = e.x.v(r6, r5)
            if (r6 == 0) goto L_0x0607
            java.lang.String r3 = r2.getString(r10, r3)
            h.f r9 = new h.f
            r9.<init>(r0, r2, r3)
            r10 = 1
            goto L_0x0609
        L_0x0607:
            r9 = 0
            r10 = 0
        L_0x0609:
            if (r10 == 0) goto L_0x060c
            r2 = r9
        L_0x060c:
            r3 = r18
            boolean r0 = r2.getBoolean(r3, r5)
            if (r0 != 0) goto L_0x0617
            r1.f(r5)
        L_0x0617:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.l.g(boolean, boolean):void");
    }

    public final void h(boolean z10, boolean z11, @NonNull JSONObject jSONObject, boolean z12) {
        String str;
        f fVar;
        boolean z13;
        f fVar2;
        boolean z14;
        String str2;
        JSONObject jSONObject2;
        boolean z15;
        f fVar3;
        boolean z16 = z10;
        JSONObject jSONObject3 = jSONObject;
        boolean z17 = z12;
        if (jSONObject.length() > 0) {
            JSONArray names = jSONObject3.getJSONObject("purposes").names();
            JSONArray names2 = jSONObject3.getJSONObject("special_feature_opt_ins").names();
            JSONArray names3 = jSONObject3.getJSONObject("stacks").names();
            String str3 = "purposeLegitimateInterests";
            JSONArray names4 = jSONObject3.getJSONObject("purposeLegitimateInterests").names();
            Context context = this.f11011a;
            String str4 = "stacks";
            JSONArray jSONArray = names3;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            String str5 = "special_feature_opt_ins";
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            Boolean bool = Boolean.FALSE;
            JSONArray jSONArray2 = names2;
            if (x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                fVar2 = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                z14 = true;
            } else {
                z14 = false;
                fVar2 = null;
            }
            if (z14) {
                sharedPreferences = fVar2;
            }
            String string = sharedPreferences.getString("OT_IAB_ACTIVE_VENDORLIST", "");
            if (!c.o(string)) {
                str2 = "Saved IAB Active Vendor List : " + string;
            } else {
                str2 = "Vendor List is empty";
            }
            OTLogger.a(3, "IABHelper", str2);
            if (c.o(string)) {
                jSONObject2 = new JSONObject();
            } else {
                jSONObject2 = new JSONObject(string);
            }
            if (!z11) {
                Context context2 = this.f11011a;
                SharedPreferences sharedPreferences3 = context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                str = "OTT_DEFAULT_USER";
                if (x.v(context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    fVar3 = new f(context2, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
                    z15 = true;
                } else {
                    fVar3 = null;
                    z15 = false;
                }
                if (z15) {
                    sharedPreferences3 = fVar3;
                }
                if (sharedPreferences3.getBoolean("IS_IAB2_TEMPLATE", false)) {
                    if (names != null && names.length() > 0) {
                        for (int i10 = 0; i10 < names.length(); i10++) {
                            jSONObject3.getJSONObject("purposes").put(names.getString(i10), z16);
                        }
                    }
                    if (jSONArray2 != null && jSONArray2.length() > 0) {
                        for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                            jSONObject3.getJSONObject(str5).put(jSONArray2.getString(i11), z16);
                        }
                    }
                    if (jSONArray != null && jSONArray.length() > 0) {
                        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                            jSONObject3.getJSONObject(str4).put(jSONArray.getString(i12), z16);
                        }
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Is interaction type reject all = ");
                    sb2.append(!z16);
                    sb2.append(" , reject all type isRejectObjectToLI = ");
                    boolean z18 = z12;
                    String str6 = str3;
                    sb2.append(z18);
                    OTLogger.a(3, "RejectAllFlow", sb2.toString());
                    if (z16 || z18) {
                        if (names4 != null && names4.length() > 0) {
                            int i13 = 0;
                            while (i13 < names4.length()) {
                                JSONArray jSONArray3 = names4;
                                if (!IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(jSONArray3.getString(i13))) {
                                    jSONObject3.getJSONObject(str6).put(jSONArray3.getString(i13), z16);
                                }
                                i13++;
                                names4 = jSONArray3;
                            }
                        }
                        for (int i14 = 0; i14 < jSONObject2.length(); i14++) {
                            JSONArray names5 = jSONObject2.names();
                            if (names5 != null) {
                                if (jSONObject2.getJSONObject(names5.get(i14).toString()).getInt(OTVendorUtils.CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(names5.get(i14).toString()).put(OTVendorUtils.CONSENT_TYPE, z16);
                                }
                                if (jSONObject2.getJSONObject(names5.get(i14).toString()).getInt(OTVendorUtils.LEGITIMATE_CONSENT_TYPE) >= 0) {
                                    jSONObject2.getJSONObject(names5.get(i14).toString()).put(OTVendorUtils.LEGITIMATE_CONSENT_TYPE, z16 ? 1 : 0);
                                }
                            }
                        }
                    }
                }
            } else {
                str = "OTT_DEFAULT_USER";
            }
            e(jSONObject.toString(), jSONObject2, true);
        } else {
            str = "OTT_DEFAULT_USER";
        }
        Context context3 = this.f11011a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append("com.onetrust.otpublishers.headless.preference");
        String str7 = str;
        sb3.append(str7);
        SharedPreferences sharedPreferences4 = context3.getSharedPreferences(sb3.toString(), 0);
        if (x.v(context3.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + str7, 0).getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            fVar = new f(context3, sharedPreferences4, sharedPreferences4.getString("OT_ACTIVE_PROFILE_ID", ""));
            z13 = true;
        } else {
            z13 = false;
            fVar = null;
        }
        if (z13) {
            sharedPreferences4 = fVar;
        }
        if (!sharedPreferences4.getBoolean("IS_IAB2_TEMPLATE", false)) {
            f(false);
        }
    }

    public final void i(boolean z10, boolean z11, boolean z12) {
        String str;
        if (this.f11015e.z() && !z11) {
            if (z10 || z12) {
                SharedPreferences sharedPreferences = this.f11014d;
                JSONObject b10 = this.f11015e.b();
                if (b10 != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        if (z10) {
                            str = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
                        } else {
                            str = SessionDescription.SUPPORTED_SDP_VERSION;
                        }
                        s.f(jSONObject, b10, str);
                        sharedPreferences.edit().putString("OT_GOOGLE_ACTIVE_VENDOR_LIST", b10.toString()).apply();
                    } catch (JSONException e10) {
                        OTLogger.a(6, "GoogleVendorHelper", "Error in updating google vendor status. Error message : " + e10.getMessage());
                    }
                }
            }
        }
    }

    public final void j(boolean z10, boolean z11, boolean z12, @Nullable String str) {
        if (z12 && !c.o(str) && str != null) {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            boolean z13 = false;
            while (keys.hasNext()) {
                String next = keys.next();
                if (jSONObject.getInt(next) == 1) {
                    z13 = true;
                } else if (jSONObject.getInt(next) == 0) {
                    z13 = false;
                }
                if (z11) {
                    this.f11017g.h(next, z13);
                } else {
                    this.f11017g.h(next, z10);
                }
            }
            this.f11017g.g(str);
        }
    }

    public final boolean k(@NonNull f.d dVar) {
        try {
            return dVar.c(this.f11015e.l());
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "error while getting old consent " + e10.getMessage());
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0048, code lost:
        if (r8 == r7) goto L_0x0051;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean l(@androidx.annotation.Nullable java.lang.String r12, @androidx.annotation.NonNull org.json.JSONObject r13, @androidx.annotation.NonNull org.json.JSONObject r14) {
        /*
            r11 = this;
            e.h r0 = new e.h
            android.content.Context r1 = r11.f11011a
            r0.<init>(r1)
            java.lang.String r1 = r0.a()
            boolean r2 = b.c.o(r12)
            if (r2 == 0) goto L_0x0017
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            goto L_0x001d
        L_0x0017:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r12)
            r12 = r2
        L_0x001d:
            java.util.Iterator r2 = r13.keys()
            r3 = 0
            r4 = 0
        L_0x0023:
            boolean r5 = r2.hasNext()
            java.lang.String r6 = "FIRST_TIME_CONSENT_LOG"
            if (r5 == 0) goto L_0x005f
            java.lang.Object r5 = r2.next()
            java.lang.String r5 = (java.lang.String) r5
            int r7 = r13.getInt(r5)
            boolean r8 = r12.has(r5)
            r9 = 1
            if (r8 == 0) goto L_0x004a
            int r8 = r12.getInt(r5)
            android.content.SharedPreferences r10 = r11.f11014d
            boolean r6 = r10.getBoolean(r6, r9)
            if (r6 != 0) goto L_0x004a
            if (r8 == r7) goto L_0x0051
        L_0x004a:
            r12.put(r5, r7)
            r14.put(r5, r7)
            r4 = 1
        L_0x0051:
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L_0x0023
            if (r7 != r9) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r9 = 0
        L_0x005b:
            r0.e(r9, r3)
            goto L_0x0023
        L_0x005f:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "consent values saved as  "
            r13.append(r14)
            r13.append(r12)
            java.lang.String r13 = r13.toString()
            r14 = 4
            java.lang.String r0 = "CustomGroupDetails"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r0, r13)
            android.content.SharedPreferences r13 = r11.f11014d
            android.content.SharedPreferences$Editor r13 = r13.edit()
            android.content.SharedPreferences$Editor r13 = r13.putBoolean(r6, r3)
            r13.apply()
            android.content.SharedPreferences r13 = r11.f11014d
            android.content.SharedPreferences$Editor r13 = r13.edit()
            java.lang.String r12 = r12.toString()
            java.lang.String r14 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r12 = r13.putString(r14, r12)
            r12.apply()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e.l.l(java.lang.String, org.json.JSONObject, org.json.JSONObject):boolean");
    }

    public final boolean m(@NonNull String str, boolean z10) {
        try {
            if (!this.f11015e.g(str)) {
                this.f11012b.put(str, z10 ? 1 : 0);
                OTLogger.a(3, "CustomGroupDetails", "Consent updated for group : " + str + " with value : " + z10);
                return true;
            }
            OTLogger.a(4, "CustomGroupDetails", "Consent not updated for Always Active group : " + str);
            return false;
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "error in updating consent status. err = " + e10.getMessage());
            return false;
        }
    }

    @VisibleForTesting
    public boolean n(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if (str.startsWith("IAB") || str.startsWith("ISF")) {
            return jSONObject.has(t.r(str)) || (str.startsWith("ISF") && jSONObject2.has(t.r(str)));
        }
    }

    public final boolean o(boolean z10, boolean z11, boolean z12, @Nullable JSONArray jSONArray, JSONObject jSONObject) {
        boolean z13;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject.has("purposes")) {
            jSONObject2 = jSONObject.getJSONObject("purposes");
        }
        JSONObject jSONObject3 = new JSONObject();
        if (jSONObject.has("special_feature_opt_ins")) {
            jSONObject3 = jSONObject.getJSONObject("special_feature_opt_ins");
        }
        if (jSONArray == null || jSONArray.length() <= 0) {
            OTLogger.a(6, "CustomGroupDetails", "No categories found to update");
            return z12;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            String string = jSONArray.getString(i10);
            if (n(jSONObject2, jSONObject3, string)) {
                if (!z11) {
                    z13 = z10;
                } else if (this.f11015e.a(string) == 1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                s(string, z13);
            }
        }
        return true;
    }

    public int p(@NonNull String str) {
        try {
            return this.f11012b.has(str) ? this.f11012b.getInt(str) : this.f11015e.a(str);
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Consent " + e10.getMessage());
            return -1;
        }
    }

    public void q() {
        if (this.f11014d.getBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false)) {
            this.f11014d.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", false).apply();
        }
    }

    public void r(boolean z10, boolean z11) {
        String string = this.f11014d.getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        this.f11014d.getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string2 = this.f11014d.getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        if (!this.f11014d.contains("OT_GROUP_ID_OBJECT")) {
            x.t(this.f11015e.u(), this.f11014d);
        }
        String string3 = this.f11014d.getString("OT_GROUP_ID_OBJECT", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!c.o(string3)) {
                jSONObject = new JSONObject(string3);
            }
            JSONObject jSONObject2 = new JSONObject();
            if (!c.o(string)) {
                jSONObject2 = new JSONObject(string);
            }
            JSONObject jSONObject3 = jSONObject2;
            boolean o10 = o(z10, z11, false, jSONObject.names(), jSONObject3);
            boolean z12 = !"LIActiveIfLegalBasis".equalsIgnoreCase(new d(this.f11011a, "OTT_DEFAULT_USER").a().getString("OT_SDK_REJECT_ALL_TYPE", "ObjectToLI"));
            i(z10, z11, z12);
            m.c(z10, z11, this.f11015e);
            h(z10, z11, jSONObject3, z12);
            j(z10, z11, o10, string2);
            g(z11, true);
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "error while fetching all categories" + e10.getMessage());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x006d, code lost:
        if (r7.has(r4) != false) goto L_0x008b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean s(@androidx.annotation.NonNull java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            android.content.Context r0 = r8.f11011a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "com.onetrust.otpublishers.headless.preference"
            r1.append(r2)
            java.lang.String r2 = "OTT_DEFAULT_USER"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r3 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r3)
            h.d r4 = new h.d
            r4.<init>(r0, r2, r3)
            android.content.SharedPreferences r2 = r4.a()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r2 = r2.getString(r5, r4)
            boolean r2 = e.x.v(r2, r3)
            java.lang.String r4 = ""
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0046
            java.lang.String r2 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r2 = r1.getString(r2, r4)
            h.f r7 = new h.f
            r7.<init>(r0, r1, r2)
            r0 = 1
            goto L_0x0048
        L_0x0046:
            r7 = r6
            r0 = 0
        L_0x0048:
            if (r0 == 0) goto L_0x004b
            r1 = r7
        L_0x004b:
            java.lang.String r0 = "OTT_CONSENT_STATUS"
            java.lang.String r0 = r1.getString(r0, r4)
            r1 = 4
            if (r0 == 0) goto L_0x0083
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0083
            java.util.Locale r2 = java.util.Locale.ENGLISH
            java.lang.String r4 = r9.toLowerCase(r2)
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0071 }
            java.lang.String r0 = r0.toLowerCase(r2)     // Catch:{ JSONException -> 0x0071 }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x0071 }
            boolean r0 = r7.has(r4)     // Catch:{ JSONException -> 0x0070 }
            if (r0 == 0) goto L_0x008a
            goto L_0x008b
        L_0x0070:
            r6 = r7
        L_0x0071:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "error in json parsing for customGroup Value = "
            r0.append(r2)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            goto L_0x0085
        L_0x0083:
            java.lang.String r0 = "customGroup Value not set."
        L_0x0085:
            java.lang.String r2 = "OTSPUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x008a:
            r5 = 0
        L_0x008b:
            if (r5 == 0) goto L_0x0092
            boolean r9 = r8.m(r9, r10)
            return r9
        L_0x0092:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r0 = "Group ID doesn't exist/not allowed to update status for "
            r10.append(r0)
            r10.append(r9)
            java.lang.String r9 = " groupId."
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            java.lang.String r10 = "CustomGroupDetails"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r10, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e.l.s(java.lang.String, boolean):boolean");
    }

    public int t(@NonNull String str) {
        try {
            if (this.f11013c.has(str)) {
                return this.f11013c.getInt(str);
            }
            return new t(this.f11011a).a(t.r(str), "purposeLegitimateInterests", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, new d(this.f11011a, "OTT_DEFAULT_USER"), false);
        } catch (JSONException e10) {
            OTLogger.a(6, "CustomGroupDetails", "Error while getting updated value of Purpose Legit Interest " + e10.getMessage());
            return -1;
        }
    }
}
