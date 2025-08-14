package e;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.a;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import h.b;
import h.d;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r.r;

public class e {

    /* renamed from: a  reason: collision with root package name */
    public d f11002a;

    public e(@NonNull d dVar) {
        this.f11002a = dVar;
    }

    public static void a(@NonNull JSONArray jSONArray, @NonNull JSONObject jSONObject, int i10, boolean z10) {
        if ((jSONObject.getBoolean("IsIabPurpose") && jSONObject.getBoolean("ShowInPopup") && f.j(jSONObject, z10)) || jSONObject.getJSONArray("FirstPartyCookies").length() > 0) {
            if (jSONArray.getJSONObject(i10).has("SubGroups")) {
                jSONArray.getJSONObject(i10).getJSONArray("SubGroups").put(jSONObject);
                return;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(jSONObject);
            jSONArray.getJSONObject(i10).put("SubGroups", jSONArray2);
        }
    }

    public static void d(@NonNull JSONObject jSONObject, boolean z10) {
        JSONArray jSONArray = jSONObject.getJSONObject("culture").getJSONObject("DomainData").getJSONArray("Groups");
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            if (!jSONArray.getJSONObject(i10).getString("Parent").isEmpty()) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                String string = jSONArray.getJSONObject(i10).getString("Parent");
                for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                    try {
                        if (string.equals(jSONArray.getJSONObject(i11).optString("CustomGroupId"))) {
                            a(jSONArray, jSONObject2, i11, z10);
                        }
                    } catch (JSONException e10) {
                        OTLogger.a(6, "AppDataParser", "error while moving subgroups with err = " + e10.getMessage());
                    }
                }
            }
        }
    }

    public void b(@NonNull JSONObject jSONObject, @NonNull Context context, h.e eVar) {
        JSONObject jSONObject2;
        int i10;
        boolean z10;
        JSONObject jSONObject3 = jSONObject;
        Context context2 = context;
        h.e eVar2 = eVar;
        if (!jSONObject3.has("MobileData")) {
            return;
        }
        if (a.d(jSONObject3.getJSONObject("MobileData"))) {
            OTLogger.a(3, "OneTrust", "Cannot parse General Vendor data because data is corrupt");
            return;
        }
        JSONObject a10 = new r(context2).a();
        if (a10.has("generalVendors")) {
            JSONObject jSONObject4 = a10.getJSONObject("generalVendors");
            if (jSONObject4.has(OTVendorListMode.GENERAL)) {
                JSONObject jSONObject5 = jSONObject4.getJSONObject(OTVendorListMode.GENERAL);
                boolean optBoolean = jSONObject5.optBoolean("show");
                eVar2.f11543b.f11535a.a().edit().putBoolean("OT_GENERAL_VENDORS_CONFIGURED", optBoolean).apply();
                OTLogger.a(3, "GeneralVendors", "General Vendors configured : " + optBoolean);
                JSONObject optJSONObject = jSONObject4.optJSONObject("vendorDetails");
                if (optBoolean && !a.d(optJSONObject)) {
                    boolean optBoolean2 = jSONObject5.optBoolean("vendorLevelOptOut");
                    eVar2.f11543b.f11535a.a().edit().putBoolean("OT_GENERAL_VENDORS_TOGGLE_CONFIGURED", optBoolean2).apply();
                    OTLogger.a(3, "GeneralVendors", "General Vendors toggle configured : " + optBoolean2);
                    OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(context2);
                    try {
                        JSONArray names = optJSONObject.names();
                        if (!a.c(names)) {
                            JSONObject a11 = eVar2.f11543b.a();
                            for (int i11 = 0; i11 < names.length(); i11++) {
                                String string = names.getString(i11);
                                JSONObject jSONObject6 = optJSONObject.getJSONObject(string);
                                String string2 = jSONObject6.getString("Id");
                                if (!a11.has(string)) {
                                    JSONArray names2 = a11.names();
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= a11.length()) {
                                            jSONObject2 = null;
                                            break;
                                        }
                                        JSONObject jSONObject7 = a11.getJSONObject(names2.getString(i12));
                                        if (!a.d(jSONObject7) && jSONObject7.getString("Id").equalsIgnoreCase(string2)) {
                                            jSONObject2 = jSONObject7;
                                            break;
                                        }
                                        i12++;
                                    }
                                } else {
                                    jSONObject2 = a11.getJSONObject(string);
                                }
                                if (jSONObject2 == null) {
                                    i10 = m.a(jSONObject6, optBoolean2, -1, eVar2, oTPublishersHeadlessSDK);
                                } else if (eVar2.e(jSONObject2)) {
                                    i10 = 2;
                                } else {
                                    boolean z11 = true;
                                    if (jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE) == -1) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    if (!z10 || !optBoolean2) {
                                        z11 = false;
                                    }
                                    i10 = m.a(jSONObject6, z11, jSONObject2.optInt(OTVendorUtils.CONSENT_TYPE), eVar2, oTPublishersHeadlessSDK);
                                }
                                jSONObject6.put(OTVendorUtils.CONSENT_TYPE, String.valueOf(i10));
                            }
                            OTLogger.a(4, "GeneralVendors", "General Vendors saved as " + optJSONObject);
                            b bVar = eVar2.f11543b;
                            bVar.f11535a.a().edit().putString("OT_GENERAL_VENDORS", optJSONObject.toString()).apply();
                        }
                    } catch (JSONException e10) {
                        OTLogger.a(6, "GeneralVendors", "error while parsing General Vendor data: " + e10);
                    }
                }
            }
        }
    }

    public void c(@NonNull JSONObject jSONObject, @NonNull JSONArray jSONArray, @NonNull Context context) {
        String str;
        f.a aVar = new f.a();
        f.b bVar = new f.b();
        if (jSONObject.getJSONObject("culture").getJSONObject("CommonData").has("ConsentIntegration")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("culture").getJSONObject("CommonData").getJSONObject("ConsentIntegration");
            new d(context, "OTT_DEFAULT_USER").a().edit().putString("OT_CONSENT_INTEGRATION_DATA", jSONObject2.toString()).apply();
            if (jSONObject2.optString("ConsentApi") != null) {
                d dVar = new d(context, "OTT_DEFAULT_USER");
                String str2 = "";
                String string = dVar.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", str2);
                if (string == null) {
                    string = str2;
                }
                if (!c.o(string)) {
                    String string2 = dVar.a().getString("OTT_DATA_SUBJECT_IDENTIFIER", str2);
                    if (string2 != null) {
                        str2 = string2;
                    }
                } else {
                    SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
                    String string3 = sharedPreferences.getString("OT_GENERIC_PROFILE_IDENTIFIER", (String) null);
                    if (c.o(string3)) {
                        string3 = UUID.randomUUID().toString();
                        sharedPreferences.edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string3).apply();
                    }
                    str2 = string3;
                    dVar.a().edit().putString("OTT_DATA_SUBJECT_IDENTIFIER", str2).apply();
                    dVar.a().edit().putInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1).apply();
                }
                bVar.f11121c = str2;
                bVar.f11120b = jSONArray;
                bVar.f11119a = jSONObject2.optString("RequestInformation");
                aVar.f11117a = jSONObject2.optString("ConsentApi");
                aVar.f11118b = bVar;
                try {
                    new k(context).d(aVar);
                } catch (Exception unused) {
                    str = "could not construct consent logging data";
                }
            } else {
                str = "error while constructing consent payload";
                OTLogger.a(4, "AppDataParser", str);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v15, resolved type: android.content.SharedPreferences} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v16, resolved type: android.content.SharedPreferences} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v18, resolved type: android.content.SharedPreferences} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v8, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r3v4, types: [h.f] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x00dd  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0163  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void e(boolean r9, @androidx.annotation.NonNull android.content.SharedPreferences r10, @androidx.annotation.NonNull org.json.JSONObject r11, @androidx.annotation.NonNull android.content.Context r12, @androidx.annotation.NonNull h.e r13, boolean r14, boolean r15) {
        /*
            r8 = this;
            java.lang.String r0 = "domain"
            boolean r1 = r11.has(r0)
            if (r1 == 0) goto L_0x0279
            org.json.JSONObject r1 = r11.getJSONObject(r0)
            android.content.SharedPreferences$Editor r2 = r10.edit()
            java.lang.String r3 = r1.toString()
            java.lang.String r4 = "OTT_DOMAIN_DATA"
            android.content.SharedPreferences$Editor r2 = r2.putString(r4, r3)
            r2.apply()
            org.json.JSONObject r11 = r11.getJSONObject(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "domain info : "
            r8.g(r9, r0, r11)
            java.lang.String r11 = "SyncGroupId"
            boolean r0 = r1.has(r11)
            if (r0 == 0) goto L_0x005a
            boolean r0 = r1.isNull(r11)
            if (r0 != 0) goto L_0x005a
            java.lang.Object r0 = r1.get(r11)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "Sync groupID : "
            r8.g(r9, r2, r0)
            android.content.SharedPreferences$Editor r0 = r10.edit()
            java.lang.Object r11 = r1.get(r11)
            java.lang.String r11 = r11.toString()
            java.lang.String r2 = "OT_SYNC_GROUP_ID"
            android.content.SharedPreferences$Editor r11 = r0.putString(r2, r11)
            r11.apply()
        L_0x005a:
            java.lang.String r11 = "ScriptType"
            boolean r0 = r1.has(r11)
            if (r0 == 0) goto L_0x0078
            java.lang.String r11 = r1.getString(r11)
            android.content.SharedPreferences$Editor r0 = r10.edit()
            java.lang.String r2 = "OT_SCRIPT_TYPE"
            android.content.SharedPreferences$Editor r0 = r0.putString(r2, r11)
            r0.apply()
            java.lang.String r0 = "SCRIPT_TYPE "
            r8.g(r9, r0, r11)
        L_0x0078:
            e.s r9 = new e.s
            r9.<init>(r12)
            org.json.JSONObject r11 = r13.t()
            java.lang.String r12 = "preferenceCenterData"
            boolean r13 = r11.has(r12)
            r0 = 0
            if (r13 == 0) goto L_0x00ad
            org.json.JSONObject r11 = r11.getJSONObject(r12)
            java.lang.String r12 = "googleVendors"
            boolean r13 = r11.has(r12)
            if (r13 == 0) goto L_0x00ad
            org.json.JSONObject r11 = r11.getJSONObject(r12)
            java.lang.String r12 = "general"
            boolean r13 = r11.has(r12)
            if (r13 == 0) goto L_0x00ad
            org.json.JSONObject r11 = r11.getJSONObject(r12)
            java.lang.String r12 = "show"
            boolean r11 = r11.getBoolean(r12)
            goto L_0x00ae
        L_0x00ad:
            r11 = 0
        L_0x00ae:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "Is google vendors enabled ? = "
            r12.append(r13)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            r13 = 3
            java.lang.String r2 = "AppDataParser"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r2, r12)
            h.d r12 = r8.f11002a
            android.content.SharedPreferences r12 = r12.a()
            android.content.SharedPreferences$Editor r12 = r12.edit()
            java.lang.String r3 = "OT_GOOGLE_VENDORS_ENABLED_STATE"
            android.content.SharedPreferences$Editor r12 = r12.putBoolean(r3, r11)
            r12.apply()
            java.lang.String r12 = "OT_GOOGLE_VENDOR_DATA"
            r3 = 0
            if (r11 == 0) goto L_0x0163
            java.lang.String r11 = "GoogleData"
            boolean r0 = r1.has(r11)
            if (r0 == 0) goto L_0x0104
            java.lang.String r11 = r1.getString(r11)
            boolean r0 = b.c.o(r11)
            if (r0 != 0) goto L_0x0101
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r11)
            java.lang.String r1 = "googleVendorListUrl"
            boolean r4 = r0.has(r1)
            if (r4 == 0) goto L_0x0101
            java.lang.String r0 = r0.getString(r1)
            r3 = r0
        L_0x0101:
            r9.e(r10, r11, r12)
        L_0x0104:
            if (r15 == 0) goto L_0x0279
            boolean r10 = b.c.o(r3)
            if (r10 != 0) goto L_0x0279
            if (r14 == 0) goto L_0x0279
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "IAB template and google vendors enabled, fetching global google vendors from url : "
            r10.append(r11)
            r10.append(r3)
            java.lang.String r10 = r10.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r2, r10)
            java.lang.String r10 = "GoogleVendorHelper"
            java.lang.String r11 = "Google Vendor list Api called "
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r10, r11)
            retrofit2.v$b r10 = new retrofit2.v$b
            r10.<init>()
            java.lang.String r11 = "https://geolocation.1trust.app/"
            retrofit2.v$b r10 = r10.c(r11)
            wo.k r11 = wo.k.f()
            retrofit2.v$b r10 = r10.b(r11)
            okhttp3.OkHttpClient$Builder r11 = new okhttp3.OkHttpClient$Builder
            r11.<init>()
            okhttp3.OkHttpClient r11 = r11.build()
            retrofit2.v$b r10 = r10.g(r11)
            retrofit2.v r10 = r10.e()
            java.lang.Class<g.a> r11 = g.a.class
            java.lang.Object r10 = r10.b(r11)
            g.a r10 = (g.a) r10
            retrofit2.b r10 = r10.a(r3)
            e.r r11 = new e.r
            r11.<init>(r9)
            r10.enqueue(r11)
            goto L_0x0279
        L_0x0163:
            if (r14 == 0) goto L_0x0279
            android.content.Context r10 = r9.f11029a
            android.content.SharedPreferences r10 = android.preference.PreferenceManager.getDefaultSharedPreferences(r10)
            android.content.SharedPreferences$Editor r10 = r10.edit()
            java.lang.String r11 = "IABTCF_AddtlConsent"
            java.lang.String r13 = ""
            android.content.SharedPreferences$Editor r10 = r10.putString(r11, r13)
            r10.apply()
            android.content.Context r10 = r9.f11029a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r14 = "com.onetrust.otpublishers.headless.preference"
            r11.append(r14)
            java.lang.String r15 = "OTT_DEFAULT_USER"
            r11.append(r15)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r10.getSharedPreferences(r11, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r14)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            android.content.SharedPreferences r1 = r10.getSharedPreferences(r1, r0)
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            java.lang.String r4 = r2.toString()
            java.lang.String r5 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r1 = r1.getString(r5, r4)
            boolean r1 = e.x.v(r1, r0)
            java.lang.String r4 = "OT_ACTIVE_PROFILE_ID"
            r6 = 1
            if (r1 == 0) goto L_0x01c6
            java.lang.String r1 = r11.getString(r4, r13)
            h.f r7 = new h.f
            r7.<init>(r10, r11, r1)
            r10 = 1
            goto L_0x01c8
        L_0x01c6:
            r7 = r3
            r10 = 0
        L_0x01c8:
            if (r10 == 0) goto L_0x01cb
            r11 = r7
        L_0x01cb:
            android.content.SharedPreferences$Editor r10 = r11.edit()
            android.content.SharedPreferences$Editor r10 = r10.putString(r12, r13)
            r10.apply()
            android.content.Context r10 = r9.f11029a
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r14)
            r11.append(r15)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r10.getSharedPreferences(r11, r0)
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            r12.append(r14)
            r12.append(r15)
            java.lang.String r12 = r12.toString()
            android.content.SharedPreferences r12 = r10.getSharedPreferences(r12, r0)
            java.lang.String r1 = r2.toString()
            java.lang.String r12 = r12.getString(r5, r1)
            boolean r12 = e.x.v(r12, r0)
            if (r12 == 0) goto L_0x0217
            java.lang.String r12 = r11.getString(r4, r13)
            h.f r1 = new h.f
            r1.<init>(r10, r11, r12)
            r10 = 1
            goto L_0x0219
        L_0x0217:
            r1 = r3
            r10 = 0
        L_0x0219:
            if (r10 == 0) goto L_0x021c
            r11 = r1
        L_0x021c:
            android.content.SharedPreferences$Editor r10 = r11.edit()
            java.lang.String r11 = "OT_GOOGLE_GVL_COMPLETE_OBJECT"
            android.content.SharedPreferences$Editor r10 = r10.putString(r11, r13)
            r10.apply()
            android.content.Context r9 = r9.f11029a
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r14)
            r10.append(r15)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r9.getSharedPreferences(r10, r0)
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r14)
            r11.append(r15)
            java.lang.String r11 = r11.toString()
            android.content.SharedPreferences r11 = r9.getSharedPreferences(r11, r0)
            java.lang.String r12 = r2.toString()
            java.lang.String r11 = r11.getString(r5, r12)
            boolean r11 = e.x.v(r11, r0)
            if (r11 == 0) goto L_0x0269
            java.lang.String r11 = r10.getString(r4, r13)
            h.f r3 = new h.f
            r3.<init>(r9, r10, r11)
            r0 = 1
        L_0x0269:
            if (r0 == 0) goto L_0x026c
            r10 = r3
        L_0x026c:
            android.content.SharedPreferences$Editor r9 = r10.edit()
            java.lang.String r10 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            android.content.SharedPreferences$Editor r9 = r9.putString(r10, r13)
            r9.apply()
        L_0x0279:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.e.e(boolean, android.content.SharedPreferences, org.json.JSONObject, android.content.Context, h.e, boolean, boolean):void");
    }

    public void f(boolean z10, @NonNull SharedPreferences sharedPreferences, @NonNull JSONObject jSONObject, @NonNull f.d dVar) {
        String str;
        if (jSONObject.has("DomainData")) {
            JSONObject jSONObject2 = jSONObject.getJSONObject("DomainData");
            g(z10, "culture data : ", jSONObject2.toString());
            sharedPreferences.edit().putString("OTT_CULTURE_DOMAIN_DATA", jSONObject2.toString()).apply();
            if (jSONObject2.has("LastReconsentDate") && dVar.a() == -1) {
                if (!jSONObject2.isNull("LastReconsentDate")) {
                    str = jSONObject2.get("LastReconsentDate").toString();
                } else {
                    str = "";
                }
                OTLogger.a(4, "ShowBanner", "Initializing the last re-consent date to - " + str);
                if (c.o(str) || jSONObject2.isNull("LastReconsentDate")) {
                    dVar.f11126b.edit().putString("OTT_LAST_RE_CONSENT_DATE", SessionDescription.SUPPORTED_SDP_VERSION).apply();
                } else {
                    dVar.b(str);
                }
            }
            sharedPreferences.edit().putBoolean("IS_IAB2_V2_TEMPLATE_FLAG", c.s(jSONObject2.optString("IabType"))).apply();
        }
    }

    public void g(boolean z10, @NonNull String str, @NonNull String str2) {
        if (z10) {
            OTLogger.a(3, "AppDataParser", str + str2);
        }
    }
}
