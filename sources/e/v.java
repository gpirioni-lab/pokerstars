package e;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import com.urbanairship.util.Attributes;
import h.e;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

public class v {

    /* renamed from: a  reason: collision with root package name */
    public final e f11035a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f11036b;

    public v(@NonNull Context context) {
        this.f11036b = context;
        this.f11035a = new e(context);
    }

    public static void d(@NonNull JSONObject jSONObject, @Nullable String str, boolean z10, @NonNull String str2, @NonNull String str3) {
        if (str != null) {
            int i10 = 0;
            while (i10 < str.length()) {
                int i11 = i10 + 1;
                String str4 = z10 ? str2 : str3;
                jSONObject.put(str4 + i11, Integer.parseInt(str.substring(i10, i11)));
                i10 = i11;
            }
        }
    }

    @VisibleForTesting
    public void a(@Nullable String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                o oVar = new o(this.f11036b);
                oVar.b(1, jSONObject.optString(Attributes.COUNTRY), jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE));
                oVar.b(3, jSONObject.optString(Attributes.COUNTRY), jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE));
                OTLogger.a(2, "OTSDKMigration", "Saving Consent given location from Web SDK, country : " + jSONObject.optString(Attributes.COUNTRY) + "state : " + jSONObject.optString(RemoteConfigConstants.ResponseFieldKey.STATE));
            } catch (Exception e10) {
                OTLogger.a(3, "OTSDKMigration", "Error while migrating consent given location, err : " + e10.getMessage());
            }
        }
    }

    public void b(@NonNull JSONObject jSONObject) {
        this.f11035a.c(1);
        JSONObject jSONObject2 = new JSONObject();
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11036b);
        SharedPreferences sharedPreferences = this.f11036b.getSharedPreferences("com.onetrust.otpublisherssdk.Internal.preference", 0);
        String string = defaultSharedPreferences.getString("optanonCookieConsentGroups", "");
        String string2 = defaultSharedPreferences.getString("completeOptanonCookie", "");
        String string3 = defaultSharedPreferences.getString("OTuserConsentGivenLocation", "");
        int i10 = sharedPreferences.getInt("OT_BANNER_SHOWN_TO_USER", -1);
        String string4 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_SPECIALFEATURESOPTINS, "");
        String string5 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSECONSENTS, "");
        String string6 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_PURPOSELEGITIMATEINTERESTS, "");
        String string7 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORCONSENTS, "");
        String string8 = defaultSharedPreferences.getString(OTIABTCFKeys.IABTCF_VENDORLEGITIMATEINTERESTS, "");
        try {
            JSONObject jSONObject3 = new JSONObject();
            if (!c.o(string)) {
                jSONObject3 = new JSONObject(string);
            }
            JSONArray jSONArray = new JSONArray(new JSONTokener(string2).nextValue().toString());
            int i11 = 0;
            while (true) {
                if (i11 >= jSONArray.length()) {
                    break;
                } else if (jSONArray.getJSONObject(i11).optString(AppMeasurementSdk.ConditionalUserProperty.NAME, "").equals("OptanonAlertBoxClosed")) {
                    jSONObject2 = jSONArray.getJSONObject(i11);
                    break;
                } else {
                    i11++;
                }
            }
            e(jSONObject2);
            a(string3);
            c cVar = new c();
            if (cVar.a(this.f11036b) < 1 && i10 == 1) {
                cVar.g(this.f11036b, 1);
            }
            JSONArray names = jSONObject3.names();
            if (names != null) {
                for (int i12 = 0; i12 < names.length(); i12++) {
                    jSONObject.put(names.getString(i12), Integer.parseInt(jSONObject3.getString(names.getString(i12))));
                }
            }
            JSONObject jSONObject4 = jSONObject;
            c(jSONObject, string4, string5, string6, string7, string8, jSONObject2);
            if (this.f11035a.s() != 6) {
                this.f11035a.c(3);
            }
        } catch (JSONException e10) {
            this.f11035a.c(2);
            OTLogger.a(6, "OneTrust", "error while syncing data from Web SDK, err: " + e10.getMessage());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x01f9  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01fb  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0203 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(@androidx.annotation.NonNull org.json.JSONObject r17, @androidx.annotation.Nullable java.lang.String r18, @androidx.annotation.Nullable java.lang.String r19, @androidx.annotation.Nullable java.lang.String r20, @androidx.annotation.Nullable java.lang.String r21, @androidx.annotation.Nullable java.lang.String r22, @androidx.annotation.NonNull org.json.JSONObject r23) {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r0 = r18
            r3 = r19
            h.e r4 = r1.f11035a
            org.json.JSONObject r4 = r4.l()
            e.u r5 = new e.u
            android.content.Context r6 = r1.f11036b
            r5.<init>(r6)
            f.d r6 = new f.d
            android.content.Context r7 = r1.f11036b
            r6.<init>(r7)
            boolean r6 = r6.c(r4)
            r7 = 6
            r8 = 1
            r9 = 0
            if (r6 != 0) goto L_0x0070
            r6 = r20
            r5.d(r3, r6, r0)
            h.e r4 = r1.f11035a
            org.json.JSONObject r4 = r4.x()
            java.lang.String r6 = "value"
            r10 = r23
            boolean r6 = r10.has(r6)
            if (r6 == 0) goto L_0x0057
            if (r4 == 0) goto L_0x0044
            r4 = r21
            r6 = r22
            r5.c(r4, r6)
            goto L_0x0057
        L_0x0044:
            h.e r4 = r1.f11035a
            java.lang.String r4 = r4.w()
            java.lang.String r5 = "IAB"
            boolean r4 = r4.startsWith(r5)
            if (r4 == 0) goto L_0x0057
            h.e r4 = r1.f11035a
            r4.c(r7)
        L_0x0057:
            h.e r4 = r1.f11035a
            boolean r4 = r4.B()
            if (r4 == 0) goto L_0x0064
            java.lang.String r4 = "IAB2V2_"
            java.lang.String r5 = "ISF2V2_"
            goto L_0x0068
        L_0x0064:
            java.lang.String r4 = "IABV2_"
            java.lang.String r5 = "ISFV2_"
        L_0x0068:
            d(r2, r0, r9, r4, r5)
            d(r2, r3, r8, r4, r5)
            goto L_0x023e
        L_0x0070:
            org.json.JSONArray r0 = new org.json.JSONArray
            r0.<init>()
            android.content.Context r0 = r1.f11036b
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r3.append(r5)
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r9)
            h.d r10 = new h.d
            r10.<init>(r0, r6, r9)
            android.content.SharedPreferences r10 = r10.a()
            java.lang.Boolean r11 = java.lang.Boolean.FALSE
            java.lang.String r12 = r11.toString()
            java.lang.String r13 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r10 = r10.getString(r13, r12)
            boolean r10 = e.x.v(r10, r9)
            java.lang.String r12 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r14 = ""
            if (r10 == 0) goto L_0x00b6
            java.lang.String r10 = r3.getString(r12, r14)
            h.f r15 = new h.f
            r15.<init>(r0, r3, r10)
        L_0x00b6:
            h.d r3 = new h.d
            r3.<init>(r0, r6)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r0.getSharedPreferences(r10, r9)
            h.d r15 = new h.d
            r15.<init>(r0, r6, r9)
            android.content.SharedPreferences r15 = r15.a()
            java.lang.String r7 = r11.toString()
            java.lang.String r7 = r15.getString(r13, r7)
            boolean r7 = e.x.v(r7, r9)
            if (r7 == 0) goto L_0x00ee
            java.lang.String r7 = r10.getString(r12, r14)
            h.f r15 = new h.f
            r15.<init>(r0, r10, r7)
        L_0x00ee:
            r0 = 0
            android.content.Context r7 = r1.f11036b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            r10.append(r6)
            java.lang.String r10 = r10.toString()
            android.content.SharedPreferences r10 = r7.getSharedPreferences(r10, r9)
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            r15.append(r5)
            r15.append(r6)
            java.lang.String r5 = r15.toString()
            android.content.SharedPreferences r5 = r7.getSharedPreferences(r5, r9)
            java.lang.String r6 = r11.toString()
            java.lang.String r5 = r5.getString(r13, r6)
            boolean r5 = e.x.v(r5, r9)
            if (r5 == 0) goto L_0x0130
            java.lang.String r0 = r10.getString(r12, r14)
            h.f r5 = new h.f
            r5.<init>(r7, r10, r0)
            r6 = 1
            goto L_0x0132
        L_0x0130:
            r5 = r0
            r6 = 0
        L_0x0132:
            java.lang.String r0 = "Groups"
            org.json.JSONArray r4 = r4.getJSONArray(r0)
            h.e r0 = r1.f11035a
            java.lang.String r0 = r0.r()
            boolean r0 = b.c.o(r0)
            if (r0 != 0) goto L_0x023e
            int r0 = r4.length()
            if (r0 <= 0) goto L_0x023e
            r7 = 0
        L_0x014b:
            int r0 = r4.length()
            if (r7 >= r0) goto L_0x0207
            org.json.JSONObject r0 = r4.getJSONObject(r7)
            java.lang.String r11 = "Status"
            java.lang.String r11 = r0.getString(r11)
            java.lang.String r12 = "inactive"
            boolean r11 = r11.equals(r12)
            r11 = r11 ^ r8
            java.lang.String r12 = "Parent"
            java.lang.String r12 = r0.optString(r12)
            java.lang.String r13 = "IsIabPurpose"
            boolean r13 = r0.getBoolean(r13)
            if (r13 == 0) goto L_0x0202
            java.lang.String r13 = "ShowInPopup"
            boolean r13 = r0.getBoolean(r13)
            if (r13 == 0) goto L_0x0202
            boolean r13 = e.f.j(r0, r9)
            if (r13 == 0) goto L_0x0202
            java.lang.String r13 = "CustomGroupId"
            java.lang.String r0 = r0.optString(r13)
            r2.put(r0, r11)
            android.content.SharedPreferences r0 = r3.a()
            java.lang.String r13 = "OTT_ALWAYS_ACTIVE_GROUPS"
            java.lang.String r0 = r0.getString(r13, r14)
            boolean r13 = b.c.o(r0)
            if (r13 != 0) goto L_0x01cc
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch:{ Exception -> 0x01af }
            java.util.Locale r15 = java.util.Locale.ENGLISH     // Catch:{ Exception -> 0x01af }
            java.lang.String r0 = r0.toLowerCase(r15)     // Catch:{ Exception -> 0x01af }
            r13.<init>(r0)     // Catch:{ Exception -> 0x01af }
            java.lang.String r0 = r12.toLowerCase(r15)     // Catch:{ Exception -> 0x01af }
            boolean r0 = r13.has(r0)     // Catch:{ Exception -> 0x01af }
            if (r0 == 0) goto L_0x01cc
            r0 = 1
            r15 = 6
            goto L_0x01ce
        L_0x01af:
            r0 = move-exception
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r15 = "Error in getting always active groups "
            r13.append(r15)
            java.lang.String r0 = r0.getMessage()
            r13.append(r0)
            java.lang.String r0 = r13.toString()
            java.lang.String r13 = "OTSPUtils"
            r15 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r13, r0)
            goto L_0x01cd
        L_0x01cc:
            r15 = 6
        L_0x01cd:
            r0 = 0
        L_0x01ce:
            boolean r13 = b.c.o(r12)
            if (r13 != 0) goto L_0x0203
            if (r11 != 0) goto L_0x0203
            if (r0 != 0) goto L_0x0203
            java.lang.String r0 = "IABV2"
            boolean r0 = r12.startsWith(r0)
            if (r0 != 0) goto L_0x01fb
            java.lang.String r0 = "IAB2V2"
            boolean r0 = r12.startsWith(r0)
            if (r0 != 0) goto L_0x01fb
            java.lang.String r0 = "ISFV2"
            boolean r0 = r12.startsWith(r0)
            if (r0 != 0) goto L_0x01fb
            java.lang.String r0 = "ISF2V2"
            boolean r0 = r12.startsWith(r0)
            if (r0 == 0) goto L_0x01f9
            goto L_0x01fb
        L_0x01f9:
            r0 = 0
            goto L_0x01fc
        L_0x01fb:
            r0 = 1
        L_0x01fc:
            if (r0 != 0) goto L_0x0203
            r2.put(r12, r11)
            goto L_0x0203
        L_0x0202:
            r15 = 6
        L_0x0203:
            int r7 = r7 + 1
            goto L_0x014b
        L_0x0207:
            if (r6 == 0) goto L_0x020b
            r0 = r5
            goto L_0x020c
        L_0x020b:
            r0 = r10
        L_0x020c:
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r2 = r17.toString()
            java.lang.String r3 = "OTT_CONSENT_STATUS"
            android.content.SharedPreferences$Editor r0 = r0.putString(r3, r2)
            r0.apply()
            if (r6 == 0) goto L_0x0221
            r0 = r5
            goto L_0x0222
        L_0x0221:
            r0 = r10
        L_0x0222:
            java.lang.String r2 = "OT_IAB_DEFAULT_AVL"
            java.lang.String r0 = r0.getString(r2, r14)
            boolean r2 = b.c.o(r0)
            if (r2 != 0) goto L_0x023e
            if (r6 == 0) goto L_0x0231
            r10 = r5
        L_0x0231:
            android.content.SharedPreferences$Editor r2 = r10.edit()
            java.lang.String r3 = "OT_IAB_ACTIVE_VENDORLIST"
            android.content.SharedPreferences$Editor r0 = r2.putString(r3, r0)
            r0.apply()
        L_0x023e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.v.c(org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(@androidx.annotation.NonNull org.json.JSONObject r7) {
        /*
            r6 = this;
            java.lang.String r0 = "value"
            boolean r1 = r7.has(r0)
            if (r1 == 0) goto L_0x0061
            java.lang.String r7 = r7.getString(r0)
            boolean r0 = b.c.o(r7)
            if (r0 != 0) goto L_0x0061
            java.text.SimpleDateFormat r0 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd'T'HH:mm:ss"
            r0.<init>(r1)
            java.lang.String r1 = "UTC"
            java.util.TimeZone r1 = java.util.TimeZone.getTimeZone(r1)
            r0.setTimeZone(r1)
            java.lang.String r1 = "OTSDKMigration"
            r2 = -1
            if (r7 == 0) goto L_0x004d
            java.util.Date r7 = r0.parse(r7)     // Catch:{ ParseException -> 0x0033 }
            if (r7 == 0) goto L_0x004d
            long r4 = r7.getTime()     // Catch:{ ParseException -> 0x0033 }
            goto L_0x004e
        L_0x0033:
            r7 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "Error while migrating consent given time, err : "
            r0.append(r4)
            java.lang.String r7 = r7.getMessage()
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r0 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r1, r7)
        L_0x004d:
            r4 = r2
        L_0x004e:
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 == 0) goto L_0x005b
            h.e r7 = r6.f11035a
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r7.m(r0)
        L_0x005b:
            r7 = 2
            java.lang.String r0 = "Saving Consent given time from WebSDK"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r7, r1, r0)
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: e.v.e(org.json.JSONObject):void");
    }
}
