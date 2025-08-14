package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFc1tSDK;
import com.pokerstars.mpsrv.mpsrvConstants;
import java.text.SimpleDateFormat;
import java.util.Locale;

public final class AFd1bSDK extends AFd1fSDK {
    private static char AppsFlyer2dXConversionCallback = '䜣';
    private static int init = 0;
    private static char onAppOpenAttributionNative = '뫳';
    private static char onInstallConversionDataLoadedNative = '';
    private static char onInstallConversionFailureNative = '䲟';
    private static int onResponseNative = 1;
    private final AFb1gSDK AFLogger$LogLevel;
    private final AFc1zSDK afErrorLogForExcManagerOnly;
    private final String afWarnLog;
    private final AFe1rSDK getLevel;

    public AFd1bSDK(@NonNull String str, @NonNull AFc1ySDK aFc1ySDK) {
        super(new AFe1qSDK(aFc1ySDK.afWarnLog().values), aFc1ySDK, str);
        this.AFLogger$LogLevel = aFc1ySDK.AFInAppEventParameterName();
        this.afErrorLogForExcManagerOnly = aFc1ySDK.afWarnLog();
        this.afWarnLog = str;
        this.getLevel = aFc1ySDK.AFLogger();
    }

    private void AFLogger$LogLevel() {
        boolean z10;
        int i10 = onResponseNative + 45;
        init = i10 % 128;
        if (i10 % 2 != 0) {
        }
        this.AFVersionDeclaration.valueOf("sentRegisterRequestToAF", true);
        AFLogger.afDebugLog("[register] Successfully registered for Uninstall Tracking");
        int i11 = onResponseNative + 51;
        init = i11 % 128;
        if (i11 % 2 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i12 = 51 / 0;
        }
    }

