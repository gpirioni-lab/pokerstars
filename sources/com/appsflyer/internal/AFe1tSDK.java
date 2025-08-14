package com.appsflyer.internal;

import android.annotation.SuppressLint;
import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.os.SystemClock;
import android.view.WindowManager;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFa1gSDK;
import com.appsflyer.internal.AFb1cSDK;
import com.appsflyer.internal.AFc1tSDK;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.upstream.CmcdHeadersFactory;
import com.pokerstars.mpsrv.mpsrvConstants;
import com.sumsub.sentry.Device;
import com.urbanairship.util.Attributes;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.jvm.functions.Function0;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import sk.m;
import sk.y;

public final class AFe1tSDK implements AFe1rSDK {
    private static char[] AppsFlyer2dXConversionCallback = {'1', 'e', 'V', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'j', 'l', 'e', 'g', 'm', 'r', 's', '`', 'V', 'k', 'q', '2', 'i', 'g', 'i', 'j'};
    private static int init = 0;
    private static int onAppOpenAttributionNative = 1;
    @NotNull
    private final AFb1cSDK AFInAppEventParameterName;
    @NotNull
    private final Context AFInAppEventType;
    @NotNull
    private final AFf1cSDK AFKeystoreWrapper;
    @NotNull
    private final AFa1gSDK AFLogger;
    @NotNull
    private final AFb1xSDK AFLogger$LogLevel;
    @NotNull
    private final m AFVersionDeclaration = o.a(AnonymousClass2.valueOf);
    @NotNull
    private final AFb1gSDK afDebugLog;
    @NotNull
    private final AFe1pSDK afErrorLog;
    @NotNull
    private final m afErrorLogForExcManagerOnly = o.a(AnonymousClass1.AFInAppEventType);
    @NotNull
    private final AFb1fSDK afInfoLog;
    @NotNull
    private final AFe1hSDK afRDLog;
    @NotNull
    private final AFb1tSDK afWarnLog;
    @NotNull
    private final AFc1zSDK getLevel;
    @NotNull
    private final AFa1kSDK valueOf;
    @NotNull
    private final AFf1tSDK values;

    public AFe1tSDK(@NotNull Context context, @NotNull AFf1tSDK aFf1tSDK, @NotNull AFb1cSDK aFb1cSDK, @NotNull AFf1cSDK aFf1cSDK, @NotNull AFa1kSDK aFa1kSDK, @NotNull AFe1hSDK aFe1hSDK, @NotNull AFb1fSDK aFb1fSDK, @NotNull AFb1gSDK aFb1gSDK, @NotNull AFa1gSDK aFa1gSDK, @NotNull AFe1pSDK aFe1pSDK, @NotNull AFb1xSDK aFb1xSDK, @NotNull AFc1zSDK aFc1zSDK, @NotNull AFb1tSDK aFb1tSDK) {
        this.AFInAppEventType = context;
        this.values = aFf1tSDK;
        this.AFInAppEventParameterName = aFb1cSDK;
        this.AFKeystoreWrapper = aFf1cSDK;
        this.valueOf = aFa1kSDK;
        this.afRDLog = aFe1hSDK;
        this.afInfoLog = aFb1fSDK;
        this.afDebugLog = aFb1gSDK;
        this.AFLogger = aFa1gSDK;
        this.afErrorLog = aFe1pSDK;
        this.AFLogger$LogLevel = aFb1xSDK;
        this.getLevel = aFc1zSDK;
        this.afWarnLog = aFb1tSDK;
    }

    private final AppsFlyerProperties AFInAppEventParameterName() {
        int i10 = init + 27;
        onAppOpenAttributionNative = i10 % 128;
        if ((i10 % 2 == 0 ? 'B' : 28) != 'B') {
            AppsFlyerProperties appsFlyerProperties = (AppsFlyerProperties) this.AFVersionDeclaration.getValue();
            int i11 = onAppOpenAttributionNative + 113;
            init = i11 % 128;
            if ((i11 % 2 != 0 ? 'E' : '&') != 'E') {
                return appsFlyerProperties;
            }
            throw null;
        }
        AppsFlyerProperties appsFlyerProperties2 = (AppsFlyerProperties) this.AFVersionDeclaration.getValue();
        throw null;
    }

    private final SimpleDateFormat AFInAppEventType() {
        int i10 = init + 63;
        onAppOpenAttributionNative = i10 % 128;
        if ((i10 % 2 == 0 ? '%' : 'H') != '%') {
            return (SimpleDateFormat) this.afErrorLogForExcManagerOnly.getValue();
        }
        SimpleDateFormat simpleDateFormat = (SimpleDateFormat) this.afErrorLogForExcManagerOnly.getValue();
        throw null;
    }

    private void AFLogger(@NotNull Map<String, Object> map) {
        int i10 = init + 105;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        String string = AFInAppEventParameterName().getString(AppsFlyerProperties.ONELINK_ID);
        String string2 = AFInAppEventParameterName().getString(AppsFlyerProperties.ONELINK_VERSION);
        if (string != null) {
            map.put("onelink_id", string);
        }
        if ((string2 != null ? 8 : 'W') == 8) {
            int i12 = init + 81;
            onAppOpenAttributionNative = i12 % 128;
            char c10 = i12 % 2 == 0 ? 'D' : 26;
            map.put("onelink_ver", string2);
            if (c10 != 26) {
                int i13 = 22 / 0;
            }
        }
    }

