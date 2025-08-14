package com.onetrust.otpublishers.headless.Internal.Network;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import h.d;

public class ConsentUploadWorker extends Worker {

    /* renamed from: c  reason: collision with root package name */
    public Context f21351c;

    public ConsentUploadWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f21351c = context;
        OTLogger.g("CPWorker", "Consent logging");
    }

    public static void a(@NonNull String str, @NonNull d dVar) {
        dVar.a().edit().remove(str).apply();
        OTLogger.a(3, "CPWorker", "payloadKeyId: " + str + ",data present in pref:" + dVar.a().contains(str));
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x010f  */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.work.o.a doWork() {
        /*
            r11 = this;
            java.lang.String r0 = "NetworkRequestHandler"
            r1 = 4
            java.lang.String r2 = "CPWorker"
            java.lang.String r3 = "do work"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r3)
            androidx.work.e r3 = r11.getInputData()
            java.lang.String r4 = "ott_consent_log_base_url"
            java.lang.String r3 = r3.l(r4)
            androidx.work.e r4 = r11.getInputData()
            java.lang.String r5 = "ott_consent_log_end_point"
            java.lang.String r4 = r4.l(r5)
            androidx.work.e r5 = r11.getInputData()
            java.lang.String r6 = "ott_payload_id"
            java.lang.String r5 = r5.l(r6)
            h.d r6 = new h.d
            android.content.Context r7 = r11.f21351c
            java.lang.String r8 = "OTT_DEFAULT_USER"
            r6.<init>(r7, r8)
            android.content.SharedPreferences r7 = r6.a()
            java.lang.String r9 = ""
            java.lang.String r7 = r7.getString(r5, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = ",data present in pref with payloadKeyId :"
            r9.append(r10)
            r9.append(r5)
            java.lang.String r10 = " data: "
            r9.append(r10)
            r9.append(r7)
            java.lang.String r9 = r9.toString()
            r10 = 3
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r10, r2, r9)
            boolean r9 = b.c.o(r3)
            if (r9 != 0) goto L_0x01ff
            boolean r9 = b.c.o(r4)
            if (r9 == 0) goto L_0x0066
            goto L_0x01ff
        L_0x0066:
            android.content.Context r9 = r11.f21351c
            h.d r10 = new h.d
            r10.<init>(r9, r8)
            okhttp3.OkHttpClient$Builder r8 = new okhttp3.OkHttpClient$Builder
            r8.<init>()
            retrofit2.v$b r9 = new retrofit2.v$b
            r9.<init>()
            retrofit2.v$b r3 = r9.c(r3)
            wo.k r9 = wo.k.f()
            retrofit2.v$b r3 = r3.b(r9)
            okhttp3.OkHttpClient r8 = r8.build()
            retrofit2.v$b r3 = r3.g(r8)
            retrofit2.v r3 = r3.e()
            java.lang.Class<g.a> r8 = g.a.class
            java.lang.Object r3 = r3.b(r8)
            g.a r3 = (g.a) r3
            retrofit2.b r3 = r3.a(r4, r7)
            r4 = 0
            retrofit2.u r3 = r3.execute()     // Catch:{ IOException -> 0x00d5 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00d3 }
            r7.<init>()     // Catch:{ IOException -> 0x00d3 }
            java.lang.String r8 = "response = "
            r7.append(r8)     // Catch:{ IOException -> 0x00d3 }
            java.lang.Object r8 = r3.a()     // Catch:{ IOException -> 0x00d3 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ IOException -> 0x00d3 }
            r7.append(r8)     // Catch:{ IOException -> 0x00d3 }
            java.lang.String r7 = r7.toString()     // Catch:{ IOException -> 0x00d3 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r7)     // Catch:{ IOException -> 0x00d3 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x00d3 }
            r7.<init>()     // Catch:{ IOException -> 0x00d3 }
            java.lang.String r8 = "response code = "
            r7.append(r8)     // Catch:{ IOException -> 0x00d3 }
            int r8 = r3.b()     // Catch:{ IOException -> 0x00d3 }
            r7.append(r8)     // Catch:{ IOException -> 0x00d3 }
            java.lang.String r7 = r7.toString()     // Catch:{ IOException -> 0x00d3 }
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r7)     // Catch:{ IOException -> 0x00d3 }
            goto L_0x00ef
        L_0x00d3:
            r7 = move-exception
            goto L_0x00d7
        L_0x00d5:
            r7 = move-exception
            r3 = r4
        L_0x00d7:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = " network call response error out = "
            r8.append(r9)
            java.lang.String r7 = r7.getMessage()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r0, r7)
        L_0x00ef:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = "consentLoggingStatus = "
            r0.append(r7)
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            if (r3 != 0) goto L_0x010f
            java.lang.String r0 = " empty response"
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            androidx.work.o$a r0 = androidx.work.o.a.b()
            return r0
        L_0x010f:
            int r0 = r3.b()
            r7 = 200(0xc8, float:2.8E-43)
            r8 = 1
            r9 = 0
            if (r0 < r7) goto L_0x011f
            r7 = 300(0x12c, float:4.2E-43)
            if (r0 >= r7) goto L_0x011f
            r7 = 1
            goto L_0x0120
        L_0x011f:
            r7 = 0
        L_0x0120:
            if (r7 == 0) goto L_0x018a
            a(r5, r6)
            java.lang.Object r0 = r3.a()
            java.lang.String r0 = (java.lang.String) r0
            boolean r3 = b.c.o(r0)
            if (r3 != 0) goto L_0x015a
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0140 }
            r3.<init>(r0)     // Catch:{ JSONException -> 0x0140 }
            java.lang.String r0 = "receipt"
            java.lang.Object r0 = r3.get(r0)     // Catch:{ JSONException -> 0x0140 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0140 }
            r4 = r0
            goto L_0x015a
        L_0x0140:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "consent receipt json error. error msg = "
            r3.append(r5)
            java.lang.String r0 = r0.getMessage()
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r3 = 6
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r3, r2, r0)
        L_0x015a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r3 = "consentReceiptValue = "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            boolean r0 = b.c.o(r4)
            if (r0 != 0) goto L_0x0185
            android.content.SharedPreferences r0 = r6.a()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            java.lang.String r1 = "OTT_PROFILE_CONSENT_RECEIPT"
            android.content.SharedPreferences$Editor r0 = r0.putString(r1, r4)
            r0.apply()
        L_0x0185:
            androidx.work.o$a r0 = androidx.work.o.a.c()
            return r0
        L_0x018a:
            r4 = 500(0x1f4, float:7.0E-43)
            if (r0 < r4) goto L_0x0194
            r7 = 600(0x258, float:8.41E-43)
            if (r0 >= r7) goto L_0x0194
            r7 = 1
            goto L_0x0195
        L_0x0194:
            r7 = 0
        L_0x0195:
            java.lang.String r10 = " consent log? = "
            if (r7 == 0) goto L_0x01b6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.Object r3 = r3.a()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            androidx.work.o$a r0 = androidx.work.o.a.b()
            return r0
        L_0x01b6:
            r7 = 400(0x190, float:5.6E-43)
            if (r0 < r7) goto L_0x01bd
            if (r0 >= r4) goto L_0x01bd
            goto L_0x01be
        L_0x01bd:
            r8 = 0
        L_0x01be:
            if (r8 == 0) goto L_0x01e0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r10)
            java.lang.Object r3 = r3.a()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            a(r5, r6)
            androidx.work.o$a r0 = androidx.work.o.a.a()
            return r0
        L_0x01e0:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = " consent log call returned unknown error "
            r0.append(r4)
            java.lang.Object r3 = r3.a()
            java.lang.String r3 = (java.lang.String) r3
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.onetrust.otpublishers.headless.Internal.Log.OTLogger.a(r1, r2, r0)
            androidx.work.o$a r0 = androidx.work.o.a.b()
            return r0
        L_0x01ff:
            androidx.work.o$a r0 = androidx.work.o.a.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.Internal.Network.ConsentUploadWorker.doWork():androidx.work.o$a");
    }
}
