package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.urbanairship.AirshipConfigOptions;
import h.d;
import h.f;
import y.b;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public Context f11004a;

    /* renamed from: b  reason: collision with root package name */
    public d f11005b;

    /* renamed from: c  reason: collision with root package name */
    public SharedPreferences f11006c;

    public h(@NonNull Context context) {
        this.f11004a = context;
        this.f11006c = PreferenceManager.getDefaultSharedPreferences(context);
        this.f11005b = new d(context, "OTT_DEFAULT_USER");
    }

    public static boolean d(@NonNull OTGeolocationModel oTGeolocationModel, @NonNull String str, boolean z10) {
        String str2 = oTGeolocationModel.country;
        String str3 = oTGeolocationModel.state;
        OTLogger.a(3, "IABCCPA_Consent", "bannerLoaded country = " + str2 + " state = " + str3);
        if (c.o(str2)) {
            return z10;
        }
        OTLogger.a(4, "IABCCPA_Consent", "Initialized location for CCPA = " + str);
        if ((!OTCCPAGeolocationConstants.CA.equalsIgnoreCase(str) || (AirshipConfigOptions.SITE_US.equalsIgnoreCase(str2) && "CA".equalsIgnoreCase(str3))) && (!OTCCPAGeolocationConstants.US.equalsIgnoreCase(str) || AirshipConfigOptions.SITE_US.equalsIgnoreCase(str2))) {
            return z10;
        }
        return false;
    }

    @NonNull
    public String a() {
        f fVar;
        Context context = this.f11004a;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        if (z10) {
            sharedPreferences = fVar;
        }
        return sharedPreferences.getString("OT_CCPA_CATEGORY_ID", "");
    }

    public final void b(@NonNull String str) {
        if (str.equals("1---")) {
            f();
            return;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11004a);
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_STRING, str).apply();
        defaultSharedPreferences.edit().putInt(OTGppKeys.IAB_GPP_USP1_VERSION, 1).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_NOTICE, String.valueOf(str.charAt(1))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_OPT_OUT, String.valueOf(str.charAt(2))).apply();
        defaultSharedPreferences.edit().putString(OTGppKeys.IAB_GPP_USP1_LSPA_COVERED, String.valueOf(str.charAt(3))).apply();
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v15, resolved type: android.content.SharedPreferences} */
    /* JADX WARNING: type inference failed for: r8v4, types: [android.content.SharedPreferences] */
    /* JADX WARNING: type inference failed for: r8v14 */
    /* JADX WARNING: type inference failed for: r10v8, types: [h.f] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(@androidx.annotation.NonNull org.json.JSONObject r14) {
        /*
            r13 = this;
            java.lang.String r0 = "parentCCPACategory"
            java.lang.String r1 = ""
            java.lang.String r0 = r14.optString(r0, r1)
            java.lang.String r2 = "ccpaGeo"
            java.lang.String r2 = r14.optString(r2, r1)
            java.lang.String r3 = "ccpaLspa"
            r4 = 0
            boolean r3 = r14.optBoolean(r3, r4)
            java.lang.String r5 = "ccpaExpNotice"
            boolean r5 = r14.optBoolean(r5, r4)
            java.lang.String r6 = "computeCCPA"
            boolean r14 = r14.optBoolean(r6, r4)
            h.d r6 = r13.f11005b
            android.content.SharedPreferences r6 = r6.a()
            android.content.SharedPreferences$Editor r6 = r6.edit()
            java.lang.String r7 = "OT_COMPUTE_CCPA_REGION"
            android.content.SharedPreferences$Editor r6 = r6.putBoolean(r7, r14)
            r6.apply()
            java.lang.String r6 = "IABCCPA_Consent"
            r7 = 6
            r8 = 5
            r9 = 0
            java.lang.String r10 = "OneTrust"
            java.lang.String r11 = "OTT_DEFAULT_USER"
            if (r14 == 0) goto L_0x0126
            boolean r14 = b.c.o(r0)
            if (r14 != 0) goto L_0x01b9
            h.d r14 = r13.f11005b
            android.content.SharedPreferences r14 = r14.a()
            java.lang.String r12 = "OT_UI_VALID_GROUP_IDS"
            java.lang.String r14 = r14.getString(r12, r1)
            boolean r14 = b.c.p(r0, r14)
            if (r14 == 0) goto L_0x011f
            android.content.Context r14 = r13.f11004a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "com.onetrust.otpublishers.headless.preference"
            r8.append(r10)
            r8.append(r11)
            java.lang.String r8 = r8.toString()
            android.content.SharedPreferences r8 = r14.getSharedPreferences(r8, r4)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r10)
            r12.append(r11)
            java.lang.String r10 = r12.toString()
            android.content.SharedPreferences r10 = r14.getSharedPreferences(r10, r4)
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r11 = r11.toString()
            java.lang.String r12 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r10 = r10.getString(r12, r11)
            boolean r10 = e.x.v(r10, r4)
            r11 = 1
            if (r10 == 0) goto L_0x00a2
            java.lang.String r9 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r9 = r8.getString(r9, r1)
            h.f r10 = new h.f
            r10.<init>(r14, r8, r9)
            r9 = r10
            r10 = 1
            goto L_0x00a3
        L_0x00a2:
            r10 = 0
        L_0x00a3:
            y.b r12 = new y.b
            r12.<init>(r14)
            if (r10 == 0) goto L_0x00ab
            r8 = r9
        L_0x00ab:
            java.lang.String r14 = "OT_GPP_IS_ENABLED"
            boolean r14 = r8.getBoolean(r14, r4)
            if (r14 == 0) goto L_0x00b6
            java.lang.String r14 = "IABGPP_6_String"
            goto L_0x00b8
        L_0x00b6:
            java.lang.String r14 = "IABUSPrivacy_String"
        L_0x00b8:
            android.content.SharedPreferences r8 = r13.f11006c
            boolean r8 = r8.contains(r14)
            if (r8 != 0) goto L_0x00ea
            android.content.SharedPreferences r8 = r13.f11006c
            android.content.SharedPreferences$Editor r8 = r8.edit()
            java.lang.String r9 = "1---"
            android.content.SharedPreferences$Editor r8 = r8.putString(r14, r9)
            r8.apply()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "CCPA initialized? = "
            r8.append(r9)
            android.content.SharedPreferences r9 = r13.f11006c
            boolean r14 = r9.contains(r14)
            r8.append(r14)
            java.lang.String r14 = r8.toString()
            r8 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r6, r14)
        L_0x00ea:
            h.d r14 = r13.f11005b
            android.content.SharedPreferences r14 = r14.a()
            android.content.SharedPreferences$Editor r14 = r14.edit()
            java.lang.String r8 = "OT_CCPA_CATEGORY_ID"
            r14.putString(r8, r0)
            java.lang.String r8 = "OTT_CCPA_GEOLOCATIONS"
            r14.putString(r8, r2)
            java.lang.String r2 = "OTT_EXPLICIT_NOTICE"
            r14.putBoolean(r2, r5)
            java.lang.String r2 = "OTT_AGREEMENT_TERMS_APPLIES"
            r14.putBoolean(r2, r3)
            r14.apply()
            h.e r14 = new h.e
            android.content.Context r2 = r13.f11004a
            r14.<init>((android.content.Context) r2)
            int r14 = r14.a(r0)
            if (r14 != r11) goto L_0x0119
            goto L_0x011a
        L_0x0119:
            r11 = 0
        L_0x011a:
            r13.e(r11, r4)
            goto L_0x01b9
        L_0x011f:
            java.lang.String r14 = "Invalid CCPA configuration. Please assign SDKs to the CCPA category or its subgroups."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r10, r14)
            goto L_0x01b9
        L_0x0126:
            r13.g()
            h.d r14 = r13.f11005b
            android.content.SharedPreferences r14 = r14.a()
            java.lang.String r3 = "OT_DATA_DOWNLOADED_GEO_LOCATION"
            java.lang.String r14 = r14.getString(r3, r1)
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x013f
            java.lang.String r14 = "Compute CCPA disabled for this template from OneTrust UI"
            goto L_0x01b6
        L_0x013f:
            android.content.Context r0 = r13.f11004a
            h.d r3 = new h.d
            r3.<init>(r0, r11)
            boolean r0 = b.c.o(r14)
            if (r0 != 0) goto L_0x0182
            com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel r9 = new com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel
            r9.<init>()
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0167 }
            r0.<init>(r14)     // Catch:{ JSONException -> 0x0167 }
            java.lang.String r3 = "country"
            java.lang.String r3 = r0.optString(r3)     // Catch:{ JSONException -> 0x0167 }
            r9.country = r3     // Catch:{ JSONException -> 0x0167 }
            java.lang.String r3 = "state"
            java.lang.String r0 = r0.optString(r3)     // Catch:{ JSONException -> 0x0167 }
            r9.state = r0     // Catch:{ JSONException -> 0x0167 }
            goto L_0x0182
        L_0x0167:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "error in formatting ott data with err = "
            r3.append(r4)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            java.lang.String r3 = "GLDataHandler"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r3, r0)
        L_0x0182:
            java.lang.String r0 = "all"
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 != 0) goto L_0x01b9
            boolean r0 = b.c.o(r2)
            if (r0 != 0) goto L_0x0198
            if (r9 == 0) goto L_0x0198
            boolean r0 = r9.compareLocation(r2)
            if (r0 != 0) goto L_0x01b9
        L_0x0198:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "CCPA string not updated for location "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r2 = " as user's location "
            r0.append(r2)
            r0.append(r14)
            java.lang.String r14 = " is out of ccpa configured region"
            r0.append(r14)
            java.lang.String r14 = r0.toString()
        L_0x01b6:
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r10, r14)
        L_0x01b9:
            java.lang.String r14 = r13.a()
            boolean r14 = b.c.o(r14)
            if (r14 != 0) goto L_0x0218
            org.json.JSONArray r14 = new org.json.JSONArray
            r14.<init>()
            java.lang.String r14 = r13.a()
            h.d r0 = r13.f11005b
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r2 = "OTT_PARENT_GROUPS"
            java.lang.String r0 = r0.getString(r2, r1)
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x01ff }
            r1.<init>(r0)     // Catch:{ JSONException -> 0x01ff }
            boolean r0 = r1.has(r14)     // Catch:{ JSONException -> 0x01ff }
            if (r0 == 0) goto L_0x0218
            org.json.JSONArray r14 = r1.getJSONArray(r14)     // Catch:{ JSONException -> 0x01ff }
            h.d r0 = r13.f11005b     // Catch:{ JSONException -> 0x01ff }
            android.content.SharedPreferences r0 = r0.a()     // Catch:{ JSONException -> 0x01ff }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x01ff }
            java.lang.String r1 = "OTT_CCPA_CUSTOM_GROUP_IDS"
            java.lang.String r14 = r14.toString()     // Catch:{ JSONException -> 0x01ff }
            android.content.SharedPreferences$Editor r14 = r0.putString(r1, r14)     // Catch:{ JSONException -> 0x01ff }
            r14.apply()     // Catch:{ JSONException -> 0x01ff }
            goto L_0x0218
        L_0x01ff:
            r14 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error when CCPA subgroups are fetched, err : "
            r0.append(r1)
            java.lang.String r14 = r14.getMessage()
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r14)
        L_0x0218:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.c(org.json.JSONObject):void");
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(2:110|111) */
    /* JADX WARNING: Code restructure failed: missing block: B:111:?, code lost:
        r8 = "error in json parsing for customGroup Value = " + r15;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:110:0x0319 */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x0348 A[Catch:{ JSONException -> 0x036d }] */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x0396 A[SYNTHETIC, Splitter:B:131:0x0396] */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x03d7  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x0353 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00c9  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x01f3  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0203  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0207  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0239  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(boolean r21, boolean r22) {
        /*
            r20 = this;
            r1 = r20
            r2 = r21
            android.content.Context r0 = r1.f11004a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "com.onetrust.otpublishers.headless.preference"
            r3.append(r4)
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r6 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r6)
            h.d r7 = new h.d
            r7.<init>(r0, r5, r6)
            android.content.SharedPreferences r7 = r7.a()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            java.lang.String r9 = r8.toString()
            java.lang.String r10 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r7 = r7.getString(r10, r9)
            boolean r7 = e.x.v(r7, r6)
            java.lang.String r9 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r12 = ""
            r13 = 1
            if (r7 == 0) goto L_0x0049
            java.lang.String r7 = r3.getString(r9, r12)
            h.f r14 = new h.f
            r14.<init>(r0, r3, r7)
            r7 = 1
            goto L_0x004b
        L_0x0049:
            r7 = 0
            r14 = 0
        L_0x004b:
            y.b r15 = new y.b
            r15.<init>(r0)
            if (r7 == 0) goto L_0x0053
            r3 = r14
        L_0x0053:
            java.lang.String r7 = "OT_GPP_IS_ENABLED"
            boolean r0 = r3.getBoolean(r7, r6)
            java.lang.String r3 = "IABUSPrivacy_String"
            if (r0 == 0) goto L_0x0060
            java.lang.String r0 = "IABGPP_6_String"
            goto L_0x0061
        L_0x0060:
            r0 = r3
        L_0x0061:
            android.content.SharedPreferences r14 = r1.f11006c
            boolean r0 = r14.contains(r0)
            r14 = 5
            java.lang.String r15 = "IABCCPA_Consent"
            if (r0 != 0) goto L_0x0072
            java.lang.String r0 = "Update called without initializing CCPA"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r15, r0)
            return r6
        L_0x0072:
            e.o r0 = new e.o
            android.content.Context r11 = r1.f11004a
            r0.<init>(r11)
            r11 = 2
            com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel r16 = r0.a(r11)
            if (r16 != 0) goto L_0x0084
            com.onetrust.otpublishers.headless.Public.DataModel.OTGeolocationModel r16 = r0.a(r13)
        L_0x0084:
            r0 = r16
            h.d r11 = r1.f11005b
            android.content.SharedPreferences r11 = r11.a()
            java.lang.String r14 = "OTT_CCPA_GEOLOCATIONS"
            java.lang.String r6 = "all"
            java.lang.String r11 = r11.getString(r14, r6)
            boolean r6 = r6.equalsIgnoreCase(r11)
            r14 = 6
            if (r6 != 0) goto L_0x00a7
            if (r0 == 0) goto L_0x00a2
            boolean r6 = d(r0, r11, r13)
            goto L_0x00a8
        L_0x00a2:
            java.lang.String r6 = "Geolocation data is not available"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r15, r6)
        L_0x00a7:
            r6 = 1
        L_0x00a8:
            r14 = 4
            if (r6 != 0) goto L_0x00c9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "CCPA not updated for the location = "
            r2.append(r3)
            r2.append(r11)
            java.lang.String r3 = " . Banner loaded location = "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r15, r0)
            r6 = 0
            return r6
        L_0x00c9:
            r6 = 0
            java.lang.String r11 = r20.a()
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 == 0) goto L_0x00db
            java.lang.String r0 = "CCPA Parent ID not found. Please configure CCPA Parent and its subgroups in OneTrust UI"
            r2 = 5
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r15, r0)
            return r6
        L_0x00db:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r13 = "1---"
            r14.<init>(r13)
            h.d r0 = r1.f11005b
            android.content.SharedPreferences r0 = r0.a()
            r17 = r11
            java.lang.String r11 = "OTT_EXPLICIT_NOTICE"
            boolean r0 = r0.getBoolean(r11, r6)
            r18 = 78
            if (r0 == 0) goto L_0x00f7
            r0 = 89
            goto L_0x00f9
        L_0x00f7:
            r0 = 78
        L_0x00f9:
            r11 = 1
            r14.setCharAt(r11, r0)
            h.d r0 = r1.f11005b
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r11 = "OTT_AGREEMENT_TERMS_APPLIES"
            boolean r0 = r0.getBoolean(r11, r6)
            if (r0 == 0) goto L_0x010e
            r0 = 89
            goto L_0x0110
        L_0x010e:
            r0 = 78
        L_0x0110:
            r6 = 3
            r14.setCharAt(r6, r0)
            android.content.Context r0 = r1.f11004a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r4)
            r11.append(r5)
            java.lang.String r11 = r11.toString()
            r6 = 0
            android.content.SharedPreferences r11 = r0.getSharedPreferences(r11, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r19 = r15
            r15 = 0
            android.content.SharedPreferences r6 = r0.getSharedPreferences(r6, r15)
            java.lang.String r8 = r8.toString()
            java.lang.String r6 = r6.getString(r10, r8)
            boolean r6 = e.x.v(r6, r15)
            if (r6 == 0) goto L_0x0159
            java.lang.String r6 = r11.getString(r9, r12)
            h.f r8 = new h.f
            r8.<init>(r0, r11, r6)
            r0 = 1
            goto L_0x015b
        L_0x0159:
            r0 = 0
            r8 = 0
        L_0x015b:
            java.lang.String r6 = r20.a()
            if (r0 == 0) goto L_0x0162
            r11 = r8
        L_0x0162:
            java.lang.String r0 = "OTT_ALWAYS_ACTIVE_GROUPS"
            java.lang.String r0 = r11.getString(r0, r12)
            boolean r8 = b.c.o(r0)
            java.lang.String r11 = "OTSPUtils"
            if (r8 != 0) goto L_0x01a1
            org.json.JSONObject r8 = new org.json.JSONObject     // Catch:{ Exception -> 0x0187 }
            java.util.Locale r15 = java.util.Locale.ENGLISH     // Catch:{ Exception -> 0x0187 }
            java.lang.String r0 = r0.toLowerCase(r15)     // Catch:{ Exception -> 0x0187 }
            r8.<init>(r0)     // Catch:{ Exception -> 0x0187 }
            java.lang.String r0 = r6.toLowerCase(r15)     // Catch:{ Exception -> 0x0187 }
            boolean r0 = r8.has(r0)     // Catch:{ Exception -> 0x0187 }
            if (r0 == 0) goto L_0x01a1
            r0 = 1
            goto L_0x01a2
        L_0x0187:
            r0 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "Error in getting always active groups "
            r6.append(r8)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r6 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r11, r0)
        L_0x01a1:
            r0 = 0
        L_0x01a2:
            if (r0 != 0) goto L_0x01aa
            if (r2 == 0) goto L_0x01a7
            goto L_0x01aa
        L_0x01a7:
            r0 = 89
            goto L_0x01ac
        L_0x01aa:
            r0 = 78
        L_0x01ac:
            r6 = 2
            r14.setCharAt(r6, r0)
            android.content.Context r0 = r1.f11004a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            r8 = 0
            android.content.SharedPreferences r6 = r0.getSharedPreferences(r6, r8)
            h.d r15 = new h.d
            r15.<init>(r0, r5, r8)
            android.content.SharedPreferences r15 = r15.a()
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r2 = r16.toString()
            java.lang.String r2 = r15.getString(r10, r2)
            boolean r2 = e.x.v(r2, r8)
            if (r2 == 0) goto L_0x01ea
            java.lang.String r2 = r6.getString(r9, r12)
            h.f r8 = new h.f
            r8.<init>(r0, r6, r2)
            r2 = 1
            goto L_0x01ec
        L_0x01ea:
            r2 = 0
            r8 = 0
        L_0x01ec:
            y.b r15 = new y.b
            r15.<init>(r0)
            if (r2 == 0) goto L_0x01f4
            r6 = r8
        L_0x01f4:
            r2 = 0
            boolean r0 = r6.getBoolean(r7, r2)
            java.lang.String r2 = r14.toString()
            boolean r6 = r2.equals(r13)
            if (r6 == 0) goto L_0x0207
            r20.f()
            goto L_0x0220
        L_0x0207:
            boolean r6 = b.c.o(r2)
            if (r6 != 0) goto L_0x0213
            if (r0 == 0) goto L_0x0213
            r1.b(r2)
            goto L_0x0220
        L_0x0213:
            android.content.SharedPreferences r0 = r1.f11006c
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)
            r0.apply()
        L_0x0220:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "IAB CCPA string set with value = "
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3 = r19
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
            if (r22 == 0) goto L_0x03dd
            android.content.Context r0 = r1.f11004a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r4)
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r6 = 0
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r4)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            android.content.SharedPreferences r7 = r0.getSharedPreferences(r7, r6)
            java.lang.String r8 = r16.toString()
            java.lang.String r7 = r7.getString(r10, r8)
            boolean r7 = e.x.v(r7, r6)
            if (r7 == 0) goto L_0x027b
            java.lang.String r6 = r2.getString(r9, r12)
            h.f r7 = new h.f
            r7.<init>(r0, r2, r6)
            r0 = 1
            goto L_0x027d
        L_0x027b:
            r0 = 0
            r7 = 0
        L_0x027d:
            if (r0 == 0) goto L_0x0280
            r2 = r7
        L_0x0280:
            java.lang.String r0 = "OTT_CCPA_CUSTOM_GROUP_IDS"
            java.lang.String r0 = r2.getString(r0, r12)
            boolean r6 = b.c.o(r0)
            if (r6 != 0) goto L_0x038c
            org.json.JSONArray r6 = new org.json.JSONArray     // Catch:{ JSONException -> 0x036d }
            r6.<init>(r0)     // Catch:{ JSONException -> 0x036d }
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch:{ JSONException -> 0x036d }
            r0.<init>()     // Catch:{ JSONException -> 0x036d }
            r7 = 0
        L_0x0297:
            int r8 = r6.length()     // Catch:{ JSONException -> 0x036d }
            if (r7 >= r8) goto L_0x0357
            android.content.Context r8 = r1.f11004a     // Catch:{ JSONException -> 0x036d }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x036d }
            r13.<init>()     // Catch:{ JSONException -> 0x036d }
            r13.append(r4)     // Catch:{ JSONException -> 0x036d }
            r13.append(r5)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r13 = r13.toString()     // Catch:{ JSONException -> 0x036d }
            r14 = 0
            android.content.SharedPreferences r13 = r8.getSharedPreferences(r13, r14)     // Catch:{ JSONException -> 0x036d }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x036d }
            r14.<init>()     // Catch:{ JSONException -> 0x036d }
            r14.append(r4)     // Catch:{ JSONException -> 0x036d }
            r14.append(r5)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r14 = r14.toString()     // Catch:{ JSONException -> 0x036d }
            r15 = 0
            android.content.SharedPreferences r14 = r8.getSharedPreferences(r14, r15)     // Catch:{ JSONException -> 0x036d }
            java.lang.Boolean r16 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x036d }
            java.lang.String r15 = r16.toString()     // Catch:{ JSONException -> 0x036d }
            java.lang.String r14 = r14.getString(r10, r15)     // Catch:{ JSONException -> 0x036d }
            r15 = 0
            boolean r14 = e.x.v(r14, r15)     // Catch:{ JSONException -> 0x036d }
            if (r14 == 0) goto L_0x02e3
            java.lang.String r14 = r13.getString(r9, r12)     // Catch:{ JSONException -> 0x036d }
            h.f r15 = new h.f     // Catch:{ JSONException -> 0x036d }
            r15.<init>(r8, r13, r14)     // Catch:{ JSONException -> 0x036d }
            r8 = 1
            goto L_0x02e5
        L_0x02e3:
            r8 = 0
            r15 = 0
        L_0x02e5:
            java.lang.Object r14 = r6.get(r7)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r14 = r14.toString()     // Catch:{ JSONException -> 0x036d }
            if (r8 == 0) goto L_0x02f0
            r13 = r15
        L_0x02f0:
            java.lang.String r8 = "OTT_CONSENT_STATUS"
            java.lang.String r8 = r13.getString(r8, r12)     // Catch:{ JSONException -> 0x036d }
            if (r8 == 0) goto L_0x032b
            boolean r13 = b.c.o(r8)     // Catch:{ JSONException -> 0x036d }
            if (r13 != 0) goto L_0x032b
            java.util.Locale r13 = java.util.Locale.ENGLISH     // Catch:{ JSONException -> 0x036d }
            java.lang.String r14 = r14.toLowerCase(r13)     // Catch:{ JSONException -> 0x036d }
            org.json.JSONObject r15 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0318 }
            java.lang.String r8 = r8.toLowerCase(r13)     // Catch:{ JSONException -> 0x0318 }
            r15.<init>(r8)     // Catch:{ JSONException -> 0x0318 }
            boolean r8 = r15.has(r14)     // Catch:{ JSONException -> 0x0319 }
            if (r8 == 0) goto L_0x0316
            r8 = 1
            r13 = 4
            goto L_0x0332
        L_0x0316:
            r13 = 4
            goto L_0x0331
        L_0x0318:
            r15 = 0
        L_0x0319:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x036d }
            r8.<init>()     // Catch:{ JSONException -> 0x036d }
            java.lang.String r13 = "error in json parsing for customGroup Value = "
            r8.append(r13)     // Catch:{ JSONException -> 0x036d }
            r8.append(r15)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x036d }
            goto L_0x032d
        L_0x032b:
            java.lang.String r8 = "customGroup Value not set."
        L_0x032d:
            r13 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r11, r8)     // Catch:{ JSONException -> 0x036d }
        L_0x0331:
            r8 = 0
        L_0x0332:
            if (r8 != 0) goto L_0x0348
            java.lang.Object r8 = r6.get(r7)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x036d }
            java.lang.String r14 = "OT_UI_VALID_GROUP_IDS"
            java.lang.String r14 = r2.getString(r14, r12)     // Catch:{ JSONException -> 0x036d }
            boolean r8 = b.c.p(r8, r14)     // Catch:{ JSONException -> 0x036d }
            if (r8 == 0) goto L_0x0353
        L_0x0348:
            java.lang.Object r8 = r6.get(r7)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x036d }
            r0.put(r8)     // Catch:{ JSONException -> 0x036d }
        L_0x0353:
            int r7 = r7 + 1
            goto L_0x0297
        L_0x0357:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x036d }
            r2.<init>()     // Catch:{ JSONException -> 0x036d }
            java.lang.String r4 = "Groups belong to CCPA category : "
            r2.append(r4)     // Catch:{ JSONException -> 0x036d }
            r2.append(r0)     // Catch:{ JSONException -> 0x036d }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x036d }
            r4 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r3, r2)     // Catch:{ JSONException -> 0x036d }
            goto L_0x0388
        L_0x036d:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Error while fetching CCPA groups, err : "
            r2.append(r4)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
            r0 = 0
        L_0x0388:
            if (r0 == 0) goto L_0x038c
            r11 = r0
            goto L_0x038d
        L_0x038c:
            r11 = 0
        L_0x038d:
            if (r11 == 0) goto L_0x03d7
            int r0 = r11.length()
            if (r0 != 0) goto L_0x0396
            goto L_0x03d7
        L_0x0396:
            e.l r0 = new e.l     // Catch:{ JSONException -> 0x03c0 }
            android.content.Context r2 = r1.f11004a     // Catch:{ JSONException -> 0x03c0 }
            r0.<init>(r2)     // Catch:{ JSONException -> 0x03c0 }
            r6 = 0
        L_0x039e:
            int r2 = r11.length()     // Catch:{ JSONException -> 0x03c0 }
            if (r6 >= r2) goto L_0x03b4
            java.lang.Object r2 = r11.get(r6)     // Catch:{ JSONException -> 0x03c0 }
            java.lang.String r2 = r2.toString()     // Catch:{ JSONException -> 0x03c0 }
            r4 = r21
            r0.m(r2, r4)     // Catch:{ JSONException -> 0x03c0 }
            int r6 = r6 + 1
            goto L_0x039e
        L_0x03b4:
            r4 = r21
            r2 = r17
            r0.m(r2, r4)     // Catch:{ JSONException -> 0x03c0 }
            r2 = 0
            r0.g(r2, r2)     // Catch:{ JSONException -> 0x03c0 }
            goto L_0x03dd
        L_0x03c0:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Could not update the consent for CCPA groups, err : "
            r2.append(r4)
            java.lang.String r0 = r0.getMessage()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            goto L_0x03d9
        L_0x03d7:
            java.lang.String r0 = "Subgroups belong to CCPA category not found"
        L_0x03d9:
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
        L_0x03dd:
            r2 = 1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.h.e(boolean, boolean):boolean");
    }

    public void f() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11004a);
        if (defaultSharedPreferences.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
            defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }

    public void g() {
        Context context = this.f11004a;
        d dVar = new d(context, "OTT_DEFAULT_USER");
        new b(context);
        if (dVar.a().getBoolean("OT_GPP_IS_ENABLED", false)) {
            f();
        } else {
            this.f11006c.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
        }
    }
}