    private static void AFLogger$LogLevel(@NotNull Map<String, Object> map) {
        String values2 = AFb1rSDK.values();
        String AFKeystoreWrapper2 = AFb1rSDK.AFKeystoreWrapper();
        if (!(values2 == null || AFKeystoreWrapper2 == null)) {
            if ((Integer.parseInt(AFKeystoreWrapper2) > 0 ? 'H' : 'I') == 'H') {
                int i10 = init + 31;
                onAppOpenAttributionNative = i10 % 128;
                if ((i10 % 2 == 0 ? '7' : 21) != '7') {
                    map.put("reinstallCounter", AFKeystoreWrapper2);
                    map.put("originalAppsflyerId", values2);
                } else {
                    map.put("reinstallCounter", AFKeystoreWrapper2);
                    map.put("originalAppsflyerId", values2);
                    throw null;
                }
            }
        }
        int i11 = init + 107;
        onAppOpenAttributionNative = i11 % 128;
        int i12 = i11 % 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d1 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean AFVersionDeclaration() {
        /*
            r10 = this;
            int r0 = init
            int r0 = r0 + 31
            int r1 = r0 % 128
            onAppOpenAttributionNative = r1
            int r0 = r0 % 2
            java.lang.String r1 = "Failed collecting ivc data"
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L_0x0011
            goto L_0x0070
        L_0x0011:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 23
            r5 = 11
            if (r0 < r4) goto L_0x001c
            r0 = 11
            goto L_0x001e
        L_0x001c:
            r0 = 29
        L_0x001e:
            if (r0 == r5) goto L_0x0070
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Enumeration r4 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch:{ Exception -> 0x006a }
            java.util.ArrayList r4 = java.util.Collections.list(r4)     // Catch:{ Exception -> 0x006a }
            java.util.Iterator r4 = r4.iterator()     // Catch:{ Exception -> 0x006a }
        L_0x0031:
            boolean r5 = r4.hasNext()     // Catch:{ Exception -> 0x006a }
            if (r5 == 0) goto L_0x0039
            r5 = 0
            goto L_0x003a
        L_0x0039:
            r5 = 1
        L_0x003a:
            if (r5 == r2) goto L_0x0059
            java.lang.Object r5 = r4.next()     // Catch:{ Exception -> 0x006a }
            java.net.NetworkInterface r5 = (java.net.NetworkInterface) r5     // Catch:{ Exception -> 0x006a }
            boolean r6 = r5.isUp()     // Catch:{ Exception -> 0x006a }
            r7 = 85
            if (r6 == 0) goto L_0x004d
            r6 = 98
            goto L_0x004f
        L_0x004d:
            r6 = 85
        L_0x004f:
            if (r6 == r7) goto L_0x0031
            java.lang.String r5 = r5.getName()     // Catch:{ Exception -> 0x006a }
            r0.add(r5)     // Catch:{ Exception -> 0x006a }
            goto L_0x0031
        L_0x0059:
            java.lang.String r2 = "tun0"
            boolean r0 = r0.contains(r2)     // Catch:{ Exception -> 0x006a }
            int r1 = onAppOpenAttributionNative
            int r1 = r1 + 49
            int r2 = r1 % 128
            init = r2
            int r1 = r1 % 2
            return r0
        L_0x006a:
            r0 = move-exception
            com.appsflyer.AFLogger.afErrorLog(r1, r0)
            goto L_0x00e0
        L_0x0070:
            android.content.Context r0 = r10.AFInAppEventType     // Catch:{ Exception -> 0x00dc }
            java.lang.String r4 = "connectivity"
            java.lang.Object r0 = r0.getSystemService(r4)     // Catch:{ Exception -> 0x00dc }
            if (r0 == 0) goto L_0x00d4
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0     // Catch:{ Exception -> 0x00dc }
            android.net.Network[] r4 = r0.getAllNetworks()     // Catch:{ Exception -> 0x00dc }
            int r5 = r4.length     // Catch:{ Exception -> 0x00dc }
            r6 = 0
        L_0x0082:
            r7 = 73
            if (r6 >= r5) goto L_0x0089
            r8 = 73
            goto L_0x008b
        L_0x0089:
            r8 = 93
        L_0x008b:
            if (r8 == r7) goto L_0x008e
            return r3
        L_0x008e:
            r7 = r4[r6]     // Catch:{ Exception -> 0x00dc }
            android.net.NetworkCapabilities r7 = r0.getNetworkCapabilities(r7)     // Catch:{ Exception -> 0x00dc }
            if (r7 == 0) goto L_0x00b3
            int r8 = onAppOpenAttributionNative
            int r8 = r8 + 13
            int r9 = r8 % 128
            init = r9
            int r8 = r8 % 2
            r8 = 4
            boolean r8 = r7.hasTransport(r8)     // Catch:{ Exception -> 0x00dc }
            if (r8 != r2) goto L_0x00b3
            int r8 = onAppOpenAttributionNative
            int r8 = r8 + 37
            int r9 = r8 % 128
            init = r9
            int r8 = r8 % 2
            r8 = 1
            goto L_0x00b4
        L_0x00b3:
            r8 = 0
        L_0x00b4:
            if (r8 == 0) goto L_0x00d1
            r8 = 15
            boolean r7 = r7.hasCapability(r8)     // Catch:{ Exception -> 0x00dc }
            if (r7 != 0) goto L_0x00d1
            int r0 = onAppOpenAttributionNative
            int r0 = r0 + 83
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            int r1 = r1 + 37
            int r0 = r1 % 128
            onAppOpenAttributionNative = r0
            int r1 = r1 % 2
            return r2
        L_0x00d1:
            int r6 = r6 + 1
            goto L_0x0082
        L_0x00d4:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ Exception -> 0x00dc }
            java.lang.String r2 = "null cannot be cast to non-null type android.net.ConnectivityManager"
            r0.<init>(r2)     // Catch:{ Exception -> 0x00dc }
            throw r0     // Catch:{ Exception -> 0x00dc }
        L_0x00dc:
            r0 = move-exception
            com.appsflyer.AFLogger.afErrorLog(r1, r0)
        L_0x00e0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.AFVersionDeclaration():boolean");
    }

    private void AppsFlyer2dXConversionCallback(@NotNull Map<String, Object> map) {
        char c10;
        char c11;
        try {
            String valueOf2 = AFa1aSDK.valueOf(this.getLevel, this.afInfoLog);
            if (valueOf2 != null) {
                c11 = 26;
            } else {
                c11 = 25;
            }
            if (c11 != 25) {
                int i10 = onAppOpenAttributionNative + 39;
                init = i10 % 128;
                if (i10 % 2 == 0) {
                    map.put("uid", valueOf2);
                    return;
                } else {
                    map.put("uid", valueOf2);
                    throw null;
                }
            }
        } catch (Throwable th2) {
            StringBuilder sb2 = new StringBuilder("ERROR: could not get uid ");
            sb2.append(th2.getMessage());
            AFLogger.afErrorLog(sb2.toString(), th2);
        }
        int i11 = onAppOpenAttributionNative + 21;
        init = i11 % 128;
        if (i11 % 2 != 0) {
            c10 = '+';
        } else {
            c10 = 26;
        }
        if (c10 != 26) {
            throw null;
        }
    }

    private final void afDebugLog(Map<String, Object> map) {
        String str;
        int i10 = init + 99;
        onAppOpenAttributionNative = i10 % 128;
        boolean z10 = true;
        boolean z11 = false;
        if (i10 % 2 == 0) {
            AFb1cSDK.AFa1ySDK valueOf2 = this.AFInAppEventParameterName.valueOf(this.AFInAppEventType);
            float f10 = valueOf2.AFInAppEventType;
            str = valueOf2.valueOf;
            map.put("btl", String.valueOf(f10));
            int i11 = 70 / 0;
            if (str != null) {
                z11 = true;
            }
            if (!z11) {
                return;
            }
        } else {
            AFb1cSDK.AFa1ySDK valueOf3 = this.AFInAppEventParameterName.valueOf(this.AFInAppEventType);
            float f11 = valueOf3.AFInAppEventType;
            str = valueOf3.valueOf;
            map.put("btl", String.valueOf(f11));
            if (str == null) {
                z10 = false;
            }
            if (!z10) {
                return;
            }
        }
        int i12 = init + 61;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
        map.put("btch", str);
        int i14 = init + 3;
        onAppOpenAttributionNative = i14 % 128;
        int i15 = i14 % 2;
    }

    private boolean afErrorLog() {
        int i10 = init + 77;
        onAppOpenAttributionNative = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 == 0) {
            this.afInfoLog.values("appsFlyerCount");
            throw null;
        } else if (this.afInfoLog.values("appsFlyerCount")) {
            return false;
        } else {
            int i11 = onAppOpenAttributionNative + 85;
            init = i11 % 128;
            if (i11 % 2 != 0) {
                z10 = true;
            }
            if (!z10) {
                return true;
            }
            throw null;
        }
    }

    private String afErrorLogForExcManagerOnly() {
        String string = AFInAppEventParameterName().getString("preInstallName");
        boolean z10 = false;
        if (string != null) {
            int i10 = onAppOpenAttributionNative + 1;
            init = i10 % 128;
            if (i10 % 2 == 0) {
                z10 = true;
            }
            if (z10) {
                return string;
            }
            throw null;
        }
        if (this.afInfoLog.values("preInstallName")) {
            string = this.afInfoLog.AFKeystoreWrapper("preInstallName", (String) null);
            int i11 = init + 85;
            onAppOpenAttributionNative = i11 % 128;
            int i12 = i11 % 2;
        } else {
            if (!afErrorLog()) {
                z10 = true;
            }
            if (!z10) {
                string = AFLogger$LogLevel();
                if ((string == null ? '$' : '[') != '[') {
                    string = values("AF_PRE_INSTALL_NAME");
                }
            }
            if (string != null) {
                int i13 = init + 29;
                onAppOpenAttributionNative = i13 % 128;
                if (i13 % 2 != 0) {
                    this.afInfoLog.values("preInstallName", string);
                } else {
                    this.afInfoLog.values("preInstallName", string);
                    throw null;
                }
            }
        }
        if (string != null) {
            AFInAppEventParameterName().set("preInstallName", string);
        }
        return string;
    }

    @NotNull
    private static String afInfoLog() {
        long j10;
        long j11;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getAbsolutePath());
        int i10 = init + 89;
        onAppOpenAttributionNative = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 17 : 31) != 17) {
            j11 = statFs.getBlockSizeLong();
            j10 = statFs.getAvailableBlocksLong() * j11;
        } else {
            j11 = statFs.getBlockSizeLong();
            j10 = statFs.getAvailableBlocksLong() + j11;
        }
        double pow = Math.pow(2.0d, 20.0d);
        long blockCountLong = (long) (((double) (statFs.getBlockCountLong() * j11)) / pow);
        StringBuilder sb2 = new StringBuilder();
        sb2.append((long) (((double) j10) / pow));
        sb2.append('/');
        sb2.append(blockCountLong);
        String obj = sb2.toString();
        int i11 = init + 67;
        onAppOpenAttributionNative = i11 % 128;
        int i12 = i11 % 2;
        return obj;
    }

    private String afRDLog() {
        String string = AFInAppEventParameterName().getString(AppsFlyerProperties.AF_STORE_FROM_API);
        if (string == null) {
            int i10 = onAppOpenAttributionNative + 31;
            init = i10 % 128;
            int i11 = i10 % 2;
            string = values("AF_STORE");
        }
        int i12 = init + 119;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
        return string;
    }

    private final void afWarnLog(Map<String, Object> map) {
        char c10;
        UiModeManager uiModeManager;
        char c11;
        if (Build.VERSION.SDK_INT >= 23) {
            c10 = 'a';
        } else {
            c10 = 'G';
        }
        if (c10 != 'a') {
            uiModeManager = (UiModeManager) this.AFInAppEventType.getSystemService("uimode");
        } else {
            uiModeManager = (UiModeManager) this.AFInAppEventType.getSystemService(UiModeManager.class);
            int i10 = init + 79;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
        }
        if (uiModeManager != null) {
            c11 = 4;
        } else {
            c11 = '*';
        }
        if (c11 != '*' && uiModeManager.getCurrentModeType() == 4) {
            map.put("tv", Boolean.TRUE);
        }
        int i12 = init + 31;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
    }

    private void getLevel(@NotNull Map<String, Object> map) {
        long j10;
        long AFInAppEventParameterName2 = this.afInfoLog.AFInAppEventParameterName("AppsFlyerTimePassedSincePrevLaunch", 0);
        long currentTimeMillis = System.currentTimeMillis();
        this.afInfoLog.AFInAppEventType("AppsFlyerTimePassedSincePrevLaunch", currentTimeMillis);
        if (!(AFInAppEventParameterName2 <= 0)) {
            int i10 = onAppOpenAttributionNative + 123;
            int i11 = i10 % 128;
            init = i11;
            int i12 = i10 % 2;
            j10 = (currentTimeMillis - AFInAppEventParameterName2) / 1000;
            int i13 = i11 + 15;
            onAppOpenAttributionNative = i13 % 128;
            int i14 = i13 % 2;
        } else {
            j10 = -1;
            int i15 = onAppOpenAttributionNative + 77;
            init = i15 % 128;
            int i16 = i15 % 2;
        }
        map.put("timepassedsincelastlaunch", String.valueOf(j10));
    }

    private void init(@NotNull Map<String, Object> map) {
        int i10 = onAppOpenAttributionNative + 61;
        init = i10 % 128;
        if (i10 % 2 != 0) {
            map.putAll(this.afWarnLog.AFKeystoreWrapper());
            int i11 = 88 / 0;
        } else {
            map.putAll(this.afWarnLog.AFKeystoreWrapper());
        }
        int i12 = onAppOpenAttributionNative + 57;
        init = i12 % 128;
        int i13 = i12 % 2;
    }

    private static void onAppOpenAttributionNative(@NotNull Map<String, Object> map) {
        char c10;
        int i10 = onAppOpenAttributionNative + 99;
        init = i10 % 128;
        if (i10 % 2 != 0) {
            c10 = '5';
        } else {
            c10 = '7';
        }
        if (c10 == '7') {
            try {
                map.put("lang", Locale.getDefault().getDisplayLanguage());
            } catch (Exception e10) {
                AFLogger.afErrorLog("Exception while collecting display language name. ", e10);
            }
            try {
                map.put("lang_code", Locale.getDefault().getLanguage());
            } catch (Exception e11) {
                AFLogger.afErrorLog("Exception while collecting display language code. ", e11);
            }
            try {
                map.put(Attributes.COUNTRY, Locale.getDefault().getCountry());
                int i11 = onAppOpenAttributionNative + 101;
                init = i11 % 128;
                int i12 = i11 % 2;
            } catch (Exception e12) {
                AFLogger.afErrorLog("Exception while collecting country name. ", e12);
            }
        } else {
            map.put("lang", Locale.getDefault().getDisplayLanguage());
            throw null;
        }
    }

    private void onAttributionFailureNative(@NotNull Map<String, Object> map) {
        boolean z10;
        int i10 = onAppOpenAttributionNative + 123;
        init = i10 % 128;
        int i11 = i10 % 2;
        AFc1tSDK.AFa1wSDK AFInAppEventParameterName2 = AFa1eSDK.AFInAppEventParameterName(this.AFInAppEventType.getContentResolver());
        boolean z11 = false;
        if (AFInAppEventParameterName2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            map.put("amazon_aid", AFInAppEventParameterName2.AFInAppEventParameterName);
            map.put("amazon_aid_limit", String.valueOf(AFInAppEventParameterName2.AFInAppEventType));
            int i12 = init + 11;
            onAppOpenAttributionNative = i12 % 128;
            if (i12 % 2 == 0) {
                z11 = true;
            }
            if (z11) {
                throw null;
            }
        }
    }

    private void onDeepLinkingNative(@NotNull Map<String, Object> map) {
        char c10;
        int i10 = init + 21;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        if (this.afInfoLog.values("is_stop_tracking_used")) {
            c10 = 'W';
        } else {
            c10 = '7';
        }
        if (c10 != '7') {
            int i12 = onAppOpenAttributionNative + 83;
            init = i12 % 128;
            int i13 = i12 % 2;
            map.put("istu", String.valueOf(this.afInfoLog.AFInAppEventType("is_stop_tracking_used")));
        }
        int i14 = onAppOpenAttributionNative + 95;
        init = i14 % 128;
        int i15 = i14 % 2;
    }

    private void onInstallConversionDataLoadedNative(@NotNull Map<String, Object> map) {
        boolean z10;
        int i10 = onAppOpenAttributionNative + 93;
        init = i10 % 128;
        boolean z11 = false;
        if (i10 % 2 != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            String string = AFInAppEventParameterName().getString(AppsFlyerProperties.EXTENSION);
            if (string == null || string.length() == 0) {
                z11 = true;
            }
            if (!z11) {
                map.put(AppsFlyerProperties.EXTENSION, string);
                int i11 = init + 115;
                onAppOpenAttributionNative = i11 % 128;
                int i12 = i11 % 2;
                return;
            }
            return;
        }
        AFInAppEventParameterName().getString(AppsFlyerProperties.EXTENSION);
        throw null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0030, code lost:
        if (r1 != true) goto L_0x0042;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0098 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0099  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void onInstallConversionFailureNative(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7) {
        /*
            r6 = this;
            com.appsflyer.internal.AFb1gSDK r0 = r6.afDebugLog
            java.lang.String r0 = r0.AFKeystoreWrapper()
            com.appsflyer.internal.AFb1fSDK r1 = r6.afInfoLog
            java.lang.String r1 = values((com.appsflyer.internal.AFb1fSDK) r1, (java.lang.String) r0)
            r2 = 38
            if (r1 == 0) goto L_0x0013
            r3 = 38
            goto L_0x0014
        L_0x0013:
            r3 = 3
        L_0x0014:
            r4 = 0
            r5 = 1
            if (r3 == r2) goto L_0x0019
            goto L_0x001f
        L_0x0019:
            boolean r2 = kotlin.jvm.internal.Intrinsics.a(r1, r0)
            if (r2 == 0) goto L_0x0033
        L_0x001f:
            if (r1 != 0) goto L_0x0042
            int r1 = init
            int r1 = r1 + 53
            int r2 = r1 % 128
            onAppOpenAttributionNative = r2
            int r1 = r1 % 2
            if (r0 == 0) goto L_0x002f
            r1 = 1
            goto L_0x0030
        L_0x002f:
            r1 = 0
        L_0x0030:
            if (r1 == r5) goto L_0x0033
            goto L_0x0042
        L_0x0033:
            java.lang.String r1 = "af_latestchannel"
            r7.put(r1, r0)
            int r0 = init
            int r0 = r0 + 85
            int r1 = r0 % 128
            onAppOpenAttributionNative = r1
            int r0 = r0 % 2
        L_0x0042:
            java.lang.String r0 = r6.afDebugLog()
            if (r0 == 0) goto L_0x0076
            int r1 = onAppOpenAttributionNative
            int r1 = r1 + 123
            int r2 = r1 % 128
            init = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L_0x0056
            r1 = 1
            goto L_0x0057
        L_0x0056:
            r1 = 0
        L_0x0057:
            java.lang.String r2 = "af_installstore"
            if (r1 == r5) goto L_0x0067
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLowerCase(r1)
            r7.put(r2, r0)
            goto L_0x0076
        L_0x0067:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLowerCase(r1)
            r7.put(r2, r0)
            r7 = 0
            throw r7     // Catch:{ all -> 0x0074 }
        L_0x0074:
            r7 = move-exception
            throw r7
        L_0x0076:
            java.lang.String r0 = r6.afErrorLogForExcManagerOnly()
            if (r0 == 0) goto L_0x0089
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "af_preinstall_name"
            r7.put(r1, r0)
        L_0x0089:
            java.lang.String r0 = r6.afRDLog()
            r1 = 79
            if (r0 == 0) goto L_0x0094
            r2 = 79
            goto L_0x0096
        L_0x0094:
            r2 = 61
        L_0x0096:
            if (r2 == r1) goto L_0x0099
            return
        L_0x0099:
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "af_currentstore"
            r7.put(r1, r0)
            int r7 = onAppOpenAttributionNative
            int r7 = r7 + 55
            int r0 = r7 % 128
            init = r0
            int r7 = r7 % 2
            r0 = 90
            if (r7 == 0) goto L_0x00b7
            r7 = 58
            goto L_0x00b9
        L_0x00b7:
            r7 = 90
        L_0x00b9:
            if (r7 == r0) goto L_0x00c1
            r7 = 50
            int r7 = r7 / r4
            return
        L_0x00bf:
            r7 = move-exception
            throw r7
        L_0x00c1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.onInstallConversionFailureNative(java.util.Map):void");
    }

    private void onResponseErrorNative(@NotNull Map<String, Object> map) {
        boolean z10;
        char c10;
        String str = this.afErrorLog.values;
        boolean z11 = false;
        if (str != null) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10 || str.length() == 0) {
            int i10 = init + 107;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
            z11 = true;
        }
        if (!z11) {
            c10 = 3;
        } else {
            c10 = 1;
        }
        if (c10 != 1) {
            map.put("appsflyerKey", str);
        }
        int i12 = onAppOpenAttributionNative + 67;
        init = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
    }

    private void onResponseNative(@NotNull Map<String, Object> map) {
        char c10;
        int i10 = init + 55;
        onAppOpenAttributionNative = i10 % 128;
        if (i10 % 2 == 0) {
            c10 = 30;
        } else {
            c10 = 'M';
        }
        if (c10 != 30) {
            boolean values2 = AFe1sSDK.values(this.AFInAppEventType);
            AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(values2)));
            if (!values2) {
                map.put("tokenRefreshConfigured", Boolean.FALSE);
                int i11 = init + 103;
                onAppOpenAttributionNative = i11 % 128;
                int i12 = i11 % 2;
            }
            map.put("registeredUninstall", Boolean.valueOf(AFe1sSDK.AFKeystoreWrapper(this.afInfoLog)));
            return;
        }
        AFLogger.afDebugLog("didConfigureTokenRefreshService=".concat(String.valueOf(AFe1sSDK.values(this.AFInAppEventType))));
        throw null;
    }

    private final void valueOf(Map<String, Object> map) {
        try {
            boolean z10 = false;
            long j10 = this.AFInAppEventType.getPackageManager().getPackageInfo(this.AFInAppEventType.getPackageName(), 0).firstInstallTime;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd_HHmmssZ", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            map.put("installDate", simpleDateFormat.format(new Date(j10)));
            int i10 = init + 43;
            onAppOpenAttributionNative = i10 % 128;
            if (i10 % 2 == 0) {
                z10 = true;
            }
            if (z10) {
                throw null;
            }
        } catch (Exception e10) {
            AFLogger.afErrorLog("Exception while collecting install date. ", e10);
        }
    }

    private String values() throws CertificateException, NoSuchAlgorithmException, PackageManager.NameNotFoundException {
        int i10 = onAppOpenAttributionNative + 95;
        init = i10 % 128;
        if ((i10 % 2 != 0 ? ';' : ')') == ')') {
            String AFInAppEventParameterName2 = AFa1fSDK.AFInAppEventParameterName(this.AFInAppEventType.getApplicationContext().getPackageManager(), this.AFInAppEventType.getApplicationContext().getPackageName());
            int i11 = onAppOpenAttributionNative + 1;
            init = i11 % 128;
            if ((i11 % 2 != 0 ? Matrix.MATRIX_TYPE_RANDOM_REGULAR : 'K') != 'R') {
                return AFInAppEventParameterName2;
            }
            throw null;
        }
        AFa1fSDK.AFInAppEventParameterName(this.AFInAppEventType.getApplicationContext().getPackageManager(), this.AFInAppEventType.getApplicationContext().getPackageName());
        throw null;
    }

    public final void AFKeystoreWrapper(@NotNull Map<String, Object> map, boolean z10, @NotNull Function0<String> function0) {
        int i10 = onAppOpenAttributionNative + 15;
        init = i10 % 128;
        int i11 = i10 % 2;
        valueOf(map);
        AFInAppEventParameterName(map);
        onInstallConversionFailureNative(map);
        values(map, z10);
        AFInAppEventParameterName(map, function0);
        int i12 = init + 11;
        onAppOpenAttributionNative = i12 % 128;
        if ((i12 % 2 == 0 ? '.' : 'T') == '.') {
            throw null;
        }
    }

    private final void afErrorLog(Map<String, Object> map) {
        boolean z10 = true;
        if (!AFInAppEventParameterName().isOtherSdkStringDisabled()) {
            int i10 = onAppOpenAttributionNative + 1;
            init = i10 % 128;
            if (i10 % 2 == 0) {
                z10 = false;
            }
            if (z10) {
                map.put("batteryLevel", String.valueOf(this.AFInAppEventParameterName.valueOf(this.AFInAppEventType).AFInAppEventType));
                int i11 = 85 / 0;
            } else {
                map.put("batteryLevel", String.valueOf(this.AFInAppEventParameterName.valueOf(this.AFInAppEventType).AFInAppEventType));
            }
            int i12 = init + 39;
            onAppOpenAttributionNative = i12 % 128;
            int i13 = i12 % 2;
        }
    }

    public final void AFInAppEventParameterName(@NotNull AFa1tSDK aFa1tSDK, String str, AFb1hSDK aFb1hSDK) {
        int i10 = init + 61;
        onAppOpenAttributionNative = i10 % 128;
        if (!(i10 % 2 == 0)) {
            Map<String, Object> AFKeystoreWrapper2 = aFa1tSDK.AFKeystoreWrapper();
            if (aFa1tSDK.AFInAppEventParameterName()) {
                AFKeystoreWrapper(AFKeystoreWrapper2, aFa1tSDK.afRDLog, str, aFb1hSDK);
                int i11 = onAppOpenAttributionNative + 15;
                init = i11 % 128;
                int i12 = i11 % 2;
            } else {
                AFInAppEventType(AFKeystoreWrapper2, aFa1tSDK.afErrorLog);
            }
            onResponseErrorNative(AFKeystoreWrapper2);
            AFLogger$LogLevel(AFKeystoreWrapper2);
            init(AFKeystoreWrapper2);
            onInstallConversionDataLoadedNative(AFKeystoreWrapper2);
            AppsFlyer2dXConversionCallback(AFKeystoreWrapper2);
            valueOf(AFKeystoreWrapper2, aFa1tSDK.AFInAppEventParameterName());
            onResponseNative(AFKeystoreWrapper2);
            onDeepLinkingNative(AFKeystoreWrapper2);
            valueOf(AFKeystoreWrapper2, aFa1tSDK);
            AFKeystoreWrapper2.put("af_events_api", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            return;
        }
        aFa1tSDK.AFKeystoreWrapper();
        aFa1tSDK.AFInAppEventParameterName();
        throw null;
    }

    public final void AFInAppEventType(@NotNull AFa1tSDK aFa1tSDK, int i10, String str) {
        int i11 = init + 51;
        onAppOpenAttributionNative = i11 % 128;
        int i12 = i11 % 2;
        Map<String, Object> AFKeystoreWrapper2 = aFa1tSDK.AFKeystoreWrapper();
        AFKeystoreWrapper(AFKeystoreWrapper2, aFa1tSDK.AFInAppEventParameterName(), i10);
        AFKeystoreWrapper(aFa1tSDK, AFKeystoreWrapper2);
        afRDLog(AFKeystoreWrapper2);
        AFInAppEventType(AFKeystoreWrapper2);
        onAppOpenAttributionNative(AFKeystoreWrapper2);
        values(AFKeystoreWrapper2);
        values(AFKeystoreWrapper2, str);
        onAttributionFailureNative(AFKeystoreWrapper2);
        AFKeystoreWrapper2.put("ivc", Boolean.valueOf(AFVersionDeclaration()));
        AFKeystoreWrapper2.put("cell", n0.l(y.a("mcc", Integer.valueOf(this.AFInAppEventType.getResources().getConfiguration().mcc)), y.a("mnc", Integer.valueOf(this.AFInAppEventType.getResources().getConfiguration().mnc))));
        AFKeystoreWrapper2.put("sig", values());
        AFKeystoreWrapper2.put("last_boot_time", Long.valueOf(valueOf()));
        AFKeystoreWrapper2.put("disk", afInfoLog());
        int i13 = onAppOpenAttributionNative + 17;
        init = i13 % 128;
        if ((i13 % 2 != 0 ? '5' : 'c') == '5') {
            throw null;
        }
    }

    public final void values(@NotNull Map<String, Object> map) {
        boolean z10 = false;
        boolean z11 = AFInAppEventParameterName().getBoolean(AppsFlyerProperties.DISABLE_NETWORK_DATA, false);
        AFa1gSDK.AFa1zSDK AFKeystoreWrapper2 = this.AFLogger.AFKeystoreWrapper(this.AFInAppEventType);
        map.put("network", AFKeystoreWrapper2.values);
        if (z11) {
            int i10 = init + 47;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
            return;
        }
        String str = AFKeystoreWrapper2.valueOf;
        if (!(str == null)) {
            map.put("operator", str);
        }
        String str2 = AFKeystoreWrapper2.AFInAppEventParameterName;
        if (str2 == null) {
            z10 = true;
        }
        if (!z10) {
            int i12 = onAppOpenAttributionNative + 93;
            init = i12 % 128;
            int i13 = i12 % 2;
            map.put("carrier", str2);
        }
    }

    private static void afRDLog(@NotNull Map<String, Object> map) {
        int i10 = onAppOpenAttributionNative + 125;
        init = i10 % 128;
        int i11 = i10 % 2;
        Object[] objArr = new Object[1];
        values("\u0000\u0000\u0001\u0001\u0000", new int[]{15, 5, 0, 0}, true, objArr);
        map.put(((String) objArr[0]).intern(), Build.BRAND);
        map.put(Device.F, Build.DEVICE);
        map.put("product", Build.PRODUCT);
        map.put("sdk", String.valueOf(Build.VERSION.SDK_INT));
        map.put("model", Build.MODEL);
        map.put("deviceType", Build.TYPE);
        int i12 = onAppOpenAttributionNative + 123;
        init = i12 % 128;
        int i13 = i12 % 2;
    }

    private boolean AFLogger() {
        int i10 = init + 117;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        boolean parseBoolean = Boolean.parseBoolean(this.afInfoLog.AFKeystoreWrapper("sentSuccessfully", (String) null));
        int i12 = init + 59;
        onAppOpenAttributionNative = i12 % 128;
        if ((i12 % 2 == 0 ? 'O' : ' ') == ' ') {
            return parseBoolean;
        }
        throw null;
    }

    private final void AFKeystoreWrapper(AFa1tSDK aFa1tSDK, Map<String, Object> map) {
        int i10 = onAppOpenAttributionNative + 91;
        init = i10 % 128;
        int i11 = i10 % 2;
        if (!aFa1tSDK.AFInAppEventParameterName()) {
            try {
                map.putAll(this.AFKeystoreWrapper.AFInAppEventParameterName());
                int i12 = onAppOpenAttributionNative + 79;
                init = i12 % 128;
                int i13 = i12 % 2;
            } catch (Exception e10) {
                AFLogger.afErrorLogForExcManagerOnly("error while getting sensors data", e10);
                StringBuilder sb2 = new StringBuilder("Unexpected exception from AFSensorManager: ");
                sb2.append(e10.getMessage());
                AFLogger.afRDLog(sb2.toString());
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean getLevel() {
        /*
            r4 = this;
            int r0 = onAppOpenAttributionNative
            int r0 = r0 + 89
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0010
            r0 = 0
            goto L_0x0011
        L_0x0010:
            r0 = 1
        L_0x0011:
            java.lang.String r3 = "collectAndroidIdForceByUser"
            if (r0 == 0) goto L_0x0020
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventParameterName()
            boolean r0 = r0.getBoolean(r3, r2)
            if (r0 != 0) goto L_0x0041
            goto L_0x002a
        L_0x0020:
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventParameterName()
            boolean r0 = r0.getBoolean(r3, r1)
            if (r0 != 0) goto L_0x0041
        L_0x002a:
            com.appsflyer.AppsFlyerProperties r0 = r4.AFInAppEventParameterName()
            java.lang.String r3 = "collectIMEIForceByUser"
            boolean r0 = r0.getBoolean(r3, r2)
            r3 = 85
            if (r0 == 0) goto L_0x003b
            r0 = 85
            goto L_0x003d
        L_0x003b:
            r0 = 81
        L_0x003d:
            if (r0 == r3) goto L_0x0041
            r0 = 0
            goto L_0x0042
        L_0x0041:
            r0 = 1
        L_0x0042:
            if (r0 != 0) goto L_0x0046
            r0 = 0
            goto L_0x0047
        L_0x0046:
            r0 = 1
        L_0x0047:
            if (r0 == r1) goto L_0x0068
            com.appsflyer.internal.AFa1bSDK.values()
            android.content.Context r0 = r4.AFInAppEventType
            boolean r0 = com.appsflyer.internal.AFa1bSDK.AFInAppEventParameterName((android.content.Context) r0)
            if (r0 != 0) goto L_0x0055
            goto L_0x0068
        L_0x0055:
            int r0 = onAppOpenAttributionNative
            int r0 = r0 + 97
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x0067
            r0 = 72
            int r0 = r0 / r2
            return r2
        L_0x0065:
            r0 = move-exception
            throw r0
        L_0x0067:
            return r2
        L_0x0068:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.getLevel():boolean");
    }

    private static long valueOf() {
        int i10 = onAppOpenAttributionNative + 65;
        init = i10 % 128;
        int i11 = i10 % 2;
        long currentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        int i12 = onAppOpenAttributionNative + 119;
        init = i12 % 128;
        if (!(i12 % 2 != 0)) {
            return currentTimeMillis;
        }
        int i13 = 76 / 0;
        return currentTimeMillis;
    }

    private void valueOf(@NotNull Map<String, Object> map, boolean z10) {
        map.put("platformextension", this.AFLogger$LogLevel.values());
        boolean z11 = false;
        if (!(!z10)) {
            int i10 = init + 3;
            onAppOpenAttributionNative = i10 % 128;
            if (i10 % 2 != 0) {
                map.put("platform_extension_v2", this.values.AFInAppEventParameterName());
            } else {
                map.put("platform_extension_v2", this.values.AFInAppEventParameterName());
                throw null;
            }
        }
        int i11 = onAppOpenAttributionNative + 27;
        init = i11 % 128;
        if (i11 % 2 == 0) {
            z11 = true;
        }
        if (!z11) {
            throw null;
        }
    }

    private final String AFLogger$LogLevel() {
        File AFKeystoreWrapper2 = AFKeystoreWrapper(AFInAppEventType("ro.appsflyer.preinstall.path"));
        boolean z10 = false;
        if (AFKeystoreWrapper(AFKeystoreWrapper2)) {
            int i10 = onAppOpenAttributionNative + 103;
            init = i10 % 128;
            if (i10 % 2 != 0) {
                AFKeystoreWrapper2 = AFKeystoreWrapper(values("AF_PRE_INSTALL_PATH"));
                int i11 = 6 / 0;
            } else {
                AFKeystoreWrapper2 = AFKeystoreWrapper(values("AF_PRE_INSTALL_PATH"));
            }
        }
        if (AFKeystoreWrapper(AFKeystoreWrapper2)) {
            AFKeystoreWrapper2 = AFKeystoreWrapper("/data/local/tmp/pre_install.appsflyer");
        }
        if (!AFKeystoreWrapper(AFKeystoreWrapper2)) {
            z10 = true;
        }
        if (!z10) {
            int i12 = init + 89;
            onAppOpenAttributionNative = i12 % 128;
            if (i12 % 2 != 0) {
                AFKeystoreWrapper2 = AFKeystoreWrapper("/etc/pre_install.appsflyer");
            } else {
                AFKeystoreWrapper("/etc/pre_install.appsflyer");
                throw null;
            }
        }
        if (AFKeystoreWrapper(AFKeystoreWrapper2)) {
            return null;
        }
        return AFInAppEventType(AFKeystoreWrapper2, this.AFInAppEventType.getPackageName());
    }

    private void afInfoLog(@NotNull Map<String, ? extends Object> map) {
        AFe1hSDK aFe1hSDK = this.afRDLog;
        HashMap hashMap = new HashMap(aFe1hSDK.AFKeystoreWrapper);
        aFe1hSDK.AFKeystoreWrapper.clear();
        this.afRDLog.AFInAppEventType.AFInAppEventParameterName("gcd");
        boolean z10 = true;
        if (!(!hashMap.isEmpty())) {
            int i10 = onAppOpenAttributionNative + 33;
            init = i10 % 128;
            int i11 = i10 % 2;
            z10 = false;
        } else {
            int i12 = init + 63;
            onAppOpenAttributionNative = i12 % 128;
            int i13 = i12 % 2;
        }
        if (z10) {
            int i14 = onAppOpenAttributionNative + 43;
            init = i14 % 128;
            if (i14 % 2 != 0) {
                AFa1bSDK.AFInAppEventParameterName((Map<String, Object>) map).put("gcd", hashMap);
                int i15 = 16 / 0;
                return;
            }
            AFa1bSDK.AFInAppEventParameterName((Map<String, Object>) map).put("gcd", hashMap);
        }
    }

    @NotNull
    private String valueOf(@NotNull SimpleDateFormat simpleDateFormat) {
        String str;
        String AFKeystoreWrapper2 = this.afInfoLog.AFKeystoreWrapper("appsFlyerFirstInstall", (String) null);
        if ((AFKeystoreWrapper2 == null ? 'b' : 'F') == 'b') {
            int i10 = init + 123;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
            if (afErrorLog()) {
                AFLogger.afDebugLog("AppsFlyer: first launch detected");
                str = simpleDateFormat.format(new Date());
            } else {
                str = "";
            }
            AFKeystoreWrapper2 = str;
            this.afInfoLog.values("appsFlyerFirstInstall", AFKeystoreWrapper2);
            int i12 = onAppOpenAttributionNative + 121;
            init = i12 % 128;
            int i13 = i12 % 2;
        }
        AFLogger.afInfoLog("AppsFlyer: first launch date: ".concat(String.valueOf(AFKeystoreWrapper2)));
        Object[] objArr = new Object[1];
        values("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{0, 15, 0, 6}, false, objArr);
        ((String) objArr[0]).intern();
        return AFKeystoreWrapper2;
    }

    public final void values(@NotNull Map<String, Object> map, int i10, int i11) {
        int i12 = onAppOpenAttributionNative + 101;
        init = i12 % 128;
        int i13 = i12 % 2;
        map.put("counter", String.valueOf(i10));
        map.put("iaecounter", String.valueOf(i11));
        boolean z10 = false;
        if (!AFLogger()) {
            int i14 = init;
            int i15 = i14 + 39;
            onAppOpenAttributionNative = i15 % 128;
            int i16 = i15 % 2;
            int i17 = i14 + 39;
            onAppOpenAttributionNative = i17 % 128;
            int i18 = i17 % 2;
            z10 = true;
        }
        map.put("isFirstCall", String.valueOf(z10));
    }

    private String afDebugLog() {
        int i10 = onAppOpenAttributionNative + 83;
        init = i10 % 128;
        String str = null;
        if (!(i10 % 2 != 0)) {
            if ((this.afInfoLog.values("INSTALL_STORE") ? '<' : '*') != '*') {
                int i11 = onAppOpenAttributionNative + 31;
                init = i11 % 128;
                int i12 = i11 % 2;
                return this.afInfoLog.AFKeystoreWrapper("INSTALL_STORE", (String) null);
            }
            if (afErrorLog()) {
                str = afRDLog();
                int i13 = init + 15;
                onAppOpenAttributionNative = i13 % 128;
                int i14 = i13 % 2;
            }
            this.afInfoLog.values("INSTALL_STORE", str);
            return str;
        }
        this.afInfoLog.values("INSTALL_STORE");
        throw null;
    }

    public final void AFKeystoreWrapper(@NotNull Map<String, Object> map, AFa1fSDK aFa1fSDK) {
        String[] strArr;
        String string = AFInAppEventParameterName().getString(AppsFlyerProperties.APP_ID);
        if (string != null) {
            int i10 = init + 111;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
            map.put(AppsFlyerProperties.APP_ID, string);
        }
        String string2 = AFInAppEventParameterName().getString(AppsFlyerProperties.CURRENCY_CODE);
        if (string2 != null) {
            if (string2.length() != 3) {
                StringBuilder sb2 = new StringBuilder("WARNING: currency code should be 3 characters!!! '");
                sb2.append(string2);
                sb2.append("' is not a legal value.");
                AFLogger.afWarnLog(sb2.toString());
            }
            map.put("currency", string2);
        }
        String string3 = AFInAppEventParameterName().getString(AppsFlyerProperties.IS_UPDATE);
        if (string3 != null) {
            int i12 = onAppOpenAttributionNative + 39;
            init = i12 % 128;
            if (i12 % 2 != 0) {
                map.put("isUpdate", string3);
                int i13 = 49 / 0;
            } else {
                map.put("isUpdate", string3);
            }
        }
        String string4 = AFInAppEventParameterName().getString(AppsFlyerProperties.ADDITIONAL_CUSTOM_DATA);
        if ((string4 != null ? '\"' : '-') == '\"') {
            int i14 = onAppOpenAttributionNative + 123;
            init = i14 % 128;
            if (i14 % 2 == 0) {
                map.put("customData", string4);
            } else {
                map.put("customData", string4);
                throw null;
            }
        }
        String string5 = AFInAppEventParameterName().getString(AppsFlyerProperties.APP_USER_ID);
        if (string5 != null) {
            int i15 = onAppOpenAttributionNative + 45;
            init = i15 % 128;
            int i16 = i15 % 2;
            map.put("appUserId", string5);
        }
        String string6 = AFInAppEventParameterName().getString(AppsFlyerProperties.USER_EMAILS);
        if (string6 != null) {
            map.put("user_emails", string6);
        }
        if ((aFa1fSDK != null ? 'P' : '3') != '3' && (strArr = aFa1fSDK.AFKeystoreWrapper) != null) {
            int i17 = init + 105;
            onAppOpenAttributionNative = i17 % 128;
            int i18 = i17 % 2;
            map.put("sharing_filter", strArr);
        }
    }

    private void afErrorLogForExcManagerOnly(@NotNull Map<String, Object> map) {
        long j10;
        int i10 = init + 121;
        onAppOpenAttributionNative = i10 % 128;
        if ((i10 % 2 == 0 ? 29 : ':') != 29) {
            j10 = this.afRDLog.AFLogger$LogLevel;
            if ((j10 != 0 ? '.' : 'a') != '.') {
                return;
            }
        } else {
            j10 = this.afRDLog.AFLogger$LogLevel;
            if (j10 == 0) {
                return;
            }
        }
        int i11 = onAppOpenAttributionNative + 67;
        init = i11 % 128;
        if (i11 % 2 == 0) {
            map.put("prev_session_dur", Long.valueOf(j10));
        } else {
            map.put("prev_session_dur", Long.valueOf(j10));
            throw null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e7  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0109  */
    @android.annotation.SuppressLint({"HardwareIds"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void values(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r10, java.lang.String r11) {
        /*
            r9 = this;
            java.lang.String r0 = "use cached AndroidId: "
            com.appsflyer.AppsFlyerProperties r1 = r9.AFInAppEventParameterName()
            java.lang.String r2 = "deviceTrackingDisabled"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            if (r1 == 0) goto L_0x0015
            java.lang.String r11 = "true"
            r10.put(r2, r11)
            return
        L_0x0015:
            com.appsflyer.internal.AFe1pSDK r1 = r9.afErrorLog
            com.appsflyer.internal.AFb1fSDK r2 = r9.afInfoLog
            java.lang.String r1 = r1.AFInAppEventType((com.appsflyer.internal.AFb1fSDK) r2)
            r2 = 1
            if (r1 == 0) goto L_0x0029
            int r4 = r1.length()
            if (r4 != 0) goto L_0x0027
            goto L_0x0029
        L_0x0027:
            r4 = 0
            goto L_0x002a
        L_0x0029:
            r4 = 1
        L_0x002a:
            if (r4 != 0) goto L_0x0031
            java.lang.String r4 = "imei"
            r10.put(r4, r1)
        L_0x0031:
            com.appsflyer.AppsFlyerProperties r1 = r9.AFInAppEventParameterName()
            java.lang.String r4 = "collectAndroidId"
            boolean r1 = r1.getBoolean(r4, r3)
            com.appsflyer.internal.AFb1fSDK r4 = r9.afInfoLog
            java.lang.String r5 = "androidIdCached"
            r6 = 0
            java.lang.String r4 = r4.AFKeystoreWrapper(r5, r6)
            java.lang.String r7 = "android_id"
            if (r1 == 0) goto L_0x00a7
            if (r11 == 0) goto L_0x0064
            int r1 = init
            int r1 = r1 + 123
            int r8 = r1 % 128
            onAppOpenAttributionNative = r8
            int r1 = r1 % 2
            int r1 = r11.length()
            r8 = 72
            if (r1 != 0) goto L_0x005f
            r1 = 72
            goto L_0x0060
        L_0x005f:
            r1 = 4
        L_0x0060:
            if (r1 == r8) goto L_0x0064
            r1 = 0
            goto L_0x0065
        L_0x0064:
            r1 = 1
        L_0x0065:
            r8 = 81
            if (r1 == 0) goto L_0x006c
            r1 = 22
            goto L_0x006e
        L_0x006c:
            r1 = 81
        L_0x006e:
            if (r1 == r8) goto L_0x00a7
            boolean r11 = r9.getLevel()
            if (r11 == 0) goto L_0x0078
            r11 = 0
            goto L_0x0079
        L_0x0078:
            r11 = 1
        L_0x0079:
            if (r11 == r2) goto L_0x00bf
            android.content.Context r11 = r9.AFInAppEventType     // Catch:{ Exception -> 0x0092 }
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch:{ Exception -> 0x0092 }
            java.lang.String r11 = android.provider.Settings.Secure.getString(r11, r7)     // Catch:{ Exception -> 0x0092 }
            if (r11 == 0) goto L_0x0088
            goto L_0x00c0
        L_0x0088:
            if (r4 == 0) goto L_0x00bf
            java.lang.String r11 = r0.concat(r4)     // Catch:{ Exception -> 0x0092 }
            com.appsflyer.AFLogger.afDebugLog(r11)     // Catch:{ Exception -> 0x0092 }
            goto L_0x00a5
        L_0x0092:
            r11 = move-exception
            if (r4 == 0) goto L_0x009d
            java.lang.String r0 = r0.concat(r4)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L_0x009e
        L_0x009d:
            r4 = r6
        L_0x009e:
            java.lang.String r0 = r11.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r11)
        L_0x00a5:
            r11 = r4
            goto L_0x00c0
        L_0x00a7:
            if (r11 == 0) goto L_0x00aa
            goto L_0x00ab
        L_0x00aa:
            r2 = 0
        L_0x00ab:
            if (r2 == 0) goto L_0x00bf
            int r0 = onAppOpenAttributionNative
            int r0 = r0 + 21
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L_0x00c0
            r0 = 93
            int r0 = r0 / r3
            goto L_0x00c0
        L_0x00bd:
            r10 = move-exception
            throw r10
        L_0x00bf:
            r11 = r6
        L_0x00c0:
            if (r11 == 0) goto L_0x00c3
            goto L_0x00c5
        L_0x00c3:
            r3 = 74
        L_0x00c5:
            if (r3 == 0) goto L_0x00cd
            java.lang.String r11 = "Android ID was not collected."
            com.appsflyer.AFLogger.afInfoLog(r11)
            goto L_0x00df
        L_0x00cd:
            int r0 = init
            int r0 = r0 + 61
            int r1 = r0 % 128
            onAppOpenAttributionNative = r1
            int r0 = r0 % 2
            com.appsflyer.internal.AFb1fSDK r0 = r9.afInfoLog
            r0.values((java.lang.String) r5, (java.lang.String) r11)
            r10.put(r7, r11)
        L_0x00df:
            android.content.Context r11 = r9.AFInAppEventType
            com.appsflyer.internal.AFc1tSDK$AFa1wSDK r11 = com.appsflyer.internal.AFa1eSDK.valueOf(r11)
            if (r11 == 0) goto L_0x0109
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.Boolean r1 = r11.AFKeystoreWrapper
            java.lang.String r2 = "isManual"
            r0.put(r2, r1)
            java.lang.String r1 = r11.AFInAppEventParameterName
            java.lang.String r2 = "val"
            r0.put(r2, r1)
            java.lang.Boolean r11 = r11.AFInAppEventType
            if (r11 == 0) goto L_0x0103
            java.lang.String r1 = "isLat"
            r0.put(r1, r11)
        L_0x0103:
            java.lang.String r11 = "oaid"
            r10.put(r11, r0)
            return
        L_0x0109:
            int r10 = onAppOpenAttributionNative
            int r10 = r10 + 105
            int r11 = r10 % 128
            init = r11
            int r10 = r10 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.values(java.util.Map, java.lang.String):void");
    }

    private static void valueOf(@NotNull Map<String, Object> map, String str) {
        if (!(str == null)) {
            int i10 = init + 91;
            onAppOpenAttributionNative = i10 % 128;
            int i11 = i10 % 2;
            map.put("phone", str);
        }
        int i12 = init + 55;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map) {
        String str;
        Object systemService = this.AFInAppEventType.getSystemService("window");
        WindowManager windowManager = (systemService instanceof WindowManager ? 'Q' : 28) != 28 ? (WindowManager) systemService : null;
        if ((windowManager == null ? 'Y' : '5') != 'Y') {
            int rotation = windowManager.getDefaultDisplay().getRotation();
            if (rotation != 0) {
                str = rotation != 1 ? rotation != 2 ? rotation != 3 ? "" : "lr" : "pr" : CmcdHeadersFactory.STREAM_TYPE_LIVE;
            } else {
                int i10 = init + 59;
                onAppOpenAttributionNative = i10 % 128;
                int i11 = i10 % 2;
                str = TtmlNode.TAG_P;
            }
            map.put("sc_o", str);
            return;
        }
        int i12 = init + 17;
        onAppOpenAttributionNative = i12 % 128;
        int i13 = i12 % 2;
    }

    private static void valueOf(@NotNull Map<String, Object> map, @NotNull AFa1tSDK aFa1tSDK) {
        String str = aFa1tSDK.afErrorLog;
        if (str != null) {
            map.put("eventName", str);
            Map map2 = aFa1tSDK.AFInAppEventType;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map.put("eventValue", new JSONObject(map2).toString());
        }
    }

    private final void AFVersionDeclaration(Map<String, Object> map) {
        int i10 = init + 81;
        onAppOpenAttributionNative = i10 % 128;
        if ((i10 % 2 == 0 ? 2 : 'W') == 'W') {
            if (!(!AFe1mSDK.AFKeystoreWrapper(this.AFInAppEventType))) {
                int i11 = onAppOpenAttributionNative + 121;
                init = i11 % 128;
                if ((i11 % 2 != 0 ? '+' : '9') == '9') {
                    map.put("inst_app", Boolean.TRUE);
                } else {
                    map.put("inst_app", Boolean.TRUE);
                    throw null;
                }
            }
        } else {
            AFe1mSDK.AFKeystoreWrapper(this.AFInAppEventType);
            throw null;
        }
    }

    private final void AFInAppEventParameterName(Map<String, Object> map) {
        int i10 = init + 81;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        try {
            PackageInfo packageInfo = this.AFInAppEventType.getPackageManager().getPackageInfo(this.AFInAppEventType.getPackageName(), 0);
            int values2 = this.afInfoLog.values("versionCode", 0);
            int i12 = packageInfo.versionCode;
            if (!(i12 <= values2)) {
                this.afInfoLog.AFInAppEventParameterName("versionCode", i12);
                int i13 = init + 119;
                onAppOpenAttributionNative = i13 % 128;
                int i14 = i13 % 2;
            }
            map.put("app_version_code", String.valueOf(packageInfo.versionCode));
            Context context = this.afDebugLog.values.values;
            map.put("app_version_name", AFa1fSDK.AFKeystoreWrapper(context, context.getPackageName()));
            map.put("targetSDKver", Integer.valueOf(this.afDebugLog.values.values.getApplicationInfo().targetSdkVersion));
            long j10 = packageInfo.firstInstallTime;
            long j11 = packageInfo.lastUpdateTime;
            map.put("date1", AFInAppEventType().format(new Date(j10)));
            map.put("date2", AFInAppEventType().format(new Date(j11)));
            Object[] objArr = new Object[1];
            values("\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{0, 15, 0, 6}, false, objArr);
            map.put(((String) objArr[0]).intern(), valueOf(AFInAppEventType()));
        } catch (Throwable th2) {
            AFLogger.afErrorLog("Exception while collecting app version data ", th2, true);
        }
    }

    private void AFInAppEventType(@NotNull Map<String, Object> map, @NotNull String str) {
        int i10 = init + 119;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        try {
            String AFKeystoreWrapper2 = this.afInfoLog.AFKeystoreWrapper("prev_event_name", (String) null);
            if (AFKeystoreWrapper2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("prev_event_timestamp", this.afInfoLog.AFInAppEventParameterName("prev_event_timestamp", -1));
                jSONObject.put("prev_event_name", AFKeystoreWrapper2);
                map.put("prev_event", jSONObject);
            }
            this.afInfoLog.values("prev_event_name", str);
            this.afInfoLog.AFInAppEventType("prev_event_timestamp", System.currentTimeMillis());
            int i12 = init + 37;
            onAppOpenAttributionNative = i12 % 128;
            int i13 = i12 % 2;
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while processing previous event.", e10);
        }
    }

    @VisibleForTesting
    @SuppressLint({"PrivateApi"})
    private static String AFInAppEventType(String str) {
        int i10 = onAppOpenAttributionNative + 103;
        init = i10 % 128;
        int i11 = i10 % 2;
        try {
            Object invoke = Class.forName("android.os.SystemProperties").getMethod("get", new Class[]{String.class}).invoke((Object) null, new Object[]{str});
            if (invoke != null) {
                String str2 = (String) invoke;
                int i12 = init + 69;
                onAppOpenAttributionNative = i12 % 128;
                int i13 = i12 % 2;
                return str2;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th2) {
            AFLogger.afErrorLog(th2.getMessage(), th2);
            return null;
        }
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0053 */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0045 A[SYNTHETIC, Splitter:B:21:0x0045] */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:27:0x0053=Splitter:B:27:0x0053, B:18:0x003c=Splitter:B:18:0x003c} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static java.lang.String AFInAppEventType(java.io.File r5, java.lang.String r6) {
        /*
            r0 = 61
            if (r5 != 0) goto L_0x0007
            r1 = 61
            goto L_0x0009
        L_0x0007:
            r1 = 13
        L_0x0009:
            r2 = 0
            if (r1 == r0) goto L_0x0093
            java.util.Properties r0 = new java.util.Properties     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            r0.<init>()     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            r3.<init>(r5)     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            java.nio.charset.Charset r4 = java.nio.charset.Charset.defaultCharset()     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            r1.<init>(r3, r4)     // Catch:{ FileNotFoundException -> 0x0052, all -> 0x003a }
            r0.load(r1)     // Catch:{ FileNotFoundException -> 0x0053, all -> 0x0038 }
            java.lang.String r3 = "Found PreInstall property!"
            com.appsflyer.AFLogger.afInfoLog(r3)     // Catch:{ FileNotFoundException -> 0x0053, all -> 0x0038 }
            java.lang.String r5 = r0.getProperty(r6)     // Catch:{ FileNotFoundException -> 0x0053, all -> 0x0038 }
            r1.close()     // Catch:{ all -> 0x002f }
            goto L_0x0037
        L_0x002f:
            r6 = move-exception
            java.lang.String r0 = r6.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r6)
        L_0x0037:
            return r5
        L_0x0038:
            r5 = move-exception
            goto L_0x003c
        L_0x003a:
            r5 = move-exception
            r1 = r2
        L_0x003c:
            java.lang.String r6 = r5.getMessage()     // Catch:{ all -> 0x0078 }
            com.appsflyer.AFLogger.afErrorLog(r6, r5)     // Catch:{ all -> 0x0078 }
            if (r1 == 0) goto L_0x006d
            r1.close()     // Catch:{ all -> 0x0049 }
            goto L_0x006d
        L_0x0049:
            r5 = move-exception
            java.lang.String r6 = r5.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r6, r5)
            goto L_0x006d
        L_0x0052:
            r1 = r2
        L_0x0053:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0078 }
            java.lang.String r0 = "PreInstall file wasn't found: "
            r6.<init>(r0)     // Catch:{ all -> 0x0078 }
            java.lang.String r5 = r5.getAbsolutePath()     // Catch:{ all -> 0x0078 }
            r6.append(r5)     // Catch:{ all -> 0x0078 }
            java.lang.String r5 = r6.toString()     // Catch:{ all -> 0x0078 }
            com.appsflyer.AFLogger.afDebugLog(r5)     // Catch:{ all -> 0x0078 }
            if (r1 == 0) goto L_0x006d
            r1.close()     // Catch:{ all -> 0x0049 }
        L_0x006d:
            int r5 = onAppOpenAttributionNative
            int r5 = r5 + 75
            int r6 = r5 % 128
            init = r6
            int r5 = r5 % 2
            return r2
        L_0x0078:
            r5 = move-exception
            if (r1 != 0) goto L_0x0086
            int r6 = onAppOpenAttributionNative
            int r6 = r6 + 3
            int r0 = r6 % 128
            init = r0
            int r6 = r6 % 2
            goto L_0x0092
        L_0x0086:
            r1.close()     // Catch:{ all -> 0x008a }
            goto L_0x0092
        L_0x008a:
            r6 = move-exception
            java.lang.String r0 = r6.getMessage()
            com.appsflyer.AFLogger.afErrorLog(r0, r6)
        L_0x0092:
            throw r5
        L_0x0093:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.AFInAppEventType(java.io.File, java.lang.String):java.lang.String");
    }

    public final long AFKeystoreWrapper() {
        int i10 = init + 19;
        onAppOpenAttributionNative = i10 % 128;
        int i11 = i10 % 2;
        long currentTimeMillis = System.currentTimeMillis();
        int i12 = onAppOpenAttributionNative + 53;
        init = i12 % 128;
        int i13 = i12 % 2;
        return currentTimeMillis;
    }

    private void AFKeystoreWrapper(@NotNull Map<String, Object> map, boolean z10, int i10) {
        HashMap hashMap = new HashMap();
        hashMap.put("cpu_abi", AFInAppEventType("ro.product.cpu.abi"));
        hashMap.put("cpu_abi2", AFInAppEventType("ro.product.cpu.abi2"));
        hashMap.put("arch", AFInAppEventType("os.arch"));
        hashMap.put("build_display_id", AFInAppEventType("ro.build.display.id"));
        if (z10) {
            int i11 = init + 41;
            onAppOpenAttributionNative = i11 % 128;
            int i12 = i11 % 2;
            afDebugLog(hashMap);
            if ((i10 <= 2 ? ',' : '_') != '_') {
                int i13 = init + 3;
                onAppOpenAttributionNative = i13 % 128;
                if ((i13 % 2 == 0 ? '5' : '#') != '5') {
                    hashMap.putAll(this.AFKeystoreWrapper.values());
                } else {
                    hashMap.putAll(this.AFKeystoreWrapper.values());
                    throw null;
                }
            }
        }
        hashMap.put("dim", this.valueOf.AFInAppEventType(this.AFInAppEventType));
        map.put("deviceData", hashMap);
    }

    private static void values(@NotNull Map<String, Object> map, boolean z10) {
        int i10 = onAppOpenAttributionNative + 53;
        init = i10 % 128;
        char c10 = i10 % 2 != 0 ? (char) 29 : 27;
        map.put("af_preinstalled", String.valueOf(z10));
        if (c10 == 29) {
            int i11 = 40 / 0;
        }
    }

    public final void AFInAppEventParameterName(@NotNull Map<String, Object> map, String str) {
        int i10 = onAppOpenAttributionNative + 49;
        init = i10 % 128;
        int i11 = i10 % 2;
        boolean z10 = false;
        if (str != null) {
            int i12 = onAppOpenAttributionNative + 3;
            init = i12 % 128;
            int i13 = i12 % 2;
            if (map.get("af_deeplink") != null) {
                int i14 = init + 113;
                onAppOpenAttributionNative = i14 % 128;
                if (i14 % 2 == 0) {
                    z10 = true;
                }
                AFLogger.afDebugLog("Skip 'af' payload as deeplink was found by path");
                if (z10) {
                    throw null;
                }
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("isPush", mpsrvConstants.PYRC2LTrue);
            map.put("af_deeplink", jSONObject.toString());
            int i15 = init + 107;
            onAppOpenAttributionNative = i15 % 128;
            int i16 = i15 % 2;
        }
        int i17 = onAppOpenAttributionNative + 75;
        init = i17 % 128;
        if (i17 % 2 != 0) {
            z10 = true;
        }
        if (z10) {
            throw null;
        }
    }

    private static String values(AFb1fSDK aFb1fSDK, String str) {
        int i10 = onAppOpenAttributionNative + 73;
        init = i10 % 128;
        if ((i10 % 2 != 0 ? 'D' : '/') != 'D') {
            String AFKeystoreWrapper2 = aFb1fSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
            if (!(AFKeystoreWrapper2 != null)) {
                aFb1fSDK.values("CACHED_CHANNEL", str);
                int i11 = onAppOpenAttributionNative + 99;
                init = i11 % 128;
                int i12 = i11 % 2;
                return str;
            }
            int i13 = init + 81;
            onAppOpenAttributionNative = i13 % 128;
            int i14 = i13 % 2;
            return AFKeystoreWrapper2;
        }
        aFb1fSDK.AFKeystoreWrapper("CACHED_CHANNEL", (String) null);
        throw null;
    }

    public final void AFKeystoreWrapper(@NotNull Map<String, Object> map) {
        int i10 = init + 81;
        onAppOpenAttributionNative = i10 % 128;
        boolean z10 = false;
        if ((i10 % 2 == 0 ? 19 : 'M') != 19) {
            if (AFInAppEventParameterName().getString("advertiserId") != null) {
                return;
            }
        } else {
            int i11 = 22 / 0;
            if (AFInAppEventParameterName().getString("advertiserId") != null) {
                return;
            }
        }
        AFa1eSDK.AFInAppEventType(this.AFInAppEventType, map);
        if (!(AFInAppEventParameterName().getString("advertiserId") == null)) {
            int i12 = init + 101;
            onAppOpenAttributionNative = i12 % 128;
            int i13 = i12 % 2;
            z10 = true;
        } else {
            int i14 = init + 15;
            onAppOpenAttributionNative = i14 % 128;
            int i15 = i14 % 2;
        }
        map.put("GAID_retry", String.valueOf(z10));
    }

    private final String values(String str) {
        String str2;
        int i10 = onAppOpenAttributionNative + 29;
        init = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 == 0) {
            str2 = this.afDebugLog.AFInAppEventParameterName(str);
        } else {
            str2 = this.afDebugLog.AFInAppEventParameterName(str);
            int i11 = 95 / 0;
        }
        int i12 = init + 95;
        onAppOpenAttributionNative = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        }
        if (!z10) {
            return str2;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: byte[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v10, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Incorrect type for immutable var: ssa=char, code=int, for r8v3, types: [char] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void values(java.lang.String r12, int[] r13, boolean r14, java.lang.Object[] r15) {
        /*
            if (r12 == 0) goto L_0x0008
            java.lang.String r0 = "ISO-8859-1"
            byte[] r12 = r12.getBytes(r0)
        L_0x0008:
            byte[] r12 = (byte[]) r12
            java.lang.Object r0 = com.appsflyer.internal.AFg1oSDK.AFInAppEventParameterName
            monitor-enter(r0)
            r1 = 0
            r2 = r13[r1]     // Catch:{ all -> 0x008b }
            r3 = 1
            r4 = r13[r3]     // Catch:{ all -> 0x008b }
            r5 = 2
            r6 = r13[r5]     // Catch:{ all -> 0x008b }
            r7 = 3
            r7 = r13[r7]     // Catch:{ all -> 0x008b }
            char[] r8 = AppsFlyer2dXConversionCallback     // Catch:{ all -> 0x008b }
            char[] r9 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r8, r2, r9, r1, r4)     // Catch:{ all -> 0x008b }
            if (r12 == 0) goto L_0x0047
            char[] r2 = new char[r4]     // Catch:{ all -> 0x008b }
            com.appsflyer.internal.AFg1oSDK.values = r1     // Catch:{ all -> 0x008b }
            r8 = 0
        L_0x0027:
            int r10 = com.appsflyer.internal.AFg1oSDK.values     // Catch:{ all -> 0x008b }
            if (r10 >= r4) goto L_0x0046
            byte r11 = r12[r10]     // Catch:{ all -> 0x008b }
            if (r11 != r3) goto L_0x0038
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 + r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
            goto L_0x003f
        L_0x0038:
            char r11 = r9[r10]     // Catch:{ all -> 0x008b }
            int r11 = r11 << r3
            int r11 = r11 - r8
            char r8 = (char) r11     // Catch:{ all -> 0x008b }
            r2[r10] = r8     // Catch:{ all -> 0x008b }
        L_0x003f:
            char r8 = r2[r10]     // Catch:{ all -> 0x008b }
            int r10 = r10 + 1
            com.appsflyer.internal.AFg1oSDK.values = r10     // Catch:{ all -> 0x008b }
            goto L_0x0027
        L_0x0046:
            r9 = r2
        L_0x0047:
            if (r7 <= 0) goto L_0x0056
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r9, r1, r12, r1, r4)     // Catch:{ all -> 0x008b }
            int r2 = r4 - r7
            java.lang.System.arraycopy(r12, r1, r9, r2, r7)     // Catch:{ all -> 0x008b }
            java.lang.System.arraycopy(r12, r7, r9, r1, r2)     // Catch:{ all -> 0x008b }
        L_0x0056:
            if (r14 == 0) goto L_0x006d
            char[] r12 = new char[r4]     // Catch:{ all -> 0x008b }
            com.appsflyer.internal.AFg1oSDK.values = r1     // Catch:{ all -> 0x008b }
        L_0x005c:
            int r14 = com.appsflyer.internal.AFg1oSDK.values     // Catch:{ all -> 0x008b }
            if (r14 >= r4) goto L_0x006c
            int r2 = r4 - r14
            int r2 = r2 - r3
            char r2 = r9[r2]     // Catch:{ all -> 0x008b }
            r12[r14] = r2     // Catch:{ all -> 0x008b }
            int r14 = r14 + 1
            com.appsflyer.internal.AFg1oSDK.values = r14     // Catch:{ all -> 0x008b }
            goto L_0x005c
        L_0x006c:
            r9 = r12
        L_0x006d:
            if (r6 <= 0) goto L_0x0082
            com.appsflyer.internal.AFg1oSDK.values = r1     // Catch:{ all -> 0x008b }
        L_0x0071:
            int r12 = com.appsflyer.internal.AFg1oSDK.values     // Catch:{ all -> 0x008b }
            if (r12 >= r4) goto L_0x0082
            char r14 = r9[r12]     // Catch:{ all -> 0x008b }
            r2 = r13[r5]     // Catch:{ all -> 0x008b }
            int r14 = r14 - r2
            char r14 = (char) r14     // Catch:{ all -> 0x008b }
            r9[r12] = r14     // Catch:{ all -> 0x008b }
            int r12 = r12 + 1
            com.appsflyer.internal.AFg1oSDK.values = r12     // Catch:{ all -> 0x008b }
            goto L_0x0071
        L_0x0082:
            java.lang.String r12 = new java.lang.String     // Catch:{ all -> 0x008b }
            r12.<init>(r9)     // Catch:{ all -> 0x008b }
            monitor-exit(r0)     // Catch:{ all -> 0x008b }
            r15[r1] = r12
            return
        L_0x008b:
            r12 = move-exception
            monitor-exit(r0)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.values(java.lang.String, int[], boolean, java.lang.Object[]):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void AFInAppEventParameterName(@org.jetbrains.annotations.NotNull com.appsflyer.internal.AFa1tSDK r5) {
        /*
            r4 = this;
            int r0 = init
            int r0 = r0 + 83
            int r1 = r0 % 128
            onAppOpenAttributionNative = r1
            int r0 = r0 % 2
            java.util.Map r0 = r5.AFKeystoreWrapper()
            java.lang.String r1 = r5.AFInAppEventParameterName
            java.lang.String r2 = "open_referrer"
            r0.put(r2, r1)
            java.lang.String r1 = r5.afDebugLog
            r2 = 3
            if (r1 == 0) goto L_0x001d
            r3 = 15
            goto L_0x001e
        L_0x001d:
            r3 = 3
        L_0x001e:
            if (r3 == r2) goto L_0x0033
            int r2 = onAppOpenAttributionNative
            int r2 = r2 + 125
            int r3 = r2 % 128
            init = r3
            int r2 = r2 % 2
            boolean r1 = kotlin.text.r.E(r1)
            if (r1 == 0) goto L_0x0031
            goto L_0x0033
        L_0x0031:
            r1 = 0
            goto L_0x0034
        L_0x0033:
            r1 = 1
        L_0x0034:
            r2 = 42
            if (r1 != 0) goto L_0x003b
            r1 = 11
            goto L_0x003d
        L_0x003b:
            r1 = 42
        L_0x003d:
            if (r1 == r2) goto L_0x0046
            java.lang.String r5 = r5.afDebugLog
            java.lang.String r1 = "af_web_referrer"
            r0.put(r1, r5)
        L_0x0046:
            int r5 = init
            int r5 = r5 + 21
            int r0 = r5 % 128
            onAppOpenAttributionNative = r0
            int r5 = r5 % 2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.AFInAppEventParameterName(com.appsflyer.internal.AFa1tSDK):void");
    }

    private void AFKeystoreWrapper(@NotNull Map<String, Object> map, String str, String str2, AFb1hSDK aFb1hSDK) {
        if ((afErrorLog() ? 9 : '9') != '9') {
            afErrorLog(map);
            afWarnLog(map);
            AFVersionDeclaration(map);
            AFb1rSDK.AFKeystoreWrapper(this.getLevel, this.afInfoLog);
        }
        getLevel(map);
        AFLogger(map);
        afInfoLog(map);
        valueOf(map, str2);
        AFKeystoreWrapper(map, str);
        afErrorLogForExcManagerOnly(map);
        if (aFb1hSDK == null) {
            int i10 = onAppOpenAttributionNative + 37;
            init = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 89 / 0;
                return;
            }
            return;
        }
        int i12 = onAppOpenAttributionNative + 65;
        init = i12 % 128;
        int i13 = i12 % 2;
        aFb1hSDK.AFInAppEventType(map);
        if (i13 != 0) {
            throw null;
        }
    }

    private void AFInAppEventParameterName(@NotNull Map<String, Object> map, @NotNull Function0<String> function0) {
        if ((AFInAppEventParameterName().getBoolean(AppsFlyerProperties.COLLECT_FACEBOOK_ATTR_ID, true) ? '/' : Matrix.MATRIX_TYPE_RANDOM_LT) != 'L') {
            int i10 = onAppOpenAttributionNative + 11;
            init = i10 % 128;
            int i11 = i10 % 2;
            boolean z10 = false;
            String str = null;
            try {
                this.AFInAppEventType.getPackageManager().getApplicationInfo("com.facebook.katana", 0);
                str = function0.invoke();
            } catch (PackageManager.NameNotFoundException e10) {
                AFLogger.afErrorLogForExcManagerOnly("com.facebook.katana not found", e10, true);
                AFLogger.afWarnLog("Exception while collecting facebook's attribution ID. ");
            } catch (Throwable th2) {
                AFLogger.afErrorLog("Exception while collecting facebook's attribution ID. ", th2);
            }
            if (str != null) {
                z10 = true;
            }
            if (z10) {
                int i12 = onAppOpenAttributionNative + 49;
                init = i12 % 128;
                int i13 = i12 % 2;
                map.put("fb", str);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0020  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void AFKeystoreWrapper(@org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 0
            r1 = 0
            r2 = 1
            if (r8 == 0) goto L_0x001d
            int r3 = init
            int r3 = r3 + 31
            int r4 = r3 % 128
            onAppOpenAttributionNative = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L_0x001a
            int r3 = r8.length()
            if (r3 != 0) goto L_0x0018
            goto L_0x001d
        L_0x0018:
            r3 = 0
            goto L_0x001e
        L_0x001a:
            throw r0     // Catch:{ all -> 0x001b }
        L_0x001b:
            r7 = move-exception
            throw r7
        L_0x001d:
            r3 = 1
        L_0x001e:
            if (r3 != 0) goto L_0x0022
            r3 = 0
            goto L_0x0023
        L_0x0022:
            r3 = 1
        L_0x0023:
            java.lang.String r4 = "referrer"
            if (r3 == 0) goto L_0x0028
            goto L_0x002b
        L_0x0028:
            r7.put(r4, r8)
        L_0x002b:
            com.appsflyer.internal.AFb1fSDK r8 = r6.afInfoLog
            java.lang.String r3 = "extraReferrers"
            java.lang.String r8 = r8.AFKeystoreWrapper(r3, r0)
            if (r8 == 0) goto L_0x0042
            int r0 = init
            int r0 = r0 + 75
            int r5 = r0 % 128
            onAppOpenAttributionNative = r5
            int r0 = r0 % 2
            r7.put(r3, r8)
        L_0x0042:
            com.appsflyer.AppsFlyerProperties r8 = r6.AFInAppEventParameterName()
            com.appsflyer.internal.AFb1fSDK r0 = r6.afInfoLog
            java.lang.String r8 = r8.getReferrer(r0)
            if (r8 == 0) goto L_0x0054
            int r0 = r8.length()
            if (r0 != 0) goto L_0x0055
        L_0x0054:
            r1 = 1
        L_0x0055:
            if (r1 != 0) goto L_0x006a
            java.lang.Object r0 = r7.get(r4)
            r1 = 42
            if (r0 != 0) goto L_0x0062
            r0 = 42
            goto L_0x0064
        L_0x0062:
            r0 = 49
        L_0x0064:
            if (r0 == r1) goto L_0x0067
            goto L_0x006a
        L_0x0067:
            r7.put(r4, r8)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.AFKeystoreWrapper(java.util.Map, java.lang.String):void");
    }

    private static File AFKeystoreWrapper(String str) {
        int i10 = onAppOpenAttributionNative + 47;
        init = i10 % 128;
        boolean z10 = false;
        if (i10 % 2 != 0) {
            try {
                int i11 = 16 / 0;
                if (str == null) {
                    return null;
                }
            } catch (Throwable th2) {
                AFLogger.afErrorLog(th2.getMessage(), th2);
                return null;
            }
        } else if (str == null) {
            return null;
        }
        if (s.n1(str).toString().length() > 0) {
            int i12 = onAppOpenAttributionNative + 103;
            init = i12 % 128;
            if (i12 % 2 == 0) {
                z10 = true;
            }
        } else {
            int i13 = init + 9;
            onAppOpenAttributionNative = i13 % 128;
            int i14 = i13 % 2;
        }
        if (z10) {
            return new File(s.n1(str).toString());
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0039, code lost:
        if ((!r5 ? 29 : '9') != '9') goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0043, code lost:
        if ((!r5) != false) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean AFKeystoreWrapper(java.io.File r5) {
        /*
            int r0 = onAppOpenAttributionNative
            int r1 = r0 + 121
            int r2 = r1 % 128
            init = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L_0x0057
            r1 = 86
            if (r5 == 0) goto L_0x0014
            r3 = 47
            goto L_0x0016
        L_0x0014:
            r3 = 86
        L_0x0016:
            r4 = 1
            if (r3 == r1) goto L_0x0056
            int r0 = r0 + 5
            int r1 = r0 % 128
            init = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 == 0) goto L_0x0026
            r0 = 0
            goto L_0x0027
        L_0x0026:
            r0 = 1
        L_0x0027:
            boolean r5 = r5.exists()
            if (r0 == r4) goto L_0x003e
            r0 = 70
            int r0 = r0 / r1
            r0 = 57
            if (r5 != 0) goto L_0x0037
            r5 = 29
            goto L_0x0039
        L_0x0037:
            r5 = 57
        L_0x0039:
            if (r5 == r0) goto L_0x0046
            goto L_0x0056
        L_0x003c:
            r5 = move-exception
            throw r5
        L_0x003e:
            if (r5 != 0) goto L_0x0042
            r5 = 1
            goto L_0x0043
        L_0x0042:
            r5 = 0
        L_0x0043:
            if (r5 == 0) goto L_0x0046
            goto L_0x0056
        L_0x0046:
            int r5 = init
            int r5 = r5 + 111
            int r0 = r5 % 128
            onAppOpenAttributionNative = r0
            int r5 = r5 % 2
            if (r5 == 0) goto L_0x0053
            return r1
        L_0x0053:
            throw r2     // Catch:{ all -> 0x0054 }
        L_0x0054:
            r5 = move-exception
            throw r5
        L_0x0056:
            return r4
        L_0x0057:
            throw r2     // Catch:{ all -> 0x0058 }
        L_0x0058:
            r5 = move-exception
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1tSDK.AFKeystoreWrapper(java.io.File):boolean");
    }
}
