package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import java.io.InterruptedIOException;

public final class AFd1cSDK extends AFd1uSDK<AFd1dSDK> {
    private final AFe1xSDK AFLogger;
    private final String AFLogger$LogLevel;
    private final AFb1uSDK AFVersionDeclaration;
    public AFf1ySDK afDebugLog;
    @Nullable
    public AFd1dSDK afErrorLog = null;
    private final AFc1oSDK afErrorLogForExcManagerOnly;
    private final AFb1gSDK afInfoLog;
    @Nullable
    public final AFe1zSDK afRDLog;
    private final AFe1pSDK afWarnLog;
    private final AFe1uSDK getLevel;

    public AFd1cSDK(@NonNull AFe1xSDK aFe1xSDK, @NonNull AFb1gSDK aFb1gSDK, @NonNull AFe1pSDK aFe1pSDK, @NonNull AFb1uSDK aFb1uSDK, @NonNull AFc1oSDK aFc1oSDK, @NonNull AFe1uSDK aFe1uSDK, @NonNull String str, @Nullable AFe1zSDK aFe1zSDK) {
        super(AFd1tSDK.RC_CDN, new AFd1tSDK[0], "UpdateRemoteConfiguration");
        this.AFLogger = aFe1xSDK;
        this.afInfoLog = aFb1gSDK;
        this.afWarnLog = aFe1pSDK;
        this.AFVersionDeclaration = aFb1uSDK;
        this.afErrorLogForExcManagerOnly = aFc1oSDK;
        this.getLevel = aFe1uSDK;
        this.AFLogger$LogLevel = str;
        this.afRDLog = aFe1zSDK;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0057 A[SYNTHETIC, Splitter:B:12:0x0057] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.appsflyer.internal.AFd1dSDK afRDLog() throws java.lang.InterruptedException, java.io.InterruptedIOException {
        /*
            r16 = this;
            r10 = r16
            java.lang.String r0 = " seconds"
            long r8 = java.lang.System.currentTimeMillis()
            java.lang.String r1 = r10.AFLogger$LogLevel
            com.appsflyer.internal.AFe1pSDK r2 = r10.afWarnLog
            java.lang.String r2 = r2.values
            r3 = 2
            java.lang.String r4 = "CFG: Dev key is not set, SDK is not started."
            r11 = 1
            r13 = 0
            if (r2 == 0) goto L_0x0049
            java.lang.String r5 = r2.trim()
            int r5 = r5.length()
            if (r5 != 0) goto L_0x0020
            goto L_0x0049
        L_0x0020:
            if (r1 != 0) goto L_0x0028
            java.lang.String r1 = "CFG: Can't create CDN token, domain or version is not provided."
            com.appsflyer.AFLogger.afWarnLog(r1)
            goto L_0x004c
        L_0x0028:
            r5 = 3
            java.lang.String[] r5 = new java.lang.String[r5]
            java.lang.String r6 = "appsflyersdk.com"
            r5[r13] = r6
            r5[r11] = r1
            com.appsflyer.internal.AFb1gSDK r1 = r10.afInfoLog
            com.appsflyer.internal.AFc1zSDK r1 = r1.values
            android.content.Context r1 = r1.values
            java.lang.String r1 = r1.getPackageName()
            r5[r3] = r1
            java.lang.String r1 = "⁣"
            java.lang.String r1 = android.text.TextUtils.join(r1, r5)
            java.lang.String r1 = com.appsflyer.internal.AFc1rSDK.AFInAppEventParameterName(r1, r2)
            r14 = r1
            goto L_0x004d
        L_0x0049:
            com.appsflyer.AFLogger.afWarnLog(r4)
        L_0x004c:
            r14 = 0
        L_0x004d:
            if (r14 != 0) goto L_0x0057
            java.lang.String r0 = "CFG: can't create CDN token, skipping fetch config"
            com.appsflyer.AFLogger.afRDLog(r0)
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE
            return r0
        L_0x0057:
            com.appsflyer.internal.AFe1uSDK r1 = r10.getLevel     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            boolean r1 = r1.valueOf()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            if (r1 == 0) goto L_0x0157
            java.lang.String r1 = "CFG: Cached config is expired, updating..."
            com.appsflyer.AFLogger.afInfoLog(r1)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFe1uSDK r1 = r10.getLevel     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            boolean r1 = r1.AFKeystoreWrapper()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFe1uSDK r2 = r10.getLevel     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            boolean r2 = r2.AFInAppEventParameterName()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFc1oSDK r5 = r10.afErrorLogForExcManagerOnly     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r6 = 1500(0x5dc, float:2.102E-42)
            com.appsflyer.internal.AFc1qSDK r1 = r5.AFInAppEventType((boolean) r1, (boolean) r2, (java.lang.String) r14, (int) r6)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFc1dSDK r15 = r1.AFKeystoreWrapper()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            boolean r1 = r15.isSuccessful()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            if (r1 == 0) goto L_0x0135
            java.lang.Object r1 = r15.getBody()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFe1mSDK r1 = (com.appsflyer.internal.AFe1mSDK) r1     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r2 = "x-amz-meta-af-auth-v1"
            java.lang.String r2 = r15.AFKeystoreWrapper(r2)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r5 = "CF-Cache-Status"
            java.lang.String r6 = r15.AFKeystoreWrapper(r5)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFe1pSDK r5 = r10.afWarnLog     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r5 = r5.values     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            if (r5 == 0) goto L_0x012f
            java.lang.String r7 = r5.trim()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            int r7 = r7.length()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            if (r7 != 0) goto L_0x00a6
            goto L_0x012f
        L_0x00a6:
            com.appsflyer.internal.AFe1xSDK r4 = r10.AFLogger     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFf1uSDK r2 = r4.AFInAppEventType(r1, r2, r14, r5)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            boolean r4 = r2.AFInAppEventType()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            if (r4 == 0) goto L_0x011d
            com.appsflyer.internal.AFe1uSDK r4 = r10.getLevel     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            long r4 = r4.AFInAppEventType()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r12 = "CFG: using max-age fallback: "
            r7.<init>(r12)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r7.append(r4)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r7.append(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r7 = r7.toString()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.AFLogger.afRDLog(r7)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            long r11 = java.lang.System.currentTimeMillis()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFb1uSDK r7 = r10.AFVersionDeclaration     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r13 = r1.valueOf     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.nio.charset.Charset r3 = java.nio.charset.Charset.defaultCharset()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            byte[] r3 = r13.getBytes(r3)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r13 = 2
            java.lang.String r3 = android.util.Base64.encodeToString(r3, r13)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFb1fSDK r13 = r7.AFInAppEventParameterName     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r10 = "af_remote_config"
            r13.values((java.lang.String) r10, (java.lang.String) r3)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFb1fSDK r3 = r7.AFInAppEventParameterName     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r10 = "af_rc_timestamp"
            r3.AFInAppEventType(r10, r11)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFb1fSDK r3 = r7.AFInAppEventParameterName     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r10 = "af_rc_max_age"
            r3.AFInAppEventType(r10, r4)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r7.values = r1     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r7.AFInAppEventType = r11     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r7.valueOf = r4     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r3 = "CFG: Config successfully updated, timeToLive: "
            r1.<init>(r3)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r1.append(r4)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r1.append(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r0 = r1.toString()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.AFLogger.afDebugLog(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFf1qSDK r5 = r2.AFInAppEventType     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r1 = r16
            r2 = r14
            r3 = r8
            r7 = r15
            r1.AFKeystoreWrapper(r2, r3, r5, r6, r7)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.SUCCESS     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            return r0
        L_0x011d:
            com.appsflyer.internal.AFf1qSDK r5 = r2.AFInAppEventType     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r1 = r16
            r2 = r14
            r3 = r8
            r7 = r15
            r1.AFKeystoreWrapper(r2, r3, r5, r6, r7)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r0 = "CFG: fetched config is not valid (MITM?) refuse to use it."
            com.appsflyer.AFLogger.afWarnLog(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            return r0
        L_0x012f:
            com.appsflyer.AFLogger.afWarnLog(r4)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            return r0
        L_0x0135:
            r5 = 0
            r6 = 0
            r1 = r16
            r2 = r14
            r3 = r8
            r7 = r15
            r1.AFKeystoreWrapper(r2, r3, r5, r6, r7)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r1 = "CFG: failed to fetch remote config from CDN with status code: "
            r0.<init>(r1)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            int r1 = r15.getStatusCode()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            r0.append(r1)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            java.lang.String r0 = r0.toString()     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.AFLogger.afWarnLog(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            return r0
        L_0x0157:
            java.lang.String r0 = "CFG: active config is valid, skipping fetch"
            com.appsflyer.AFLogger.afDebugLog(r0)     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.USE_CACHED     // Catch:{ IOException -> 0x0196, all -> 0x015f }
            return r0
        L_0x015f:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CFG: failed to update remote config: "
            r1.<init>(r2)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 1
            r3 = 0
            com.appsflyer.AFLogger.afErrorLog(r1, r0, r2, r3, r3)
            r5 = 0
            r6 = 0
            r7 = 0
            r10 = 0
            r1 = r16
            r2 = r14
            r3 = r8
            r8 = r10
            r9 = r0
            r1.AFKeystoreWrapper(r2, r3, r5, r6, r7, r8, r9)
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.lang.InterruptedException
            if (r1 != 0) goto L_0x018f
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE
            return r0
        L_0x018f:
            java.lang.Throwable r0 = r0.getCause()
            java.lang.InterruptedException r0 = (java.lang.InterruptedException) r0
            throw r0
        L_0x0196:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CFG: failed to fetch remote config: "
            r1.<init>(r2)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 1
            r3 = 0
            com.appsflyer.AFLogger.afErrorLog(r1, r0, r2, r3, r3)
            boolean r1 = r0 instanceof com.appsflyer.internal.components.network.http.exceptions.ParsingException
            if (r1 == 0) goto L_0x01bb
            r1 = r0
            com.appsflyer.internal.components.network.http.exceptions.ParsingException r1 = (com.appsflyer.internal.components.network.http.exceptions.ParsingException) r1
            com.appsflyer.internal.AFc1dSDK r1 = r1.getRawResponse()
            r5 = r1
            goto L_0x01bc
        L_0x01bb:
            r5 = 0
        L_0x01bc:
            r6 = 0
            r7 = 0
            r10 = 0
            r1 = r16
            r2 = r14
            r3 = r8
            r8 = r10
            r9 = r0
            r1.AFKeystoreWrapper(r2, r3, r5, r6, r7, r8, r9)
            java.lang.Throwable r1 = r0.getCause()
            boolean r1 = r1 instanceof java.io.InterruptedIOException
            if (r1 != 0) goto L_0x01d3
            com.appsflyer.internal.AFd1dSDK r0 = com.appsflyer.internal.AFd1dSDK.FAILURE
            return r0
        L_0x01d3:
            java.lang.Throwable r0 = r0.getCause()
            java.io.InterruptedIOException r0 = (java.io.InterruptedIOException) r0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1cSDK.afRDLog():com.appsflyer.internal.AFd1dSDK");
    }

    public final long AFInAppEventType() {
        return 1500;
    }

    @NonNull
    public final AFc1bSDK AFKeystoreWrapper() throws Exception {
        try {
            AFd1dSDK afRDLog2 = afRDLog();
            this.afErrorLog = afRDLog2;
            if (afRDLog2 == AFd1dSDK.FAILURE) {
                return AFc1bSDK.FAILURE;
            }
            return AFc1bSDK.SUCCESS;
        } catch (InterruptedIOException | InterruptedException e10) {
            AFLogger.afErrorLogForExcManagerOnly("RC update config failed", e10);
            this.afErrorLog = AFd1dSDK.FAILURE;
            return AFc1bSDK.TIMEOUT;
        }
    }

    public final boolean valueOf() {
        return false;
    }

    private void AFKeystoreWrapper(String str, long j10, AFf1qSDK aFf1qSDK, @Nullable String str2, @Nullable AFc1dSDK<AFe1mSDK> aFc1dSDK) {
        AFKeystoreWrapper(str, j10, aFc1dSDK, aFc1dSDK != null ? aFc1dSDK.getBody() : null, aFf1qSDK, str2 != null ? str2 : null, (Throwable) null);
    }

    private void AFKeystoreWrapper(String str, long j10, @Nullable AFc1dSDK<?> aFc1dSDK, AFe1mSDK aFe1mSDK, AFf1qSDK aFf1qSDK, @Nullable String str2, @Nullable Throwable th2) {
        int i10;
        long j11;
        Throwable th3;
        long j12;
        AFc1dSDK<?> aFc1dSDK2 = aFc1dSDK;
        AFe1mSDK aFe1mSDK2 = aFe1mSDK;
        Throwable th4 = th2;
        if (aFc1dSDK2 != null) {
            j11 = aFc1dSDK2.AFInAppEventType.values;
            i10 = aFc1dSDK.getStatusCode();
        } else {
            j11 = 0;
            i10 = 0;
        }
        if (th4 instanceof HttpException) {
            th3 = th2.getCause();
            j12 = ((HttpException) th4).getMetrics().values;
        } else {
            th3 = th4;
            j12 = j11;
        }
        this.afDebugLog = new AFf1ySDK(aFe1mSDK2 != null ? aFe1mSDK2.AFInAppEventType : null, str, j12, System.currentTimeMillis() - j10, i10, aFf1qSDK, str2, th3);
    }
}