    /* access modifiers changed from: protected */
    public final void AFInAppEventParameterName(AFa1tSDK aFa1tSDK) {
        boolean z10;
        boolean z11;
        int i10 = onResponseNative + 103;
        init = i10 % 128;
        int i11 = i10 % 2;
        super.AFInAppEventParameterName(aFa1tSDK);
        Context context = this.afErrorLogForExcManagerOnly.values;
        AFa1bSDK values = AFa1bSDK.values();
        if (context == null) {
            throw new IllegalStateException("Context is not provided, can't send register request");
        } else if (!values.AFKeystoreWrapper()) {
            PackageManager packageManager = context.getPackageManager();
            boolean z12 = false;
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                aFa1tSDK.AFInAppEventType("app_version_code", Integer.toString(packageInfo.versionCode));
                aFa1tSDK.AFInAppEventType("app_version_name", packageInfo.versionName);
                aFa1tSDK.AFInAppEventType("app_name", packageManager.getApplicationLabel(packageInfo.applicationInfo).toString());
                aFa1tSDK.AFInAppEventType("installDate", AFa1bSDK.valueOf(new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US), packageInfo.firstInstallTime));
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Exception while collecting application version info.", th2);
            }
            this.getLevel.values(aFa1tSDK.AFKeystoreWrapper());
            String AFInAppEventType = AFa1bSDK.AFInAppEventType();
            if (AFInAppEventType != null) {
                int i12 = onResponseNative + 13;
                init = i12 % 128;
                if (i12 % 2 == 0) {
                    aFa1tSDK.AFInAppEventType("appUserId", AFInAppEventType);
                } else {
                    aFa1tSDK.AFInAppEventType("appUserId", AFInAppEventType);
                    throw null;
                }
            }
            try {
                aFa1tSDK.AFInAppEventType("model", Build.MODEL);
                Object[] objArr = new Object[1];
                values("⺭ꆕ没뗓쌵ੀ", (ViewConfiguration.getJumpTapTimeout() >> 16) + 5, objArr);
                aFa1tSDK.AFInAppEventType(((String) objArr[0]).intern(), Build.BRAND);
            } catch (Throwable th3) {
                AFLogger.afErrorLog("Exception while collecting device brand and model.", th3);
            }
            if (AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, false)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int i13 = onResponseNative + 19;
                init = i13 % 128;
                if (i13 % 2 != 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                aFa1tSDK.AFInAppEventType(AppsFlyerProperties.DEVICE_TRACKING_DISABLED, mpsrvConstants.PYRC2LTrue);
                if (!z11) {
                    int i14 = 68 / 0;
                }
            }
            AFc1tSDK.AFa1wSDK AFInAppEventParameterName = AFa1eSDK.AFInAppEventParameterName(context.getContentResolver());
            if (AFInAppEventParameterName != null) {
                aFa1tSDK.AFInAppEventType("amazon_aid", AFInAppEventParameterName.AFInAppEventParameterName);
                aFa1tSDK.AFInAppEventType("amazon_aid_limit", String.valueOf(AFInAppEventParameterName.AFInAppEventType));
            }
            String string = AppsFlyerProperties.getInstance().getString("advertiserId");
            if (string != null) {
                aFa1tSDK.AFInAppEventType("advertiserId", string);
            }
            aFa1tSDK.AFInAppEventType("devkey", this.afRDLog.values);
            aFa1tSDK.AFInAppEventType("uid", AFa1aSDK.valueOf(this.afErrorLogForExcManagerOnly, this.AFVersionDeclaration));
            aFa1tSDK.AFInAppEventType("af_gcm_token", this.afWarnLog);
            aFa1tSDK.AFInAppEventType("launch_counter", Integer.toString(this.AFVersionDeclaration.values("appsFlyerCount", 0)));
            aFa1tSDK.AFInAppEventType("sdk", Integer.toString(Build.VERSION.SDK_INT));
            String AFKeystoreWrapper = this.AFLogger$LogLevel.AFKeystoreWrapper();
            if (AFKeystoreWrapper == null) {
                z12 = true;
            }
            if (!z12) {
                aFa1tSDK.AFInAppEventType(AppsFlyerProperties.CHANNEL, AFKeystoreWrapper);
                int i15 = onResponseNative + 15;
                init = i15 % 128;
                int i16 = i15 % 2;
            }
        } else {
            AFLogger.afInfoLog("CustomerUserId not set, Tracking is disabled", true);
            throw new IllegalStateException("CustomerUserId not set, register is not sent");
        }
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        int i10 = onResponseNative + 117;
        int i11 = i10 % 128;
        init = i11;
        boolean z10 = false;
        boolean z11 = i10 % 2 != 0;
        int i12 = i11 + 121;
        onResponseNative = i12 % 128;
        if (i12 % 2 != 0) {
            z10 = true;
        }
        if (z10) {
            return z11;
        }
        throw null;
    }

    public final void values() {
        AFc1dSDK<Result> aFc1dSDK;
        int i10 = onResponseNative + 51;
        init = i10 % 128;
        boolean z10 = true;
        boolean z11 = false;
        if ((i10 % 2 != 0 ? '#' : '?') != '?') {
            super.values();
            aFc1dSDK = this.afDebugLog;
            int i11 = 34 / 0;
            if (aFc1dSDK == null) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        } else {
            super.values();
            aFc1dSDK = this.afDebugLog;
            if (aFc1dSDK != null) {
                z11 = true;
            }
            if (!z11) {
                return;
            }
        }
        if ((aFc1dSDK.isSuccessful() ? 'D' : 'J') != 'J') {
            int i12 = init + 9;
            onResponseNative = i12 % 128;
            if (i12 % 2 != 0) {
                AFLogger$LogLevel();
            } else {
                AFLogger$LogLevel();
                throw null;
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v5, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v6, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r12, int r13, java.lang.Object[] r14) {
        /*
            if (r12 == 0) goto L_0x0006
            char[] r12 = r12.toCharArray()
        L_0x0006:
            char[] r12 = (char[]) r12
            java.lang.Object r0 = com.appsflyer.internal.AFg1lSDK.AFKeystoreWrapper
            monitor-enter(r0)
            int r1 = r12.length     // Catch:{ all -> 0x0075 }
            char[] r1 = new char[r1]     // Catch:{ all -> 0x0075 }
            r2 = 0
            com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName = r2     // Catch:{ all -> 0x0075 }
            r3 = 2
            char[] r3 = new char[r3]     // Catch:{ all -> 0x0075 }
        L_0x0014:
            int r4 = com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0075 }
            int r5 = r12.length     // Catch:{ all -> 0x0075 }
            if (r4 >= r5) goto L_0x006c
            char r5 = r12[r4]     // Catch:{ all -> 0x0075 }
            r3[r2] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 1
            char r4 = r12[r4]     // Catch:{ all -> 0x0075 }
            r5 = 1
            r3[r5] = r4     // Catch:{ all -> 0x0075 }
            r4 = 58224(0xe370, float:8.1589E-41)
            r6 = 0
        L_0x0028:
            r7 = 16
            if (r6 >= r7) goto L_0x005b
            char r7 = r3[r5]     // Catch:{ all -> 0x0075 }
            char r8 = r3[r2]     // Catch:{ all -> 0x0075 }
            int r9 = r8 + r4
            int r10 = r8 << 4
            char r11 = onInstallConversionFailureNative     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r10 = r8 >>> 5
            char r11 = onInstallConversionDataLoadedNative     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 - r9
            char r7 = (char) r7     // Catch:{ all -> 0x0075 }
            r3[r5] = r7     // Catch:{ all -> 0x0075 }
            int r9 = r7 + r4
            int r10 = r7 << 4
            char r11 = onAppOpenAttributionNative     // Catch:{ all -> 0x0075 }
            int r10 = r10 + r11
            r9 = r9 ^ r10
            int r7 = r7 >>> 5
            char r10 = AppsFlyer2dXConversionCallback     // Catch:{ all -> 0x0075 }
            int r7 = r7 + r10
            r7 = r7 ^ r9
            int r8 = r8 - r7
            char r7 = (char) r8     // Catch:{ all -> 0x0075 }
            r3[r2] = r7     // Catch:{ all -> 0x0075 }
            r7 = 40503(0x9e37, float:5.6757E-41)
            int r4 = r4 - r7
            int r6 = r6 + 1
            goto L_0x0028
        L_0x005b:
            int r4 = com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0075 }
            char r6 = r3[r2]     // Catch:{ all -> 0x0075 }
            r1[r4] = r6     // Catch:{ all -> 0x0075 }
            int r6 = r4 + 1
            char r5 = r3[r5]     // Catch:{ all -> 0x0075 }
            r1[r6] = r5     // Catch:{ all -> 0x0075 }
            int r4 = r4 + 2
            com.appsflyer.internal.AFg1lSDK.AFInAppEventParameterName = r4     // Catch:{ all -> 0x0075 }
            goto L_0x0014
        L_0x006c:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x0075 }
            r12.<init>(r1, r2, r13)     // Catch:{ all -> 0x0075 }
            monitor-exit(r0)     // Catch:{ all -> 0x0075 }
            r14[r2] = r12
            return
        L_0x0075:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1bSDK.values(java.lang.String, int, java.lang.Object[]):void");
    }
}
