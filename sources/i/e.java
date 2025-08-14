package i;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTProfileSyncParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams;
import com.onetrust.otpublishers.headless.Public.DataModel.OTSdkParams;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseType;
import e.k;
import e.s;
import e.t;
import e.x;
import fd.f;
import h.d;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.u;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public final d f11625a;

    /* renamed from: b  reason: collision with root package name */
    public final b f11626b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f11627c;

    public e(@NonNull Context context) {
        this.f11627c = context;
        d dVar = new d(context, "OTT_DEFAULT_USER", false);
        this.f11625a = dVar;
        this.f11626b = new b(context, dVar);
    }

    public static boolean i(@NonNull String str, @NonNull d dVar) {
        JSONObject jSONObject;
        String string = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        JSONArray jSONArray = new JSONArray();
        if (!c.o(string)) {
            try {
                jSONArray = new JSONArray(string);
            } catch (JSONException e10) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e10.getMessage());
            }
        }
        String lowerCase = str.toLowerCase(Locale.US);
        if (j(jSONArray, lowerCase)) {
            return false;
        }
        OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
        jSONArray.put(lowerCase);
        String string2 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
        if (string2 == null) {
            jSONObject = new JSONObject();
        }
        String string3 = dVar.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
        if (!lowerCase.equalsIgnoreCase(string3)) {
            string3 = UUID.randomUUID().toString();
        }
        jSONObject.put(lowerCase, string3);
        dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    public static boolean j(@NonNull JSONArray jSONArray, @NonNull String str) {
        return -1 != k(jSONArray, str);
    }

    public static int k(@NonNull JSONArray jSONArray, @NonNull String str) {
        String lowerCase = str.toLowerCase(Locale.US);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (lowerCase.equalsIgnoreCase(jSONArray.getString(i10))) {
                return i10;
            }
        }
        return -1;
    }

    @Nullable
    public String a(@Nullable OTSdkParams oTSdkParams) {
        OTProfileSyncParams otProfileSyncParams;
        if (!(oTSdkParams == null || (otProfileSyncParams = oTSdkParams.getOtProfileSyncParams()) == null)) {
            String identifier = otProfileSyncParams.getIdentifier();
            if (!c.o(identifier)) {
                return identifier;
            }
            if (identifier != null && identifier.isEmpty()) {
                return o();
            }
        }
        return this.f11625a.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", (String) null);
    }

    public final void b(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK) {
        d dVar = new d(this.f11627c, "OTT_DEFAULT_USER", false);
        Context context = this.f11627c;
        new g.e(context).i((u<String>) null, x.f(dVar), (OTCallback) null, (Handler) null, oTPublishersHeadlessSDK, false);
        new t(context).k(context, dVar.a().getString("OT_IAB_GLOBAL_VENDORLIST", ""));
        new s(context).d(context, dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", (String) null));
        OTLogger.a(4, "MultiprofileConsent", "The user’s profile has been switched successfully. Profile switched to : " + str);
    }

    public final void c(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @Nullable OTCallback oTCallback) {
        OTLogger.a(3, "MultiprofileConsent", "Switch profile with data download failed, so switching profile without data download now.");
        b(str, oTPublishersHeadlessSDK);
        if (oTCallback != null) {
            oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 9, this.f11627c.getResources().getString(f.ott_data_parsed_with_existing_data), ""));
        }
    }

    public boolean d() {
        String string = this.f11625a.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        if (c.o(string)) {
            return true;
        }
        JSONArray jSONArray = new JSONArray(string);
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            g(jSONArray.getString(i10));
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0066 A[SYNTHETIC, Splitter:B:15:0x0066] */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e(@androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getOldProfileID()
            boolean r1 = b.c.o(r0)
            r2 = 5
            java.lang.String r3 = "OneTrust"
            if (r1 == 0) goto L_0x0032
            java.lang.String r0 = "Empty oldProfileID passed,  using the generic profile Id as oldProfileID."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
            java.lang.String r0 = r5.l()
            com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams$OTRenameProfileParamsBuilder r1 = com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams.OTRenameProfileParamsBuilder.newInstance()
            com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams$OTRenameProfileParamsBuilder r1 = r1.setOldProfileID(r0)
            java.lang.String r4 = r6.getNewProfileID()
            com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams$OTRenameProfileParamsBuilder r1 = r1.setNewProfileID(r4)
            java.lang.String r6 = r6.getIdentifierType()
            com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams$OTRenameProfileParamsBuilder r6 = r1.setIdentifierType(r6)
            com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams r6 = r6.build()
        L_0x0032:
            java.lang.String r1 = r6.getNewProfileID()
            boolean r0 = b.c.o(r0)
            r4 = 0
            if (r0 == 0) goto L_0x0044
            java.lang.String r0 = "Empty oldProfileID passed,  and no Active profile exist. Rename profile failed."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
        L_0x0042:
            r0 = 0
            goto L_0x0051
        L_0x0044:
            boolean r0 = b.c.o(r1)
            if (r0 == 0) goto L_0x0050
            java.lang.String r0 = "Empty newProfileID passed,  Please pass a valid user ID to update."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r3, r0)
            goto L_0x0042
        L_0x0050:
            r0 = 1
        L_0x0051:
            h.d r1 = r5.f11625a
            android.content.SharedPreferences r1 = r1.a()
            r2 = 0
            java.lang.String r3 = "OT_MULTI_PROFILE_ID_MAP"
            java.lang.String r1 = r1.getString(r3, r2)
            if (r0 == 0) goto L_0x0087
            boolean r0 = b.c.o(r1)
            if (r0 != 0) goto L_0x0087
            boolean r4 = r5.f(r6, r1)     // Catch:{ JSONException -> 0x006b }
            goto L_0x0087
        L_0x006b:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "JSON error on renameProfile. Error = "
            r0.append(r1)
            java.lang.String r6 = r6.getMessage()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            r0 = 6
            java.lang.String r1 = "MultiprofileConsent"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r6)
        L_0x0087:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i.e.e(com.onetrust.otpublishers.headless.Public.DataModel.OTRenameProfileParams):boolean");
    }

    public final boolean f(@NonNull OTRenameProfileParams oTRenameProfileParams, String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray(str);
        String oldProfileID = oTRenameProfileParams.getOldProfileID();
        String newProfileID = oTRenameProfileParams.getNewProfileID();
        if (!j(jSONArray, oldProfileID)) {
            OTLogger.a(5, "MultiprofileConsent", "No user profile found with ID " + oldProfileID + ". Please pass a valid user ID to update");
            z10 = false;
        } else {
            z10 = true;
        }
        if (j(jSONArray, newProfileID)) {
            OTLogger.a(5, "MultiprofileConsent", "Two users cannot have the same user ID " + newProfileID + ". Thus, pass a unique user ID");
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z10 || !z11) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            OTLogger.a(5, "MultiprofileConsent", "Renaming profile ID from  " + oldProfileID + " , to " + newProfileID + " .");
            String l10 = l();
            String string = this.f11625a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
            d dVar = this.f11625a;
            String string2 = dVar.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
            JSONArray jSONArray2 = new JSONArray();
            if (!c.o(string2)) {
                try {
                    jSONArray2 = new JSONArray(string2);
                } catch (JSONException e10) {
                    OTLogger.a(6, "MultiprofileConsent", "Error on getting multi-profile id maps. Error = " + e10.getMessage());
                }
            }
            Locale locale = Locale.US;
            String lowerCase = newProfileID.toLowerCase(locale);
            if (!j(jSONArray2, lowerCase)) {
                String p10 = p(oldProfileID.toLowerCase(locale));
                m(oldProfileID);
                OTLogger.a(3, "MultiprofileConsent", "Adding profileID " + lowerCase + " to the profile map.");
                jSONArray2.put(lowerCase);
                String string3 = dVar.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
                if (string3 == null) {
                    jSONObject = new JSONObject();
                }
                jSONObject.put(lowerCase, p10);
                dVar.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray2.toString()).apply();
                dVar.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                String oldProfileID2 = oTRenameProfileParams.getOldProfileID();
                String newProfileID2 = oTRenameProfileParams.getNewProfileID();
                if (oldProfileID2.equalsIgnoreCase(l10)) {
                    this.f11626b.a(newProfileID2);
                }
                if (oldProfileID2.equalsIgnoreCase(string)) {
                    this.f11625a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
                }
                try {
                    k kVar = new k(this.f11627c);
                    kVar.c(this.f11627c, newProfileID2);
                    kVar.b(2);
                    String identifierType = oTRenameProfileParams.getIdentifierType();
                    d dVar2 = kVar.f11010b.f11542a;
                    dVar2.getClass();
                    if (!c.o(identifierType)) {
                        dVar2.a().edit().putString("OTT_IDENTIFIER_TYPE", identifierType).apply();
                    }
                    return true;
                } catch (JSONException e11) {
                    OTLogger.a(6, "MultiprofileConsent", "error in updating consent : " + e11.getMessage());
                }
            }
        }
        return false;
    }

    public boolean g(@NonNull String str) {
        String str2;
        String lowerCase = str.toLowerCase(Locale.US);
        String r10 = r(lowerCase);
        boolean z10 = true;
        if (!c.o(r10)) {
            String str3 = "com.onetrust.otpublishers.headless.preference.OTT_USER_" + r10;
            this.f11627c.getSharedPreferences(str3, 0).edit().clear().apply();
            if (Build.VERSION.SDK_INT >= 24) {
                if (this.f11627c.deleteSharedPreferences(str3)) {
                    OTLogger.a(4, "MultiprofileConsent", "Profile file " + str3 + " deleted.");
                    str2 = "Profile " + lowerCase + " deleted.";
                } else {
                    OTLogger.a(4, "MultiprofileConsent", "Failed to delete profile file " + str3 + " .");
                    str2 = "Failed to delete profile " + lowerCase + " .";
                    z10 = false;
                }
                OTLogger.a(4, "MultiprofileConsent", str2);
            }
        }
        m(lowerCase);
        return z10;
    }

    public boolean h(@NonNull String str, @NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @Nullable OTCallback oTCallback, boolean z10, @Nullable String str2, @Nullable String str3) {
        boolean z11;
        String lowerCase = str.toLowerCase(Locale.US);
        try {
            z11 = g(lowerCase);
        } catch (JSONException e10) {
            OTLogger.a(6, "MultiprofileConsent", "Exception on profile delete for id = " + lowerCase + " . Exception = " + e10.getMessage());
            z11 = false;
        }
        if (z11) {
            if (lowerCase.equalsIgnoreCase(this.f11625a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null))) {
                this.f11625a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", "").apply();
            }
            if (lowerCase.equalsIgnoreCase(l())) {
                v("");
                n(o(), oTPublishersHeadlessSDK, oTCallback, z10, str2, str3);
            } else if (oTCallback != null) {
                oTCallback.onSuccess(new OTResponse(OTResponseType.OT_SUCCESS, 14, this.f11627c.getResources().getString(f.ott_profile_delete_profile_success), ""));
            }
        } else if (oTCallback != null) {
            oTCallback.onFailure(new OTResponse(OTResponseType.OT_ERROR, 13, this.f11627c.getResources().getString(f.ott_profile_delete_profile_error), ""));
        }
        return z11;
    }

    @Nullable
    public String l() {
        return this.f11625a.a().getString("OT_ACTIVE_PROFILE_ID", "");
    }

    public final boolean m(@NonNull String str) {
        String string = this.f11625a.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        String string2 = this.f11625a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
        if (c.o(string) || c.o(string2)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray(string);
        JSONObject jSONObject = new JSONObject(string2);
        int k10 = k(jSONArray, str);
        if (-1 == k10) {
            return false;
        }
        jSONObject.remove(jSONArray.getString(k10));
        jSONArray.remove(k10);
        this.f11625a.a().edit().putString("OT_MULTI_PROFILE_ID_MAP", jSONArray.toString()).apply();
        this.f11625a.a().edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004f A[Catch:{ Exception -> 0x0054 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0125  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean n(@androidx.annotation.NonNull java.lang.String r17, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r18, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.OTCallback r19, boolean r20, @androidx.annotation.Nullable java.lang.String r21, @androidx.annotation.Nullable java.lang.String r22) {
        /*
            r16 = this;
            r1 = r16
            r10 = r18
            r11 = r19
            java.lang.String r2 = "OneTrust"
            java.lang.String r3 = ""
            android.content.Context r0 = r1.f11627c
            h.d r4 = new h.d
            java.lang.String r5 = "OTT_DEFAULT_USER"
            r4.<init>(r0, r5)
            r6 = 6
            r7 = 3
            android.content.SharedPreferences r0 = r4.a()     // Catch:{ Exception -> 0x0054 }
            java.lang.String r4 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r0.getString(r4, r3)     // Catch:{ Exception -> 0x0054 }
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x0054 }
            if (r4 != 0) goto L_0x0044
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x002b }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x002b }
            goto L_0x0049
        L_0x002b:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0054 }
            r4.<init>()     // Catch:{ Exception -> 0x0054 }
            java.lang.String r8 = "error while returning culture domain data, err: "
            r4.append(r8)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x0054 }
            r4.append(r0)     // Catch:{ Exception -> 0x0054 }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0054 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r2, r0)     // Catch:{ Exception -> 0x0054 }
        L_0x0044:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0054 }
            r4.<init>()     // Catch:{ Exception -> 0x0054 }
        L_0x0049:
            int r0 = r4.length()     // Catch:{ Exception -> 0x0054 }
            if (r0 <= 0) goto L_0x006d
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x0054 }
            goto L_0x006e
        L_0x0054:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r8 = "empty data as SDK not yet initialized "
            r4.append(r8)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r2, r0)
        L_0x006d:
            r0 = r3
        L_0x006e:
            boolean r0 = b.c.o(r0)
            java.lang.String r2 = "OTError"
            r4 = 5
            r12 = 0
            java.lang.String r8 = "MultiprofileConsent"
            if (r0 == 0) goto L_0x0098
            java.lang.String r0 = "Domain data not exist."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r8, r0)
            if (r11 == 0) goto L_0x0097
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r0 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            android.content.Context r4 = r1.f11627c
            android.content.res.Resources r4 = r4.getResources()
            int r5 = fd.f.ott_profile_sdk_not_initialized
            java.lang.String r4 = r4.getString(r5)
            r5 = 11
            r0.<init>(r2, r5, r4, r3)
            r11.onFailure(r0)
        L_0x0097:
            return r12
        L_0x0098:
            k.a r0 = new k.a
            android.content.Context r9 = r1.f11627c
            r0.<init>(r9)
            r0.c()
            boolean r0 = r17.isEmpty()
            if (r0 == 0) goto L_0x00ad
            java.lang.String r0 = r16.o()
            goto L_0x00af
        L_0x00ad:
            r0 = r17
        L_0x00af:
            android.content.Context r9 = r1.f11627c
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r14 = "com.onetrust.otpublishers.headless.preference"
            r13.append(r14)
            r13.append(r5)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r13, r12)
            java.lang.String r13 = "OT_MULTI_PROFILE_CONSENT_ENABLED"
            boolean r13 = r9.getBoolean(r13, r12)
            if (r13 == 0) goto L_0x0104
            boolean r13 = r1.t(r0)
            if (r13 == 0) goto L_0x0102
            int r13 = r16.q()
            java.lang.String r15 = "OT_MULTI_PROFILE_MAXIMUM_PROFILES_LIMIT"
            int r9 = r9.getInt(r15, r6)
            if (r13 < r9) goto L_0x0102
            java.lang.String r15 = "Max number of profiles already created. Please delete one of the profiles to be able to add a new one."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r8, r15)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r14 = "multiProfileCount = "
            r15.append(r14)
            r15.append(r13)
            java.lang.String r13 = ", multiProfileLimit = "
            r15.append(r13)
            r15.append(r9)
            java.lang.String r9 = r15.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r9)
            goto L_0x0109
        L_0x0102:
            r9 = 1
            goto L_0x010a
        L_0x0104:
            java.lang.String r9 = "Multi Profile Consent is disabled. Please enable Multi Profile Consent from OneTrust Admin."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r8, r9)
        L_0x0109:
            r9 = 0
        L_0x010a:
            if (r9 != 0) goto L_0x0125
            if (r11 == 0) goto L_0x0124
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r0 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            android.content.Context r4 = r1.f11627c
            android.content.res.Resources r4 = r4.getResources()
            int r5 = fd.f.ott_profile_switch_profile_not_supported
            java.lang.String r4 = r4.getString(r5)
            r5 = 12
            r0.<init>(r2, r5, r4, r3)
            r11.onFailure(r0)
        L_0x0124:
            return r12
        L_0x0125:
            int r2 = r1.u(r0)
            if (r2 < 0) goto L_0x015b
            boolean r9 = r16.s()
            if (r9 != 0) goto L_0x015b
            java.lang.String r9 = "multiProfileEnabled"
            java.lang.String r13 = "switchProfile flow ,calling enableMultiProfile."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r9, r13)
            android.content.Context r13 = r1.f11627c
            h.d r14 = new h.d
            r14.<init>(r13, r5, r12)
            java.lang.String r13 = "enableMultiProfile called."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r9, r13)
            android.content.SharedPreferences r9 = r14.a()
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.Boolean r13 = java.lang.Boolean.TRUE
            java.lang.String r13 = r13.toString()
            java.lang.String r14 = "OT_ENABLE_MULTI_PROFILE"
            android.content.SharedPreferences$Editor r9 = r9.putString(r14, r13)
            r9.apply()
        L_0x015b:
            java.lang.String r9 = "OTSuccess"
            if (r2 <= 0) goto L_0x0250
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r13 = "Switch profile for the user : : "
            r2.append(r13)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r2)
            android.content.Context r2 = r1.f11627c
            h.d r13 = new h.d
            r13.<init>(r2, r5)
            h.e r2 = new h.e
            r2.<init>((h.d) r13)
            h.d r5 = r2.f11542a
            android.content.SharedPreferences r5 = r5.a()
            android.content.SharedPreferences$Editor r5 = r5.edit()
            java.lang.String r13 = "OTT_DATA_SUBJECT_IDENTIFIER"
            android.content.SharedPreferences$Editor r5 = r5.putString(r13, r0)
            r5.apply()
            r5 = 2
            h.d r2 = r2.f11542a
            android.content.SharedPreferences r2 = r2.a()
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r13 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r13, r5)
            r2.apply()
            if (r20 != 0) goto L_0x01ca
            java.lang.String r2 = "Switch profile without data download."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r2)
            r1.b(r0, r10)
            if (r11 == 0) goto L_0x024e
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r0 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            android.content.Context r2 = r1.f11627c
            android.content.res.Resources r2 = r2.getResources()
            int r4 = fd.f.ott_data_parsed_with_existing_data
            java.lang.String r2 = r2.getString(r4)
            r4 = 9
            r0.<init>(r9, r4, r2, r3)
            r11.onSuccess(r0)
            goto L_0x024e
        L_0x01ca:
            java.lang.String r2 = "Switch profile with data download."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r2)
            h.d r2 = r1.f11625a
            android.content.SharedPreferences r2 = r2.a()
            java.lang.String r5 = "OTT_BLOBLOCATION"
            java.lang.String r5 = r2.getString(r5, r3)
            h.d r2 = r1.f11625a
            android.content.SharedPreferences r2 = r2.a()
            java.lang.String r7 = "OTT_DOMAIN"
            java.lang.String r7 = r2.getString(r7, r3)
            boolean r2 = b.c.o(r5)
            if (r2 != 0) goto L_0x0243
            boolean r2 = b.c.o(r7)
            if (r2 == 0) goto L_0x01f4
            goto L_0x0243
        L_0x01f4:
            g.i r2 = new g.i
            r2.<init>()
            android.content.Context r9 = r1.f11627c
            boolean r2 = r2.a(r9)
            if (r2 == 0) goto L_0x023c
            h.d r2 = r1.f11625a
            android.content.SharedPreferences r2 = r2.a()
            java.lang.String r6 = "OTT_LANG_CODE"
            java.lang.String r6 = r2.getString(r6, r3)
            boolean r2 = b.c.y(r6)
            if (r2 != 0) goto L_0x0222
            android.content.Context r2 = r1.f11627c
            android.content.res.Resources r2 = r2.getResources()
            int r3 = fd.f.warn_invalid_lang
            java.lang.String r2 = r2.getString(r3)
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r8, r2)
        L_0x0222:
            i.c r8 = new i.c
            r8.<init>(r1, r11, r0, r10)
            g.e r2 = new g.e
            android.content.Context r3 = r1.f11627c
            r2.<init>(r3)
            r3 = r5
            r4 = r7
            r5 = r6
            r6 = r8
            r7 = r21
            r8 = r22
            r9 = r18
            r2.h(r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0249
        L_0x023c:
            java.lang.String r2 = "Server not reachable"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r8, r2)
            r12 = -3
            goto L_0x0249
        L_0x0243:
            java.lang.String r2 = "empty parameters passed"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r8, r2)
            r12 = -2
        L_0x0249:
            if (r12 >= 0) goto L_0x024e
            r1.c(r0, r10, r11)
        L_0x024e:
            r12 = 1
            goto L_0x027c
        L_0x0250:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Profile already active for the user : "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)
            if (r11 == 0) goto L_0x027c
            com.onetrust.otpublishers.headless.Public.Response.OTResponse r0 = new com.onetrust.otpublishers.headless.Public.Response.OTResponse
            android.content.Context r2 = r1.f11627c
            android.content.res.Resources r2 = r2.getResources()
            int r4 = fd.f.ott_profile_already_active
            java.lang.String r2 = r2.getString(r4)
            r4 = 10
            r0.<init>(r9, r4, r2, r3)
            r11.onSuccess(r0)
        L_0x027c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: i.e.n(java.lang.String, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, com.onetrust.otpublishers.headless.Public.OTCallback, boolean, java.lang.String, java.lang.String):boolean");
    }

    @NonNull
    public String o() {
        String string = this.f11625a.a().getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
        if (!c.o(string)) {
            return string;
        }
        String uuid = UUID.randomUUID().toString();
        w(uuid);
        return uuid;
    }

    @NonNull
    public String p(@NonNull String str) {
        String r10 = r(str);
        return r10 != null ? r10 : o();
    }

    public int q() {
        String string = this.f11625a.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        if (c.o(string)) {
            return -1;
        }
        try {
            return new JSONArray(string).length();
        } catch (JSONException e10) {
            OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap JSON. Error = " + e10.getMessage());
            return -1;
        }
    }

    @Nullable
    public final String r(@NonNull String str) {
        boolean z10;
        boolean z11;
        String string = this.f11625a.a().getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
        if (!c.o(string)) {
            try {
                String string2 = new JSONObject(string).getString(str);
                if (!c.o(string2)) {
                    return string2;
                }
            } catch (JSONException e10) {
                OTLogger.a(6, "MultiprofileConsent", "Error on profile ID file name map. Error = " + e10.getMessage());
            }
        }
        Context context = this.f11627c;
        boolean z12 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        String string3 = sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        String string4 = sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
        if (c.o(string3) || !c.o(string4)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            if (context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0).getLong("OT_SDK_VERSION_CODE", 0) >= 63900) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                try {
                    Context context2 = this.f11627c;
                    context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + str, 0);
                    z12 = true;
                } catch (IllegalArgumentException e11) {
                    OTLogger.a(6, "MultiprofileConsent", "Error on file creation, file name = " + str);
                    OTLogger.a(6, "MultiprofileConsent", "Error on file creation, error = " + e11.getMessage());
                }
                if (z12) {
                    return str;
                }
            }
        }
        return null;
    }

    public boolean s() {
        return x.v(this.f11625a.a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false);
    }

    public boolean t(@Nullable String str) {
        if (str == null) {
            return false;
        }
        String string = this.f11625a.a().getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        if (!c.o(string)) {
            try {
                return !j(new JSONArray(string), str);
            } catch (JSONException e10) {
                OTLogger.a(6, "MultiprofileConsent", "Error on getting profilemap. Error = " + e10.getMessage());
            }
        }
        return false;
    }

    @VisibleForTesting
    public int u(@Nullable String str) {
        String l10 = l();
        if (!c.o(l10) && l10.equalsIgnoreCase(str)) {
            return 0;
        }
        if (!c.o(str)) {
            this.f11626b.b(l10, str, true, true);
            return 1;
        } else if (str == null && c.o(l10)) {
            this.f11626b.b(l10, o(), false, false);
            return 2;
        } else if (str == null && !c.o(l10)) {
            return 3;
        } else {
            if (str == null || !str.isEmpty()) {
                return -1;
            }
            this.f11626b.b(l10, o(), true, true);
            return 4;
        }
    }

    public void v(@NonNull String str) {
        this.f11625a.a().edit().putString("OT_ACTIVE_PROFILE_ID", str.toLowerCase(Locale.US)).apply();
    }

    public void w(@NonNull String str) {
        this.f11625a.a().edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", str).apply();
    }
}
