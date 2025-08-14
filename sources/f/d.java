package f;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import b.c;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import e.x;
import h.f;
import org.json.JSONObject;

public class d {

    /* renamed from: a  reason: collision with root package name */
    public Context f11125a;

    /* renamed from: b  reason: collision with root package name */
    public SharedPreferences f11126b;

    public d(@NonNull Context context) {
        f fVar;
        this.f11125a = context;
        boolean z10 = false;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preference" + "OTT_DEFAULT_USER", 0);
        if (x.v(new h.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", Boolean.FALSE.toString()), false)) {
            z10 = true;
            fVar = new f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
        } else {
            fVar = null;
        }
        this.f11126b = z10 ? fVar : sharedPreferences;
    }

    public long a() {
        String string = this.f11126b.getString("OTT_LAST_RE_CONSENT_DATE", String.valueOf(-1));
        if (!c.o(string)) {
            return Long.parseLong(string);
        }
        OTLogger.a(4, "ShowBanner", "Last re-consent date not initialized, it will be set once OT SDK initialized.");
        return -1;
    }

    public void b(@NonNull String str) {
        this.f11126b.edit().putString("OTT_LAST_RE_CONSENT_DATE", str).apply();
    }

    public boolean c(@NonNull JSONObject jSONObject) {
        long j10;
        String str;
        if (!jSONObject.has("LastReconsentDate")) {
            return false;
        }
        String str2 = null;
        if (!jSONObject.isNull("LastReconsentDate")) {
            str2 = jSONObject.get("LastReconsentDate").toString();
        }
        if (!c.o(str2) && !jSONObject.isNull("LastReconsentDate")) {
            long parseLong = Long.parseLong(str2);
            String string = this.f11126b.getString("OTT_LAST_GIVEN_CONSENT", SessionDescription.SUPPORTED_SDP_VERSION);
            if (c.o(string)) {
                j10 = 0;
            } else {
                j10 = Long.parseLong(string);
            }
            long a10 = a();
            int i10 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
            if (i10 != 0 && parseLong > j10) {
                str = "Reconsent Status: Show Banner is enabled for current geolocation rule and user consent is older than lastReconsentDateFromServer";
            } else if (i10 == 0 && a10 != -1 && parseLong > a10) {
                str = "Reconsent Status: Show Banner is enabled for current geolocation rule and previous lastReconsentDateFromServer is older than lastReconsentDateFromServer";
            }
            OTLogger.a(4, "ShowBanner", str);
            return true;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0086 A[Catch:{ Exception -> 0x008b }] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00ad A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00ae  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00d3 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0176  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0228  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0245  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int d(@androidx.annotation.Nullable org.json.JSONObject r24) {
        /*
            r23 = this;
            r1 = r23
            r2 = r24
            java.lang.String r3 = "OneTrust"
            android.content.Context r0 = r1.f11125a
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
            java.lang.String r9 = "OT_ACTIVE_PROFILE_ID"
            java.lang.String r12 = ""
            if (r8 == 0) goto L_0x004a
            java.lang.String r8 = r4.getString(r9, r12)
            h.f r14 = new h.f
            r14.<init>(r0, r4, r8)
            r0 = 1
            goto L_0x004c
        L_0x004a:
            r0 = 0
            r14 = 0
        L_0x004c:
            if (r0 == 0) goto L_0x004f
            r4 = r14
        L_0x004f:
            r8 = 6
            java.lang.String r0 = "OTT_CULTURE_DOMAIN_DATA"
            java.lang.String r0 = r4.getString(r0, r12)     // Catch:{ Exception -> 0x008b }
            boolean r4 = b.c.o(r0)     // Catch:{ Exception -> 0x008b }
            if (r4 != 0) goto L_0x007b
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0062 }
            r4.<init>(r0)     // Catch:{ JSONException -> 0x0062 }
            goto L_0x0080
        L_0x0062:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x008b }
            r4.<init>()     // Catch:{ Exception -> 0x008b }
            java.lang.String r14 = "error while returning culture domain data, err: "
            r4.append(r14)     // Catch:{ Exception -> 0x008b }
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x008b }
            r4.append(r0)     // Catch:{ Exception -> 0x008b }
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x008b }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r3, r0)     // Catch:{ Exception -> 0x008b }
        L_0x007b:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x008b }
            r4.<init>()     // Catch:{ Exception -> 0x008b }
        L_0x0080:
            int r0 = r4.length()     // Catch:{ Exception -> 0x008b }
            if (r0 <= 0) goto L_0x00a5
            java.lang.String r0 = r4.toString()     // Catch:{ Exception -> 0x008b }
            goto L_0x00a6
        L_0x008b:
            r0 = move-exception
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r14 = "empty data as SDK not yet initialized "
            r4.append(r14)
            java.lang.String r0 = r0.getMessage()
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r4 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r4, r3, r0)
        L_0x00a5:
            r0 = r12
        L_0x00a6:
            boolean r3 = b.c.o(r0)
            r4 = -1
            if (r3 == 0) goto L_0x00ae
            return r4
        L_0x00ae:
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>(r0)
            java.lang.String r0 = "ShowAlertNotice"
            boolean r14 = r3.has(r0)
            r15 = 4
            java.lang.String r11 = "ShowBanner"
            if (r14 == 0) goto L_0x00d0
            boolean r0 = r3.getBoolean(r0)
            if (r0 == 0) goto L_0x00cb
            java.lang.String r0 = "Geolocation Status: Show Banner is enabled for current geolocation rule."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r11, r0)
            r0 = 1
            goto L_0x00d1
        L_0x00cb:
            java.lang.String r0 = "Geolocation Status: Show Banner is disabled for current geolocation rule."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r11, r0)
        L_0x00d0:
            r0 = 0
        L_0x00d1:
            if (r0 != 0) goto L_0x00d4
            return r4
        L_0x00d4:
            boolean r0 = r1.c(r3)
            if (r0 == 0) goto L_0x00dd
            r0 = 102(0x66, float:1.43E-43)
            return r0
        L_0x00dd:
            android.content.Context r0 = r1.f11125a
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r5)
            r14.append(r6)
            java.lang.String r14 = r14.toString()
            android.content.SharedPreferences r14 = r0.getSharedPreferences(r14, r7)
            h.d r4 = new h.d
            r4.<init>(r0, r6, r7)
            android.content.SharedPreferences r4 = r4.a()
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            java.lang.String r13 = r16.toString()
            java.lang.String r4 = r4.getString(r10, r13)
            boolean r4 = e.x.v(r4, r7)
            if (r4 == 0) goto L_0x0116
            java.lang.String r4 = r14.getString(r9, r12)
            h.f r13 = new h.f
            r13.<init>(r0, r14, r4)
            r0 = 1
            goto L_0x0118
        L_0x0116:
            r0 = 0
            r13 = 0
        L_0x0118:
            if (r0 == 0) goto L_0x011b
            r14 = r13
        L_0x011b:
            java.lang.String r4 = "OTT_LAST_GIVEN_CONSENT"
            java.lang.String r13 = "0"
            java.lang.String r0 = r14.getString(r4, r13)
            if (r0 == 0) goto L_0x0155
            boolean r14 = b.c.o(r0)
            if (r14 != 0) goto L_0x0155
            boolean r14 = r13.equals(r0)
            if (r14 != 0) goto L_0x0155
            long r17 = java.lang.Long.parseLong(r0)
            long r19 = java.lang.System.currentTimeMillis()
            r14 = r9
            long r8 = r19 - r17
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r8 = r0.toDays(r8)
            int r0 = (int) r8
            if (r2 == 0) goto L_0x0156
            java.lang.String r8 = "ReconsentFrequencyDays"
            boolean r9 = r2.has(r8)
            if (r9 == 0) goto L_0x0156
            int r8 = r2.optInt(r8, r7)
            if (r0 < r8) goto L_0x0156
            r0 = 1
            goto L_0x0157
        L_0x0155:
            r14 = r9
        L_0x0156:
            r0 = 0
        L_0x0157:
            java.lang.String r8 = "Groups"
            if (r0 == 0) goto L_0x0176
            e.d r0 = new e.d
            android.content.Context r2 = r1.f11125a
            r0.<init>(r2)
            org.json.JSONArray r2 = r3.getJSONArray(r8)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r0.j(r2, r7, r3)
            java.lang.String r0 = "Enabled auto re-consent because the last given consent has been expired."
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r15, r11, r0)
            r0 = 103(0x67, float:1.44E-43)
            return r0
        L_0x0176:
            android.content.Context r0 = r1.f11125a
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r5)
            r9.append(r6)
            java.lang.String r9 = r9.toString()
            android.content.SharedPreferences r9 = r0.getSharedPreferences(r9, r7)
            h.d r15 = new h.d
            r15.<init>(r0, r6, r7)
            android.content.SharedPreferences r15 = r15.a()
            r18 = r14
            java.lang.String r14 = r16.toString()
            java.lang.String r14 = r15.getString(r10, r14)
            boolean r14 = e.x.v(r14, r7)
            if (r14 == 0) goto L_0x01b1
            r14 = r18
            java.lang.String r15 = r9.getString(r14, r12)
            h.f r7 = new h.f
            r7.<init>(r0, r9, r15)
            r0 = 1
            goto L_0x01b5
        L_0x01b1:
            r14 = r18
            r0 = 0
            r7 = 0
        L_0x01b5:
            if (r0 == 0) goto L_0x01bb
            r15 = r7
            r18 = r15
            goto L_0x01be
        L_0x01bb:
            r18 = r7
            r15 = r9
        L_0x01be:
            java.lang.String r7 = "OT_IAB_TC_STR_LAST_UPDATED_IN_MILLISECONDS"
            boolean r15 = r15.contains(r7)
            r19 = r12
            r20 = r13
            r12 = -1
            if (r15 == 0) goto L_0x01d5
            if (r0 == 0) goto L_0x01d0
            r9 = r18
        L_0x01d0:
            long r21 = r9.getLong(r7, r12)
            goto L_0x01d7
        L_0x01d5:
            r21 = r12
        L_0x01d7:
            b.c r7 = new b.c
            r7.<init>()
            android.content.Context r0 = r1.f11125a
            boolean r0 = r7.A(r0)
            if (r0 != 0) goto L_0x01e5
            goto L_0x0225
        L_0x01e5:
            int r0 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r0 == 0) goto L_0x0225
            long r12 = java.lang.System.currentTimeMillis()
            long r12 = r12 - r21
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r12 = r0.toDays(r12)
            int r0 = (int) r12
            if (r2 == 0) goto L_0x0225
            java.lang.String r9 = "IABReconsentFrequencyDays"
            boolean r12 = r2.has(r9)
            if (r12 == 0) goto L_0x0225
            int r2 = r2.getInt(r9)     // Catch:{ JSONException -> 0x0208 }
            if (r0 <= r2) goto L_0x0225
            r0 = 1
            goto L_0x0226
        L_0x0208:
            r0 = move-exception
            r2 = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r9 = "Error on getting IAB reconsent frequency days,  message = "
            r0.append(r9)
            java.lang.String r2 = r2.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "OTUtils"
            r9 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r9, r2, r0)
        L_0x0225:
            r0 = 0
        L_0x0226:
            if (r0 == 0) goto L_0x0245
            e.d r0 = new e.d
            android.content.Context r2 = r1.f11125a
            r0.<init>(r2)
            org.json.JSONArray r2 = r3.getJSONArray(r8)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r9 = 0
            r0.j(r2, r9, r3)
            java.lang.String r0 = "Enabled auto re-consent because the last given consent has been expired for IAB tcstring."
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r11, r0)
            r0 = 104(0x68, float:1.46E-43)
            return r0
        L_0x0245:
            r9 = 0
            android.content.Context r0 = r1.f11125a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r5)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            android.content.SharedPreferences r2 = r0.getSharedPreferences(r2, r9)
            h.d r12 = new h.d
            r12.<init>(r0, r6, r9)
            android.content.SharedPreferences r12 = r12.a()
            java.lang.Boolean r13 = java.lang.Boolean.FALSE
            java.lang.String r15 = r13.toString()
            java.lang.String r12 = r12.getString(r10, r15)
            boolean r12 = e.x.v(r12, r9)
            if (r12 == 0) goto L_0x0281
            r9 = r19
            java.lang.String r12 = r2.getString(r14, r9)
            h.f r15 = new h.f
            r15.<init>(r0, r2, r12)
            r0 = 1
            goto L_0x0285
        L_0x0281:
            r9 = r19
            r0 = 0
            r15 = 0
        L_0x0285:
            if (r0 == 0) goto L_0x0288
            r2 = r15
        L_0x0288:
            java.lang.String r0 = "isServiceSpecific"
            r12 = 1
            boolean r0 = r2.getBoolean(r0, r12)
            if (r0 != 0) goto L_0x02c3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "Saved isServiceSpecific = "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r11, r0)
            e.d r0 = new e.d
            android.content.Context r2 = r1.f11125a
            r0.<init>(r2)
            org.json.JSONArray r2 = r3.getJSONArray(r8)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            r8 = 0
            r0.j(r2, r8, r3)
            r0 = 5
            java.lang.String r2 = "Enabling Re-consent as last user consent was computed with isServiceSpecific value as FALSE, which is no longer valid"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r0, r11, r2)
            r0 = 106(0x6a, float:1.49E-43)
            return r0
        L_0x02c3:
            r8 = 0
            android.content.SharedPreferences r0 = r1.f11126b
            java.lang.String r2 = "OTT_PROFILE_ALL_PURPOSES_UPDATED_AFTER_SYNC"
            java.lang.String r0 = r0.getString(r2, r9)
            boolean r2 = b.c.l(r0, r8)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r8 = "Saved allPurposesUpdatedAfterSync = "
            r3.append(r8)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            r8 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r8, r11, r3)
            if (r2 == 0) goto L_0x02e9
            r2 = -1
            return r2
        L_0x02e9:
            android.content.SharedPreferences r2 = r1.f11126b
            r3 = r20
            java.lang.String r2 = r2.getString(r4, r3)
            boolean r3 = b.c.o(r2)
            r18 = 0
            if (r3 == 0) goto L_0x02fc
            r2 = r18
            goto L_0x0300
        L_0x02fc:
            long r2 = java.lang.Long.parseLong(r2)
        L_0x0300:
            int r4 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r4 != 0) goto L_0x0378
            android.content.SharedPreferences r2 = r1.f11126b
            java.lang.String r3 = "OTT_PROFILE_SYNC_PROFILE_STRING"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)
            r3 = 0
            boolean r2 = b.c.l(r2, r3)
            if (r2 == 0) goto L_0x0375
            android.content.Context r2 = r1.f11125a
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r3)
            h.d r7 = new h.d
            r7.<init>(r2, r6, r3)
            android.content.SharedPreferences r6 = r7.a()
            java.lang.String r7 = r13.toString()
            java.lang.String r6 = r6.getString(r10, r7)
            boolean r6 = e.x.v(r6, r3)
            if (r6 == 0) goto L_0x034b
            java.lang.String r3 = r5.getString(r14, r9)
            h.f r11 = new h.f
            r11.<init>(r2, r5, r3)
            r2 = 1
            goto L_0x034d
        L_0x034b:
            r11 = r4
            r2 = 0
        L_0x034d:
            if (r2 == 0) goto L_0x0351
            r3 = r11
            goto L_0x0352
        L_0x0351:
            r3 = r5
        L_0x0352:
            java.lang.String r4 = "OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x0365
            if (r2 == 0) goto L_0x035d
            r5 = r11
        L_0x035d:
            java.lang.String r2 = "OT_PROFILE_SYNC_IAB_CONSENT_EXPIRED"
            r3 = 0
            boolean r7 = r5.getBoolean(r2, r3)
            goto L_0x0366
        L_0x0365:
            r7 = 0
        L_0x0366:
            if (r7 == 0) goto L_0x036b
            r0 = 105(0x69, float:1.47E-43)
            return r0
        L_0x036b:
            r2 = 1
            boolean r0 = b.c.l(r0, r2)
            if (r0 != 0) goto L_0x0375
            r0 = 107(0x6b, float:1.5E-43)
            return r0
        L_0x0375:
            r0 = 101(0x65, float:1.42E-43)
            return r0
        L_0x0378:
            r2 = 1
            r4 = 0
            android.content.Context r0 = r1.f11125a
            boolean r0 = r7.A(r0)
            if (r0 == 0) goto L_0x0397
            android.content.Context r0 = r1.f11125a
            java.lang.String r0 = r7.m(r0)
            boolean r0 = b.c.o(r0)
            if (r0 == 0) goto L_0x0397
            java.lang.String r0 = "IAB region: Showing UI as user has not given consent in IAB region previously"
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r11, r0)
            r0 = 109(0x6d, float:1.53E-43)
            return r0
        L_0x0397:
            android.content.Context r0 = r1.f11125a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r5)
            r3.append(r6)
            java.lang.String r3 = r3.toString()
            r7 = 0
            android.content.SharedPreferences r3 = r0.getSharedPreferences(r3, r7)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r5)
            r8.append(r6)
            java.lang.String r5 = r8.toString()
            android.content.SharedPreferences r5 = r0.getSharedPreferences(r5, r7)
            java.lang.String r6 = r13.toString()
            java.lang.String r5 = r5.getString(r10, r6)
            boolean r5 = e.x.v(r5, r7)
            if (r5 == 0) goto L_0x03da
            java.lang.String r4 = r3.getString(r14, r9)
            h.f r5 = new h.f
            r5.<init>(r0, r3, r4)
            r4 = r5
            r13 = 1
            goto L_0x03db
        L_0x03da:
            r13 = 0
        L_0x03db:
            if (r13 == 0) goto L_0x03de
            r3 = r4
        L_0x03de:
            java.lang.String r0 = "OT_HAS_GROUP_CONFIG_CHANGED"
            boolean r0 = r3.getBoolean(r0, r7)
            if (r0 == 0) goto L_0x03ef
            java.lang.String r0 = "Showing UI as change in group configuration detected"
            r2 = 4
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r2, r11, r0)
            r0 = 111(0x6f, float:1.56E-43)
            return r0
        L_0x03ef:
            r2 = -1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f.d.d(org.json.JSONObject):int");
    }
}
