package k;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTGppKeys;
import com.onetrust.otpublishers.headless.Public.Keys.OTIABTCFKeys;
import fd.f;
import h.e;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f11823a;

    public a(@NonNull Context context) {
        this.f11823a = context;
    }

    @VisibleForTesting
    public void a() {
        boolean z10;
        if (e()) {
            Context context = this.f11823a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
            JSONArray jSONArray = new JSONArray(sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", (String) null));
            JSONObject jSONObject = new JSONObject();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                String string = jSONArray.getString(i10);
                try {
                    Context context2 = this.f11823a;
                    context2.getSharedPreferences("com.onetrust.otpublishers.headless.preference.OTT_USER_" + string, 0);
                    z10 = true;
                } catch (IllegalArgumentException e10) {
                    OTLogger.a(6, "OneTrust", "Error on file creation, file name = " + string);
                    OTLogger.a(6, "OneTrust", "Error on file creation, error = " + e10.getMessage());
                    z10 = false;
                }
                if (z10) {
                    jSONObject.put(string, string);
                } else {
                    jSONObject.put(string, UUID.randomUUID().toString());
                }
            }
            sharedPreferences.edit().putString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", jSONObject.toString()).apply();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0089 A[Catch:{ Exception -> 0x008e }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(@androidx.annotation.NonNull android.content.SharedPreferences r18) {
        /*
            r17 = this;
            r1 = r17
            r2 = r18
            java.lang.String r3 = "OneTrust"
            android.content.Context r0 = r1.f11823a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference"
            r4.append(r5)
            java.lang.String r6 = "OTT_DEFAULT_USER"
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            r7 = 0
            android.content.SharedPreferences r4 = r0.getSharedPreferences(r4, r7)
            h.d r8 = new h.d
            r8.<init>(r0, r6, r7)
            android.content.SharedPreferences r8 = r8.a()
            java.lang.Boolean r9 = java.lang.Boolean.FALSE
            java.lang.String r9 = r9.toString()
            java.lang.String r10 = "OT_ENABLE_MULTI_PROFILE"
            java.lang.String r8 = r8.getString(r10, r9)
            boolean r8 = e.x.v(r8, r7)
            r9 = 1
            r11 = 0
            java.lang.String r12 = ""
            if (r8 == 0) goto L_0x004c
            java.lang.String r8 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r8 = r4.getString(r8, r12)
            h.f r13 = new h.f
            r13.<init>(r0, r4, r8)
            r0 = 1
            goto L_0x004e
        L_0x004c:
            r13 = r11
            r0 = 0
        L_0x004e:
            if (r0 == 0) goto L_0x0051
            r4 = r13
        L_0x0051:
            r8 = 3
            java.lang.String r0 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r4.getString(r0, r12)     // Catch:{ Exception -> 0x008e }
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x008e }
            if (r4 != 0) goto L_0x007e
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0064 }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x0064 }
            goto L_0x0083
        L_0x0064:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008e }
            r4.<init>()     // Catch:{ Exception -> 0x008e }
            java.lang.String r13 = "error while returning culture domain data, err: "
            r4.append(r13)     // Catch:{ Exception -> 0x008e }
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x008e }
            r4.append(r0)     // Catch:{ Exception -> 0x008e }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x008e }
            r4 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r3, r0)     // Catch:{ Exception -> 0x008e }
        L_0x007e:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x008e }
            r4.<init>()     // Catch:{ Exception -> 0x008e }
        L_0x0083:
            int r0 = r4.length()     // Catch:{ Exception -> 0x008e }
            if (r0 <= 0) goto L_0x00a7
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x008e }
            goto L_0x00a8
        L_0x008e:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r13 = "empty data as SDK not yet initialized "
            r4.append(r13)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r3, r0)
        L_0x00a7:
            r0 = r12
        L_0x00a8:
            boolean r0 = b.c.o(r0)
            r4 = 5
            java.lang.String r13 = "OTSDKUpgrade"
            if (r0 == 0) goto L_0x00b7
            java.lang.String r0 = "Domain data not exist, so no need to create profile."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r13, r0)
            return
        L_0x00b7:
            java.lang.String r0 = "Creating the profile data on SDK upgrade case."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r13, r0)
            java.lang.String r0 = "OTT_LAST_GIVEN_CONSENT"
            boolean r14 = r2.contains(r0)
            java.lang.String r15 = "OTT_DATA_SUBJECT_IDENTIFIER"
            if (r14 != 0) goto L_0x00d7
            java.lang.String r14 = "OTT_LAST_GIVEN_CONSENT not exist, so user is not interacted. Checking identifier exist to confirm profile sync flow."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r13, r14)
            boolean r14 = r2.contains(r15)
            if (r14 != 0) goto L_0x00d7
            java.lang.String r0 = "OTT_DATA_SUBJECT_IDENTIFIER not exist, so user is not interacted and profile not synced so not creating the profile."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r13, r0)
            return
        L_0x00d7:
            boolean r4 = r2.contains(r15)
            if (r4 == 0) goto L_0x00e2
            java.lang.String r4 = r2.getString(r15, r11)
            goto L_0x00e3
        L_0x00e2:
            r4 = r11
        L_0x00e3:
            boolean r13 = b.c.o(r4)
            java.lang.String r14 = "OTT_DATA_SUBJECT_IDENTIFIER_TYPE"
            if (r13 == 0) goto L_0x014d
            android.content.Context r4 = r1.f11823a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r5)
            r13.append(r6)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r13, r7)
            java.lang.String r13 = "OT_GENERIC_PROFILE_IDENTIFIER"
            java.lang.String r13 = r4.getString(r13, r11)
            boolean r16 = b.c.o(r13)
            if (r16 == 0) goto L_0x0121
            java.util.UUID r13 = java.util.UUID.randomUUID()
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences$Editor r4 = r4.edit()
            java.lang.String r8 = "OT_GENERIC_PROFILE_IDENTIFIER"
            android.content.SharedPreferences$Editor r4 = r4.putString(r8, r13)
            r4.apply()
        L_0x0121:
            r4 = r13
            r8 = 4
            java.lang.String r13 = "Generated random dsid in multiprofile upgrade case and storing that key."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r3, r13)
            android.content.Context r3 = r1.f11823a
            h.d r8 = new h.d
            r8.<init>(r3, r6)
            android.content.SharedPreferences r3 = r8.a()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            android.content.SharedPreferences$Editor r3 = r3.putString(r15, r4)
            r3.apply()
            android.content.SharedPreferences r3 = r8.a()
            android.content.SharedPreferences$Editor r3 = r3.edit()
            android.content.SharedPreferences$Editor r3 = r3.putInt(r14, r9)
            r3.apply()
        L_0x014d:
            i.b r3 = new i.b
            android.content.Context r8 = r1.f11823a
            r3.<init>(r8)
            android.content.Context r8 = r1.f11823a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r5)
            r13.append(r6)
            java.lang.String r13 = r13.toString()
            android.content.SharedPreferences r8 = r8.getSharedPreferences(r13, r7)
            boolean r3 = r3.b(r11, r4, r7, r7)
            if (r3 == 0) goto L_0x019f
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.String r3 = r3.toString()
            java.lang.String r3 = r8.getString(r10, r3)
            boolean r3 = e.x.v(r3, r7)
            if (r3 != 0) goto L_0x019f
            java.lang.String r3 = "multiProfileEnabled"
            java.lang.String r4 = "handleSDKUpgradeIfNeeded flow ,calling enableMultiProfile."
            r13 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r3, r4)
            java.lang.String r3 = "multiProfileEnabled"
            java.lang.String r4 = "enableMultiProfile called."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r13, r3, r4)
            android.content.SharedPreferences$Editor r3 = r8.edit()
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.String r4 = r4.toString()
            android.content.SharedPreferences$Editor r3 = r3.putString(r10, r4)
            r3.apply()
        L_0x019f:
            android.content.Context r3 = r1.f11823a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r5)
            r4.append(r6)
            java.lang.String r4 = r4.toString()
            android.content.SharedPreferences r3 = r3.getSharedPreferences(r4, r7)
            java.lang.String r4 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r3 = r3.getString(r4, r12)
            boolean r4 = b.c.o(r3)
            if (r4 == 0) goto L_0x01c2
            goto L_0x0439
        L_0x01c2:
            java.util.Locale r4 = java.util.Locale.US
            java.lang.String r3 = r3.toLowerCase(r4)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "com.onetrust.otpublishers.headless.preference.OTT_USER_"
            r4.append(r5)
            i.e r5 = new i.e
            android.content.Context r6 = r1.f11823a
            r5.<init>(r6)
            java.lang.String r5 = r5.p(r3)
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            android.content.Context r5 = r1.f11823a
            android.content.SharedPreferences r4 = r5.getSharedPreferences(r4, r7)
            android.content.SharedPreferences$Editor r4 = r4.edit()
            boolean r5 = r2.contains(r15)
            if (r5 == 0) goto L_0x01fb
            java.lang.String r5 = r2.getString(r15, r12)
            r4.putString(r15, r5)
        L_0x01fb:
            java.lang.String r5 = "OneTrustBannerShownToUser"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x020b
            r6 = -1
            int r6 = r2.getInt(r5, r6)
            r4.putInt(r5, r6)
        L_0x020b:
            java.lang.String r5 = "OT_IAB_DEFAULT_AVL"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x021a
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x021a:
            java.lang.String r5 = "FIRST_TIME_CONSENT_LOG"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0229
            boolean r6 = r2.getBoolean(r5, r9)
            r4.putBoolean(r5, r6)
        L_0x0229:
            java.lang.String r5 = "OT_CL_DEFAULT_PAYLOAD"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0238
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x0238:
            java.lang.String r5 = "OT_CL_DEFAULT_TRANSACTION_VALUES"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0247
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x0247:
            java.lang.String r5 = "OTT_USER_CONSENT_LOCATION"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0256
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x0256:
            java.lang.String r5 = "OT_DATA_DOWNLOADED_GEO_LOCATION"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0265
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x0265:
            java.lang.String r5 = "OT_CONSENTED_LOCATION"
            boolean r6 = r2.contains(r5)
            if (r6 == 0) goto L_0x0274
            java.lang.String r6 = r2.getString(r5, r12)
            r4.putString(r5, r6)
        L_0x0274:
            java.lang.String r5 = "OTT_CONSENT_STATUS"
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L_0x0287
            java.lang.String r5 = "OTT_CONSENT_STATUS"
            java.lang.String r5 = r2.getString(r5, r12)
            java.lang.String r6 = "OTT_CONSENT_STATUS"
            r4.putString(r6, r5)
        L_0x0287:
            java.lang.String r5 = "OTT_USER_CONSENT_STATUS"
            boolean r5 = r2.contains(r5)
            if (r5 == 0) goto L_0x029b
            r5 = -1
            java.lang.String r6 = "OTT_USER_CONSENT_STATUS"
            int r5 = r2.getInt(r6, r5)
            java.lang.String r6 = "OTT_USER_CONSENT_STATUS"
            r4.putInt(r6, r5)
        L_0x029b:
            boolean r5 = r2.contains(r0)
            if (r5 == 0) goto L_0x02aa
            java.lang.String r5 = "0"
            java.lang.String r5 = r2.getString(r0, r5)
            r4.putString(r0, r5)
        L_0x02aa:
            java.lang.String r0 = "OTT_LAST_RE_CONSENT_DATE"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x02c3
            r5 = -1
            java.lang.String r0 = java.lang.String.valueOf(r5)
            java.lang.String r5 = "OTT_LAST_RE_CONSENT_DATE"
            java.lang.String r0 = r2.getString(r5, r0)
            java.lang.String r5 = "OTT_LAST_RE_CONSENT_DATE"
            r4.putString(r5, r0)
        L_0x02c3:
            java.lang.String r0 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x02d6
            java.lang.String r0 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            r4.putString(r5, r0)
        L_0x02d6:
            java.lang.String r0 = "OTT_PROFILE_SYNC_PROFILE_AUTH"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x02e9
            java.lang.String r0 = "OTT_PROFILE_SYNC_PROFILE_AUTH"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_PROFILE_SYNC_PROFILE_AUTH"
            r4.putString(r5, r0)
        L_0x02e9:
            java.lang.String r0 = "OTT_PROFILE_TENANT_ID"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x02fc
            java.lang.String r0 = "OTT_PROFILE_TENANT_ID"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_PROFILE_TENANT_ID"
            r4.putString(r5, r0)
        L_0x02fc:
            java.lang.String r0 = "OTT_PROFILE_SYNC_GROUP_ID"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x030f
            java.lang.String r0 = "OTT_PROFILE_SYNC_GROUP_ID"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_PROFILE_SYNC_GROUP_ID"
            r4.putString(r5, r0)
        L_0x030f:
            java.lang.String r0 = "OTT_PROFILE_CONSENT_RECEIPT"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0322
            java.lang.String r0 = "OTT_PROFILE_CONSENT_RECEIPT"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_PROFILE_CONSENT_RECEIPT"
            r4.putString(r5, r0)
        L_0x0322:
            java.lang.String r0 = "OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0337
            java.lang.String r0 = "OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC"
            java.lang.String r5 = "false"
            java.lang.String r0 = r2.getString(r0, r5)
            java.lang.String r5 = "OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC"
            r4.putString(r5, r0)
        L_0x0337:
            java.lang.String r0 = "OT_ProfileSyncETag"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x034a
            java.lang.String r0 = "OT_ProfileSyncETag"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OT_ProfileSyncETag"
            r4.putString(r5, r0)
        L_0x034a:
            java.lang.String r0 = "OTT_CREATE_CONSENT_PROFILE_STRING"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x035d
            java.lang.String r0 = "OTT_CREATE_CONSENT_PROFILE_STRING"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OTT_CREATE_CONSENT_PROFILE_STRING"
            r4.putString(r5, r0)
        L_0x035d:
            java.lang.String r0 = "OT_IAB_ACTIVE_VENDORLIST"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0370
            java.lang.String r0 = "OT_IAB_ACTIVE_VENDORLIST"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OT_IAB_ACTIVE_VENDORLIST"
            r4.putString(r5, r0)
        L_0x0370:
            java.lang.String r0 = "OT_IAB_TCStr_Created"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0383
            java.lang.String r0 = "OT_IAB_TCStr_Created"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "OT_IAB_TCStr_Created"
            r4.putString(r5, r0)
        L_0x0383:
            java.lang.String r0 = "OT_IAB_TCStr_LastUpdated"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x0396
            java.lang.String r0 = "OT_IAB_TCStr_LastUpdated"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "OT_IAB_TCStr_LastUpdated"
            r4.putString(r5, r0)
        L_0x0396:
            java.lang.String r0 = "OT_IAB_TC_STR_CREATED_IN_MILLISECONDS"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x03ab
            r5 = -1
            java.lang.String r0 = "OT_IAB_TC_STR_CREATED_IN_MILLISECONDS"
            long r5 = r2.getLong(r0, r5)
            java.lang.String r0 = "OT_IAB_TC_STR_CREATED_IN_MILLISECONDS"
            r4.putLong(r0, r5)
        L_0x03ab:
            java.lang.String r0 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x03c0
            r5 = -1
            java.lang.String r0 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            long r5 = r2.getLong(r0, r5)
            java.lang.String r0 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            r4.putLong(r0, r5)
        L_0x03c0:
            java.lang.String r0 = "INTERACTION_TYPE"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x03d3
            java.lang.String r0 = "INTERACTION_TYPE"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "INTERACTION_TYPE"
            r4.putString(r5, r0)
        L_0x03d3:
            java.lang.String r0 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x03e6
            java.lang.String r0 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            java.lang.String r0 = r2.getString(r0, r11)
            java.lang.String r5 = "OT_GOOGLE_ACTIVE_VENDOR_LIST"
            r4.putString(r5, r0)
        L_0x03e6:
            java.lang.String r0 = "OT_GENERAL_VENDORS"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x03f9
            java.lang.String r0 = "OT_GENERAL_VENDORS"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "OT_GENERAL_VENDORS"
            r4.putString(r5, r0)
        L_0x03f9:
            java.lang.String r0 = "OTT_IAB_CONSENTABLE_PURPOSES"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x040c
            java.lang.String r0 = "OTT_IAB_CONSENTABLE_PURPOSES"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "OTT_IAB_CONSENTABLE_PURPOSES"
            r4.putString(r5, r0)
        L_0x040c:
            java.lang.String r0 = "OT_INTERNAL_SDK_STATUS_MAP"
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L_0x041f
            java.lang.String r0 = "OT_INTERNAL_SDK_STATUS_MAP"
            java.lang.String r0 = r2.getString(r0, r12)
            java.lang.String r5 = "OT_INTERNAL_SDK_STATUS_MAP"
            r4.putString(r5, r0)
        L_0x041f:
            boolean r0 = r2.contains(r14)
            if (r0 == 0) goto L_0x042c
            int r0 = r2.getInt(r14, r9)
            r4.putInt(r14, r0)
        L_0x042c:
            r4.apply()
            i.a r0 = new i.a
            android.content.Context r2 = r1.f11823a
            r0.<init>(r2)
            r0.e(r3, r9, r7)
        L_0x0439:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k.a.b(android.content.SharedPreferences):void");
    }

    public void c() {
        boolean z10;
        SharedPreferences sharedPreferences = this.f11823a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (sharedPreferences.contains("OT_SDK_VERSION_CODE") && Long.parseLong(this.f11823a.getString(f.ot_sdk_version_code)) <= sharedPreferences.getLong("OT_SDK_VERSION_CODE", 0)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            try {
                SharedPreferences sharedPreferences2 = this.f11823a.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
                long parseLong = Long.parseLong(this.f11823a.getString(f.ot_sdk_version_code));
                long j10 = sharedPreferences2.getLong("OT_SDK_VERSION_CODE", 0);
                if (j10 < 63500) {
                    if (1 == sharedPreferences2.getInt("OTT_DATA_SUBJECT_IDENTIFIER_TYPE", 1)) {
                        String string = sharedPreferences2.getString("OTT_DATA_SUBJECT_IDENTIFIER", (String) null);
                        if (!c.o(string) && !sharedPreferences2.contains("OT_GENERIC_PROFILE_IDENTIFIER")) {
                            Context context = this.f11823a;
                            context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0).edit().putString("OT_GENERIC_PROFILE_IDENTIFIER", string).apply();
                        }
                    }
                    b(sharedPreferences2);
                }
                if (j10 < 202310100 && new e(this.f11823a).B()) {
                    d();
                }
                OTLogger.a(3, "OTSDKUpgrade", "Setting SDK version code = " + parseLong);
                sharedPreferences2.edit().putLong("OT_SDK_VERSION_CODE", parseLong).apply();
            } catch (Exception e10) {
                OTLogger.a(6, "OTSDKExceptions", "Error on handleSDKUpgradeIfNeeded,Error = " + e10.getMessage());
            }
        }
        try {
            a();
        } catch (JSONException unused) {
            OTLogger.a(6, "OneTrust", "Error on handling upgrade case for multiprofile file name change.");
        }
    }

    @VisibleForTesting
    public void d() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f11823a);
        SharedPreferences.Editor edit = defaultSharedPreferences.edit();
        if (defaultSharedPreferences.contains(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS)) {
            OTLogger.a(3, "UpgradeHelper", "Migrating IABTCF_USENONSTANDARDSTACKS - > IABTCF_USENONSTANDARDTEXTS");
            int i10 = defaultSharedPreferences.getInt(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS, 0);
            edit.remove(OTIABTCFKeys.IABTCF_USENONSTANDARDSTACKS);
            edit.putInt(OTIABTCFKeys.IABTCF_USENONSTANDARDTEXTS, i10);
            edit.apply();
        }
        if (defaultSharedPreferences.contains(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS)) {
            OTLogger.a(3, "UpgradeHelper", "Migrating IAB_GPP_USENONSTANDARDSTACKS - > IAB_GPP_USENONSTANDARDTEXTS");
            int i11 = defaultSharedPreferences.getInt(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS, 0);
            edit.remove(OTGppKeys.IAB_GPP_USENONSTANDARDSTACKS);
            edit.putInt(OTGppKeys.IAB_GPP_USENONSTANDARDTEXTS, i11);
            edit.apply();
        }
    }

    public boolean e() {
        Context context = this.f11823a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        String string = sharedPreferences.getString("OT_MULTI_PROFILE_ID_MAP", (String) null);
        String string2 = sharedPreferences.getString("OT_MULTI_PROFILE_PROFILE_ID_FILE_MAP", (String) null);
        if (c.o(string) || !c.o(string2)) {
            return false;
        }
        return true;
    }
}
