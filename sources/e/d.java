package e;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.a;
import b.c;
import com.google.android.gms.common.Scopes;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTBroadcastServiceKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABCCPAKeys;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import h.e;
import h.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y.b;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public Context f10993a;

    /* renamed from: b  reason: collision with root package name */
    public final h.d f10994b;

    /* renamed from: c  reason: collision with root package name */
    public final e f10995c;

    /* renamed from: d  reason: collision with root package name */
    public final f.d f10996d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f10997e = false;

    /* renamed from: f  reason: collision with root package name */
    public JSONArray f10998f;

    /* renamed from: g  reason: collision with root package name */
    public JSONArray f10999g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f11000h;

    /* renamed from: i  reason: collision with root package name */
    public f f11001i = new f();

    public d(@NonNull Context context) {
        this.f10993a = context;
        this.f10994b = new h.d(context, "OTT_DEFAULT_USER");
        this.f10995c = new e(context);
        this.f10996d = new f.d(context);
    }

    public static void E(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        F(jSONObject, jSONObject2, "PcTextColor");
        F(jSONObject, jSONObject2, "PcButtonColor");
        F(jSONObject, jSONObject2, "PcButtonColor");
        F(jSONObject, jSONObject2, "PcButtonTextColor");
        F(jSONObject, jSONObject2, "PcBackgroundColor");
        F(jSONObject, jSONObject2, "PcMenuColor");
        F(jSONObject, jSONObject2, "PcMenuHighLightColor");
        F(jSONObject, jSONObject2, "PcLinksTextColor");
        F(jSONObject, jSONObject2, "OptanonLogo");
        l(jSONObject, jSONObject2, "ShowCookieList");
        l(jSONObject, jSONObject2, "PCShowCookieHost");
        l(jSONObject, jSONObject2, "PCShowCookieDuration");
        l(jSONObject, jSONObject2, "PCShowCookieType");
        l(jSONObject, jSONObject2, "PCShowCookieCategory");
        F(jSONObject, jSONObject2, "BConsentText");
        F(jSONObject, jSONObject2, "BLegitInterestText");
        if (jSONObject2.has("PCShowCookieDescription") && !jSONObject2.isNull("PCShowCookieDescription")) {
            jSONObject.put("PCShowCookieDescription", jSONObject2.get("PCShowCookieDescription").toString());
        }
        F(jSONObject, jSONObject2, "AllowHostOptOut");
        F(jSONObject, jSONObject2, "IabLegalTextUrl");
        jSONObject.put("BConsentPurposesText", jSONObject2.optString("BConsentPurposesText", ""));
        jSONObject.put("BLegitimateInterestPurposesText", jSONObject2.optString("BLegitimateInterestPurposesText", ""));
        jSONObject.put("BSpecialFeaturesText", jSONObject2.optString("BSpecialFeaturesText", ""));
        jSONObject.put("BSpecialPurposesText", jSONObject2.optString("BSpecialPurposesText", ""));
        jSONObject.put("BFeaturesText", jSONObject2.optString("BFeaturesText", ""));
    }

    public static void F(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getString(str));
            } catch (JSONException e10) {
                OTLogger.a(6, "OTData", "Error in appending pc data key. key = " + str + "Error message : " + e10.getMessage());
            }
        }
    }

    public static void H(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        F(jSONObject, jSONObject2, "MainText");
        F(jSONObject, jSONObject2, "MainInfoText");
        F(jSONObject, jSONObject2, "AboutText");
        F(jSONObject, jSONObject2, "AboutLink");
        F(jSONObject, jSONObject2, "AlwaysActiveText");
        F(jSONObject, jSONObject2, "VendorLevelOptOut");
        F(jSONObject, jSONObject2, "PreferenceCenterPosition");
        F(jSONObject, jSONObject2, "PreferenceCenterConfirmText");
        F(jSONObject, jSONObject2, "VendorListText");
        F(jSONObject, jSONObject2, "PCGrpDescLinkPosition");
        F(jSONObject, jSONObject2, "ThirdPartyCookieListText");
        F(jSONObject, jSONObject2, "PreferenceCenterManagePreferencesText");
        l(jSONObject, jSONObject2, "ShowPreferenceCenterCloseButton");
        F(jSONObject, jSONObject2, "CloseText");
        F(jSONObject, jSONObject2, "AddLinksToCookiepedia");
        F(jSONObject, jSONObject2, "CookieListEnabled");
        F(jSONObject, jSONObject2, "Center");
        F(jSONObject, jSONObject2, "Panel");
        F(jSONObject, jSONObject2, "Popup");
        F(jSONObject, jSONObject2, "List");
        F(jSONObject, jSONObject2, "Tab");
        F(jSONObject, jSONObject2, "PCFirstPartyCookieListText");
        F(jSONObject, jSONObject2, "PCViewCookiesText");
        F(jSONObject, jSONObject2, "PCenterBackText");
        F(jSONObject, jSONObject2, "PCenterVendorsListText");
        F(jSONObject, jSONObject2, "PCIABVendorsText");
        F(jSONObject, jSONObject2, "PCenterViewPrivacyPolicyText");
        F(jSONObject, jSONObject2, "PCenterClearFiltersText");
        F(jSONObject, jSONObject2, "PCenterApplyFiltersText");
        F(jSONObject, jSONObject2, "PCenterAllowAllConsentText");
        F(jSONObject, jSONObject2, "PCenterRejectAllButtonText");
        l(jSONObject, jSONObject2, "PCenterShowRejectAllButton");
        F(jSONObject, jSONObject2, "ConfirmText");
        F(jSONObject, jSONObject2, "PCenterCookiesListText");
        F(jSONObject, jSONObject2, "PCenterCancelFiltersText");
        l(jSONObject, jSONObject2, "PCenterEnableAccordion");
        l(jSONObject, jSONObject2, "IsIabEnabled");
        F(jSONObject, jSONObject2, "PCGrpDescType");
        F(jSONObject, jSONObject2, "PCVendorFullLegalText");
        F(jSONObject, jSONObject2, "IabType");
        F(jSONObject, jSONObject2, "PCenterVendorListDescText");
        F(jSONObject, jSONObject2, "PCPrivacyLinkActionAriaLabel");
        F(jSONObject, jSONObject2, "PCLogoScreenReader");
        F(jSONObject, jSONObject2, "PCDSIDCopyAriaLabel");
        F(jSONObject, jSONObject2, "CloseText");
        F(jSONObject, jSONObject2, "PCenterVendorListSearch");
        F(jSONObject, jSONObject2, "PCenterCookieListSearch");
        F(jSONObject, jSONObject2, "PCenterVendorListFilterAria");
        F(jSONObject, jSONObject2, "PCenterCookieListFilterAria");
        F(jSONObject, jSONObject2, "PCVendorListFilterUnselectedAriaLabel");
        F(jSONObject, jSONObject2, "PCVendorListFilterSelectedAriaLabel");
        F(jSONObject, jSONObject2, "PCIllusText");
        jSONObject.put("PCenterViewPrivacyPolicyText", jSONObject2.optString("PCenterViewPrivacyPolicyText", ""));
        jSONObject.put("PCenterVendorListLifespan", jSONObject2.optString("PCenterVendorListLifespan", ""));
        jSONObject.put("PCenterVendorListDisclosure", jSONObject2.optString("PCenterVendorListDisclosure", ""));
        jSONObject.put("PCenterVendorListNonCookieUsage", jSONObject2.optString("PCenterVendorListNonCookieUsage", ""));
        jSONObject.put("PCenterVendorListLifespanDay", jSONObject2.optString("PCenterVendorListLifespanDay", ""));
        jSONObject.put("PCenterVendorListLifespanDays", jSONObject2.optString("PCenterVendorListLifespanDays", ""));
        jSONObject.put("PCenterVendorListLifespanMonth", jSONObject2.optString("PCenterVendorListLifespanMonth", ""));
        jSONObject.put("PCenterVendorListLifespanMonths", jSONObject2.optString("PCenterVendorListLifespanMonths", ""));
        jSONObject.put("PCenterVendorListStorageIdentifier", jSONObject2.optString("PCenterVendorListStorageIdentifier", ""));
        jSONObject.put("PCenterVendorListStorageType", jSONObject2.optString("PCenterVendorListStorageType", ""));
        jSONObject.put("PCenterVendorListStorageDomain", jSONObject2.optString("PCenterVendorListStorageDomain", ""));
        jSONObject.put("PCenterVendorListStoragePurposes", jSONObject2.optString("PCenterVendorListStoragePurposes", ""));
        jSONObject.put("UseGoogleVendors", jSONObject2.optBoolean("UseGoogleVendors", false));
        jSONObject.put("PCVLSDomainsUsed", jSONObject2.optString("PCVLSDomainsUsed", ""));
        jSONObject.put("PCVLSUse", jSONObject2.optString("PCVLSUse", ""));
        jSONObject.put("PCVListDataDeclarationText", jSONObject2.optString("PCVListDataDeclarationText", ""));
        jSONObject.put("PCVListDataRetentionText", jSONObject2.optString("PCVListDataRetentionText", ""));
        jSONObject.put("PCVListStdRetentionText", jSONObject2.optString("PCVListStdRetentionText", ""));
        jSONObject.put("PCIABVendorLegIntClaimText", jSONObject2.optString("PCIABVendorLegIntClaimText", ""));
        jSONObject.put("SDKLanguageCode", t.w(jSONObject2));
        jSONObject.put("PCVendorsCountText", jSONObject2.optString("PCVendorsCountText", ""));
    }

    public static int a(@NonNull String str) {
        if ("OPT_OUT".equalsIgnoreCase(str) || "PENDING".equalsIgnoreCase(str) || "EXPIRED".equalsIgnoreCase(str) || "WITHDRAWN".equalsIgnoreCase(str)) {
            return 0;
        }
        return "ACTIVE".equalsIgnoreCase(str) ? 1 : -1;
    }

    public static void d(@NonNull String str, @NonNull JSONObject jSONObject) {
        boolean equals = str.equals("purposeLegitimateInterests");
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        JSONArray names = jSONObject2.names();
        if (names != null) {
            for (int i10 = 0; i10 < jSONObject2.length(); i10++) {
                jSONObject2.put(names.getString(i10), equals ? 1 : 0);
            }
            jSONObject.put(str, jSONObject2);
        }
    }

    public static void e(@NonNull JSONArray jSONArray, JSONArray jSONArray2) {
        for (int i10 = 0; i10 < jSONArray2.length(); i10++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Name", jSONArray2.getJSONObject(i10).getString("Name"));
            jSONObject.put("SdkId", jSONArray2.getJSONObject(i10).getString("SdkId"));
            jSONObject.put("Description", jSONArray2.getJSONObject(i10).getString("Description"));
            jSONArray.put(jSONObject);
        }
    }

    public static void h(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject, OTPublishersHeadlessSDK oTPublishersHeadlessSDK, int i10, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray3) {
        String str;
        if (!c.o(jSONArray2.getJSONObject(i10).optString("PurposeId"))) {
            jSONObject2.put("Id", jSONArray2.getJSONObject(i10).optString("PurposeId"));
            String str2 = "NOTGIVEN";
            jSONObject2.put("TransactionType", oTPublishersHeadlessSDK.getConsentStatusForGroupId(jSONArray2.getJSONObject(i10).optString("CustomGroupId"), jSONArray2.getJSONObject(i10).getString("Status")) == 0 ? str2 : "CONFIRMED");
            jSONArray.put(jSONObject2);
            str = jSONArray2.getJSONObject(i10).optString("PurposeId");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("Id", jSONArray2.getJSONObject(i10).optString("PurposeId"));
            if (!jSONArray2.getJSONObject(i10).getString("Status").equals("inactive")) {
                str2 = "CONFIRMED";
            }
            jSONObject3.put("TransactionType", str2);
            jSONArray3.put(jSONObject3);
        } else {
            str = "OT_PURPOSE_ID_" + i10;
        }
        jSONObject.put(str, jSONArray2.getJSONObject(i10).optString("CustomGroupId", ""));
    }

    public static void k(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2) {
        if (jSONObject2.has("IsIabEnabled") && jSONObject2.has("IabType")) {
            jSONObject.put("IsIabEnabled", jSONObject2.getBoolean("IsIabEnabled"));
            jSONObject.put("IabType", jSONObject2.getString("IabType"));
            if (jSONObject2.getBoolean("IsIabEnabled") && !"".equals(jSONObject2.getString("IabType"))) {
                F(jSONObject, jSONObject2, "BannerDPDTitle");
                if (jSONObject2.has("BannerDPDDescription") && !jSONObject2.isNull("BannerDPDDescription")) {
                    jSONObject.put("BannerDPDDescription", jSONObject2.get("BannerDPDDescription").toString());
                }
            }
        }
    }

    public static void l(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull String str) {
        if (jSONObject2.has(str)) {
            try {
                jSONObject.put(str, jSONObject2.getBoolean(str));
            } catch (JSONException e10) {
                OTLogger.a(6, "OTData", "Error in appending pc boolean data. key = " + str + "Error message : " + e10.getMessage());
            }
        }
    }

    public static void n(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull String str) {
        jSONObject.put(str.toLowerCase(Locale.ENGLISH), -1);
        if (jSONObject3.getString("Status").contains("always")) {
            jSONObject2.put(str, jSONObject3.getString("Status"));
        }
    }

    public static boolean q(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z10, @NonNull String str) {
        if (jSONObject.has(str) || z10) {
            return z10;
        }
        sharedPreferences.edit().putBoolean("OT_HAS_GROUP_CONFIG_CHANGED", true).apply();
        return true;
    }

    public static boolean w(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, @NonNull String str3, boolean z10) {
        int a10 = a(str2);
        if (a10 == -1 || a10 == jSONObject.getInt(str3)) {
            return z10;
        }
        OTLogger.a(4, "OTData", "Status setting to " + a10 + ", groupID = " + str3 + ", purpose id = " + str);
        jSONObject.put(str3, a10);
        return true;
    }

    public static boolean x(@NonNull JSONObject jSONObject, @NonNull String str, @NonNull String str2, boolean z10) {
        int a10 = a(str2);
        if (!jSONObject.has(str) || a10 == -1 || a10 == jSONObject.getInt(str)) {
            return z10;
        }
        OTLogger.a(4, "OTData", "Parent status setting to " + a10 + ", groupID = " + str);
        jSONObject.put(str, a10);
        return true;
    }

    public final void A() {
        String string = this.f10994b.a().getString("OTT_CONSENT_STATUS", "");
        String string2 = this.f10994b.a().getString("OTT_ALWAYS_ACTIVE_GROUPS", "");
        String string3 = this.f10994b.a().getString("OT_INTERNAL_SDK_STATUS_MAP", "");
        try {
            JSONObject jSONObject = new JSONObject();
            if (!c.o(string)) {
                jSONObject = new JSONObject(string);
            }
            if (!c.o(string2)) {
                JSONArray names = new JSONObject(string2).names();
                if (!a.c(names)) {
                    for (int i10 = 0; i10 < names.length(); i10++) {
                        jSONObject.put(names.getString(i10), 1);
                    }
                }
            }
            new g(this.f10993a).b(jSONObject);
            if (!c.o(string3)) {
                Context context = this.f10993a;
                JSONObject jSONObject2 = new JSONObject(string3);
                if (!a.d(jSONObject2)) {
                    try {
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            int i11 = jSONObject2.getInt(next);
                            if (2 == i11) {
                                i11 = 1;
                            }
                            OTLogger.a(4, "OTConsentChanges", "Sending " + next + " broadcast, value = " + i11);
                            Intent intent = new Intent(next);
                            intent.putExtra(OTBroadcastServiceKeys.EVENT_STATUS, i11);
                            intent.setPackage(context.getApplicationContext().getPackageName());
                            context.sendBroadcast(intent);
                        }
                    } catch (JSONException e10) {
                        OTLogger.a(6, "OTConsentChanges", "error in broadcasting SDK status. err = " + e10.getMessage() + " changedConsents = " + jSONObject2.toString());
                    }
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OTData", "error while broadcasting default consent values : " + e11.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0101  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(@androidx.annotation.NonNull java.lang.String r21, boolean r22) {
        /*
            r20 = this;
            r9 = r20
            java.lang.String r10 = "{}"
            java.lang.String r0 = ""
            java.lang.String r1 = "consentPayload"
            java.lang.String r11 = "OTData"
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            org.json.JSONArray r5 = new org.json.JSONArray
            r5.<init>()
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00dc }
            r8 = r21
            r7.<init>(r8)     // Catch:{ JSONException -> 0x00dc }
            java.lang.String r8 = "Groups"
            org.json.JSONArray r8 = r7.getJSONArray(r8)     // Catch:{ JSONException -> 0x00dc }
            h.d r7 = r9.f10994b     // Catch:{ JSONException -> 0x00dc }
            android.content.SharedPreferences r7 = r7.a()     // Catch:{ JSONException -> 0x00dc }
            java.lang.String r15 = "OTT_CONSENT_LOG_DATA"
            java.lang.String r7 = r7.getString(r15, r0)     // Catch:{ JSONException -> 0x00dc }
            h.d r15 = r9.f10994b     // Catch:{ JSONException -> 0x00dc }
            android.content.SharedPreferences r15 = r15.a()     // Catch:{ JSONException -> 0x00dc }
            java.lang.String r14 = "OT_CL_DEFAULT_PAYLOAD"
            java.lang.String r14 = r15.getString(r14, r0)     // Catch:{ JSONException -> 0x00dc }
            h.d r15 = r9.f10994b     // Catch:{ JSONException -> 0x00dc }
            android.content.SharedPreferences r15 = r15.a()     // Catch:{ JSONException -> 0x00dc }
            r16 = r2
            java.lang.String r2 = "OTT_INTERNAL_PURPOSE_GROUP_MAP"
            java.lang.String r0 = r15.getString(r2, r0)     // Catch:{ JSONException -> 0x00dc }
            boolean r2 = b.c.o(r7)     // Catch:{ JSONException -> 0x00dc }
            if (r2 != 0) goto L_0x006d
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00dc }
            r2.<init>(r7)     // Catch:{ JSONException -> 0x00dc }
            r15 = r2
            goto L_0x006f
        L_0x006d:
            r15 = r16
        L_0x006f:
            boolean r2 = b.c.o(r14)     // Catch:{ JSONException -> 0x00dc }
            if (r2 != 0) goto L_0x007a
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00dc }
            r3.<init>(r14)     // Catch:{ JSONException -> 0x00dc }
        L_0x007a:
            r14 = r3
            boolean r2 = b.c.o(r0)     // Catch:{ JSONException -> 0x00dc }
            if (r2 != 0) goto L_0x0086
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00dc }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x00dc }
        L_0x0086:
            r0 = r4
            boolean r2 = r15.has(r1)     // Catch:{ JSONException -> 0x00dc }
            java.lang.String r3 = "purposes"
            if (r2 == 0) goto L_0x0097
            org.json.JSONObject r2 = r15.getJSONObject(r1)     // Catch:{ JSONException -> 0x00dc }
            org.json.JSONArray r5 = r2.getJSONArray(r3)     // Catch:{ JSONException -> 0x00dc }
        L_0x0097:
            r7 = r5
            boolean r2 = r14.has(r1)     // Catch:{ JSONException -> 0x00dc }
            if (r2 == 0) goto L_0x00a6
            org.json.JSONObject r1 = r14.getJSONObject(r1)     // Catch:{ JSONException -> 0x00dc }
            org.json.JSONArray r6 = r1.getJSONArray(r3)     // Catch:{ JSONException -> 0x00dc }
        L_0x00a6:
            r16 = r6
            r6 = 0
        L_0x00a9:
            int r1 = r8.length()     // Catch:{ JSONException -> 0x00dc }
            if (r6 >= r1) goto L_0x00d1
            org.json.JSONObject r17 = r8.getJSONObject(r6)     // Catch:{ JSONException -> 0x00dc }
            r1 = r20
            r2 = r12
            r3 = r0
            r4 = r7
            r5 = r16
            r18 = r6
            r6 = r17
            r17 = r10
            r10 = r7
            r7 = r22
            r19 = r8
            r8 = r13
            r1.m(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ JSONException -> 0x00da }
            int r6 = r18 + 1
            r7 = r10
            r10 = r17
            r8 = r19
            goto L_0x00a9
        L_0x00d1:
            r17 = r10
            r10 = r7
            if (r22 == 0) goto L_0x00f8
            r9.o(r15, r14, r0, r10)     // Catch:{ JSONException -> 0x00da }
            goto L_0x00f8
        L_0x00da:
            r0 = move-exception
            goto L_0x00df
        L_0x00dc:
            r0 = move-exception
            r17 = r10
        L_0x00df:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Error in saveValidUIGroups , message = "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r11, r0)
        L_0x00f8:
            h.e r0 = r9.f10995c
            boolean r0 = r0.B()
            r7 = 3
            if (r0 != 0) goto L_0x01ba
            h.d r0 = r9.f10994b
            android.content.SharedPreferences r0 = r0.a()
            org.json.JSONArray r8 = r12.names()     // Catch:{ Exception -> 0x01a4 }
            boolean r1 = b.a.c(r8)     // Catch:{ Exception -> 0x01a4 }
            if (r1 == 0) goto L_0x0113
            goto L_0x01ba
        L_0x0113:
            java.lang.String r1 = "OT_GROUP_ID_OBJECT"
            r2 = r17
            java.lang.String r1 = r0.getString(r1, r2)     // Catch:{ Exception -> 0x01a4 }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x01a4 }
            r3.<init>()     // Catch:{ Exception -> 0x01a4 }
            boolean r4 = b.c.o(r1)     // Catch:{ Exception -> 0x01a4 }
            if (r4 != 0) goto L_0x0131
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x01a4 }
            java.util.Locale r4 = java.util.Locale.ROOT     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r1 = r1.toLowerCase(r4)     // Catch:{ Exception -> 0x01a4 }
            r3.<init>(r1)     // Catch:{ Exception -> 0x01a4 }
        L_0x0131:
            r10 = r3
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x01a4 }
            r1.<init>()     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r3 = "OT_ALL_CONSENTED_GROUPS"
            java.lang.String r2 = r0.getString(r3, r2)     // Catch:{ Exception -> 0x01a4 }
            boolean r3 = b.c.o(r2)     // Catch:{ Exception -> 0x01a4 }
            if (r3 != 0) goto L_0x0148
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x01a4 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x01a4 }
        L_0x0148:
            r14 = r1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01a4 }
            r1.<init>()     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r2 = "setGroupConfigChangedFlag groups type:"
            r1.append(r2)     // Catch:{ Exception -> 0x01a4 }
            r1.append(r10)     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x01a4 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r11, r1)     // Catch:{ Exception -> 0x01a4 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01a4 }
            r1.<init>()     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r2 = "setGroupConfigChangedFlag consent groups:"
            r1.append(r2)     // Catch:{ Exception -> 0x01a4 }
            r1.append(r14)     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x01a4 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r11, r1)     // Catch:{ Exception -> 0x01a4 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x01a4 }
            r1.<init>()     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r2 = "setGroupConfigChangedFlag current groups:"
            r1.append(r2)     // Catch:{ Exception -> 0x01a4 }
            r1.append(r8)     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x01a4 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r11, r1)     // Catch:{ Exception -> 0x01a4 }
            java.lang.String r1 = "OT_HAS_GROUP_CONFIG_CHANGED"
            r2 = 0
            boolean r1 = r0.getBoolean(r1, r2)     // Catch:{ Exception -> 0x01a4 }
            r4 = r1
            r15 = 0
        L_0x018e:
            int r1 = r8.length()     // Catch:{ Exception -> 0x01a4 }
            if (r15 >= r1) goto L_0x01ba
            java.lang.String r6 = r8.getString(r15)     // Catch:{ Exception -> 0x01a4 }
            r1 = r20
            r2 = r0
            r3 = r14
            r5 = r10
            boolean r4 = r1.r(r2, r3, r4, r5, r6)     // Catch:{ Exception -> 0x01a4 }
            int r15 = r15 + 1
            goto L_0x018e
        L_0x01a4:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "setGroupConfigChangedFlag template:"
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r11, r0)
        L_0x01ba:
            h.d r0 = r9.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r12.toString()
            java.lang.String r2 = "OT_UI_VALID_GROUP_IDS"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            r0.apply()
            h.d r0 = r9.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r13.toString()
            java.lang.String r2 = "OTT_ALWAYS_ACTIVE_GROUPS"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            r0.apply()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Always Active categories = "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.B(java.lang.String, boolean):void");
    }

    public final void C(@NonNull JSONArray jSONArray, boolean z10, @NonNull JSONObject jSONObject) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            i(jSONArray, jSONObject, i10);
        }
        if (!z10) {
            this.f10994b.a().edit().putString("OTT_CONSENT_STATUS", jSONObject.toString()).apply();
            String string = this.f10994b.a().getString("OT_IAB_DEFAULT_AVL", "");
            if (!c.o(string)) {
                this.f10994b.a().edit().putString("OT_IAB_ACTIVE_VENDORLIST", string).apply();
            }
        }
    }

    public final void D(@NonNull JSONObject jSONObject) {
        f fVar;
        boolean z10;
        JSONObject jSONObject2 = jSONObject.getJSONObject("culture");
        if (jSONObject2.has("MobileData")) {
            JSONObject jSONObject3 = jSONObject2.getJSONObject("MobileData");
            if (this.f11001i.k(this.f10994b) && !jSONObject3.optJSONObject("ccpaData").optBoolean("computeCCPA")) {
                Context context = this.f10993a;
                SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
                SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                SharedPreferences a10 = new h.d(context, "OTT_DEFAULT_USER", false).a();
                Boolean bool = Boolean.FALSE;
                if (x.v(a10.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
                    z10 = true;
                    fVar = new f(context, sharedPreferences2, sharedPreferences2.getString("OT_ACTIVE_PROFILE_ID", ""));
                } else {
                    fVar = null;
                    z10 = false;
                }
                new b(context);
                if (z10) {
                    sharedPreferences2 = fVar;
                }
                if (sharedPreferences2.getBoolean("OT_GPP_IS_ENABLED", false)) {
                    SharedPreferences defaultSharedPreferences2 = PreferenceManager.getDefaultSharedPreferences(context);
                    if (defaultSharedPreferences2.contains(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING)) {
                        defaultSharedPreferences2.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
                        return;
                    }
                    return;
                }
                defaultSharedPreferences.edit().remove(OTIABCCPAKeys.OT_IAB_US_PRIVACY_STRING).apply();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x002b  */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void G(@androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r0 = "general"
            java.lang.String r1 = "googleAd"
            java.lang.String r2 = "enableConsent"
            java.lang.String r3 = "prompts"
            r4 = 0
            boolean r5 = r7.has(r3)     // Catch:{ JSONException -> 0x002d }
            if (r5 == 0) goto L_0x0049
            org.json.JSONObject r7 = r7.getJSONObject(r3)     // Catch:{ JSONException -> 0x002d }
            boolean r3 = r7.has(r1)     // Catch:{ JSONException -> 0x002d }
            if (r3 == 0) goto L_0x0028
            org.json.JSONObject r7 = r7.getJSONObject(r1)     // Catch:{ JSONException -> 0x002d }
            boolean r1 = r7.has(r0)     // Catch:{ JSONException -> 0x002d }
            if (r1 == 0) goto L_0x0028
            org.json.JSONObject r7 = r7.getJSONObject(r0)     // Catch:{ JSONException -> 0x002d }
            goto L_0x0029
        L_0x0028:
            r7 = r4
        L_0x0029:
            if (r7 == 0) goto L_0x0049
            r4 = r7
            goto L_0x0049
        L_0x002d:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error in  parse GoogleAddGeneralData , message = "
            r0.append(r1)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 4
            java.lang.String r1 = "AppDataParser"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L_0x0049:
            if (r4 == 0) goto L_0x008b
            boolean r7 = r4.has(r2)     // Catch:{ JSONException -> 0x006f }
            if (r7 == 0) goto L_0x0061
            boolean r7 = r4.getBoolean(r2)     // Catch:{ JSONException -> 0x006f }
            if (r7 == 0) goto L_0x0061
            android.content.Context r7 = r6.f10993a     // Catch:{ JSONException -> 0x006f }
            boolean r7 = b.c.x(r7)     // Catch:{ JSONException -> 0x006f }
            if (r7 == 0) goto L_0x0061
            r7 = 1
            goto L_0x0062
        L_0x0061:
            r7 = 0
        L_0x0062:
            if (r7 == 0) goto L_0x008b
            e.q r7 = new e.q     // Catch:{ JSONException -> 0x006f }
            r7.<init>()     // Catch:{ JSONException -> 0x006f }
            android.content.Context r0 = r6.f10993a     // Catch:{ JSONException -> 0x006f }
            r7.e(r0, r4)     // Catch:{ JSONException -> 0x006f }
            goto L_0x008b
        L_0x006f:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error on checking google add consent logging state. Error = "
            r0.append(r1)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 6
            java.lang.String r1 = "GoogleAdInfo"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L_0x008b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.G(org.json.JSONObject):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0149 A[LOOP:1: B:38:0x0141->B:40:0x0149, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0162  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x02a0 A[SYNTHETIC] */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void I(@androidx.annotation.NonNull org.json.JSONObject r23) {
        /*
            r22 = this;
            r1 = r22
            r0 = r23
            java.lang.String r2 = "UCPurposesDataHandler"
            h.d r3 = r1.f10994b
            android.content.SharedPreferences r3 = r3.a()
            java.lang.String r4 = "OT_UC_PURPOSES_UI_SERVER_DATA"
            java.lang.String r5 = ""
            java.lang.String r3 = r3.getString(r4, r5)
            h.d r4 = r1.f10994b
            android.content.SharedPreferences r4 = r4.a()
            java.lang.String r6 = "OT_UC_PURPOSES_PURPOSE_SERVER_DATA"
            java.lang.String r4 = r4.getString(r6, r5)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>(r4)
            h.d r4 = r1.f10994b
            android.content.SharedPreferences r4 = r4.a()
            java.lang.String r7 = "OT_UC_PURPOSES_TOPIC_SERVER_DATA"
            java.lang.String r4 = r4.getString(r7, r5)
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>(r4)
            h.d r4 = r1.f10994b
            android.content.SharedPreferences r4 = r4.a()
            java.lang.String r8 = "OT_UC_PURPOSES_CUSTOM_PREF_OPTIONS_SERVER_DATA"
            java.lang.String r4 = r4.getString(r8, r5)
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>(r4)
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>(r3)
            java.lang.String r3 = "general"
            boolean r9 = r4.has(r3)
            if (r9 == 0) goto L_0x0064
            org.json.JSONObject r3 = r4.getJSONObject(r3)
            java.lang.String r4 = "show"
            boolean r9 = r3.has(r4)
            if (r9 == 0) goto L_0x0064
            java.lang.String r5 = r3.optString(r4)
        L_0x0064:
            r3 = 0
            boolean r4 = e.x.v(r5, r3)
            if (r4 == 0) goto L_0x02ad
            org.json.JSONArray r4 = new org.json.JSONArray
            r4.<init>()
            java.lang.String r9 = "profile"
            boolean r10 = r0.has(r9)
            if (r10 == 0) goto L_0x0094
            org.json.JSONObject r0 = r0.getJSONObject(r9)
            java.lang.String r9 = "sync"
            boolean r10 = r0.has(r9)
            if (r10 == 0) goto L_0x0094
            org.json.JSONObject r0 = r0.getJSONObject(r9)
            java.lang.String r9 = "ucpreferences"
            boolean r10 = r0.has(r9)
            if (r10 == 0) goto L_0x0094
            org.json.JSONArray r4 = r0.getJSONArray(r9)
        L_0x0094:
            r9 = 0
        L_0x0095:
            int r0 = r4.length()
            if (r9 >= r0) goto L_0x02b5
            org.json.JSONObject r0 = r4.getJSONObject(r9)
            java.lang.String r10 = "id"
            java.lang.String r15 = r0.getString(r10)
            java.lang.String r11 = "status"
            java.lang.String r11 = r0.getString(r11)
            java.lang.String r12 = "topics"
            org.json.JSONArray r14 = r0.getJSONArray(r12)
            java.lang.String r12 = "customPreferences"
            org.json.JSONObject r13 = r0.getJSONObject(r12)
            boolean r0 = r6.has(r15)
            if (r0 == 0) goto L_0x029e
            e.c0 r12 = new e.c0
            android.content.Context r0 = r1.f10993a
            r12.<init>(r0)
            java.lang.String r0 = "ACTIVE"
            boolean r11 = r11.equals(r0)
            org.json.JSONObject r0 = r12.f10990d     // Catch:{ JSONException -> 0x011c }
            org.json.JSONObject r0 = r0.optJSONObject(r15)     // Catch:{ JSONException -> 0x011c }
            java.lang.String r16 = "ACTIVE"
            java.lang.String r17 = "OPT_OUT"
            org.json.JSONObject r3 = r12.f10990d     // Catch:{ JSONException -> 0x011c }
            r5 = r12
            r12 = r0
            r23 = r13
            r13 = r16
            r18 = r14
            r14 = r17
            r17 = r15
            r15 = r3
            r16 = r17
            e.x.A(r11, r12, r13, r14, r15, r16)     // Catch:{ JSONException -> 0x0118 }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0118 }
            r0.<init>()     // Catch:{ JSONException -> 0x0118 }
            java.lang.String r3 = "Updated purpose object : "
            r0.append(r3)     // Catch:{ JSONException -> 0x0118 }
            org.json.JSONObject r3 = r5.f10990d     // Catch:{ JSONException -> 0x0118 }
            r11 = r17
            org.json.JSONObject r3 = r3.optJSONObject(r11)     // Catch:{ JSONException -> 0x0116 }
            r0.append(r3)     // Catch:{ JSONException -> 0x0116 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x0116 }
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)     // Catch:{ JSONException -> 0x0116 }
            h.d r0 = r5.f10987a     // Catch:{ JSONException -> 0x0116 }
            org.json.JSONObject r3 = r5.f10990d     // Catch:{ JSONException -> 0x0116 }
            org.json.JSONObject r12 = r5.f10992f     // Catch:{ JSONException -> 0x0116 }
            org.json.JSONObject r13 = r5.f10991e     // Catch:{ JSONException -> 0x0116 }
            e.x.r(r0, r3, r12, r13)     // Catch:{ JSONException -> 0x0116 }
            org.json.JSONObject r0 = r5.f10990d     // Catch:{ JSONException -> 0x0116 }
            r5.r(r0)     // Catch:{ JSONException -> 0x0116 }
            goto L_0x013c
        L_0x0116:
            r0 = move-exception
            goto L_0x0123
        L_0x0118:
            r0 = move-exception
            r11 = r17
            goto L_0x0123
        L_0x011c:
            r0 = move-exception
            r5 = r12
            r23 = r13
            r18 = r14
            r11 = r15
        L_0x0123:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r12 = "Error in updating consent for purposes :"
            r3.append(r12)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x013c:
            org.json.JSONArray r0 = r5.s(r11)
            r3 = 0
        L_0x0141:
            int r12 = r0.length()
            java.lang.String r13 = "purposeTopicId"
            if (r3 >= r12) goto L_0x015c
            org.json.JSONObject r12 = r0.getJSONObject(r3)
            java.lang.String r13 = r12.optString(r13)
            java.lang.String r12 = r12.optString(r10)
            r14 = 0
            r5.p(r13, r12, r14)
            int r3 = r3 + 1
            goto L_0x0141
        L_0x015c:
            int r0 = r18.length()
            if (r0 <= 0) goto L_0x01af
            r14 = 0
        L_0x0163:
            int r0 = r18.length()
            if (r14 >= r0) goto L_0x01af
            r12 = r18
            java.lang.String r0 = r12.optString(r14)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r0)
            r15.append(r11)
            java.lang.String r15 = r15.toString()
            org.json.JSONArray r3 = r5.s(r11)
            r17 = r2
            r1 = 0
        L_0x0185:
            int r2 = r3.length()
            if (r1 >= r2) goto L_0x01a6
            org.json.JSONObject r2 = r3.getJSONObject(r1)
            java.lang.String r2 = r2.getString(r13)
            boolean r2 = r2.equals(r15)
            if (r2 == 0) goto L_0x01a3
            boolean r2 = r7.has(r15)
            if (r2 == 0) goto L_0x01a3
            r2 = 1
            r5.p(r15, r0, r2)
        L_0x01a3:
            int r1 = r1 + 1
            goto L_0x0185
        L_0x01a6:
            int r14 = r14 + 1
            r1 = r22
            r18 = r12
            r2 = r17
            goto L_0x0163
        L_0x01af:
            r17 = r2
            int r0 = r23.length()
            if (r0 <= 0) goto L_0x02a0
            java.util.Iterator r0 = r23.keys()
        L_0x01bb:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x02a0
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            org.json.JSONArray r2 = r5.n(r1)
            r14 = 0
        L_0x01cc:
            int r3 = r2.length()
            java.lang.String r12 = "purposeOptionsId"
            if (r14 >= r3) goto L_0x01e9
            org.json.JSONObject r3 = r2.getJSONObject(r14)
            java.lang.String r13 = "customPreferenceId"
            java.lang.String r13 = r3.optString(r13)
            java.lang.String r3 = r3.optString(r12)
            r15 = 0
            r5.f(r13, r3, r15)
            int r14 = r14 + 1
            goto L_0x01cc
        L_0x01e9:
            r15 = 0
            org.json.JSONArray r2 = r5.c(r11)
            r14 = 0
        L_0x01ef:
            int r3 = r2.length()
            if (r14 >= r3) goto L_0x029a
            org.json.JSONObject r3 = r2.getJSONObject(r14)
            java.lang.String r3 = r3.getString(r10)
            boolean r3 = r3.equals(r1)
            if (r3 == 0) goto L_0x0284
            org.json.JSONObject r3 = r2.getJSONObject(r14)
            java.lang.String r13 = "purposeId"
            java.lang.String r3 = r3.getString(r13)
            boolean r3 = r11.equals(r3)
            if (r3 == 0) goto L_0x0284
            r3 = r23
            java.lang.String r13 = r3.getString(r1)
            org.json.JSONArray r15 = new org.json.JSONArray
            r15.<init>(r13)
            int r13 = r15.length()
            r23 = r0
            if (r13 <= 0) goto L_0x027f
            r13 = 0
        L_0x0227:
            int r0 = r15.length()
            if (r13 >= r0) goto L_0x027f
            java.lang.String r0 = r15.optString(r13)
            r18 = r2
            org.json.JSONArray r2 = r5.n(r1)
            r19 = r3
            r20 = r4
            r3 = 0
        L_0x023c:
            int r4 = r2.length()
            if (r3 >= r4) goto L_0x0275
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            r4.append(r11)
            r4.append(r1)
            java.lang.String r4 = r4.toString()
            r21 = r0
            org.json.JSONObject r0 = r2.getJSONObject(r3)
            java.lang.String r0 = r0.getString(r12)
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x026f
            boolean r0 = r8.has(r4)
            if (r0 == 0) goto L_0x026f
            r0 = 1
            r5.f(r1, r4, r0)
            goto L_0x0270
        L_0x026f:
            r0 = 1
        L_0x0270:
            int r3 = r3 + 1
            r0 = r21
            goto L_0x023c
        L_0x0275:
            r0 = 1
            int r13 = r13 + 1
            r2 = r18
            r3 = r19
            r4 = r20
            goto L_0x0227
        L_0x027f:
            r18 = r2
            r19 = r3
            goto L_0x028a
        L_0x0284:
            r19 = r23
            r23 = r0
            r18 = r2
        L_0x028a:
            r20 = r4
            r0 = 1
            int r14 = r14 + 1
            r0 = r23
            r2 = r18
            r23 = r19
            r4 = r20
            r15 = 0
            goto L_0x01ef
        L_0x029a:
            r19 = r23
            goto L_0x01bb
        L_0x029e:
            r17 = r2
        L_0x02a0:
            r20 = r4
            int r9 = r9 + 1
            r1 = r22
            r2 = r17
            r4 = r20
            r3 = 0
            goto L_0x0095
        L_0x02ad:
            java.lang.String r0 = "OTData"
            java.lang.String r1 = "UCP is not enabled from Admin UI for this app id!"
            r2 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r0, r1)
        L_0x02b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.I(org.json.JSONObject):void");
    }

    @NonNull
    public JSONArray b(@NonNull List<String> list, @NonNull JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray();
            int i10 = 0;
            while (i10 < jSONArray.length()) {
                try {
                    v.e.d(jSONArray, jSONArray2, i10, new JSONObject());
                    i10++;
                } catch (JSONException e10) {
                    OTLogger.a(6, "OTSDKListFilter", "Error on parsing Categories list. Error msg = " + e10.getMessage());
                }
            }
            for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                if (jSONArray2.getJSONObject(i11).has("CustomGroupId")) {
                    arrayList.add(jSONArray2.getJSONObject(i11).getString("CustomGroupId"));
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "OTData", "error while computing all categories e:" + e11.toString());
        }
        if (list.isEmpty()) {
            list = arrayList;
        }
        JSONArray jSONArray3 = new JSONArray();
        for (int i12 = 0; i12 < list.size(); i12++) {
            try {
                g(jSONArray, jSONArray3, list.get(i12).trim());
            } catch (JSONException e12) {
                OTLogger.a(6, "OTData", "Error on parsing SDK list. Error msg = " + e12.getMessage());
            }
        }
        OTLogger.a(3, "ContentValues", "getSDKList Final: " + jSONArray3);
        return jSONArray3;
    }

    public void c() {
        String string = this.f10994b.a().getString("OTT_IAB_CONSENTABLE_PURPOSES", "");
        if (!c.o(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.has("purposes")) {
                    d("purposes", jSONObject);
                }
                if (jSONObject.has("purposeLegitimateInterests")) {
                    d("purposeLegitimateInterests", jSONObject);
                }
                if (jSONObject.has("special_feature_opt_ins")) {
                    d("special_feature_opt_ins", jSONObject);
                }
                this.f10994b.a().edit().putString("OTT_IAB_CONSENTABLE_PURPOSES", jSONObject.toString()).apply();
                OTLogger.a(3, "OTData", "iab related values cleared on auto re-consent");
            } catch (JSONException e10) {
                OTLogger.a(6, "OTData", "Error when setting IAB default values on auto reconsent," + e10.toString());
            }
        }
    }

    public final void f(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, int i10) {
        JSONObject jSONObject = jSONArray2.getJSONObject(i10);
        if (!jSONObject.has("SubGroups")) {
            JSONObject jSONObject2 = jSONArray2.getJSONObject(i10);
            if (!jSONObject2.getString("Type").equals("COOKIE") || !jSONObject2.getString("Parent").isEmpty()) {
                if (!jSONObject2.getBoolean("IsIabPurpose") || !jSONObject2.getString("Parent").isEmpty() || !jSONObject2.getBoolean("ShowInPopup") || !f.j(jSONObject2, this.f11000h)) {
                    return;
                }
            } else if (jSONObject2.getJSONArray("FirstPartyCookies").length() <= 0) {
                return;
            }
            jSONArray.put(jSONObject2);
        } else if (jSONObject.getBoolean("ShowInPopup")) {
            jSONArray.put(jSONObject);
        }
    }

    public void g(@NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull String str) {
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONArray jSONArray3 = jSONArray.getJSONObject(i10).getJSONArray("FirstPartyCookies");
            String optString = jSONArray.getJSONObject(i10).optString("CustomGroupId", "");
            JSONObject jSONObject = jSONArray.getJSONObject(i10);
            if (optString.equals(str)) {
                e(jSONArray2, jSONArray3);
                if (jSONObject.has("SubGroups") && !jSONObject.optBoolean("ShowSubgroup")) {
                    for (int i11 = 0; i11 < jSONObject.getJSONArray("SubGroups").length(); i11++) {
                        e(jSONArray2, jSONObject.getJSONArray("SubGroups").getJSONObject(i11).getJSONArray("FirstPartyCookies"));
                    }
                    return;
                }
                return;
            }
            if (jSONObject.has("SubGroups") && !a.c(jSONObject.getJSONArray("SubGroups"))) {
                for (int i12 = 0; i12 < jSONObject.getJSONArray("SubGroups").length(); i12++) {
                    JSONObject jSONObject2 = jSONObject.getJSONArray("SubGroups").getJSONObject(i12);
                    if (str.equalsIgnoreCase(jSONObject2.optString("CustomGroupId", ""))) {
                        e(jSONArray2, jSONObject2.getJSONArray("FirstPartyCookies"));
                    }
                }
            }
        }
    }

    public void i(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i10) {
        JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
        boolean z10 = true;
        boolean z11 = !jSONObject2.getString("Status").equals("inactive");
        String optString = jSONObject2.optString("Parent");
        if (jSONObject2.getBoolean("IsIabPurpose") && jSONObject2.getBoolean("ShowInPopup") && f.j(jSONObject2, this.f11000h)) {
            jSONObject.put(jSONObject2.optString("CustomGroupId"), z11 ? 1 : 0);
            boolean g10 = this.f10995c.g(optString);
            if (!c.o(optString) && !z11 && !g10) {
                if (!optString.startsWith("IABV2") && !optString.startsWith("IAB2V2") && !optString.startsWith("ISFV2") && !optString.startsWith("ISF2V2")) {
                    z10 = false;
                }
                if (!z10) {
                    jSONObject.put(optString, z11);
                }
            }
        }
    }

    public void j(@NonNull JSONArray jSONArray, boolean z10, @NonNull JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(this.f10994b.a().getString("OTT_CONSENT_STATUS", "{}"));
            if (!z10) {
                c();
                jSONObject = jSONObject2;
            }
            if (jSONArray.length() > 0) {
                C(jSONArray, z10, jSONObject);
            }
        } catch (Exception e10) {
            OTLogger.a(6, "OTData", "error while clearing IAB values on re-consent, err : " + e10.getMessage());
        }
        s sVar = new s(this.f10993a);
        OTLogger.a(3, "GoogleVendorHelper", "Resetting user consent on Google vendor list.");
        h.d dVar = new h.d(sVar.f11029a, "OTT_DEFAULT_USER");
        String string = dVar.a().getString("OT_GOOGLE_GVL_COMPLETE_OBJECT", (String) null);
        JSONObject jSONObject3 = new JSONObject();
        if (!c.o(string)) {
            try {
                jSONObject3 = new JSONObject(string);
            } catch (JSONException e11) {
                OTLogger.a(6, "GoogleVendorHelper", "Error on parsing google vendors on clearUserConsent, error = " + e11.getMessage());
            }
            sVar.c(sVar.f11029a, dVar, new JSONObject(), jSONObject3);
        }
    }

    public final void m(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONArray jSONArray, @NonNull JSONArray jSONArray2, @NonNull JSONObject jSONObject3, boolean z10, @NonNull JSONObject jSONObject4) {
        String str;
        JSONObject jSONObject5 = jSONObject;
        JSONArray jSONArray3 = jSONArray;
        JSONObject jSONObject6 = jSONObject3;
        JSONObject jSONObject7 = jSONObject4;
        if (jSONObject6.has("CustomGroupId")) {
            String string = jSONObject6.getString("CustomGroupId");
            if (!c.o(string)) {
                n(jSONObject5, jSONObject7, jSONObject6, string);
                boolean z11 = false;
                if (jSONObject6.has("SubGroups")) {
                    JSONArray jSONArray4 = jSONObject6.getJSONArray("SubGroups");
                    for (int i10 = 0; i10 < jSONArray4.length(); i10++) {
                        JSONObject jSONObject8 = jSONArray4.getJSONObject(i10);
                        if (jSONObject8.has("CustomGroupId")) {
                            n(jSONObject5, jSONObject7, jSONObject8, jSONObject8.getString("CustomGroupId"));
                        }
                    }
                }
                if (z10 && jSONObject6.optString("Parent").isEmpty() && jSONObject6.getJSONArray("FirstPartyCookies").length() == 0 && !c.o(jSONObject6.optString("PurposeId"))) {
                    JSONObject jSONObject9 = new JSONObject();
                    String optString = jSONObject6.optString("PurposeId");
                    if (jSONObject6.optString("Status").contains("always")) {
                        str = "NO_CHOICE";
                    } else if (new OTPublishersHeadlessSDK(this.f10993a).getConsentStatusForGroupId(jSONObject6.optString("CustomGroupId"), jSONObject6.optString("Status")) == 0) {
                        str = "NOTGIVEN";
                    } else {
                        str = "CONFIRMED";
                    }
                    if (!c.o(optString)) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= jSONArray.length()) {
                                break;
                            }
                            JSONObject jSONObject10 = jSONArray3.getJSONObject(i11);
                            if (jSONObject10.has("Id") && optString.equalsIgnoreCase(jSONObject10.getString("Id"))) {
                                z11 = true;
                                break;
                            }
                            i11++;
                        }
                        if (!z11 && f.j(jSONObject6, this.f11000h)) {
                            jSONObject9.put("Id", optString);
                            jSONObject9.put("TransactionType", str);
                            if (!jSONObject6.optString("Status").contains("always")) {
                                jSONObject2.put(jSONObject6.optString("PurposeId"), string);
                            }
                            jSONArray3.put(jSONObject9);
                            jSONArray2.put(jSONObject9);
                        }
                    }
                }
            }
        }
    }

    public void o(@NonNull JSONObject jSONObject, @NonNull JSONObject jSONObject2, @NonNull JSONObject jSONObject3, @NonNull JSONArray jSONArray) {
        jSONObject.getJSONObject("consentPayload").put("purposes", jSONArray);
        jSONObject2.getJSONObject("consentPayload").put("purposes", jSONArray);
        this.f10994b.a().edit().putString("OTT_CONSENT_LOG_DATA", jSONObject.toString()).apply();
        this.f10994b.a().edit().putString("OT_CL_DEFAULT_PAYLOAD", jSONObject2.toString()).apply();
        this.f10994b.a().edit().putString("OTT_INTERNAL_PURPOSE_GROUP_MAP", jSONObject3.toString()).apply();
    }

    public void p(boolean z10) {
        int i10;
        OTLogger.a(3, "ContentValues", "saveSyncNotificationShowFlag: " + z10);
        if (z10) {
            i10 = 12;
        } else {
            i10 = 10;
        }
        this.f10994b.a().edit().putInt("OT_SHOW_SYNC_NOTIFICATION", i10).apply();
    }

    @VisibleForTesting
    public boolean r(@NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, boolean z10, JSONObject jSONObject2, String str) {
        if (str == null) {
            return z10;
        }
        String optString = jSONObject2.optString(str.toLowerCase(Locale.ROOT));
        OTLogger.a(3, "OTData", "hasGrpConfigChanged: group type - " + optString + "group -" + str);
        if (c.o(optString) || "BRANCH".equalsIgnoreCase(optString) || optString.equalsIgnoreCase("IAB2_STACK") || optString.equalsIgnoreCase("IAB2V2_STACK")) {
            return z10;
        }
        return q(sharedPreferences, jSONObject, z10, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:100:0x042b A[SYNTHETIC, Splitter:B:100:0x042b] */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x0461 A[Catch:{ JSONException -> 0x05e6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:148:0x053d  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x056e A[Catch:{ JSONException -> 0x05b2 }] */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x0667 A[Catch:{ JSONException -> 0x06cd }] */
    /* JADX WARNING: Removed duplicated region for block: B:200:0x0672 A[Catch:{ JSONException -> 0x06cd }] */
    /* JADX WARNING: Removed duplicated region for block: B:231:0x0709 A[SYNTHETIC, Splitter:B:231:0x0709] */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x0746 A[SYNTHETIC, Splitter:B:239:0x0746] */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x0790 A[SYNTHETIC, Splitter:B:245:0x0790] */
    /* JADX WARNING: Removed duplicated region for block: B:258:0x07da A[SYNTHETIC, Splitter:B:258:0x07da] */
    /* JADX WARNING: Removed duplicated region for block: B:268:0x0830 A[Catch:{ Exception -> 0x0847 }] */
    /* JADX WARNING: Removed duplicated region for block: B:275:0x086b  */
    /* JADX WARNING: Removed duplicated region for block: B:278:0x0882  */
    /* JADX WARNING: Removed duplicated region for block: B:289:0x08f2  */
    /* JADX WARNING: Removed duplicated region for block: B:300:0x096e A[SYNTHETIC, Splitter:B:300:0x096e] */
    /* JADX WARNING: Removed duplicated region for block: B:306:0x099f  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x09b4  */
    /* JADX WARNING: Removed duplicated region for block: B:310:0x09b7  */
    /* JADX WARNING: Removed duplicated region for block: B:313:0x09c1  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x09c3  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0a72  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0144 A[Catch:{ Exception -> 0x0295 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0280  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x03a8 A[Catch:{ JSONException -> 0x03f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x03b7 A[SYNTHETIC, Splitter:B:90:0x03b7] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean s(@androidx.annotation.NonNull java.lang.String r35, @androidx.annotation.Nullable com.onetrust.otpublishers.headless.Public.OTCallback r36, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.Response.OTResponse r37, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r38, boolean r39) {
        /*
            r34 = this;
            r1 = r34
            r2 = r35
            r3 = r36
            r4 = r37
            r13 = r39
            java.lang.String r14 = "ReconsentFrequencyDays"
            java.lang.String r15 = "DomainData"
            java.lang.String r12 = "Groups"
            java.lang.String r11 = "MobileData"
            java.lang.String r10 = "AppDataParser"
            java.lang.String r9 = "OTData"
            java.lang.String r8 = "culture"
            java.lang.String r6 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r5 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r7 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r3 = ""
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r17 = r14
            if (r13 == 0) goto L_0x012a
            android.content.Context r0 = r1.f10993a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r7)
            r14.append(r4)
            java.lang.String r14 = r14.toString()
            r19 = r9
            r9 = 0
            android.content.SharedPreferences r14 = r0.getSharedPreferences(r14, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            r9.append(r4)
            java.lang.String r9 = r9.toString()
            r20 = r7
            r7 = 0
            android.content.SharedPreferences r9 = r0.getSharedPreferences(r9, r7)
            java.lang.Boolean r18 = java.lang.Boolean.FALSE
            r21 = r10
            java.lang.String r10 = r18.toString()
            java.lang.String r9 = r9.getString(r5, r10)
            boolean r9 = e.x.v(r9, r7)
            if (r9 == 0) goto L_0x0071
            java.lang.String r7 = r14.getString(r6, r3)
            h.f r9 = new h.f
            r9.<init>(r0, r14, r7)
            r0 = 1
            goto L_0x0073
        L_0x0071:
            r0 = 0
            r9 = 0
        L_0x0073:
            if (r0 == 0) goto L_0x0076
            r14 = r9
        L_0x0076:
            java.lang.String r0 = "OT_IAB_TC_STR_CREATED_IN_MILLISECONDS"
            boolean r7 = r14.contains(r0)
            if (r7 != 0) goto L_0x00cf
            java.lang.String r7 = "OT_IAB_TCStr_Created"
            boolean r7 = r14.contains(r7)
            if (r7 == 0) goto L_0x00cf
            java.lang.String r7 = "OT_IAB_TCStr_Created"
            java.lang.String r7 = r14.getString(r7, r3)
            boolean r9 = b.c.o(r7)
            if (r9 != 0) goto L_0x00cf
            java.util.Date r9 = b.c.d(r7)
            if (r9 == 0) goto L_0x00cf
            android.content.SharedPreferences$Editor r10 = r14.edit()
            r23 = r5
            r22 = r6
            long r5 = r9.getTime()
            android.content.SharedPreferences$Editor r0 = r10.putLong(r0, r5)
            r0.apply()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r5 = "Updating tc string created date in milliseconds,Date = "
            r0.append(r5)
            r0.append(r7)
            java.lang.String r5 = " , milliseconds = "
            r0.append(r5)
            long r5 = r9.getTime()
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "TCStringDate"
            r6 = 2
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r0)
            goto L_0x00d3
        L_0x00cf:
            r23 = r5
            r22 = r6
        L_0x00d3:
            java.lang.String r0 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            boolean r0 = r14.contains(r0)
            if (r0 != 0) goto L_0x0134
            java.lang.String r0 = "OT_IAB_TCStr_LastUpdated"
            boolean r0 = r14.contains(r0)
            if (r0 == 0) goto L_0x0134
            java.lang.String r0 = "OT_IAB_TCStr_LastUpdated"
            java.lang.String r0 = r14.getString(r0, r3)
            boolean r5 = b.c.o(r0)
            if (r5 != 0) goto L_0x0134
            java.util.Date r5 = b.c.d(r0)
            if (r5 == 0) goto L_0x0134
            android.content.SharedPreferences$Editor r6 = r14.edit()
            long r9 = r5.getTime()
            java.lang.String r7 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            android.content.SharedPreferences$Editor r6 = r6.putLong(r7, r9)
            r6.apply()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Updating tc string updated date in milliseconds,Date = "
            r6.append(r7)
            r6.append(r0)
            java.lang.String r0 = " , milliseconds = "
            r6.append(r0)
            long r9 = r5.getTime()
            r6.append(r9)
            java.lang.String r0 = r6.toString()
            java.lang.String r5 = "TCStringDate"
            r7 = 2
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r5, r0)
            goto L_0x0135
        L_0x012a:
            r23 = r5
            r22 = r6
            r20 = r7
            r19 = r9
            r21 = r10
        L_0x0134:
            r7 = 2
        L_0x0135:
            h.d r14 = r1.f10994b
            android.content.SharedPreferences r0 = r14.a()     // Catch:{ Exception -> 0x0295 }
            e.e r5 = new e.e     // Catch:{ Exception -> 0x0295 }
            h.d r6 = r1.f10994b     // Catch:{ Exception -> 0x0295 }
            r5.<init>(r6)     // Catch:{ Exception -> 0x0295 }
            if (r2 == 0) goto L_0x0280
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ Exception -> 0x0295 }
            r9.<init>(r2)     // Catch:{ Exception -> 0x0295 }
            boolean r6 = r9.has(r8)     // Catch:{ Exception -> 0x0295 }
            if (r6 == 0) goto L_0x01dd
            java.lang.String r6 = "parsing and saving OTT data"
            r7 = 1
            r5.g(r7, r6, r3)     // Catch:{ Exception -> 0x01cb }
            org.json.JSONObject r6 = r9.getJSONObject(r8)     // Catch:{ Exception -> 0x01cb }
            android.content.SharedPreferences$Editor r7 = r0.edit()     // Catch:{ Exception -> 0x01cb }
            java.lang.String r10 = "OT_CULTURE_DATA"
            r24 = r12
            java.lang.String r12 = r6.toString()     // Catch:{ Exception -> 0x01c6 }
            android.content.SharedPreferences$Editor r7 = r7.putString(r10, r12)     // Catch:{ Exception -> 0x01c6 }
            r7.apply()     // Catch:{ Exception -> 0x01c6 }
            f.d r7 = r1.f10996d     // Catch:{ Exception -> 0x01c6 }
            r10 = 1
            r5.f(r10, r0, r6, r7)     // Catch:{ Exception -> 0x01c6 }
            java.lang.String r7 = "CommonData"
            boolean r7 = r6.has(r7)     // Catch:{ Exception -> 0x01c6 }
            if (r7 == 0) goto L_0x019e
            java.lang.String r7 = "CommonData"
            org.json.JSONObject r7 = r6.getJSONObject(r7)     // Catch:{ Exception -> 0x01c6 }
            android.content.SharedPreferences$Editor r10 = r0.edit()     // Catch:{ Exception -> 0x01c6 }
            java.lang.String r12 = r7.toString()     // Catch:{ Exception -> 0x01c6 }
            r25 = r14
            java.lang.String r14 = "OTT_CULTURE_COMMON_DATA"
            android.content.SharedPreferences$Editor r10 = r10.putString(r14, r12)     // Catch:{ Exception -> 0x0271 }
            r10.apply()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r10 = "common data : "
            r12 = 1
            r5.g(r12, r10, r7)     // Catch:{ Exception -> 0x0271 }
            goto L_0x01a0
        L_0x019e:
            r25 = r14
        L_0x01a0:
            boolean r7 = r6.has(r11)     // Catch:{ Exception -> 0x0271 }
            if (r7 == 0) goto L_0x01e1
            org.json.JSONObject r6 = r6.getJSONObject(r11)     // Catch:{ Exception -> 0x0271 }
            android.content.SharedPreferences$Editor r7 = r0.edit()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r10 = r6.toString()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r12 = "OT_MOBILE_DATA"
            android.content.SharedPreferences$Editor r7 = r7.putString(r12, r10)     // Catch:{ Exception -> 0x0271 }
            r7.apply()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r6 = r6.toString()     // Catch:{ Exception -> 0x0271 }
            java.lang.String r7 = "mobile data json : "
            r10 = 1
            r5.g(r10, r7, r6)     // Catch:{ Exception -> 0x0271 }
            goto L_0x01e1
        L_0x01c6:
            r0 = move-exception
            r25 = r14
            goto L_0x0272
        L_0x01cb:
            r0 = move-exception
            r25 = r14
            r28 = r8
            r14 = r11
            r32 = r12
            r30 = r19
            r27 = r20
            r31 = r21
            r26 = r23
            goto L_0x02a5
        L_0x01dd:
            r24 = r12
            r25 = r14
        L_0x01e1:
            android.content.Context r10 = r1.f10993a     // Catch:{ Exception -> 0x0271 }
            h.e r12 = r1.f10995c     // Catch:{ Exception -> 0x0271 }
            e.f r6 = r1.f11001i     // Catch:{ Exception -> 0x0271 }
            boolean r7 = r9.has(r8)     // Catch:{ Exception -> 0x0271 }
            if (r7 == 0) goto L_0x0200
            org.json.JSONObject r7 = r9.getJSONObject(r8)     // Catch:{ Exception -> 0x0271 }
            boolean r7 = r7.has(r15)     // Catch:{ Exception -> 0x0271 }
            if (r7 == 0) goto L_0x0200
            org.json.JSONObject r7 = r9.getJSONObject(r8)     // Catch:{ Exception -> 0x0271 }
            org.json.JSONObject r7 = r7.getJSONObject(r15)     // Catch:{ Exception -> 0x0271 }
            goto L_0x0205
        L_0x0200:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x0271 }
            r7.<init>()     // Catch:{ Exception -> 0x0271 }
        L_0x0205:
            boolean r14 = r6.h(r7)     // Catch:{ Exception -> 0x0271 }
            r6 = 1
            r7 = r23
            r23 = r15
            r15 = r22
            r26 = r7
            r27 = r20
            r7 = r0
            r28 = r8
            r8 = r9
            r29 = r9
            r30 = r19
            r9 = r10
            r31 = r21
            r10 = r12
            r12 = r11
            r11 = r14
            r14 = r12
            r32 = r24
            r12 = r39
            r5.e(r6, r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x026f }
            java.lang.String r5 = "status"
            r6 = r29
            boolean r5 = r6.has(r5)     // Catch:{ Exception -> 0x026f }
            if (r5 == 0) goto L_0x024b
            java.lang.String r5 = "status"
            org.json.JSONObject r5 = r6.getJSONObject(r5)     // Catch:{ Exception -> 0x026f }
            android.content.SharedPreferences$Editor r7 = r0.edit()     // Catch:{ Exception -> 0x026f }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x026f }
            java.lang.String r8 = "OT_API_FETCH_STATUS_DATA"
            android.content.SharedPreferences$Editor r5 = r7.putString(r8, r5)     // Catch:{ Exception -> 0x026f }
            r5.apply()     // Catch:{ Exception -> 0x026f }
        L_0x024b:
            if (r13 == 0) goto L_0x026c
            java.lang.String r5 = "profile"
            boolean r5 = r6.has(r5)     // Catch:{ Exception -> 0x026f }
            if (r5 == 0) goto L_0x026c
            java.lang.String r5 = "profile"
            org.json.JSONObject r5 = r6.getJSONObject(r5)     // Catch:{ Exception -> 0x026f }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ Exception -> 0x026f }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x026f }
            java.lang.String r6 = "OT_PROFILE_DATA"
            android.content.SharedPreferences$Editor r0 = r0.putString(r6, r5)     // Catch:{ Exception -> 0x026f }
            r0.apply()     // Catch:{ Exception -> 0x026f }
        L_0x026c:
            r5 = r30
            goto L_0x0293
        L_0x026f:
            r0 = move-exception
            goto L_0x02a9
        L_0x0271:
            r0 = move-exception
        L_0x0272:
            r28 = r8
            r14 = r11
            r30 = r19
            r27 = r20
            r31 = r21
            r26 = r23
            r32 = r24
            goto L_0x02a5
        L_0x0280:
            r28 = r8
            r32 = r12
            r25 = r14
            r27 = r20
            r31 = r21
            r26 = r23
            r14 = r11
            r23 = r15
            r15 = r22
            r5 = r19
        L_0x0293:
            r6 = 6
            goto L_0x02c4
        L_0x0295:
            r0 = move-exception
            r28 = r8
            r32 = r12
            r25 = r14
            r30 = r19
            r27 = r20
            r31 = r21
            r26 = r23
            r14 = r11
        L_0x02a5:
            r23 = r15
            r15 = r22
        L_0x02a9:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "error while parsing ott data "
            r5.append(r6)
            java.lang.String r0 = r0.getMessage()
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r5 = r30
            r6 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r0)
        L_0x02c4:
            org.json.JSONObject r7 = new org.json.JSONObject
            r7.<init>()
            h.e r0 = r1.f10995c     // Catch:{ JSONException -> 0x03f0 }
            org.json.JSONObject r8 = r0.l()     // Catch:{ JSONException -> 0x03f0 }
            h.e r0 = r1.f10995c     // Catch:{ JSONException -> 0x03f0 }
            org.json.JSONObject r0 = r0.f()     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "AlertNoticeText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "AlertCloseText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "AlertMoreInfoText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "CookieSettingButtonText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "AlertAllowCookiesText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerTitle"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "ForceConsent"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerPosition"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerCloseButtonText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "showBannerCloseButton"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "AlertLayout"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "Flat"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "FloatingFlat"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "FloatingRoundedCorner"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "FloatingRoundedIcon"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "FloatingRounded"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "CenterRounded"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerIABPartnersLink"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerPurposeTitle"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerPurposeDescription"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerFeatureTitle"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerFeatureDescription"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerLink"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerLinkText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerShowRejectAllButton"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerRejectAllButtonText"
            F(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerSettingsButtonDisplayLink"
            l(r7, r8, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerCustomCSS"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerMPButtonColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerMPButtonTextColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "TextColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "ButtonColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "ButtonTextColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BackgroundColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "OptanonLogo"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "BannerLinksTextColor"
            F(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "ShowBannerAcceptButton"
            l(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "ShowBannerCookieSettings"
            l(r7, r0, r9)     // Catch:{ JSONException -> 0x03f0 }
            k(r7, r8)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = "BannerAdditionalDescription"
            F(r7, r8, r0)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = "BannerAdditionalDescPlacement"
            F(r7, r8, r0)     // Catch:{ JSONException -> 0x03f0 }
            r9 = r17
            boolean r0 = r8.has(r9)     // Catch:{ JSONException -> 0x03f0 }
            if (r0 == 0) goto L_0x03af
            int r0 = r8.getInt(r9)     // Catch:{ JSONException -> 0x03f0 }
            r7.put(r9, r0)     // Catch:{ JSONException -> 0x03f0 }
        L_0x03af:
            java.lang.String r9 = "IABReconsentFrequencyDays"
            boolean r0 = r8.has(r9)     // Catch:{ JSONException -> 0x03f0 }
            if (r0 == 0) goto L_0x03e0
            int r0 = r8.getInt(r9)     // Catch:{ JSONException -> 0x03bf }
            r7.put(r9, r0)     // Catch:{ JSONException -> 0x03bf }
            goto L_0x03e0
        L_0x03bf:
            r0 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x03f0 }
            r10.<init>()     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r11 = "Error in appending pc int data key. key = "
            r10.append(r11)     // Catch:{ JSONException -> 0x03f0 }
            r10.append(r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r9 = "Error message : "
            r10.append(r9)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x03f0 }
            r10.append(r0)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = r10.toString()     // Catch:{ JSONException -> 0x03f0 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r0)     // Catch:{ JSONException -> 0x03f0 }
        L_0x03e0:
            java.lang.String r0 = "PCPrivacyLinkActionAriaLabel"
            F(r7, r8, r0)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = "BannerCloseButtonText"
            F(r7, r8, r0)     // Catch:{ JSONException -> 0x03f0 }
            java.lang.String r0 = "BannerLogoAriaLabel"
            F(r7, r8, r0)     // Catch:{ JSONException -> 0x03f0 }
            goto L_0x0409
        L_0x03f0:
            r0 = move-exception
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Error on parsing preference center data. Error msg = "
            r8.append(r9)
            java.lang.String r0 = r0.getMessage()
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r0)
        L_0x0409:
            java.lang.String r0 = r7.toString()
            h.d r7 = r1.f10994b
            android.content.SharedPreferences r7 = r7.a()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            java.lang.String r8 = "OTT_BANNER_DATA"
            android.content.SharedPreferences$Editor r7 = r7.putString(r8, r0)
            r7.apply()
            p.a r7 = p.a.h()
            r7.getClass()
            java.lang.String r8 = "OneTrust"
            if (r0 == 0) goto L_0x0452
            boolean r9 = r0.isEmpty()     // Catch:{ JSONException -> 0x0439 }
            if (r9 != 0) goto L_0x0452
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0439 }
            r9.<init>(r0)     // Catch:{ JSONException -> 0x0439 }
            r7.f13257a = r9     // Catch:{ JSONException -> 0x0439 }
            goto L_0x0452
        L_0x0439:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "Banner Data not found on TV, err = "
            r7.append(r9)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r8, r0)
        L_0x0452:
            android.content.Context r0 = r1.f10993a
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x05ee }
            r9.<init>(r2)     // Catch:{ JSONException -> 0x05ee }
            r10 = r28
            boolean r11 = r9.has(r10)     // Catch:{ JSONException -> 0x05e6 }
            if (r11 == 0) goto L_0x05dd
            org.json.JSONObject r9 = r9.getJSONObject(r10)     // Catch:{ JSONException -> 0x05e6 }
            boolean r11 = r9.has(r14)     // Catch:{ JSONException -> 0x05e6 }
            if (r11 == 0) goto L_0x05dd
            org.json.JSONObject r9 = r9.getJSONObject(r14)     // Catch:{ JSONException -> 0x05e6 }
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05e6 }
            r11.<init>()     // Catch:{ JSONException -> 0x05e6 }
            r12 = r27
            r11.append(r12)     // Catch:{ JSONException -> 0x05d7 }
            r11.append(r4)     // Catch:{ JSONException -> 0x05d7 }
            java.lang.String r11 = r11.toString()     // Catch:{ JSONException -> 0x05d7 }
            r14 = 0
            android.content.SharedPreferences r11 = r0.getSharedPreferences(r11, r14)     // Catch:{ JSONException -> 0x05d7 }
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05d7 }
            r14.<init>()     // Catch:{ JSONException -> 0x05d7 }
            r14.append(r12)     // Catch:{ JSONException -> 0x05d7 }
            r14.append(r4)     // Catch:{ JSONException -> 0x05d7 }
            java.lang.String r14 = r14.toString()     // Catch:{ JSONException -> 0x05d7 }
            r6 = 0
            android.content.SharedPreferences r14 = r0.getSharedPreferences(r14, r6)     // Catch:{ JSONException -> 0x05d7 }
            java.lang.Boolean r6 = java.lang.Boolean.FALSE     // Catch:{ JSONException -> 0x05d7 }
            java.lang.String r6 = r6.toString()     // Catch:{ JSONException -> 0x05d7 }
            r7 = r26
            java.lang.String r6 = r14.getString(r7, r6)     // Catch:{ JSONException -> 0x05d3 }
            r14 = 0
            boolean r6 = e.x.v(r6, r14)     // Catch:{ JSONException -> 0x05d3 }
            if (r6 == 0) goto L_0x04b9
            java.lang.String r6 = r11.getString(r15, r3)     // Catch:{ JSONException -> 0x05d3 }
            h.f r14 = new h.f     // Catch:{ JSONException -> 0x05d3 }
            r14.<init>(r0, r11, r6)     // Catch:{ JSONException -> 0x05d3 }
            r17 = r4
            r6 = 1
            goto L_0x04bd
        L_0x04b9:
            r17 = r4
            r6 = 0
            r14 = 0
        L_0x04bd:
            y.b r4 = new y.b     // Catch:{ JSONException -> 0x05d1 }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x05d1 }
            java.lang.String r0 = "gppData"
            org.json.JSONObject r0 = r9.optJSONObject(r0)     // Catch:{ JSONException -> 0x05d1 }
            boolean r4 = b.a.d(r0)     // Catch:{ JSONException -> 0x05d1 }
            r19 = r11
            java.lang.String r11 = "general"
            if (r4 != 0) goto L_0x04f4
            org.json.JSONObject r0 = r0.optJSONObject(r11)     // Catch:{ JSONException -> 0x05d1 }
            boolean r4 = b.a.d(r0)     // Catch:{ JSONException -> 0x05d1 }
            if (r4 != 0) goto L_0x04f4
            java.lang.String r4 = "useGPPUSNational"
            boolean r0 = r0.optBoolean(r4)     // Catch:{ JSONException -> 0x05d1 }
            if (r6 == 0) goto L_0x04e5
            goto L_0x04e7
        L_0x04e5:
            r14 = r19
        L_0x04e7:
            android.content.SharedPreferences$Editor r4 = r14.edit()     // Catch:{ JSONException -> 0x05d1 }
            java.lang.String r6 = "OT_USE_GPP_USNATIONAL"
            android.content.SharedPreferences$Editor r0 = r4.putBoolean(r6, r0)     // Catch:{ JSONException -> 0x05d1 }
            r0.apply()     // Catch:{ JSONException -> 0x05d1 }
        L_0x04f4:
            java.lang.String r0 = "CustomJSON"
            boolean r0 = r9.has(r0)     // Catch:{ JSONException -> 0x05d1 }
            if (r0 == 0) goto L_0x0539
            java.lang.String r0 = "CustomJSON"
            org.json.JSONObject r0 = r9.getJSONObject(r0)     // Catch:{ JSONException -> 0x05d1 }
            java.lang.String r4 = "OverrideTheme"
            boolean r4 = r0.has(r4)     // Catch:{ JSONException -> 0x05d1 }
            if (r4 == 0) goto L_0x0539
            java.lang.String r4 = "OverrideTheme"
            java.lang.String r0 = r0.getString(r4)     // Catch:{ JSONException -> 0x05d1 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05d1 }
            r4.<init>()     // Catch:{ JSONException -> 0x05d1 }
            java.lang.String r6 = "Mobile data, override theme = "
            r4.append(r6)     // Catch:{ JSONException -> 0x05d1 }
            r4.append(r0)     // Catch:{ JSONException -> 0x05d1 }
            java.lang.String r4 = r4.toString()     // Catch:{ JSONException -> 0x05d1 }
            r6 = r31
            r14 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r14, r6, r4)     // Catch:{ JSONException -> 0x05cf }
            android.content.SharedPreferences r4 = r25.a()     // Catch:{ JSONException -> 0x05cf }
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r14 = "OT_MOBILE_DATA_OVERRIDE_THEME"
            android.content.SharedPreferences$Editor r0 = r4.putString(r14, r0)     // Catch:{ JSONException -> 0x05cf }
            r0.apply()     // Catch:{ JSONException -> 0x05cf }
            goto L_0x053b
        L_0x0539:
            r6 = r31
        L_0x053b:
            if (r13 == 0) goto L_0x0568
            java.lang.String r0 = "ucPurposesData"
            org.json.JSONObject r0 = r9.getJSONObject(r0)     // Catch:{ JSONException -> 0x054e }
            e.c0 r4 = r38.getUcpHandler()     // Catch:{ JSONException -> 0x054e }
            r4.j(r0)     // Catch:{ JSONException -> 0x054e }
            r4.e()     // Catch:{ JSONException -> 0x054e }
            goto L_0x0568
        L_0x054e:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05cf }
            r4.<init>()     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r14 = "Error in parseUCPData :"
            r4.append(r14)     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x05cf }
            r4.append(r0)     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r0 = r4.toString()     // Catch:{ JSONException -> 0x05cf }
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r6, r0)     // Catch:{ JSONException -> 0x05cf }
        L_0x0568:
            boolean r0 = r9.has(r11)     // Catch:{ JSONException -> 0x05b2 }
            if (r0 == 0) goto L_0x0612
            org.json.JSONObject r0 = r9.getJSONObject(r11)     // Catch:{ JSONException -> 0x05b2 }
            java.lang.String r4 = "objectToLI"
            boolean r4 = r0.has(r4)     // Catch:{ JSONException -> 0x05b2 }
            if (r4 == 0) goto L_0x0612
            java.lang.String r4 = "objectToLI"
            java.lang.String r0 = r0.getString(r4)     // Catch:{ JSONException -> 0x05b2 }
            java.lang.String r4 = "RejectAllFlow"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05b2 }
            r9.<init>()     // Catch:{ JSONException -> 0x05b2 }
            java.lang.String r11 = "Mobile data, reject all type = "
            r9.append(r11)     // Catch:{ JSONException -> 0x05b2 }
            r9.append(r0)     // Catch:{ JSONException -> 0x05b2 }
            java.lang.String r9 = r9.toString()     // Catch:{ JSONException -> 0x05b2 }
            r11 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r4, r9)     // Catch:{ JSONException -> 0x05b2 }
            boolean r4 = b.c.o(r0)     // Catch:{ JSONException -> 0x05b2 }
            if (r4 == 0) goto L_0x059f
            java.lang.String r0 = "ObjectToLI"
        L_0x059f:
            android.content.SharedPreferences r4 = r25.a()     // Catch:{ JSONException -> 0x05b2 }
            android.content.SharedPreferences$Editor r4 = r4.edit()     // Catch:{ JSONException -> 0x05b2 }
            java.lang.String r9 = "OT_SDK_REJECT_ALL_TYPE"
            android.content.SharedPreferences$Editor r0 = r4.putString(r9, r0)     // Catch:{ JSONException -> 0x05b2 }
            r0.apply()     // Catch:{ JSONException -> 0x05b2 }
            goto L_0x0612
        L_0x05b2:
            r0 = move-exception
            java.lang.String r4 = "RejectAllFlow"
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x05cf }
            r9.<init>()     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r11 = "Error on parsing reject all flag. Error = "
            r9.append(r11)     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r0 = r0.getMessage()     // Catch:{ JSONException -> 0x05cf }
            r9.append(r0)     // Catch:{ JSONException -> 0x05cf }
            java.lang.String r0 = r9.toString()     // Catch:{ JSONException -> 0x05cf }
            r9 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r4, r0)     // Catch:{ JSONException -> 0x05cf }
            goto L_0x0612
        L_0x05cf:
            r0 = move-exception
            goto L_0x05f9
        L_0x05d1:
            r0 = move-exception
            goto L_0x05f7
        L_0x05d3:
            r0 = move-exception
            r17 = r4
            goto L_0x05f7
        L_0x05d7:
            r0 = move-exception
            r17 = r4
            r7 = r26
            goto L_0x05f7
        L_0x05dd:
            r17 = r4
            r7 = r26
            r12 = r27
            r6 = r31
            goto L_0x0612
        L_0x05e6:
            r0 = move-exception
            r17 = r4
            r7 = r26
            r12 = r27
            goto L_0x05f7
        L_0x05ee:
            r0 = move-exception
            r17 = r4
            r7 = r26
            r12 = r27
            r10 = r28
        L_0x05f7:
            r6 = r31
        L_0x05f9:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r9 = "Error in parseMobileData , message = "
            r4.append(r9)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r6, r0)
        L_0x0612:
            h.e r0 = r1.f10995c
            org.json.JSONObject r0 = r0.l()
            java.lang.String r4 = "LegIntSettings"
            org.json.JSONObject r0 = r0.optJSONObject(r4)
            if (r0 == 0) goto L_0x0630
            java.lang.String r9 = "PAllowLI"
            boolean r9 = r0.has(r9)
            if (r9 == 0) goto L_0x0630
            java.lang.String r9 = "PAllowLI"
            boolean r0 = r0.optBoolean(r9)
            r1.f11000h = r0
        L_0x0630:
            r11 = r36
            r14 = r37
            r33 = r17
            r9 = 0
            boolean r16 = r1.t(r2, r11, r14, r13)
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            h.e r0 = r1.f10995c     // Catch:{ JSONException -> 0x06d7 }
            org.json.JSONObject r0 = r0.f()     // Catch:{ JSONException -> 0x06d7 }
            r17 = r3
            h.e r3 = r1.f10995c     // Catch:{ JSONException -> 0x06d5 }
            org.json.JSONObject r3 = r3.l()     // Catch:{ JSONException -> 0x06d5 }
            H(r9, r3)     // Catch:{ JSONException -> 0x06d5 }
            E(r9, r0)     // Catch:{ JSONException -> 0x06d5 }
            h.d r0 = r1.f10994b     // Catch:{ JSONException -> 0x06d5 }
            android.content.SharedPreferences r0 = r0.a()     // Catch:{ JSONException -> 0x06d5 }
            r22 = r15
            java.lang.String r15 = "OTT_FORMATTED_DATA_TO_RETURN"
            r26 = r7
            r7 = 0
            java.lang.String r0 = r0.getString(r15, r7)     // Catch:{ JSONException -> 0x06cd }
            if (r0 != 0) goto L_0x0672
            java.lang.String r0 = r9.toString()     // Catch:{ JSONException -> 0x06cd }
            r3 = r0
            r27 = r12
            r15 = r32
            goto L_0x0700
        L_0x0672:
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x06cd }
            r7.<init>(r0)     // Catch:{ JSONException -> 0x06cd }
            org.json.JSONArray r0 = new org.json.JSONArray     // Catch:{ JSONException -> 0x06cd }
            r0.<init>()     // Catch:{ JSONException -> 0x06cd }
            org.json.JSONObject r7 = r7.getJSONObject(r10)     // Catch:{ JSONException -> 0x06cd }
            r15 = r23
            org.json.JSONObject r7 = r7.getJSONObject(r15)     // Catch:{ JSONException -> 0x06cd }
            r15 = r32
            org.json.JSONArray r7 = r7.getJSONArray(r15)     // Catch:{ JSONException -> 0x06c9 }
            boolean r19 = b.a.c(r7)     // Catch:{ JSONException -> 0x06c9 }
            if (r19 == 0) goto L_0x0698
            r9.put(r15, r0)     // Catch:{ JSONException -> 0x06c9 }
            r27 = r12
            goto L_0x06aa
        L_0x0698:
            r27 = r12
            r12 = 0
        L_0x069b:
            int r13 = r7.length()     // Catch:{ JSONException -> 0x06c7 }
            if (r12 >= r13) goto L_0x06aa
            r1.f(r0, r7, r12)     // Catch:{ JSONException -> 0x06c7 }
            r9.put(r15, r0)     // Catch:{ JSONException -> 0x06c7 }
            int r12 = r12 + 1
            goto L_0x069b
        L_0x06aa:
            h.d r7 = r1.f10994b     // Catch:{ JSONException -> 0x06c7 }
            android.content.SharedPreferences r7 = r7.a()     // Catch:{ JSONException -> 0x06c7 }
            e.x.t(r0, r7)     // Catch:{ JSONException -> 0x06c7 }
            boolean r0 = r3.has(r4)     // Catch:{ JSONException -> 0x06c7 }
            if (r0 == 0) goto L_0x06fb
            boolean r0 = r3.isNull(r4)     // Catch:{ JSONException -> 0x06c7 }
            if (r0 != 0) goto L_0x06fb
            org.json.JSONObject r0 = r3.getJSONObject(r4)     // Catch:{ JSONException -> 0x06c7 }
            r9.put(r4, r0)     // Catch:{ JSONException -> 0x06c7 }
            goto L_0x06fb
        L_0x06c7:
            r0 = move-exception
            goto L_0x06e2
        L_0x06c9:
            r0 = move-exception
            r27 = r12
            goto L_0x06e2
        L_0x06cd:
            r0 = move-exception
            goto L_0x06d2
        L_0x06cf:
            r0 = move-exception
            r26 = r7
        L_0x06d2:
            r27 = r12
            goto L_0x06e0
        L_0x06d5:
            r0 = move-exception
            goto L_0x06da
        L_0x06d7:
            r0 = move-exception
            r17 = r3
        L_0x06da:
            r26 = r7
            r27 = r12
            r22 = r15
        L_0x06e0:
            r15 = r32
        L_0x06e2:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r7 = "Error on parsing preference center data. Error msg = "
            r3.append(r7)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r5, r0)
        L_0x06fb:
            java.lang.String r0 = r9.toString()
            r3 = r0
        L_0x0700:
            p.c r0 = p.c.o()
            r0.getClass()
            if (r3 == 0) goto L_0x0731
            boolean r7 = r3.isEmpty()     // Catch:{ JSONException -> 0x0717 }
            if (r7 != 0) goto L_0x0731
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0717 }
            r7.<init>(r3)     // Catch:{ JSONException -> 0x0717 }
            r0.f13288a = r7     // Catch:{ JSONException -> 0x0717 }
            goto L_0x0731
        L_0x0717:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "PC Data not found, err = "
            r7.append(r9)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r8, r0)
        L_0x0731:
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r7 = "OTT_PC_DATA"
            android.content.SharedPreferences$Editor r0 = r0.putString(r7, r3)
            r0.apply()
            if (r16 == 0) goto L_0x078a
            h.e r0 = r1.f10995c     // Catch:{ JSONException -> 0x0770 }
            boolean r0 = r0.B()     // Catch:{ JSONException -> 0x0770 }
            java.lang.String r0 = b.c.c(r0)     // Catch:{ JSONException -> 0x0770 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0770 }
            r7.<init>(r2)     // Catch:{ JSONException -> 0x0770 }
            java.lang.String r9 = "domain"
            org.json.JSONObject r7 = r7.getJSONObject(r9)     // Catch:{ JSONException -> 0x0770 }
            org.json.JSONObject r0 = r7.getJSONObject(r0)     // Catch:{ JSONException -> 0x0770 }
            java.lang.String r7 = "globalVendorListUrl"
            java.lang.String r0 = r0.getString(r7)     // Catch:{ JSONException -> 0x0770 }
            g.e r7 = new g.e     // Catch:{ JSONException -> 0x0770 }
            android.content.Context r9 = r1.f10993a     // Catch:{ JSONException -> 0x0770 }
            r7.<init>(r9)     // Catch:{ JSONException -> 0x0770 }
            r7.e(r0, r11, r14)     // Catch:{ JSONException -> 0x0770 }
            goto L_0x078a
        L_0x0770:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "Error on getting globalVendorListUrl : "
            r7.append(r9)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r5, r0)
        L_0x078a:
            boolean r0 = b.c.o(r35)
            if (r0 != 0) goto L_0x07cf
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x07b5 }
            r0.<init>(r2)     // Catch:{ JSONException -> 0x07b5 }
            boolean r7 = r0.has(r10)     // Catch:{ JSONException -> 0x07b5 }
            if (r7 == 0) goto L_0x07cf
            org.json.JSONObject r0 = r0.getJSONObject(r10)     // Catch:{ JSONException -> 0x07b5 }
            java.lang.String r7 = "OTTData"
            boolean r7 = r0.has(r7)     // Catch:{ JSONException -> 0x07b5 }
            if (r7 == 0) goto L_0x07b3
            java.lang.String r7 = "OTTData"
            org.json.JSONObject r0 = r0.getJSONObject(r7)     // Catch:{ JSONException -> 0x07b5 }
            java.lang.String r0 = r0.toString()     // Catch:{ JSONException -> 0x07b5 }
            r7 = r0
            goto L_0x07d1
        L_0x07b3:
            r7 = 0
            goto L_0x07d1
        L_0x07b5:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "error while parsing OTT data, err : "
            r7.append(r9)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r6, r0)
        L_0x07cf:
            r7 = r17
        L_0x07d1:
            p.b r0 = p.b.a()
            r0.getClass()
            if (r7 == 0) goto L_0x0802
            boolean r9 = r7.isEmpty()     // Catch:{ JSONException -> 0x07e8 }
            if (r9 != 0) goto L_0x0802
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x07e8 }
            r9.<init>(r7)     // Catch:{ JSONException -> 0x07e8 }
            r0.f13265a = r9     // Catch:{ JSONException -> 0x07e8 }
            goto L_0x0802
        L_0x07e8:
            r0 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r11 = "OTT Data not found on TV, err = "
            r9.append(r11)
            java.lang.String r0 = r0.getMessage()
            r9.append(r0)
            java.lang.String r0 = r9.toString()
            r9 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r8, r0)
        L_0x0802:
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r9 = "OT_OTT_DATA"
            android.content.SharedPreferences$Editor r0 = r0.putString(r9, r7)
            r0.apply()
            h.e r0 = r1.f10995c
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r7 = "OT_CONSENT_LOG_ENABLED"
            r9 = 1
            boolean r0 = r0.getBoolean(r7, r9)
            r1.B(r3, r0)
            e.e r0 = new e.e     // Catch:{ Exception -> 0x0847 }
            h.d r7 = r1.f10994b     // Catch:{ Exception -> 0x0847 }
            r0.<init>(r7)     // Catch:{ Exception -> 0x0847 }
            if (r2 == 0) goto L_0x0861
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ Exception -> 0x0847 }
            r7.<init>(r2)     // Catch:{ Exception -> 0x0847 }
            boolean r9 = r7.has(r10)     // Catch:{ Exception -> 0x0847 }
            if (r9 == 0) goto L_0x0861
            org.json.JSONObject r7 = r7.getJSONObject(r10)     // Catch:{ Exception -> 0x0847 }
            android.content.Context r9 = r1.f10993a     // Catch:{ Exception -> 0x0847 }
            h.e r10 = r1.f10995c     // Catch:{ Exception -> 0x0847 }
            r0.b(r7, r9, r10)     // Catch:{ Exception -> 0x0847 }
            goto L_0x0861
        L_0x0847:
            r0 = move-exception
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r9 = "error while parsing general vendors ott data "
            r7.append(r9)
            java.lang.String r0 = r0.getMessage()
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            r7 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r5, r0)
        L_0x0861:
            h.e r0 = r1.f10995c
            h.b r0 = r0.f11543b
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x0874
            r0 = 3
            java.lang.String r7 = "setting vendors to object if empty"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r5, r7)
            r38.reInitVendorArray()
        L_0x0874:
            h.e r7 = r1.f10995c
            org.json.JSONObject r0 = r7.l()
            java.lang.String r9 = "IABDataCategories"
            boolean r9 = r0.has(r9)
            if (r9 == 0) goto L_0x08f0
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
            java.lang.String r10 = "IABDataCategories"
            org.json.JSONArray r0 = r0.getJSONArray(r10)     // Catch:{ JSONException -> 0x08a4 }
            r10 = 0
        L_0x088e:
            int r11 = r0.length()     // Catch:{ JSONException -> 0x08a4 }
            if (r10 >= r11) goto L_0x08be
            org.json.JSONObject r11 = r0.getJSONObject(r10)     // Catch:{ JSONException -> 0x08a4 }
            java.lang.String r12 = "Id"
            java.lang.String r12 = r11.getString(r12)     // Catch:{ JSONException -> 0x08a4 }
            r9.put(r12, r11)     // Catch:{ JSONException -> 0x08a4 }
            int r10 = r10 + 1
            goto L_0x088e
        L_0x08a4:
            r0 = move-exception
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Error on parsing data categories from culture data. Error : "
            r10.append(r11)
            java.lang.String r0 = r0.getMessage()
            r10.append(r0)
            java.lang.String r0 = r10.toString()
            r10 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r6, r0)
        L_0x08be:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r6 = "Setting saveDataDeclarationCategories = "
            r0.append(r6)
            java.lang.String r6 = r9.toString()
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            r6 = 3
            java.lang.String r10 = "IAB2V2Flow"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r10, r0)
            h.d r0 = r7.f11542a
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r6 = r9.toString()
            java.lang.String r7 = "OT_DATA_DECLARATION_CATEGORIES"
            android.content.SharedPreferences$Editor r0 = r0.putString(r7, r6)
            r0.apply()
        L_0x08f0:
            if (r39 == 0) goto L_0x099f
            android.content.Context r0 = r1.f10993a
            h.d r6 = new h.d
            r7 = r33
            r6.<init>(r0, r7)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r10 = r27
            r9.append(r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            r10 = 0
            android.content.SharedPreferences r9 = r0.getSharedPreferences(r9, r10)
            h.d r11 = new h.d
            r11.<init>(r0, r7, r10)
            android.content.SharedPreferences r7 = r11.a()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r11 = r11.toString()
            r12 = r26
            java.lang.String r7 = r7.getString(r12, r11)
            boolean r7 = e.x.v(r7, r10)
            if (r7 == 0) goto L_0x0939
            r10 = r17
            r7 = r22
            java.lang.String r7 = r9.getString(r7, r10)
            h.f r10 = new h.f
            r10.<init>(r0, r9, r7)
        L_0x0939:
            android.preference.PreferenceManager.getDefaultSharedPreferences(r0)
            e.f r0 = r1.f11001i
            h.d r7 = r1.f10994b
            java.lang.String r0 = r0.a(r7)
            boolean r0 = e.f.g(r0)
            if (r0 != 0) goto L_0x094c
            r9 = 1
            goto L_0x095a
        L_0x094c:
            android.content.SharedPreferences r0 = r6.a()
            java.lang.String r7 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE"
            r9 = 1
            int r0 = r0.getInt(r7, r9)
            r7 = 2
            if (r0 == r7) goto L_0x095c
        L_0x095a:
            r0 = 0
            goto L_0x096c
        L_0x095c:
            android.content.SharedPreferences r0 = r6.a()
            java.lang.String r6 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            r7 = 0
            java.lang.String r0 = r0.getString(r6, r7)
            r6 = 0
            boolean r0 = b.c.l(r0, r6)
        L_0x096c:
            if (r0 == 0) goto L_0x09a0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0984 }
            r0.<init>(r2)     // Catch:{ JSONException -> 0x0984 }
            boolean r0 = r1.v(r0)     // Catch:{ JSONException -> 0x0984 }
            if (r0 != 0) goto L_0x09a0
            e.u r0 = new e.u     // Catch:{ JSONException -> 0x0984 }
            android.content.Context r6 = r1.f10993a     // Catch:{ JSONException -> 0x0984 }
            r0.<init>(r6)     // Catch:{ JSONException -> 0x0984 }
            r0.j()     // Catch:{ JSONException -> 0x0984 }
            goto L_0x09a0
        L_0x0984:
            r0 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Error while parsing ottWholeData, error = "
            r6.append(r7)
            java.lang.String r0 = r0.getMessage()
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            r6 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r6, r5, r0)
            goto L_0x09a0
        L_0x099f:
            r9 = 1
        L_0x09a0:
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r5 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r6 = "0"
            java.lang.String r0 = r0.getString(r5, r6)
            boolean r5 = b.c.o(r0)
            if (r5 == 0) goto L_0x09b7
            r5 = 0
            goto L_0x09bb
        L_0x09b7:
            long r5 = java.lang.Long.parseLong(r0)
        L_0x09bb:
            r10 = 0
            int r0 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r0 != 0) goto L_0x09c3
            r14 = 1
            goto L_0x09c4
        L_0x09c3:
            r14 = 0
        L_0x09c4:
            r1.u(r2, r14)
            h.e r0 = r1.f10995c
            org.json.JSONObject r0 = r0.l()
            e.a r2 = new e.a
            r2.<init>()
            h.e r5 = r1.f10995c
            r2.e(r0, r5)
            e.f r9 = new e.f
            r9.<init>()
            h.d r2 = r1.f10994b
            android.content.SharedPreferences r10 = r2.a()
            boolean r11 = r1.f10997e
            org.json.JSONArray r12 = r1.f10998f
            org.json.JSONArray r13 = r1.f10999g
            e.f r2 = r1.f11001i
            boolean r14 = r2.h(r0)
            r9.c(r10, r11, r12, r13, r14)
            e.i r2 = new e.i
            r2.<init>()
            e.f r5 = r1.f11001i
            h.d r6 = r1.f10994b
            java.lang.String r5 = r5.a(r6)
            boolean r5 = e.f.g(r5)
            org.json.JSONObject r0 = r0.optJSONObject(r4)
            h.d r4 = r1.f10994b
            android.content.Context r6 = r1.f10993a
            android.content.SharedPreferences r7 = r4.a()
            java.lang.String r9 = "OTT_CONSENT_STATUS"
            java.lang.String r10 = "{}"
            java.lang.String r7 = r7.getString(r9, r10)
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0a56 }
            r9.<init>(r7)     // Catch:{ JSONException -> 0x0a56 }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0a56 }
            r7.<init>(r3)     // Catch:{ JSONException -> 0x0a56 }
            org.json.JSONArray r3 = r7.getJSONArray(r15)     // Catch:{ JSONException -> 0x0a56 }
            r7 = 0
            boolean r0 = e.i.e(r0, r7)     // Catch:{ JSONException -> 0x0a56 }
            if (r3 == 0) goto L_0x0a40
            int r7 = r3.length()     // Catch:{ JSONException -> 0x0a56 }
            if (r7 <= 0) goto L_0x0a40
            r2.c(r3, r9, r6)     // Catch:{ JSONException -> 0x0a56 }
            if (r5 == 0) goto L_0x0a40
            if (r0 == 0) goto L_0x0a40
            e.t r0 = new e.t     // Catch:{ JSONException -> 0x0a56 }
            r0.<init>(r6)     // Catch:{ JSONException -> 0x0a56 }
            r2.b(r3, r0, r4)     // Catch:{ JSONException -> 0x0a56 }
        L_0x0a40:
            android.content.SharedPreferences r0 = r4.a()     // Catch:{ JSONException -> 0x0a56 }
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ JSONException -> 0x0a56 }
            java.lang.String r2 = r9.toString()     // Catch:{ JSONException -> 0x0a56 }
            java.lang.String r3 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)     // Catch:{ JSONException -> 0x0a56 }
            r0.apply()     // Catch:{ JSONException -> 0x0a56 }
            goto L_0x0a70
        L_0x0a56:
            r0 = move-exception
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error while setting default status of parent category,err: "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r8, r0)
        L_0x0a70:
            if (r39 == 0) goto L_0x0a7e
            h.e r0 = r1.f10995c
            org.json.JSONObject r0 = r0.t()
            r1.G(r0)
            r34.A()
        L_0x0a7e:
            return r16
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.s(java.lang.String, com.onetrust.otpublishers.headless.Public.OTCallback, com.onetrust.otpublishers.headless.Public.Response.OTResponse, com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK, boolean):boolean");
    }

    public final boolean t(@NonNull String str, @Nullable OTCallback oTCallback, @NonNull OTResponse oTResponse, boolean z10) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("domain")) {
                String optString = jSONObject.getJSONObject("domain").getJSONObject("ruleDetails").optString(SessionDescription.ATTR_TYPE, "");
                f fVar = this.f11001i;
                h.d dVar = this.f10994b;
                fVar.getClass();
                dVar.a().edit().putString("OT_TEMPLATE_TYPE", optString).apply();
            }
            if (!jSONObject.has("culture")) {
                return false;
            }
            boolean y10 = y(jSONObject, z10);
            D(jSONObject);
            return y10;
        } catch (JSONException e10) {
            OTLogger.a(6, "OTData", "error in formatting ott data with err = " + e10.getMessage());
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0056 A[Catch:{ Exception -> 0x005b }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007b A[Catch:{ JSONException -> 0x0098 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007c A[Catch:{ JSONException -> 0x0098 }] */
    @androidx.annotation.VisibleForTesting
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean u(@androidx.annotation.NonNull java.lang.String r6, boolean r7) {
        /*
            r5 = this;
            java.lang.String r0 = ""
            java.lang.String r1 = "OneTrust"
            r2 = 0
            if (r7 == 0) goto L_0x00b3
            r7 = 6
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0098 }
            r3.<init>(r6)     // Catch:{ JSONException -> 0x0098 }
            boolean r6 = r5.v(r3)     // Catch:{ JSONException -> 0x0098 }
            if (r6 == 0) goto L_0x00b3
            android.content.Context r6 = r5.f10993a     // Catch:{ JSONException -> 0x0098 }
            h.d r3 = new h.d     // Catch:{ JSONException -> 0x0098 }
            java.lang.String r4 = "OTT_DEFAULT_USER"
            r3.<init>(r6, r4)     // Catch:{ JSONException -> 0x0098 }
            android.content.SharedPreferences r6 = r3.a()     // Catch:{ Exception -> 0x005b }
            java.lang.String r3 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r6 = r6.getString(r3, r0)     // Catch:{ Exception -> 0x005b }
            boolean r3 = b.c.o(r6)     // Catch:{ Exception -> 0x005b }
            if (r3 != 0) goto L_0x004b
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0032 }
            r3.<init>(r6)     // Catch:{ JSONException -> 0x0032 }
            goto L_0x0050
        L_0x0032:
            r6 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x005b }
            r3.<init>()     // Catch:{ Exception -> 0x005b }
            java.lang.String r4 = "error while returning culture domain data, err: "
            r3.append(r4)     // Catch:{ Exception -> 0x005b }
            java.lang.String r6 = r6.getMessage()     // Catch:{ Exception -> 0x005b }
            r3.append(r6)     // Catch:{ Exception -> 0x005b }
            java.lang.String r6 = r3.toString()     // Catch:{ Exception -> 0x005b }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r1, r6)     // Catch:{ Exception -> 0x005b }
        L_0x004b:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x005b }
            r3.<init>()     // Catch:{ Exception -> 0x005b }
        L_0x0050:
            int r6 = r3.length()     // Catch:{ Exception -> 0x005b }
            if (r6 <= 0) goto L_0x0075
            java.lang.String r0 = r3.toString()     // Catch:{ Exception -> 0x005b }
            goto L_0x0075
        L_0x005b:
            r6 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0098 }
            r3.<init>()     // Catch:{ JSONException -> 0x0098 }
            java.lang.String r4 = "empty data as SDK not yet initialized "
            r3.append(r4)     // Catch:{ JSONException -> 0x0098 }
            java.lang.String r6 = r6.getMessage()     // Catch:{ JSONException -> 0x0098 }
            r3.append(r6)     // Catch:{ JSONException -> 0x0098 }
            java.lang.String r6 = r3.toString()     // Catch:{ JSONException -> 0x0098 }
            r3 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r1, r6)     // Catch:{ JSONException -> 0x0098 }
        L_0x0075:
            boolean r6 = b.c.o(r0)     // Catch:{ JSONException -> 0x0098 }
            if (r6 == 0) goto L_0x007c
            return r2
        L_0x007c:
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0098 }
            r6.<init>(r0)     // Catch:{ JSONException -> 0x0098 }
            e.d r0 = new e.d     // Catch:{ JSONException -> 0x0098 }
            android.content.Context r1 = r5.f10993a     // Catch:{ JSONException -> 0x0098 }
            r0.<init>(r1)     // Catch:{ JSONException -> 0x0098 }
            java.lang.String r1 = "Groups"
            org.json.JSONArray r6 = r6.getJSONArray(r1)     // Catch:{ JSONException -> 0x0098 }
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0098 }
            r1.<init>()     // Catch:{ JSONException -> 0x0098 }
            r0.j(r6, r2, r1)     // Catch:{ JSONException -> 0x0098 }
            r6 = 1
            return r6
        L_0x0098:
            r6 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error on cleanUpIabIfPurposeIfConsentExpired, error: "
            r0.append(r1)
            java.lang.String r6 = r6.getMessage()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "OTData"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r0, r6)
        L_0x00b3:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.u(java.lang.String, boolean):boolean");
    }

    @VisibleForTesting
    public boolean v(@NonNull JSONObject jSONObject) {
        if (!jSONObject.has(Scopes.PROFILE)) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject(Scopes.PROFILE);
        if (!jSONObject2.has("sync")) {
            return false;
        }
        JSONObject jSONObject3 = jSONObject2.getJSONObject("sync");
        if (jSONObject3.has("shouldShowBannerAsConsentExpired")) {
            return jSONObject3.getBoolean("shouldShowBannerAsConsentExpired");
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:258:0x09d0, code lost:
        if (r1 == false) goto L_0x09e6;
     */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0543  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x05ec  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0760  */
    /* JADX WARNING: Removed duplicated region for block: B:217:0x08dc  */
    /* JADX WARNING: Removed duplicated region for block: B:245:0x099f  */
    /* JADX WARNING: Removed duplicated region for block: B:259:0x09d3  */
    /* JADX WARNING: Removed duplicated region for block: B:264:0x09ed  */
    /* JADX WARNING: Removed duplicated region for block: B:312:0x0b98  */
    /* JADX WARNING: Removed duplicated region for block: B:322:0x0be3  */
    /* JADX WARNING: Removed duplicated region for block: B:329:0x0c0b  */
    /* JADX WARNING: Removed duplicated region for block: B:348:0x0c9e  */
    /* JADX WARNING: Removed duplicated region for block: B:349:0x0cbc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y(@androidx.annotation.NonNull org.json.JSONObject r44, boolean r45) {
        /*
            r43 = this;
            r1 = r43
            r2 = r44
            java.lang.String r3 = "culture"
            org.json.JSONObject r0 = r2.getJSONObject(r3)
            java.lang.String r4 = "DomainData"
            boolean r0 = r0.has(r4)
            r5 = 0
            if (r0 == 0) goto L_0x0e09
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r6 = "IS_IAB2_TEMPLATE"
            boolean r0 = r0.getBoolean(r6, r5)
            h.d r7 = r1.f10994b
            android.content.SharedPreferences r7 = r7.a()
            java.lang.String r8 = "IS_IAB2_V2_TEMPLATE"
            boolean r7 = r7.getBoolean(r8, r5)
            org.json.JSONObject r8 = r2.getJSONObject(r3)
            org.json.JSONObject r8 = r8.getJSONObject(r4)
            java.lang.String r9 = "IabType"
            java.lang.String r8 = r8.optString(r9)
            boolean r9 = e.f.g(r8)
            r10 = 1
            if (r9 == 0) goto L_0x007a
            boolean r8 = b.c.s(r8)
            java.lang.String r9 = b.c.c(r8)
            java.lang.String r11 = "domain"
            org.json.JSONObject r11 = r2.getJSONObject(r11)
            org.json.JSONObject r9 = r11.getJSONObject(r9)
            java.lang.String r11 = "globalVendorListUrl"
            java.lang.String r9 = r9.getString(r11)
            if (r45 == 0) goto L_0x0062
            boolean r9 = b.c.o(r9)
            if (r9 != 0) goto L_0x0062
            r9 = 1
            goto L_0x0063
        L_0x0062:
            r9 = 0
        L_0x0063:
            h.d r11 = r1.f10994b
            android.content.SharedPreferences r11 = r11.a()
            android.content.SharedPreferences$Editor r11 = r11.edit()
            android.content.SharedPreferences$Editor r11 = r11.putBoolean(r6, r10)
            r11.apply()
            boolean r0 = r1.z(r0, r7, r8)
            r7 = r0
            goto L_0x00b3
        L_0x007a:
            h.d r7 = r1.f10994b
            android.content.SharedPreferences r7 = r7.a()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            android.content.SharedPreferences$Editor r7 = r7.putBoolean(r6, r5)
            r7.apply()
            h.d r7 = r1.f10994b
            android.content.SharedPreferences r7 = r7.a()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            java.lang.String r8 = "IS_IAB2_V2_TEMPLATE"
            android.content.SharedPreferences$Editor r7 = r7.putBoolean(r8, r5)
            r7.apply()
            h.d r7 = r1.f10994b
            android.content.SharedPreferences r7 = r7.a()
            android.content.SharedPreferences$Editor r7 = r7.edit()
            java.lang.String r8 = "IS_IAB2_V0_TEMPLATE"
            android.content.SharedPreferences$Editor r7 = r7.putBoolean(r8, r5)
            r7.apply()
            r7 = r0
            r9 = 0
        L_0x00b3:
            h.e r0 = r1.f10995c
            org.json.JSONObject r0 = r0.l()
            java.lang.String r8 = "LegIntSettings"
            boolean r8 = r0.has(r8)
            if (r8 == 0) goto L_0x00d7
            java.lang.String r8 = "LegIntSettings"
            boolean r8 = r0.isNull(r8)
            if (r8 != 0) goto L_0x00d7
            java.lang.String r8 = "LegIntSettings"
            org.json.JSONObject r0 = r0.getJSONObject(r8)
            java.lang.String r8 = "PAllowLI"
            boolean r0 = r0.getBoolean(r8)
            r8 = r0
            goto L_0x00d8
        L_0x00d7:
            r8 = 0
        L_0x00d8:
            org.json.JSONArray r15 = new org.json.JSONArray
            r15.<init>()
            org.json.JSONArray r14 = new org.json.JSONArray
            r14.<init>()
            org.json.JSONObject r0 = r2.getJSONObject(r3)
            org.json.JSONObject r0 = r0.getJSONObject(r4)
            java.lang.String r13 = "Groups"
            boolean r0 = r0.has(r13)
            java.lang.String r12 = "inactive"
            java.lang.String r11 = "always"
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            java.lang.String r10 = "OTT_INTERNAL_PURPOSE_GROUP_MAP"
            r45 = r9
            java.lang.String r9 = "IsIabPurpose"
            r18 = r7
            java.lang.String r7 = "OTT_DEFAULT_USER"
            r19 = r6
            java.lang.String r6 = "FirstPartyCookies"
            r20 = r7
            java.lang.String r7 = ""
            r21 = r7
            java.lang.String r7 = "Status"
            r22 = r5
            java.lang.String r5 = "CustomGroupId"
            if (r0 == 0) goto L_0x0726
            org.json.JSONObject r0 = r2.getJSONObject(r3)
            org.json.JSONObject r0 = r0.getJSONObject(r4)
            r23 = r4
            org.json.JSONArray r4 = r0.getJSONArray(r13)
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x0723
            r16 = r12
            h.e r12 = r1.f10995c
            r12.getClass()
            r17 = r13
            java.util.HashMap r13 = new java.util.HashMap
            r13.<init>()
            r24 = r14
            r14 = 0
        L_0x0137:
            int r0 = r4.length()
            if (r14 >= r0) goto L_0x018e
            java.lang.Object r0 = r4.get(r14)     // Catch:{ JSONException -> 0x0169 }
            org.json.JSONObject r0 = (org.json.JSONObject) r0     // Catch:{ JSONException -> 0x0169 }
            boolean r25 = r0.has(r5)     // Catch:{ JSONException -> 0x0169 }
            if (r25 == 0) goto L_0x0166
            java.lang.String r2 = r0.getString(r5)     // Catch:{ JSONException -> 0x0169 }
            r25 = r3
            java.lang.String r3 = "Parent"
            boolean r3 = r0.has(r3)     // Catch:{ JSONException -> 0x0164 }
            if (r3 == 0) goto L_0x015e
            java.lang.String r3 = "Parent"
            java.lang.String r0 = r0.getString(r3)     // Catch:{ JSONException -> 0x0164 }
            goto L_0x0160
        L_0x015e:
            r0 = r21
        L_0x0160:
            r13.put(r2, r0)     // Catch:{ JSONException -> 0x0164 }
            goto L_0x0187
        L_0x0164:
            r0 = move-exception
            goto L_0x016c
        L_0x0166:
            r25 = r3
            goto L_0x0187
        L_0x0169:
            r0 = move-exception
            r25 = r3
        L_0x016c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "JSON exception = "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "OTSPUtils"
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x0187:
            int r14 = r14 + 1
            r2 = r44
            r3 = r25
            goto L_0x0137
        L_0x018e:
            r25 = r3
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r2 = r13.keySet()
            java.util.Iterator r2 = r2.iterator()
        L_0x019d:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01e4
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r14 = b.c.o(r3)
            if (r14 != 0) goto L_0x019d
            java.lang.Object r14 = r13.get(r3)
            java.lang.String r14 = (java.lang.String) r14
            if (r14 == 0) goto L_0x019d
            boolean r26 = b.c.o(r14)
            if (r26 != 0) goto L_0x019d
            java.lang.Object r26 = r0.get(r14)
            if (r26 != 0) goto L_0x01d1
            r26 = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r2.add(r3)
            r0.put(r14, r2)
            goto L_0x01e1
        L_0x01d1:
            r26 = r2
            java.lang.Object r2 = r0.get(r14)
            java.util.List r2 = (java.util.List) r2
            java.util.Objects.requireNonNull(r2)
            java.util.List r2 = (java.util.List) r2
            r2.add(r3)
        L_0x01e1:
            r2 = r26
            goto L_0x019d
        L_0x01e4:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r0)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r13)
            h.d r3 = r12.f11542a
            android.content.SharedPreferences r3 = r3.a()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r13 = r0.toString()
            java.lang.String r14 = "DOMAIN_PARENT_ID_MAP"
            android.content.SharedPreferences$Editor r3 = r3.putString(r14, r13)
            r3.apply()
            h.d r3 = r12.f11542a
            android.content.SharedPreferences r3 = r3.a()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r13 = r2.toString()
            java.lang.String r14 = "OTT_PARENT_GROUPS"
            android.content.SharedPreferences$Editor r3 = r3.putString(r14, r13)
            r3.apply()
            h.d r3 = r12.f11542a
            android.content.SharedPreferences r3 = r3.a()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.lang.String r12 = r2.toString()
            java.lang.String r13 = "OTT_PARENT_CHILD_GROUPS"
            android.content.SharedPreferences$Editor r3 = r3.putString(r13, r12)
            r3.apply()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r12 = "parent groups : "
            r3.append(r12)
            java.lang.String r2 = r2.toString()
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "OTSPUtils"
            r12 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r12, r3, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "parent map = "
            r2.append(r3)
            java.lang.String r0 = r0.toString()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r2 = "OTSPUtils"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r12, r2, r0)
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            r2 = 0
            java.lang.String r0 = r0.getString(r10, r2)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "saved Purpose - Group map:"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "ContentValues"
            r12 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r12, r3, r2)
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x0299
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>(r0)
            r3 = 1
            r1.f10997e = r3
            goto L_0x029e
        L_0x0299:
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
        L_0x029e:
            com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK r0 = new com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK
            android.content.Context r3 = r1.f10993a
            r0.<init>(r3)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>()
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            r26 = r10
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            r27 = r10
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            r28 = r12
            org.json.JSONArray r12 = new org.json.JSONArray
            r12.<init>()
            r1.f10998f = r12
            org.json.JSONArray r12 = new org.json.JSONArray
            r12.<init>()
            r1.f10999g = r12
            r29 = r13
            r12 = 0
        L_0x02da:
            int r13 = r4.length()
            if (r12 >= r13) goto L_0x0615
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
            r30 = r8
            org.json.JSONObject r8 = r4.getJSONObject(r12)
            boolean r31 = r8.getBoolean(r9)
            r32 = r10
            java.lang.String r10 = "PurposeId"
            if (r31 != 0) goto L_0x0349
            r31 = r12
            java.lang.String r12 = r8.getString(r7)
            boolean r12 = r12.contains(r11)
            if (r12 != 0) goto L_0x0333
            org.json.JSONArray r12 = r8.getJSONArray(r6)
            int r12 = r12.length()
            if (r12 <= 0) goto L_0x0333
            r12 = r11
            r11 = r15
            r33 = r16
            r34 = r28
            r28 = r31
            r31 = r6
            r6 = r12
            r12 = r4
            r35 = r6
            r36 = r17
            r6 = r29
            r29 = r13
            r13 = r2
            r37 = r24
            r24 = r6
            r6 = r14
            r14 = r0
            r38 = r15
            r15 = r28
            r16 = r29
            r17 = r37
            h(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x052d
        L_0x0333:
            r35 = r11
            r38 = r15
            r33 = r16
            r36 = r17
            r37 = r24
            r34 = r28
            r24 = r29
            r28 = r31
            r31 = r6
            r29 = r13
            r6 = r14
            goto L_0x035e
        L_0x0349:
            r31 = r6
            r35 = r11
            r6 = r14
            r38 = r15
            r33 = r16
            r36 = r17
            r37 = r24
            r34 = r28
            r24 = r29
            r28 = r12
            r29 = r13
        L_0x035e:
            boolean r11 = r8.getBoolean(r9)
            if (r11 == 0) goto L_0x052d
            boolean r11 = r1.f11000h
            boolean r11 = e.f.j(r8, r11)
            if (r11 != 0) goto L_0x0377
            org.json.JSONArray r11 = r1.f10998f
            java.lang.String r12 = r8.optString(r10)
            r11.put(r12)
            goto L_0x052d
        L_0x0377:
            java.lang.String r11 = "Type"
            java.lang.String r11 = r8.optString(r11)
            r11.hashCode()
            r12 = -1
            int r13 = r11.hashCode()
            switch(r13) {
                case -1707240697: goto L_0x03c2;
                case -1398924213: goto L_0x03b7;
                case -1204056157: goto L_0x03ab;
                case -780650931: goto L_0x03a0;
                case -311964241: goto L_0x0395;
                case 304857777: goto L_0x0389;
                default: goto L_0x0388;
            }
        L_0x0388:
            goto L_0x03cc
        L_0x0389:
            java.lang.String r13 = "IAB2_STACK"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x0392
            goto L_0x03cc
        L_0x0392:
            r11 = 5
            r12 = 5
            goto L_0x03cc
        L_0x0395:
            java.lang.String r13 = "IAB2_SPL_FEATURE"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x039e
            goto L_0x03cc
        L_0x039e:
            r12 = 4
            goto L_0x03cc
        L_0x03a0:
            java.lang.String r13 = "IAB2V2_STACK"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x03a9
            goto L_0x03cc
        L_0x03a9:
            r12 = 3
            goto L_0x03cc
        L_0x03ab:
            java.lang.String r13 = "IAB2V2_PURPOSE"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x03b4
            goto L_0x03cc
        L_0x03b4:
            r11 = 2
            r12 = 2
            goto L_0x03cc
        L_0x03b7:
            java.lang.String r13 = "IAB2V2_SPL_FEATURE"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x03c0
            goto L_0x03cc
        L_0x03c0:
            r12 = 1
            goto L_0x03cc
        L_0x03c2:
            java.lang.String r13 = "IAB2_PURPOSE"
            boolean r11 = r11.equals(r13)
            if (r11 != 0) goto L_0x03cb
            goto L_0x03cc
        L_0x03cb:
            r12 = 0
        L_0x03cc:
            switch(r12) {
                case 0: goto L_0x03d7;
                case 1: goto L_0x03d4;
                case 2: goto L_0x03d7;
                case 3: goto L_0x03d1;
                case 4: goto L_0x03d4;
                case 5: goto L_0x03d1;
                default: goto L_0x03cf;
            }
        L_0x03cf:
            r11 = 0
            goto L_0x03d9
        L_0x03d1:
            java.lang.String r11 = "stacks"
            goto L_0x03d9
        L_0x03d4:
            java.lang.String r11 = "special_feature_opt_ins"
            goto L_0x03d9
        L_0x03d7:
            java.lang.String r11 = "purposes"
        L_0x03d9:
            e.t r15 = new e.t
            android.content.Context r12 = r1.f10993a
            r15.<init>(r12)
            boolean r12 = b.c.o(r11)
            if (r12 != 0) goto L_0x052d
            boolean r12 = r8.has(r5)
            if (r12 == 0) goto L_0x052d
            java.lang.String r12 = r8.getString(r5)
            java.lang.String r14 = e.t.r(r12)
            java.lang.String r12 = "purposes"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x04bc
            java.lang.String r12 = "ShowInPopup"
            boolean r12 = r8.getBoolean(r12)
            if (r12 == 0) goto L_0x04bc
            java.lang.String r12 = "HasConsentOptOut"
            r13 = 0
            boolean r12 = r8.optBoolean(r12, r13)
            if (r12 == 0) goto L_0x042b
            java.lang.String r16 = r8.getString(r7)
            h.d r13 = r1.f10994b
            r17 = 1
            r12 = r15
            r39 = r13
            r13 = r14
            r40 = r9
            r9 = r14
            r14 = r11
            r41 = r15
            r15 = r16
            r16 = r39
            int r12 = r12.a(r13, r14, r15, r16, r17)
            r3.put(r9, r12)
            goto L_0x0430
        L_0x042b:
            r40 = r9
            r9 = r14
            r41 = r15
        L_0x0430:
            java.lang.String r12 = r8.getString(r5)
            r15 = r32
            r15.put(r12, r11)
            java.lang.String r11 = "1"
            boolean r11 = r9.equals(r11)
            if (r11 == 0) goto L_0x0456
            h.d r11 = r1.f10994b
            android.content.SharedPreferences r11 = r11.a()
            android.content.SharedPreferences$Editor r11 = r11.edit()
            java.lang.String r12 = "OT_IAB_PURPOSEONETREATMENT"
            r13 = 0
            android.content.SharedPreferences$Editor r11 = r11.putInt(r12, r13)
            r11.apply()
            goto L_0x0457
        L_0x0456:
            r13 = 0
        L_0x0457:
            java.lang.String r11 = "HasLegIntOptOut"
            boolean r11 = r8.optBoolean(r11, r13)
            if (r11 == 0) goto L_0x048c
            if (r30 == 0) goto L_0x048c
            java.lang.String r11 = "HasLegIntOptOut"
            boolean r11 = r8.optBoolean(r11, r13)
            if (r11 == 0) goto L_0x046d
            java.lang.String r12 = "active"
            r11 = r12
            goto L_0x046f
        L_0x046d:
            r11 = r33
        L_0x046f:
            h.d r14 = r1.f10994b
            r17 = 1
            java.lang.String r16 = "purposeLegitimateInterests"
            r12 = r41
            r13 = r9
            r32 = r14
            r14 = r16
            r39 = r3
            r3 = r15
            r15 = r11
            r16 = r32
            int r11 = r12.a(r13, r14, r15, r16, r17)
            r15 = r27
            r15.put(r9, r11)
            goto L_0x0491
        L_0x048c:
            r39 = r3
            r3 = r15
            r15 = r27
        L_0x0491:
            r11 = r38
            r12 = r4
            r13 = r2
            r14 = r0
            r9 = r15
            r15 = r28
            r16 = r29
            r17 = r37
            h(r11, r12, r13, r14, r15, r16, r17)
            org.json.JSONArray r11 = r1.f10999g
            java.lang.String r12 = "HasConsentOptOut"
            r13 = 0
            boolean r12 = r8.optBoolean(r12, r13)
            if (r12 != 0) goto L_0x04b8
            boolean r12 = r8.has(r10)
            if (r12 == 0) goto L_0x04b8
            java.lang.String r12 = r8.getString(r10)
            r11.put(r12)
        L_0x04b8:
            r42 = r9
            goto L_0x052a
        L_0x04bc:
            r39 = r3
            r40 = r9
            r9 = r14
            r41 = r15
            r15 = r27
            r3 = r32
            java.lang.String r12 = "special_feature_opt_ins"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x0508
            java.lang.String r12 = "ShowInPopup"
            boolean r12 = r8.getBoolean(r12)
            if (r12 == 0) goto L_0x0508
            java.lang.String r16 = r8.getString(r7)
            h.d r14 = r1.f10994b
            r17 = 1
            r12 = r41
            r13 = r9
            r27 = r14
            r14 = r11
            r42 = r15
            r15 = r16
            r16 = r27
            int r12 = r12.a(r13, r14, r15, r16, r17)
            r6.put(r9, r12)
            java.lang.String r9 = r8.getString(r5)
            r3.put(r9, r11)
            r11 = r38
            r12 = r4
            r13 = r2
            r14 = r0
            r15 = r28
            r16 = r29
            r17 = r37
            h(r11, r12, r13, r14, r15, r16, r17)
            goto L_0x052a
        L_0x0508:
            r42 = r15
            java.lang.String r12 = "stacks"
            boolean r12 = r11.equals(r12)
            if (r12 == 0) goto L_0x052a
            java.lang.String r15 = r8.getString(r7)
            h.d r14 = r1.f10994b
            r17 = 1
            r12 = r41
            r13 = r9
            r16 = r14
            r14 = r11
            int r11 = r12.a(r13, r14, r15, r16, r17)
            r12 = r24
            r12.put(r9, r11)
            goto L_0x0537
        L_0x052a:
            r12 = r24
            goto L_0x0537
        L_0x052d:
            r39 = r3
            r40 = r9
            r12 = r24
            r42 = r27
            r3 = r32
        L_0x0537:
            java.lang.String r9 = r8.getString(r7)
            r11 = r35
            boolean r9 = r9.contains(r11)
            if (r9 == 0) goto L_0x05ec
            r9 = r31
            org.json.JSONArray r13 = r8.getJSONArray(r9)
            int r13 = r13.length()
            if (r13 <= 0) goto L_0x058f
            java.lang.String r13 = r8.optString(r10)
            boolean r13 = b.c.o(r13)
            if (r13 != 0) goto L_0x058f
            java.lang.String r13 = r8.optString(r10)
            java.lang.String r14 = "Id"
            r15 = r29
            r15.put(r14, r13)
            java.lang.String r13 = "TransactionType"
            java.lang.String r14 = "NO_CHOICE"
            r15.put(r13, r14)
            r13 = r38
            r13.put(r15)
            org.json.JSONObject r14 = new org.json.JSONObject
            r14.<init>()
            r16 = r0
            java.lang.String r0 = r8.optString(r10)
            r17 = r4
            java.lang.String r4 = "Id"
            r14.put(r4, r0)
            java.lang.String r0 = "TransactionType"
            java.lang.String r4 = "NO_CHOICE"
            r14.put(r0, r4)
            r4 = r37
            r4.put(r14)
            goto L_0x0599
        L_0x058f:
            r16 = r0
            r17 = r4
            r15 = r29
            r4 = r37
            r13 = r38
        L_0x0599:
            r14 = r40
            boolean r0 = r8.getBoolean(r14)
            if (r0 == 0) goto L_0x05e9
            java.lang.String r0 = "ShowInPopup"
            boolean r0 = r8.getBoolean(r0)
            if (r0 == 0) goto L_0x05e9
            boolean r0 = r1.f11000h
            boolean r0 = e.f.j(r8, r0)
            if (r0 == 0) goto L_0x05e9
            java.lang.String r0 = r8.optString(r10)
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x05e9
            java.lang.String r0 = r8.optString(r10)
            r40 = r14
            java.lang.String r14 = "Id"
            r15.put(r14, r0)
            java.lang.String r0 = "TransactionType"
            java.lang.String r14 = "NO_CHOICE"
            r15.put(r0, r14)
            r13.put(r15)
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r8 = r8.optString(r10)
            java.lang.String r10 = "Id"
            r0.put(r10, r8)
            java.lang.String r8 = "TransactionType"
            java.lang.String r10 = "NO_CHOICE"
            r0.put(r8, r10)
            r4.put(r0)
            goto L_0x05f6
        L_0x05e9:
            r40 = r14
            goto L_0x05f6
        L_0x05ec:
            r16 = r0
            r17 = r4
            r9 = r31
            r4 = r37
            r13 = r38
        L_0x05f6:
            int r0 = r28 + 1
            r10 = r3
            r24 = r4
            r14 = r6
            r6 = r9
            r29 = r12
            r15 = r13
            r4 = r17
            r8 = r30
            r28 = r34
            r17 = r36
            r3 = r39
            r9 = r40
            r27 = r42
            r12 = r0
            r0 = r16
            r16 = r33
            goto L_0x02da
        L_0x0615:
            r39 = r3
            r40 = r9
            r3 = r10
            r13 = r15
            r33 = r16
            r36 = r17
            r4 = r24
            r42 = r27
            r34 = r28
            r12 = r29
            r9 = r6
            r6 = r14
            java.lang.String r0 = "purposes"
            r10 = r34
            r8 = r39
            r10.put(r0, r8)
            java.lang.String r0 = "purposeLegitimateInterests"
            r8 = r42
            r10.put(r0, r8)
            java.lang.String r0 = "special_feature_opt_ins"
            r10.put(r0, r6)
            java.lang.String r0 = "stacks"
            r10.put(r0, r12)
            android.content.Context r0 = r1.f10993a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r8 = r22
            r6.append(r8)
            r12 = r20
            r6.append(r12)
            java.lang.String r6 = r6.toString()
            r14 = 0
            android.content.SharedPreferences r6 = r0.getSharedPreferences(r6, r14)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r8)
            r15.append(r12)
            java.lang.String r15 = r15.toString()
            android.content.SharedPreferences r15 = r0.getSharedPreferences(r15, r14)
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r14 = r16.toString()
            r38 = r13
            java.lang.String r13 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r13 = r15.getString(r13, r14)
            r14 = 0
            boolean r13 = e.x.v(r13, r14)
            if (r13 == 0) goto L_0x0694
            java.lang.String r13 = "OT_ACTIVE_PROFILE_ID"
            r15 = r21
            java.lang.String r13 = r6.getString(r13, r15)
            h.f r14 = new h.f
            r14.<init>(r0, r6, r13)
            r0 = 1
            goto L_0x0698
        L_0x0694:
            r15 = r21
            r0 = 0
            r14 = 0
        L_0x0698:
            if (r0 == 0) goto L_0x069b
            r6 = r14
        L_0x069b:
            r13 = r19
            r14 = 0
            boolean r0 = r6.getBoolean(r13, r14)
            if (r0 == 0) goto L_0x06bb
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r6 = r10.toString()
            java.lang.String r10 = "OTT_IAB_CONSENTABLE_PURPOSES"
            android.content.SharedPreferences$Editor r0 = r0.putString(r10, r6)
            r0.apply()
        L_0x06bb:
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r2 = r2.toString()
            r6 = r26
            android.content.SharedPreferences$Editor r0 = r0.putString(r6, r2)
            r0.apply()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r2 = "new Purpose - Group map : "
            r0.append(r2)
            h.d r2 = r1.f10994b
            android.content.SharedPreferences r2 = r2.a()
            r10 = 0
            java.lang.String r2 = r2.getString(r6, r10)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ContentValues"
            r10 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r2, r0)
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = "OT_IAB_PURPOSE_TYPES"
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)
            r0.apply()
            h.d r0 = r1.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r2 = r4.toString()
            java.lang.String r3 = "OT_CL_DEFAULT_TRANSACTION_VALUES"
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)
            r0.apply()
            goto L_0x073c
        L_0x0723:
            r25 = r3
            goto L_0x072a
        L_0x0726:
            r25 = r3
            r23 = r4
        L_0x072a:
            r40 = r9
            r33 = r12
            r36 = r13
            r38 = r15
            r13 = r19
            r12 = r20
            r15 = r21
            r8 = r22
            r9 = r6
            r6 = r10
        L_0x073c:
            e.z r0 = new e.z
            android.content.Context r2 = r1.f10993a
            r0.<init>(r2)
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            r3 = r44
            r4 = r25
            org.json.JSONObject r10 = r3.getJSONObject(r4)
            r14 = r23
            org.json.JSONObject r10 = r10.getJSONObject(r14)
            r20 = r12
            r12 = r36
            boolean r10 = r10.has(r12)
            if (r10 == 0) goto L_0x08ba
            org.json.JSONObject r10 = r3.getJSONObject(r4)
            org.json.JSONObject r10 = r10.getJSONObject(r14)
            org.json.JSONArray r10 = r10.getJSONArray(r12)
            int r16 = r10.length()
            if (r16 <= 0) goto L_0x08ba
            r22 = r8
            android.content.SharedPreferences r8 = r0.f11037a
            r19 = r13
            java.lang.String r13 = "OTT_INTERNAL_SDK_GROUP_MAP"
            r26 = r6
            r6 = 0
            java.lang.String r8 = r8.getString(r13, r6)
            boolean r6 = b.c.o(r8)
            if (r6 != 0) goto L_0x078d
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>(r8)
            goto L_0x0792
        L_0x078d:
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
        L_0x0792:
            android.content.SharedPreferences r8 = r0.f11037a
            java.lang.String r13 = "OT_INTERNAL_SDK_STATUS_MAP"
            java.lang.String r8 = r8.getString(r13, r15)
            boolean r13 = b.c.o(r8)
            if (r13 != 0) goto L_0x07a6
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>(r8)
            goto L_0x07ab
        L_0x07a6:
            org.json.JSONObject r13 = new org.json.JSONObject
            r13.<init>()
        L_0x07ab:
            r21 = r15
            r8 = 0
        L_0x07ae:
            int r15 = r10.length()
            if (r8 >= r15) goto L_0x089e
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            org.json.JSONObject r1 = r10.getJSONObject(r8)
            r36 = r12
            java.lang.String r12 = "ShowSDKListLink"
            boolean r1 = r1.has(r12)
            if (r1 == 0) goto L_0x07d3
            org.json.JSONObject r1 = r10.getJSONObject(r8)
            java.lang.String r12 = "ShowSDKListLink"
            boolean r1 = r1.getBoolean(r12)
            if (r1 == 0) goto L_0x088a
        L_0x07d3:
            org.json.JSONObject r1 = r10.getJSONObject(r8)
            org.json.JSONArray r1 = r1.getJSONArray(r9)
            int r1 = r1.length()
            if (r1 <= 0) goto L_0x088a
            r1 = 0
        L_0x07e2:
            org.json.JSONObject r12 = r10.getJSONObject(r8)
            org.json.JSONArray r12 = r12.getJSONArray(r9)
            int r12 = r12.length()
            if (r1 >= r12) goto L_0x0856
            org.json.JSONObject r12 = r10.getJSONObject(r8)
            org.json.JSONArray r12 = r12.getJSONArray(r9)
            org.json.JSONObject r12 = r12.getJSONObject(r1)
            r31 = r9
            java.lang.String r9 = "SdkId"
            java.lang.String r9 = r12.optString(r9)
            r15.add(r9)
            org.json.JSONObject r12 = r10.getJSONObject(r8)
            java.lang.String r12 = r12.optString(r7)
            boolean r12 = r12.contains(r11)
            if (r12 == 0) goto L_0x081c
            r12 = 2
            r35 = r11
            r12 = r33
            r11 = 2
            goto L_0x083f
        L_0x081c:
            r35 = r11
            r12 = 1
            int r11 = r0.a(r9, r12)
            r12 = -1
            if (r12 == r11) goto L_0x082d
            r12 = 2
            if (r12 != r11) goto L_0x082a
            goto L_0x082d
        L_0x082a:
            r12 = r33
            goto L_0x083f
        L_0x082d:
            org.json.JSONObject r11 = r10.getJSONObject(r8)
            java.lang.String r11 = r11.optString(r7)
            r12 = r33
            boolean r11 = r11.equals(r12)
            r16 = 1
            r11 = r11 ^ 1
        L_0x083f:
            r13.put(r9, r11)
            org.json.JSONObject r9 = r10.getJSONObject(r8)
            java.lang.String r9 = r9.optString(r5)
            r6.put(r9, r15)
            int r1 = r1 + 1
            r33 = r12
            r9 = r31
            r11 = r35
            goto L_0x07e2
        L_0x0856:
            r31 = r9
            r35 = r11
            r12 = r33
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r9 = "Saving SDK Status map = "
            r1.append(r9)
            r1.append(r13)
            java.lang.String r1 = r1.toString()
            java.lang.String r9 = "SdkListHelper"
            r11 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r9, r1)
            android.content.SharedPreferences r1 = r0.f11037a
            android.content.SharedPreferences$Editor r1 = r1.edit()
            java.lang.String r9 = r13.toString()
            java.lang.String r11 = "OT_INTERNAL_SDK_STATUS_MAP"
            android.content.SharedPreferences$Editor r1 = r1.putString(r11, r9)
            r1.apply()
            r2.put(r6)
            goto L_0x0890
        L_0x088a:
            r31 = r9
            r35 = r11
            r12 = r33
        L_0x0890:
            int r8 = r8 + 1
            r1 = r43
            r33 = r12
            r9 = r31
            r11 = r35
            r12 = r36
            goto L_0x07ae
        L_0x089e:
            r31 = r9
            r35 = r11
            r36 = r12
            r12 = r33
            android.content.SharedPreferences r0 = r0.f11037a
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r6.toString()
            java.lang.String r2 = "OTT_INTERNAL_SDK_GROUP_MAP"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            r0.apply()
            goto L_0x08ca
        L_0x08ba:
            r26 = r6
            r22 = r8
            r31 = r9
            r35 = r11
            r36 = r12
            r19 = r13
            r21 = r15
            r12 = r33
        L_0x08ca:
            org.json.JSONObject r0 = r3.getJSONObject(r4)
            org.json.JSONObject r0 = r0.getJSONObject(r14)
            r1 = r36
            boolean r0 = r0.has(r1)
            java.lang.String r2 = "OTData"
            if (r0 == 0) goto L_0x0c89
            org.json.JSONObject r0 = r3.getJSONObject(r4)
            org.json.JSONObject r0 = r0.getJSONObject(r14)
            org.json.JSONArray r0 = r0.getJSONArray(r1)
            int r6 = r0.length()
            if (r6 <= 0) goto L_0x0c89
            r6 = r43
            h.d r8 = r6.f10994b
            android.content.SharedPreferences r8 = r8.a()
            java.lang.String r9 = "OTT_CONSENT_STATUS"
            r10 = 0
            java.lang.String r8 = r8.getString(r9, r10)
            h.d r9 = r6.f10994b
            android.content.SharedPreferences r9 = r9.a()
            java.lang.String r11 = "OTT_PARENT_GROUPS"
            java.lang.String r9 = r9.getString(r11, r10)
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>(r9)
            java.util.Iterator r9 = r10.keys()
            org.json.JSONArray r10 = new org.json.JSONArray
            r10.<init>()
        L_0x0917:
            boolean r11 = r9.hasNext()
            if (r11 == 0) goto L_0x0925
            java.lang.Object r11 = r9.next()
            r10.put(r11)
            goto L_0x0917
        L_0x0925:
            h.d r9 = r6.f10994b
            android.content.SharedPreferences r9 = r9.a()
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.String r11 = r10.toString()
            java.lang.String r13 = "OTT_CONSENTABLE_PARENT_GROUPS"
            android.content.SharedPreferences$Editor r9 = r9.putString(r13, r11)
            r9.apply()
            boolean r9 = b.c.o(r8)
            if (r9 != 0) goto L_0x0948
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>(r8)
            goto L_0x094d
        L_0x0948:
            org.json.JSONObject r9 = new org.json.JSONObject
            r9.<init>()
        L_0x094d:
            r8 = 0
        L_0x094e:
            int r11 = r0.length()
            if (r8 >= r11) goto L_0x0a2f
            org.json.JSONObject r11 = r0.getJSONObject(r8)
            java.lang.String r13 = r11.optString(r5)
            boolean r13 = r9.has(r13)
            if (r13 != 0) goto L_0x0991
            r13 = r40
            boolean r15 = r11.getBoolean(r13)
            if (r15 != 0) goto L_0x098a
            java.lang.String r15 = r11.getString(r7)
            r36 = r1
            r1 = r35
            boolean r15 = r15.contains(r1)
            if (r15 != 0) goto L_0x0987
            r15 = r31
            org.json.JSONArray r16 = r11.getJSONArray(r15)
            int r16 = r16.length()
            if (r16 <= 0) goto L_0x0999
            r16 = 1
            goto L_0x099b
        L_0x0987:
            r15 = r31
            goto L_0x0999
        L_0x098a:
            r36 = r1
            r15 = r31
            r1 = r35
            goto L_0x0999
        L_0x0991:
            r36 = r1
            r15 = r31
            r1 = r35
            r13 = r40
        L_0x0999:
            r16 = 0
        L_0x099b:
            r35 = r1
            if (r16 != 0) goto L_0x09d3
            boolean r1 = r6.f11000h
            boolean r1 = e.f.j(r11, r1)
            if (r1 != 0) goto L_0x09a8
            goto L_0x09cd
        L_0x09a8:
            java.lang.String r1 = r11.optString(r5)
            boolean r1 = r9.has(r1)
            if (r1 != 0) goto L_0x09cd
            r1 = 0
            boolean r16 = r11.optBoolean(r13, r1)
            if (r16 == 0) goto L_0x09cd
            r40 = r13
            java.lang.String r13 = "ShowInPopup"
            boolean r13 = r11.optBoolean(r13, r1)
            if (r13 == 0) goto L_0x09cf
            java.lang.String r13 = "HasConsentOptOut"
            boolean r13 = r11.optBoolean(r13, r1)
            if (r13 == 0) goto L_0x09cf
            r1 = 1
            goto L_0x09d0
        L_0x09cd:
            r40 = r13
        L_0x09cf:
            r1 = 0
        L_0x09d0:
            if (r1 == 0) goto L_0x09e6
            goto L_0x09d5
        L_0x09d3:
            r40 = r13
        L_0x09d5:
            java.lang.String r1 = r11.optString(r5)
            java.lang.String r11 = r11.getString(r7)
            boolean r11 = r11.equals(r12)
            r13 = 1
            r11 = r11 ^ r13
            r9.put(r1, r11)
        L_0x09e6:
            r1 = 0
        L_0x09e7:
            int r11 = r10.length()
            if (r1 >= r11) goto L_0x0a27
            java.lang.String r11 = r10.getString(r1)
            org.json.JSONObject r13 = r0.getJSONObject(r8)
            java.lang.String r13 = r13.optString(r5)
            boolean r11 = r11.equals(r13)
            if (r11 == 0) goto L_0x0a24
            org.json.JSONObject r11 = r0.getJSONObject(r8)
            java.lang.String r11 = r11.optString(r5)
            boolean r11 = r9.has(r11)
            if (r11 != 0) goto L_0x0a24
            org.json.JSONObject r11 = r0.getJSONObject(r8)
            java.lang.String r13 = r10.getString(r1)
            java.lang.String r11 = r11.getString(r7)
            boolean r11 = r11.equals(r12)
            r16 = 1
            r11 = r11 ^ 1
            r9.put(r13, r11)
        L_0x0a24:
            int r1 = r1 + 1
            goto L_0x09e7
        L_0x0a27:
            int r8 = r8 + 1
            r31 = r15
            r1 = r36
            goto L_0x094e
        L_0x0a2f:
            r36 = r1
            h.e r1 = r6.f10995c
            org.json.JSONObject r1 = r1.l()
            f.d r5 = new f.d
            android.content.Context r7 = r6.f10993a
            r5.<init>(r7)
            boolean r5 = r5.c(r1)
            if (r5 == 0) goto L_0x0a50
            e.f r5 = r6.f11001i
            boolean r1 = r5.h(r1)
            if (r1 == 0) goto L_0x0a50
            r1 = 1
            r6.j(r0, r1, r9)
        L_0x0a50:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "valid groups : "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            r1 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            h.e r0 = r6.f10995c
            boolean r1 = r43.v(r44)
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r5 = "OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED"
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r5, r1)
            r0.apply()
            h.e r0 = r6.f10995c
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            java.lang.String r1 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            r5 = 0
            java.lang.String r0 = r0.getString(r1, r5)
            r1 = 0
            boolean r0 = b.c.l(r0, r1)
            if (r0 == 0) goto L_0x0c43
            h.d r0 = r6.f10994b
            android.content.SharedPreferences r0 = r0.a()
            r1 = r26
            java.lang.String r0 = r0.getString(r1, r5)
            boolean r1 = b.c.o(r0)
            if (r1 != 0) goto L_0x0aac
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            goto L_0x0ab1
        L_0x0aac:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L_0x0ab1:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            java.lang.String r7 = "profile"
            boolean r7 = r3.has(r7)
            if (r7 == 0) goto L_0x0b67
            java.lang.String r7 = "profile"
            org.json.JSONObject r7 = r3.getJSONObject(r7)
            java.lang.String r8 = "sync"
            boolean r8 = r7.has(r8)
            if (r8 == 0) goto L_0x0b67
            java.lang.String r8 = "sync"
            org.json.JSONObject r7 = r7.getJSONObject(r8)
            java.lang.String r8 = "allPurposesUpdatedAfterSync"
            boolean r8 = r7.has(r8)
            if (r8 == 0) goto L_0x0b23
            java.lang.String r8 = "allPurposesUpdatedAfterSync"
            java.lang.String r8 = r7.getString(r8)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Storing allPurposesUpdatedAfterSync = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r11 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r2, r10)
            h.d r10 = r6.f10994b
            android.content.SharedPreferences r10 = r10.a()
            android.content.SharedPreferences$Editor r10 = r10.edit()
            java.lang.String r11 = "OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC"
            android.content.SharedPreferences$Editor r10 = r10.putString(r11, r8)
            r10.apply()
            b.c r10 = new b.c
            r10.<init>()
            r11 = 0
            boolean r8 = e.x.v(r8, r11)
            if (r8 == 0) goto L_0x0b23
            android.content.Context r8 = r6.f10993a
            int r8 = r10.a(r8)
            r11 = 1
            if (r8 >= r11) goto L_0x0b23
            android.content.Context r8 = r6.f10993a
            r11 = 2
            r10.g(r8, r11)
        L_0x0b23:
            java.lang.String r8 = "eTag"
            boolean r8 = r7.has(r8)
            if (r8 == 0) goto L_0x0b59
            java.lang.String r8 = "eTag"
            java.lang.String r8 = r7.getString(r8)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Storing ETag = "
            r10.append(r11)
            r10.append(r8)
            java.lang.String r10 = r10.toString()
            r11 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r11, r2, r10)
            h.d r10 = r6.f10994b
            android.content.SharedPreferences r10 = r10.a()
            android.content.SharedPreferences$Editor r10 = r10.edit()
            java.lang.String r11 = "OT_ProfileSyncETag"
            android.content.SharedPreferences$Editor r8 = r10.putString(r11, r8)
            r8.apply()
        L_0x0b59:
            java.lang.String r8 = "preferences"
            boolean r8 = r7.has(r8)
            if (r8 == 0) goto L_0x0b67
            java.lang.String r0 = "preferences"
            org.json.JSONArray r0 = r7.getJSONArray(r0)
        L_0x0b67:
            boolean r7 = b.a.c(r0)
            if (r7 != 0) goto L_0x0b90
            h.d r7 = r6.f10994b
            android.content.SharedPreferences r7 = r7.a()
            java.lang.String r8 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r10 = "0"
            java.lang.String r7 = r7.getString(r8, r10)
            boolean r8 = b.c.o(r7)
            if (r8 == 0) goto L_0x0b84
            r7 = 0
            goto L_0x0b88
        L_0x0b84:
            long r7 = java.lang.Long.parseLong(r7)
        L_0x0b88:
            r10 = 0
            int r12 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r12 != 0) goto L_0x0b90
            r7 = 1
            goto L_0x0b91
        L_0x0b90:
            r7 = 0
        L_0x0b91:
            r8 = 0
        L_0x0b92:
            int r10 = r0.length()
            if (r8 >= r10) goto L_0x0bd6
            org.json.JSONObject r10 = r0.getJSONObject(r8)
            java.lang.String r11 = "id"
            java.lang.String r11 = r10.getString(r11)
            java.lang.String r12 = "status"
            java.lang.String r12 = r10.getString(r12)
            java.lang.String r13 = "updatedAfterSync"
            java.lang.String r10 = r10.getString(r13)
            r13 = 0
            boolean r10 = b.c.l(r10, r13)
            if (r10 == 0) goto L_0x0bd3
            java.util.Locale r10 = java.util.Locale.ENGLISH
            java.lang.String r13 = r11.toUpperCase(r10)
            boolean r13 = r1.has(r13)
            if (r13 == 0) goto L_0x0bd3
            java.lang.String r10 = r11.toUpperCase(r10)
            java.lang.String r10 = r1.getString(r10)
            boolean r13 = r9.has(r10)
            if (r13 == 0) goto L_0x0bd3
            boolean r7 = w(r9, r11, r12, r10, r7)
        L_0x0bd3:
            int r8 = r8 + 1
            goto L_0x0b92
        L_0x0bd6:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            java.lang.String r1 = "profile"
            boolean r1 = r3.has(r1)
            if (r1 == 0) goto L_0x0c05
            java.lang.String r1 = "profile"
            org.json.JSONObject r1 = r3.getJSONObject(r1)
            java.lang.String r8 = "sync"
            boolean r8 = r1.has(r8)
            if (r8 == 0) goto L_0x0c05
            java.lang.String r8 = "sync"
            org.json.JSONObject r1 = r1.getJSONObject(r8)
            java.lang.String r8 = "parentToggleState"
            boolean r8 = r1.has(r8)
            if (r8 == 0) goto L_0x0c05
            java.lang.String r0 = "parentToggleState"
            org.json.JSONObject r0 = r1.getJSONObject(r0)
        L_0x0c05:
            org.json.JSONArray r1 = r0.names()
            if (r1 == 0) goto L_0x0c21
            r8 = 0
        L_0x0c0c:
            int r10 = r1.length()
            if (r8 >= r10) goto L_0x0c21
            java.lang.String r10 = r1.getString(r8)
            java.lang.String r11 = r0.getString(r10)
            boolean r7 = x(r9, r10, r11, r7)
            int r8 = r8 + 1
            goto L_0x0c0c
        L_0x0c21:
            r6.p(r7)
            r43.I(r44)     // Catch:{ Exception -> 0x0c28 }
            goto L_0x0c43
        L_0x0c28:
            r0 = move-exception
            r1 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = "UCP profile sync, error message = "
            r0.append(r7)
            java.lang.String r1 = r1.getMessage()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0c43:
            h.e r0 = r6.f10995c     // Catch:{ Exception -> 0x0c57 }
            int r0 = r0.s()     // Catch:{ Exception -> 0x0c57 }
            r1 = 3
            if (r0 >= r1) goto L_0x0c71
            e.v r0 = new e.v     // Catch:{ Exception -> 0x0c57 }
            android.content.Context r1 = r6.f10993a     // Catch:{ Exception -> 0x0c57 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0c57 }
            r0.b(r9)     // Catch:{ Exception -> 0x0c57 }
            goto L_0x0c71
        L_0x0c57:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r7 = "Migration Handler exception, error message = "
            r1.append(r7)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0c71:
            h.d r0 = r6.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r9.toString()
            java.lang.String r7 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r0 = r0.putString(r7, r1)
            r0.apply()
            goto L_0x0c8e
        L_0x0c89:
            r5 = 0
            r6 = r43
            r36 = r1
        L_0x0c8e:
            org.json.JSONObject r0 = r3.getJSONObject(r4)
            org.json.JSONObject r0 = r0.getJSONObject(r14)
            java.lang.String r1 = "IsConsentLoggingEnabled"
            boolean r0 = r0.optBoolean(r1)
            if (r0 != 0) goto L_0x0cbc
            r0 = 5
            java.lang.String r1 = "Consent Logging not enabled"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r2, r1)
            h.e r0 = r6.f10995c
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "OT_CONSENT_LOG_ENABLED"
            r2 = 0
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r2)
            r0.apply()
            goto L_0x0db3
        L_0x0cbc:
            h.e r0 = r6.f10995c
            h.d r0 = r0.f11542a
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "OT_CONSENT_LOG_ENABLED"
            r7 = 1
            android.content.SharedPreferences$Editor r0 = r0.putBoolean(r1, r7)
            r0.apply()
            h.d r0 = r6.f10994b     // Catch:{ Exception -> 0x0d99 }
            android.content.SharedPreferences r0 = r0.a()     // Catch:{ Exception -> 0x0d99 }
            r1 = r19
            r8 = 0
            boolean r0 = r0.getBoolean(r1, r8)     // Catch:{ Exception -> 0x0d99 }
            r1 = r18
            if (r1 == r0) goto L_0x0d8a
            android.content.Context r0 = r6.f10993a     // Catch:{ Exception -> 0x0d99 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0d99 }
            r1.<init>()     // Catch:{ Exception -> 0x0d99 }
            r8 = r22
            r1.append(r8)     // Catch:{ Exception -> 0x0d99 }
            r9 = r20
            r1.append(r9)     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0d99 }
            r10 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r10)     // Catch:{ Exception -> 0x0d99 }
            h.d r11 = new h.d     // Catch:{ Exception -> 0x0d99 }
            r11.<init>(r0, r9, r10)     // Catch:{ Exception -> 0x0d99 }
            android.content.SharedPreferences r10 = r11.a()     // Catch:{ Exception -> 0x0d99 }
            java.lang.Boolean r11 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r12 = r11.toString()     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r13 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r10 = r10.getString(r13, r12)     // Catch:{ Exception -> 0x0d99 }
            r12 = 0
            boolean r10 = e.x.v(r10, r12)     // Catch:{ Exception -> 0x0d99 }
            if (r10 == 0) goto L_0x0d28
            java.lang.String r10 = "OT_ACTIVE_PROFILE_ID"
            r12 = r21
            java.lang.String r10 = r1.getString(r10, r12)     // Catch:{ Exception -> 0x0d99 }
            h.f r13 = new h.f     // Catch:{ Exception -> 0x0d99 }
            r13.<init>(r0, r1, r10)     // Catch:{ Exception -> 0x0d99 }
            r0 = 1
            goto L_0x0d2c
        L_0x0d28:
            r12 = r21
            r13 = r5
            r0 = 0
        L_0x0d2c:
            if (r0 == 0) goto L_0x0d2f
            r1 = r13
        L_0x0d2f:
            android.content.SharedPreferences$Editor r0 = r1.edit()     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r1 = "consentPayload"
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r12)     // Catch:{ Exception -> 0x0d99 }
            r0.apply()     // Catch:{ Exception -> 0x0d99 }
            android.content.Context r0 = r6.f10993a     // Catch:{ Exception -> 0x0d99 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0d99 }
            r1.<init>()     // Catch:{ Exception -> 0x0d99 }
            r1.append(r8)     // Catch:{ Exception -> 0x0d99 }
            r1.append(r9)     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0d99 }
            r8 = 0
            android.content.SharedPreferences r1 = r0.getSharedPreferences(r1, r8)     // Catch:{ Exception -> 0x0d99 }
            h.d r10 = new h.d     // Catch:{ Exception -> 0x0d99 }
            r10.<init>(r0, r9, r8)     // Catch:{ Exception -> 0x0d99 }
            android.content.SharedPreferences r9 = r10.a()     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r10 = r11.toString()     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r11 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r9 = r9.getString(r11, r10)     // Catch:{ Exception -> 0x0d99 }
            boolean r9 = e.x.v(r9, r8)     // Catch:{ Exception -> 0x0d99 }
            if (r9 == 0) goto L_0x0d78
            java.lang.String r5 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r5 = r1.getString(r5, r12)     // Catch:{ Exception -> 0x0d99 }
            h.f r8 = new h.f     // Catch:{ Exception -> 0x0d99 }
            r8.<init>(r0, r1, r5)     // Catch:{ Exception -> 0x0d99 }
            r5 = 1
            goto L_0x0d7a
        L_0x0d78:
            r8 = r5
            r5 = 0
        L_0x0d7a:
            if (r5 == 0) goto L_0x0d7d
            r1 = r8
        L_0x0d7d:
            android.content.SharedPreferences$Editor r0 = r1.edit()     // Catch:{ Exception -> 0x0d99 }
            java.lang.String r1 = "OT_CL_DEFAULT_PAYLOAD"
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r12)     // Catch:{ Exception -> 0x0d99 }
            r0.apply()     // Catch:{ Exception -> 0x0d99 }
        L_0x0d8a:
            e.e r0 = new e.e     // Catch:{ Exception -> 0x0d99 }
            h.d r1 = r6.f10994b     // Catch:{ Exception -> 0x0d99 }
            r0.<init>(r1)     // Catch:{ Exception -> 0x0d99 }
            android.content.Context r1 = r6.f10993a     // Catch:{ Exception -> 0x0d99 }
            r5 = r38
            r0.c(r3, r5, r1)     // Catch:{ Exception -> 0x0d99 }
            goto L_0x0db3
        L_0x0d99:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r5 = "could not parse consent logging data. Error message = "
            r1.append(r5)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r1 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
        L_0x0db3:
            boolean r0 = r6.f11000h
            org.json.JSONObject r1 = r3.getJSONObject(r4)     // Catch:{ JSONException -> 0x0dd3 }
            boolean r1 = r1.has(r14)     // Catch:{ JSONException -> 0x0dd3 }
            if (r1 == 0) goto L_0x0def
            org.json.JSONObject r1 = r3.getJSONObject(r4)     // Catch:{ JSONException -> 0x0dd3 }
            org.json.JSONObject r1 = r1.getJSONObject(r14)     // Catch:{ JSONException -> 0x0dd3 }
            r2 = r36
            boolean r1 = r1.has(r2)     // Catch:{ JSONException -> 0x0dd3 }
            if (r1 == 0) goto L_0x0def
            e.e.d(r3, r0)     // Catch:{ JSONException -> 0x0dd3 }
            goto L_0x0def
        L_0x0dd3:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "error while formatting groups with err = "
            r1.append(r2)
            java.lang.String r0 = r0.getMessage()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "AppDataParser"
            r2 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r1, r0)
        L_0x0def:
            h.d r0 = r6.f10994b
            android.content.SharedPreferences r0 = r0.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = r44.toString()
            java.lang.String r2 = "OTT_FORMATTED_DATA_TO_RETURN"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r1)
            r0.apply()
            r5 = r45
            goto L_0x0e0c
        L_0x0e09:
            r6 = r1
            r8 = 0
            r5 = 0
        L_0x0e0c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: e.d.y(org.json.JSONObject, boolean):boolean");
    }

    @VisibleForTesting
    public boolean z(boolean z10, boolean z11, boolean z12) {
        SharedPreferences.Editor editor;
        if (z12) {
            if (z10 && !z11) {
                c();
                z10 = false;
            }
            this.f10994b.a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", true).apply();
            editor = this.f10994b.a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", false);
        } else {
            if (z10 && z11) {
                c();
                z10 = false;
            }
            this.f10994b.a().edit().putBoolean("IS_IAB2_V0_TEMPLATE", true).apply();
            editor = this.f10994b.a().edit().putBoolean("IS_IAB2_V2_TEMPLATE", false);
        }
        editor.apply();
        return z10;
    }
}
