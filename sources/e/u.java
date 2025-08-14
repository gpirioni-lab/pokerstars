package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b.c;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import h.d;
import h.e;
import java.util.Iterator;
import org.json.JSONObject;

public class u {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f11031a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f11032b;

    /* renamed from: c  reason: collision with root package name */
    public final e f11033c;

    /* renamed from: d  reason: collision with root package name */
    public final d f11034d;

    public u(@NonNull Context context) {
        this.f11032b = context;
        this.f11033c = new e(context);
        this.f11034d = new d(context, "OTT_DEFAULT_USER");
        this.f11031a = PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static int a(@Nullable String str, int i10, int i11) {
        if (str == null || c.o(str) || i10 <= 0 || i10 > i11) {
            return 0;
        }
        return Integer.parseInt(String.valueOf(str.charAt(i10 - 1)));
    }

    public static void e(@Nullable String str, JSONObject jSONObject, int i10, int i11, int i12) {
        while (i10 <= i12) {
            jSONObject.put(String.valueOf(i10), a(str, i10, i11));
            i10++;
        }
    }

    public static void f(@NonNull JSONObject jSONObject, @NonNull SharedPreferences.Editor editor, @NonNull String str, @NonNull String str2) {
        if (jSONObject.has(str)) {
            editor.putString(str2, jSONObject.getString(str));
        }
    }

    public static boolean h(@Nullable String str, int i10, @NonNull JSONObject jSONObject, int i11, @NonNull String str2) {
        int a10;
        int optInt = jSONObject.optInt(str2, -1);
        if (optInt < 0 || (a10 = a(str, i11, i10)) == optInt) {
            return false;
        }
        jSONObject.put(str2, a10);
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0048 A[Catch:{ Exception -> 0x004d }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x006d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x006e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b() {
        /*
            r5 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            android.content.Context r2 = r5.f11032b
            h.d r3 = new h.d
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r2, r4)
            android.content.SharedPreferences r2 = r3.a()     // Catch:{ Exception -> 0x004d }
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r2 = r2.getString(r3, r0)     // Catch:{ Exception -> 0x004d }
            boolean r3 = b.c.o(r2)     // Catch:{ Exception -> 0x004d }
            if (r3 != 0) goto L_0x003d
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0023 }
            r3.<init>(r2)     // Catch:{ JSONException -> 0x0023 }
            goto L_0x0042
        L_0x0023:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004d }
            r3.<init>()     // Catch:{ Exception -> 0x004d }
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = r2.getMessage()     // Catch:{ Exception -> 0x004d }
            r3.append(r2)     // Catch:{ Exception -> 0x004d }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x004d }
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r2)     // Catch:{ Exception -> 0x004d }
        L_0x003d:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x004d }
            r3.<init>()     // Catch:{ Exception -> 0x004d }
        L_0x0042:
            int r2 = r3.length()     // Catch:{ Exception -> 0x004d }
            if (r2 <= 0) goto L_0x0067
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x004d }
            goto L_0x0067
        L_0x004d:
            r2 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)
            java.lang.String r2 = r2.getMessage()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r2)
        L_0x0067:
            boolean r1 = b.c.o(r0)
            if (r1 == 0) goto L_0x006e
            return
        L_0x006e:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            f.d r0 = new f.d
            android.content.Context r2 = r5.f11032b
            r0.<init>(r2)
            boolean r0 = r0.c(r1)
            if (r0 == 0) goto L_0x0096
            e.d r0 = new e.d
            android.content.Context r2 = r5.f11032b
            r0.<init>(r2)
            java.lang.String r2 = "Groups"
            org.json.JSONArray r1 = r1.getJSONArray(r2)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            r3 = 0
            r0.j(r1, r3, r2)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.u.b():void");
    }

    public void c(@Nullable String str, @Nullable String str2) {
        int i10;
        int i11 = -1;
        if (!c.o(str)) {
            i10 = str.length();
        } else {
            i10 = -1;
        }
        if (!c.o(str2)) {
            i11 = str2.length();
        }
        boolean z10 = false;
        JSONObject x10 = this.f11033c.x();
        if (x10 == null) {
            OTLogger.a(4, "IABTCStringParser", "Empty vendor array, not updating the vendor status. Vendor status will be updated once vendor details fetched.");
            return;
        }
        Iterator<String> keys = x10.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject jSONObject = x10.getJSONObject(next);
            int i12 = jSONObject.getInt(TtmlNode.ATTR_ID);
            boolean h10 = h(str, i10, jSONObject, i12, OTVendorUtils.CONSENT_TYPE);
            boolean h11 = h(str2, i11, jSONObject, i12, OTVendorUtils.LEGITIMATE_CONSENT_TYPE);
            if (h10 || h11) {
                x10.put(next, jSONObject);
                z10 = true;
            }
        }
        if (z10) {
            this.f11034d.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", x10.toString()).apply();
        }
    }

    public void d(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        int i10;
        int i11;
        JSONObject jSONObject;
        int i12 = -1;
        if (str == null || c.o(str)) {
            i10 = -1;
        } else {
            i10 = str.length();
        }
        if (str2 == null || c.o(str2)) {
            i11 = -1;
        } else {
            i11 = str2.length();
        }
        if (str3 != null && !c.o(str3)) {
            i12 = str3.length();
        }
        String string = this.f11033c.f11542a.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (!c.o(string)) {
            jSONObject = new JSONObject(string);
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        e(str, jSONObject2, 1, i10, 11);
        e(str2, jSONObject3, 2, i11, 11);
        e(str3, jSONObject4, 1, i12, 2);
        jSONObject.put("purposes", jSONObject2);
        jSONObject.put("purposeLegitimateInterests", jSONObject3);
        jSONObject.put("special_feature_opt_ins", jSONObject4);
        this.f11034d.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
    }

    public boolean g(@NonNull String str) {
        if (f.g(str) && this.f11033c.f11542a.a().getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1) == 2) {
            return c.l(this.f11033c.f11542a.a().getString("OTT_PROFILE_SYNC_PROFILE_STRING", (String) null), false);
        }
        return false;
    }

    @NonNull
    public final JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        JSONObject v10 = this.f11033c.v();
        if (!v10.has(RemoteConfigComponent.FETCH_FILE_NAME)) {
            return jSONObject;
        }
        JSONObject jSONObject2 = v10.getJSONObject(RemoteConfigComponent.FETCH_FILE_NAME);
        return jSONObject2.has("syncGroups") ? jSONObject2.getJSONObject("syncGroups") : jSONObject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x03d1  */
    /* JADX WARNING: Removed duplicated region for block: B:112:0x03d5  */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x03e0  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x040c  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0487  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x049a A[Catch:{ JSONException -> 0x04bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:142:0x04ad A[Catch:{ JSONException -> 0x04bb }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x04ed  */
    /* JADX WARNING: Removed duplicated region for block: B:155:0x0569  */
    /* JADX WARNING: Removed duplicated region for block: B:189:0x065f  */
    /* JADX WARNING: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x015d  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x016c  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x018c  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x019a  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x01af  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0332  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x033e  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x034f  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x035c  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0395  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void j() {
        /*
            r38 = this;
            r1 = r38
            java.lang.String r2 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            h.e r0 = r1.f11033c
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r3 = "OT_SYNC_GROUP_ID"
            java.lang.String r4 = ""
            java.lang.String r0 = r0.getString(r3, r4)
            boolean r3 = b.c.o(r0)
            if (r3 == 0) goto L_0x001b
            r0 = r4
        L_0x001b:
            boolean r3 = b.c.o(r0)
            if (r3 == 0) goto L_0x0022
            return
        L_0x0022:
            org.json.JSONObject r3 = r38.i()
            boolean r5 = r3.has(r0)
            if (r5 == 0) goto L_0x070f
            org.json.JSONObject r3 = r3.getJSONObject(r0)
            java.lang.String r0 = "tcStringV2Decoded"
            boolean r5 = r3.has(r0)
            java.lang.String r6 = "OneTrust"
            java.lang.String r9 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r10 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r13 = "OTT_DEFAULT_USER"
            java.lang.String r14 = "com.onetrust.otpublishers.headless.preference"
            r15 = 0
            if (r5 == 0) goto L_0x0577
            org.json.JSONObject r5 = r3.getJSONObject(r0)
            android.content.SharedPreferences r0 = r1.f11031a
            android.content.SharedPreferences$Editor r12 = r0.edit()
            android.content.Context r0 = r1.f11032b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r14)
            r11.append(r13)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r0.getSharedPreferences(r11, r15)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r14)
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r15)
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r7 = r16.toString()
            java.lang.String r7 = r8.getString(r10, r7)
            boolean r7 = e.x.v(r7, r15)
            if (r7 == 0) goto L_0x0090
            java.lang.String r7 = r11.getString(r9, r4)
            h.f r8 = new h.f
            r8.<init>(r0, r11, r7)
            r0 = 1
            goto L_0x0092
        L_0x0090:
            r0 = 0
            r8 = 0
        L_0x0092:
            if (r0 == 0) goto L_0x0095
            r11 = r8
        L_0x0095:
            java.lang.String r0 = "OT_MOBILE_DATA"
            java.lang.String r0 = r11.getString(r0, r4)     // Catch:{ JSONException -> 0x00a7 }
            boolean r7 = b.c.o(r0)     // Catch:{ JSONException -> 0x00a7 }
            if (r7 != 0) goto L_0x00c1
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00a7 }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x00a7 }
            goto L_0x00c6
        L_0x00a7:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "error while getting mobile data json, err: "
            r7.append(r8)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r0)
        L_0x00c1:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
        L_0x00c6:
            java.lang.String r0 = "gppData"
            org.json.JSONObject r0 = r7.optJSONObject(r0)
            boolean r7 = b.a.d(r0)
            if (r7 != 0) goto L_0x00e5
            java.lang.String r7 = "general"
            org.json.JSONObject r0 = r0.optJSONObject(r7)
            boolean r7 = b.a.d(r0)
            if (r7 != 0) goto L_0x00e5
            java.lang.String r7 = "isEnabled"
            boolean r0 = r0.optBoolean(r7)
            goto L_0x00e6
        L_0x00e5:
            r0 = 0
        L_0x00e6:
            java.lang.String r7 = "IABTCF_TCString"
            if (r0 == 0) goto L_0x010f
            java.lang.String r8 = "IABGPP_TCFEU2_CmpSdkID"
            java.lang.String r11 = "IABGPP_TCFEU2_CmpSdkVersion"
            java.lang.String r16 = "IABGPP_TCFEU2_PolicyVersion"
            java.lang.String r17 = "IABGPP_TCFEU2_UseNonStandardStacks"
            java.lang.String r18 = "IABGPP_TCFEU2_UseNonStandardTexts"
            java.lang.String r19 = "IABGPP_TCFEU2_gdprApplies"
            java.lang.String r20 = "IABGPP_TCFEU2_PurposeOneTreatment"
            java.lang.String r21 = "IABGPP_TCFEU2_PurposeConsents"
            java.lang.String r22 = "IABGPP_TCFEU2_PurposeLegitimateInterests"
            java.lang.String r23 = "IABGPP_2_String"
            java.lang.String r24 = "IABGPP_TCFEU2_PublisherCC"
            java.lang.String r25 = "IABGPP_TCFEU2_SpecialFeaturesOptIns"
            java.lang.String r26 = "IABGPP_TCFEU2_VendorConsents"
            java.lang.String r27 = "IABGPP_TCFEU2_VendorLegitimateInterests"
            r15 = r16
            r28 = r21
            r29 = r22
            r30 = r23
            goto L_0x0131
        L_0x010f:
            java.lang.String r8 = "IABTCF_CmpSdkID"
            java.lang.String r11 = "IABTCF_CmpSdkVersion"
            java.lang.String r16 = "IABTCF_PolicyVersion"
            java.lang.String r17 = "IABTCF_UseNonStandardStacks"
            java.lang.String r18 = "IABTCF_UseNonStandardTexts"
            java.lang.String r19 = "IABTCF_gdprApplies"
            java.lang.String r20 = "IABTCF_PurposeOneTreatment"
            java.lang.String r21 = "IABTCF_PurposeConsents"
            java.lang.String r22 = "IABTCF_PurposeLegitimateInterests"
            java.lang.String r24 = "IABTCF_PublisherCC"
            java.lang.String r25 = "IABTCF_SpecialFeaturesOptIns"
            java.lang.String r26 = "IABTCF_VendorConsents"
            java.lang.String r27 = "IABTCF_VendorLegitimateInterests"
            r30 = r7
            r15 = r16
            r28 = r21
            r29 = r22
        L_0x0131:
            r31 = r25
            r32 = r26
            r33 = r27
            r21 = r9
            r22 = r10
            r9 = r24
            r34 = r20
            r20 = r0
            r0 = r34
            r35 = r18
            r18 = r2
            r2 = r35
            r36 = r19
            r19 = r3
            r3 = r36
            r37 = r17
            r17 = r6
            r6 = r37
            java.lang.String r10 = "cmpId"
            boolean r23 = r5.has(r10)
            if (r23 == 0) goto L_0x0164
            int r10 = r5.getInt(r10)
            r12.putInt(r8, r10)
        L_0x0164:
            java.lang.String r8 = "cmpVersion"
            boolean r10 = r5.has(r8)
            if (r10 == 0) goto L_0x0173
            int r8 = r5.getInt(r8)
            r12.putInt(r11, r8)
        L_0x0173:
            java.lang.String r8 = "tcfPolicyVersion"
            boolean r10 = r5.has(r8)
            if (r10 == 0) goto L_0x0182
            int r8 = r5.getInt(r8)
            r12.putInt(r15, r8)
        L_0x0182:
            h.e r8 = r1.f11033c
            boolean r8 = r8.A()
            java.lang.String r10 = "useNonStandardStacks"
            if (r8 == 0) goto L_0x019a
            boolean r6 = r5.has(r10)
            if (r6 == 0) goto L_0x01a7
            boolean r6 = r5.getBoolean(r10)
            r12.putInt(r2, r6)
            goto L_0x01a7
        L_0x019a:
            boolean r2 = r5.has(r10)
            if (r2 == 0) goto L_0x01a7
            boolean r2 = r5.getBoolean(r10)
            r12.putInt(r6, r2)
        L_0x01a7:
            java.lang.String r2 = "gdprApplies"
            boolean r6 = r5.has(r2)
            if (r6 == 0) goto L_0x01b6
            boolean r2 = r5.getBoolean(r2)
            r12.putInt(r3, r2)
        L_0x01b6:
            java.lang.String r2 = "purposeOneTreatment"
            boolean r3 = r5.has(r2)
            if (r3 == 0) goto L_0x01c5
            boolean r2 = r5.getBoolean(r2)
            r12.putInt(r0, r2)
        L_0x01c5:
            java.lang.String r0 = "publisherCC"
            boolean r2 = r5.has(r0)
            if (r2 == 0) goto L_0x01d4
            java.lang.String r0 = r5.getString(r0)
            r12.putString(r9, r0)
        L_0x01d4:
            android.content.SharedPreferences r0 = r1.f11031a
            java.lang.String r0 = r0.getString(r7, r4)
            java.lang.String r2 = "tcString"
            boolean r3 = r5.has(r2)
            java.lang.String r6 = "IABTCStringParser"
            if (r3 == 0) goto L_0x0332
            java.lang.String r3 = r5.optString(r2, r4)
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L_0x0332
            java.lang.String r0 = "TC string in device and consent profile do not match, updated value"
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r6, r0)
            android.content.Context r0 = r1.f11032b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            r7 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r14)
            r8.append(r13)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r0.getSharedPreferences(r8, r7)
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.String r10 = r9.toString()
            r11 = r22
            java.lang.String r8 = r8.getString(r11, r10)
            boolean r8 = e.x.v(r8, r7)
            if (r8 == 0) goto L_0x023c
            r7 = r21
            java.lang.String r8 = r3.getString(r7, r4)
            h.f r10 = new h.f
            r10.<init>(r0, r3, r8)
            r8 = 1
            goto L_0x0240
        L_0x023c:
            r7 = r21
            r8 = 0
            r10 = 0
        L_0x0240:
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r14)
            r15.append(r13)
            java.lang.String r15 = r15.toString()
            r21 = r3
            r3 = 0
            android.content.SharedPreferences r15 = r0.getSharedPreferences(r15, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            r22 = r10
            r10 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r10)
            r23 = r6
            java.lang.String r6 = r9.toString()
            java.lang.String r3 = r3.getString(r11, r6)
            boolean r3 = e.x.v(r3, r10)
            if (r3 == 0) goto L_0x02a5
            java.lang.String r3 = r15.getString(r7, r4)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r6.append(r10)
            i.e r10 = new i.e
            r10.<init>(r0)
            java.lang.String r3 = r10.p(r3)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            r6 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r6)
            h.c r10 = new h.c
            r10.<init>(r15, r3)
            goto L_0x02a6
        L_0x02a5:
            r6 = 0
        L_0x02a6:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r14)
            r3.append(r13)
            java.lang.String r3 = r3.toString()
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r6)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r14)
            r10.append(r13)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r0.getSharedPreferences(r10, r6)
            java.lang.String r9 = r9.toString()
            java.lang.String r9 = r10.getString(r11, r9)
            boolean r9 = e.x.v(r9, r6)
            if (r9 == 0) goto L_0x0303
            java.lang.String r6 = r3.getString(r7, r4)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r9.append(r10)
            i.e r10 = new i.e
            r10.<init>(r0)
            java.lang.String r6 = r10.p(r6)
            r9.append(r6)
            java.lang.String r6 = r9.toString()
            r9 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r6, r9)
            r3.edit()
            r0.edit()
        L_0x0303:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "saveSyncNotificationShowFlag: "
            r0.append(r3)
            r3 = 1
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r3 = "ContentValues"
            r6 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r3, r0)
            r0 = 12
            if (r8 == 0) goto L_0x0322
            r3 = r22
            goto L_0x0324
        L_0x0322:
            r3 = r21
        L_0x0324:
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r6 = "OT_SHOW_SYNC_NOTIFICATION"
            android.content.SharedPreferences$Editor r0 = r3.putInt(r6, r0)
            r0.apply()
            goto L_0x0338
        L_0x0332:
            r23 = r6
            r7 = r21
            r11 = r22
        L_0x0338:
            boolean r0 = r5.has(r2)
            if (r0 == 0) goto L_0x0347
            java.lang.String r0 = r5.getString(r2)
            r2 = r30
            r12.putString(r2, r0)
        L_0x0347:
            java.lang.String r0 = "specialFeatureOptins"
            boolean r0 = r5.has(r0)
            if (r0 == 0) goto L_0x035c
            java.lang.String r0 = "specialFeatureOptins"
            java.lang.String r0 = r5.getString(r0)
            r2 = r31
            r12.putString(r2, r0)
            r2 = r0
            goto L_0x035d
        L_0x035c:
            r2 = 0
        L_0x035d:
            java.lang.String r0 = "purpose"
            boolean r0 = r5.has(r0)
            java.lang.String r3 = "consents"
            java.lang.String r6 = "legitimateInterests"
            if (r0 == 0) goto L_0x0395
            java.lang.String r0 = "purpose"
            org.json.JSONObject r0 = r5.getJSONObject(r0)
            boolean r8 = r0.has(r3)
            if (r8 == 0) goto L_0x037f
            java.lang.String r8 = r0.getString(r3)
            r9 = r28
            r12.putString(r9, r8)
            goto L_0x0380
        L_0x037f:
            r8 = 0
        L_0x0380:
            boolean r9 = r0.has(r6)
            if (r9 == 0) goto L_0x0392
            java.lang.String r0 = r0.getString(r6)
            r9 = r29
            r12.putString(r9, r0)
            r9 = r8
            r8 = r0
            goto L_0x0397
        L_0x0392:
            r9 = r8
            r8 = 0
            goto L_0x0397
        L_0x0395:
            r8 = 0
            r9 = 0
        L_0x0397:
            java.lang.String r0 = "vendor"
            boolean r0 = r5.has(r0)
            if (r0 == 0) goto L_0x03d1
            java.lang.String r0 = "vendor"
            org.json.JSONObject r0 = r5.getJSONObject(r0)
            boolean r10 = r0.has(r3)
            if (r10 == 0) goto L_0x03b5
            java.lang.String r10 = r0.getString(r3)
            r15 = r32
            r12.putString(r15, r10)
            goto L_0x03b6
        L_0x03b5:
            r10 = 0
        L_0x03b6:
            boolean r15 = r0.has(r6)
            if (r15 == 0) goto L_0x03ce
            java.lang.String r15 = r0.getString(r6)
            java.lang.String r0 = r0.getString(r6)
            r21 = r10
            r10 = r33
            r12.putString(r10, r0)
            r10 = r21
            goto L_0x03d3
        L_0x03ce:
            r21 = r10
            goto L_0x03d2
        L_0x03d1:
            r10 = 0
        L_0x03d2:
            r15 = 0
        L_0x03d3:
            if (r20 == 0) goto L_0x03e0
            java.lang.String r0 = "IABGPP_TCFEU2_PublisherConsent"
            java.lang.String r20 = "IABGPP_TCFEU2_PublisherLegitimateInterests"
            java.lang.String r21 = "IABGPP_TCFEU2_PublisherCustomPurposesConsents"
            java.lang.String r22 = "IABGPP_TCFEU2_PublisherCustomPurposesLegitimateInterests"
            java.lang.String r24 = "IABGPP_TCFEU2_PublisherRestrictions"
            goto L_0x03ea
        L_0x03e0:
            java.lang.String r0 = "IABTCF_PublisherConsent"
            java.lang.String r20 = "IABTCF_PublisherLegitimateInterests"
            java.lang.String r21 = "IABTCF_PublisherCustomPurposesConsents"
            java.lang.String r22 = "IABTCF_PublisherCustomPurposesLegitimateInterests"
            java.lang.String r24 = "IABTCF_PublisherRestrictions"
        L_0x03ea:
            r25 = r14
            r34 = r20
            r20 = r4
            r4 = r34
            r35 = r21
            r21 = r7
            r7 = r35
            r36 = r22
            r22 = r11
            r11 = r36
            r37 = r24
            r24 = r13
            r13 = r37
            java.lang.String r14 = "publisher"
            boolean r14 = r5.has(r14)
            if (r14 == 0) goto L_0x0487
            java.lang.String r14 = "publisher"
            org.json.JSONObject r14 = r5.getJSONObject(r14)
            r26 = r2
            java.lang.String r2 = "restrictions"
            boolean r2 = r14.has(r2)
            if (r2 == 0) goto L_0x0448
            java.lang.String r2 = "restrictions"
            org.json.JSONObject r2 = r14.getJSONObject(r2)
            r27 = r8
            r28 = r9
            r8 = 1
        L_0x0427:
            r9 = 11
            if (r8 > r9) goto L_0x044c
            java.lang.String r9 = java.lang.String.valueOf(r8)
            r29 = r10
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r13)
            r10.append(r9)
            java.lang.String r10 = r10.toString()
            f(r2, r12, r9, r10)
            int r8 = r8 + 1
            r10 = r29
            goto L_0x0427
        L_0x0448:
            r27 = r8
            r28 = r9
        L_0x044c:
            r29 = r10
            boolean r2 = r14.has(r3)
            if (r2 == 0) goto L_0x045b
            java.lang.String r2 = r14.getString(r3)
            r12.putString(r0, r2)
        L_0x045b:
            boolean r0 = r14.has(r6)
            if (r0 == 0) goto L_0x0468
            java.lang.String r0 = r14.getString(r6)
            r12.putString(r4, r0)
        L_0x0468:
            java.lang.String r0 = "customPurpose"
            boolean r0 = r14.has(r0)
            if (r0 == 0) goto L_0x048f
            java.lang.String r0 = "customPurpose"
            org.json.JSONObject r0 = r14.getJSONObject(r0)
            f(r0, r12, r3, r7)
            boolean r2 = r0.has(r6)
            if (r2 == 0) goto L_0x048f
            java.lang.String r0 = r0.getString(r6)
            r12.putString(r11, r0)
            goto L_0x048f
        L_0x0487:
            r26 = r2
            r27 = r8
            r28 = r9
            r29 = r10
        L_0x048f:
            r12.apply()
            java.lang.String r0 = "created"
            boolean r0 = r5.has(r0)     // Catch:{ JSONException -> 0x04bb }
            if (r0 == 0) goto L_0x04a5
            h.e r0 = r1.f11033c     // Catch:{ JSONException -> 0x04bb }
            java.lang.String r2 = "created"
            java.lang.String r2 = r5.getString(r2)     // Catch:{ JSONException -> 0x04bb }
            r0.h(r2)     // Catch:{ JSONException -> 0x04bb }
        L_0x04a5:
            java.lang.String r0 = "lastUpdated"
            boolean r0 = r5.has(r0)     // Catch:{ JSONException -> 0x04bb }
            if (r0 == 0) goto L_0x04b8
            h.e r0 = r1.f11033c     // Catch:{ JSONException -> 0x04bb }
            java.lang.String r2 = "lastUpdated"
            java.lang.String r2 = r5.getString(r2)     // Catch:{ JSONException -> 0x04bb }
            r0.k(r2)     // Catch:{ JSONException -> 0x04bb }
        L_0x04b8:
            r2 = r23
            goto L_0x04d7
        L_0x04bb:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Error on saving tcstring created and updated date. Error msg = "
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = r23
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x04d7:
            r3 = r29
            r1.c(r3, r15)
            r4 = r26
            r3 = r27
            r8 = r28
            r1.d(r8, r3, r4)
            java.lang.String r0 = "isServiceSpecific"
            boolean r3 = r5.has(r0)
            if (r3 == 0) goto L_0x0569
            boolean r3 = r5.getBoolean(r0)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "saving IsServiceSpecific value: "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r4 = r4.toString()
            r5 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r5, r2, r4)
            android.content.Context r2 = r1.f11032b
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r5 = r25
            r4.append(r5)
            r6 = r24
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r7 = 0
            android.content.SharedPreferences r4 = r2.getSharedPreferences(r4, r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r2.getSharedPreferences(r8, r7)
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.String r9 = r9.toString()
            r10 = r22
            java.lang.String r8 = r8.getString(r10, r9)
            boolean r8 = e.x.v(r8, r7)
            if (r8 == 0) goto L_0x0554
            r8 = r20
            r7 = r21
            java.lang.String r9 = r4.getString(r7, r8)
            h.f r11 = new h.f
            r11.<init>(r2, r4, r9)
            r2 = 1
            goto L_0x055a
        L_0x0554:
            r8 = r20
            r7 = r21
            r2 = 0
            r11 = 0
        L_0x055a:
            if (r2 == 0) goto L_0x055d
            r4 = r11
        L_0x055d:
            android.content.SharedPreferences$Editor r2 = r4.edit()
            android.content.SharedPreferences$Editor r0 = r2.putBoolean(r0, r3)
            r0.apply()
            goto L_0x0573
        L_0x0569:
            r8 = r20
            r7 = r21
            r10 = r22
            r6 = r24
            r5 = r25
        L_0x0573:
            r38.b()
            goto L_0x0581
        L_0x0577:
            r18 = r2
            r19 = r3
            r8 = r4
            r17 = r6
            r7 = r9
            r6 = r13
            r5 = r14
        L_0x0581:
            h.e r0 = r1.f11033c
            org.json.JSONObject r0 = r0.l()
            java.lang.String r2 = "UseGoogleVendors"
            r3 = 0
            boolean r0 = r0.optBoolean(r2, r3)
            if (r0 == 0) goto L_0x070f
            java.lang.String r0 = "gacString"
            r2 = r19
            boolean r3 = r2.has(r0)
            if (r3 == 0) goto L_0x070f
            java.lang.String r0 = r2.getString(r0)
            if (r0 == 0) goto L_0x070f
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x070f
            android.content.Context r2 = r1.f11032b
            android.content.SharedPreferences r2 = android.preference.PreferenceManager.getDefaultSharedPreferences(r2)
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r3 = "IABTCF_AddtlConsent"
            android.content.SharedPreferences$Editor r0 = r2.putString(r3, r0)
            r0.apply()
            android.content.Context r2 = r1.f11032b
            r4 = 0
            java.lang.String[] r0 = new java.lang.String[r4]
            android.content.SharedPreferences r4 = android.preference.PreferenceManager.getDefaultSharedPreferences(r2)
            java.lang.String r3 = r4.getString(r3, r8)
            if (r3 == 0) goto L_0x05e1
            boolean r4 = b.c.o(r3)
            if (r4 != 0) goto L_0x05e1
            java.lang.String r0 = "~"
            int r0 = r3.lastIndexOf(r0)
            r4 = 1
            int r0 = r0 + r4
            java.lang.String r0 = r3.substring(r0)
            java.lang.String r3 = "\\."
            java.lang.String[] r0 = r0.split(r3)
            goto L_0x05e2
        L_0x05e1:
            r4 = 1
        L_0x05e2:
            r3 = r0
            int r0 = r3.length
            if (r0 <= 0) goto L_0x070f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r9 = 0
            android.content.SharedPreferences r0 = r2.getSharedPreferences(r0, r9)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r5)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r2.getSharedPreferences(r11, r9)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            java.lang.String r12 = r12.toString()
            java.lang.String r11 = r11.getString(r10, r12)
            boolean r11 = e.x.v(r11, r9)
            if (r11 == 0) goto L_0x0628
            java.lang.String r9 = r0.getString(r7, r8)
            h.f r11 = new h.f
            r11.<init>(r2, r0, r9)
            r9 = 1
            goto L_0x062a
        L_0x0628:
            r9 = 0
            r11 = 0
        L_0x062a:
            if (r9 == 0) goto L_0x062d
            r0 = r11
        L_0x062d:
            r9 = r18
            r11 = 0
            java.lang.String r0 = r0.getString(r9, r11)     // Catch:{ JSONException -> 0x0640 }
            boolean r12 = b.c.o(r0)     // Catch:{ JSONException -> 0x0640 }
            if (r12 != 0) goto L_0x065c
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0640 }
            r12.<init>(r0)     // Catch:{ JSONException -> 0x0640 }
            goto L_0x065d
        L_0x0640:
            r0 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "error while getting culture data json on getActiveGoogleVendors, err: "
            r12.append(r13)
            java.lang.String r0 = r0.getMessage()
            r12.append(r0)
            java.lang.String r0 = r12.toString()
            r12 = r17
            r13 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r12, r0)
        L_0x065c:
            r12 = r11
        L_0x065d:
            if (r12 == 0) goto L_0x070f
            r0 = 0
        L_0x0660:
            int r13 = r12.length()     // Catch:{ JSONException -> 0x06f3 }
            if (r0 >= r13) goto L_0x070f
            org.json.JSONArray r13 = r12.names()     // Catch:{ JSONException -> 0x06f3 }
            java.lang.Object r13 = r13.get(r0)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x06f3 }
            org.json.JSONObject r14 = r12.getJSONObject(r13)     // Catch:{ JSONException -> 0x06f3 }
            int r15 = r14.length()     // Catch:{ JSONException -> 0x06f3 }
            if (r15 <= 0) goto L_0x06ed
            java.lang.String r15 = "consent"
            int r15 = r14.getInt(r15)     // Catch:{ JSONException -> 0x06f3 }
            r4 = -1
            if (r15 == r4) goto L_0x06ed
            java.util.List r4 = java.util.Arrays.asList(r3)     // Catch:{ JSONException -> 0x06f3 }
            boolean r4 = r4.contains(r13)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r15 = "consent"
            r14.put(r15, r4)     // Catch:{ JSONException -> 0x06f3 }
            r12.put(r13, r14)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x06f3 }
            r4.<init>()     // Catch:{ JSONException -> 0x06f3 }
            r4.append(r5)     // Catch:{ JSONException -> 0x06f3 }
            r4.append(r6)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x06f3 }
            r13 = 0
            android.content.SharedPreferences r4 = r2.getSharedPreferences(r4, r13)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x06f3 }
            r13.<init>()     // Catch:{ JSONException -> 0x06f3 }
            r13.append(r5)     // Catch:{ JSONException -> 0x06f3 }
            r13.append(r6)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x06f3 }
            r14 = 0
            android.content.SharedPreferences r13 = r2.getSharedPreferences(r13, r14)     // Catch:{ JSONException -> 0x06f3 }
            java.lang.Boolean r15 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r15 = r15.toString()     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r13 = r13.getString(r10, r15)     // Catch:{ JSONException -> 0x06f3 }
            boolean r13 = e.x.v(r13, r14)     // Catch:{ JSONException -> 0x06f3 }
            if (r13 == 0) goto L_0x06d8
            java.lang.String r13 = r4.getString(r7, r8)     // Catch:{ JSONException -> 0x06f3 }
            h.f r15 = new h.f     // Catch:{ JSONException -> 0x06f3 }
            r15.<init>(r2, r4, r13)     // Catch:{ JSONException -> 0x06f3 }
            r13 = 1
            goto L_0x06da
        L_0x06d8:
            r15 = r11
            r13 = 0
        L_0x06da:
            if (r13 == 0) goto L_0x06dd
            r4 = r15
        L_0x06dd:
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch:{ JSONException -> 0x06f3 }
            java.lang.String r13 = r12.toString()     // Catch:{ JSONException -> 0x06f3 }
            android.content.SharedPreferences$Editor r4 = r4.putString(r9, r13)     // Catch:{ JSONException -> 0x06f3 }
            r4.apply()     // Catch:{ JSONException -> 0x06f3 }
            goto L_0x06ee
        L_0x06ed:
            r14 = 0
        L_0x06ee:
            int r0 = r0 + 1
            r4 = 1
            goto L_0x0660
        L_0x06f3:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Saved active google vendor list not found."
            r2.append(r3)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "IABHelper"
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x070f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.u.j():void");
    }
}
