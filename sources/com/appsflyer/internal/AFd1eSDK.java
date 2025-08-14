package com.appsflyer.internal;

import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.net.MalformedURLException;
import java.net.URL;

public final class AFd1eSDK extends AFd1lSDK<String> {
    private final AFe1aSDK AFLogger;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AFd1eSDK(@androidx.annotation.NonNull com.appsflyer.internal.AFe1aSDK r8, @androidx.annotation.NonNull com.appsflyer.internal.AFc1ySDK r9) {
        /*
            r7 = this;
            com.appsflyer.internal.AFd1tSDK r0 = r8.AFLogger$LogLevel
            if (r0 == 0) goto L_0x0005
            goto L_0x0007
        L_0x0005:
            com.appsflyer.internal.AFd1tSDK r0 = com.appsflyer.internal.AFd1tSDK.CACHED_EVENT
        L_0x0007:
            r2 = r0
            r0 = 1
            com.appsflyer.internal.AFd1tSDK[] r3 = new com.appsflyer.internal.AFd1tSDK[r0]
            r0 = 0
            com.appsflyer.internal.AFd1tSDK r1 = com.appsflyer.internal.AFd1tSDK.RC_CDN
            r3[r0] = r1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r8.valueOf
            r0.append(r1)
            java.lang.String r1 = "-"
            r0.append(r1)
            java.lang.String r1 = valueOf(r8)
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            java.lang.String r6 = r8.valueOf
            r1 = r7
            r4 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            r7.AFLogger = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1eSDK.<init>(com.appsflyer.internal.AFe1aSDK, com.appsflyer.internal.AFc1ySDK):void");
    }

    /* access modifiers changed from: protected */
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        String encodeToString = Base64.encodeToString(this.AFLogger.values(), 2);
        AFLogger.afInfoLog("cached data: ".concat(String.valueOf(encodeToString)));
        this.afInfoLog.values(this.AFLogger.AFLogger, encodeToString);
        return this.afErrorLog.AFInAppEventType(this.AFLogger);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return this.AFLogger.AFKeystoreWrapper;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        r0 = r4.afDebugLog;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean valueOf() {
        /*
            r4 = this;
            com.appsflyer.internal.AFe1aSDK r0 = r4.AFLogger
            com.appsflyer.internal.AFd1tSDK r0 = r0.AFLogger$LogLevel
            if (r0 == 0) goto L_0x0007
            goto L_0x0009
        L_0x0007:
            com.appsflyer.internal.AFd1tSDK r0 = com.appsflyer.internal.AFd1tSDK.CACHED_EVENT
        L_0x0009:
            com.appsflyer.internal.AFd1tSDK r1 = com.appsflyer.internal.AFd1tSDK.ARS_VALIDATE
            r2 = 1
            r3 = 0
            if (r0 != r1) goto L_0x001d
            com.appsflyer.internal.AFc1dSDK<Result> r0 = r4.afDebugLog
            if (r0 == 0) goto L_0x001d
            int r0 = r0.getStatusCode()
            r1 = 424(0x1a8, float:5.94E-43)
            if (r0 != r1) goto L_0x001d
            r0 = 1
            goto L_0x001e
        L_0x001d:
            r0 = 0
        L_0x001e:
            if (r0 != 0) goto L_0x0028
            boolean r0 = super.valueOf()
            if (r0 == 0) goto L_0x0027
            goto L_0x0028
        L_0x0027:
            return r3
        L_0x0028:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1eSDK.valueOf():boolean");
    }

    private static String valueOf(AFe1aSDK aFe1aSDK) {
        try {
            return new URL(aFe1aSDK.AFLogger).getHost();
        } catch (MalformedURLException unused) {
            return "";
        }
    }
}
