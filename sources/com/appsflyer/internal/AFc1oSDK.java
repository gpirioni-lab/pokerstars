package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.common.ConnectionResult;
import com.google.firebase.perf.FirebasePerformance;
import com.plaid.internal.f;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.s0;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.json.JSONObject;

public final class AFc1oSDK {
    @VisibleForTesting
    private static String AFInAppEventType = "https://%sonelink.%s/shortlink-sdk/v2";
    public static String AFKeystoreWrapper = "https://%sgcdsdk.%s/install_data/v5.0/";
    private static int afErrorLog = 1;
    private static int afInfoLog;
    private static int afRDLog;
    @VisibleForTesting
    private static String values = "https://%smonitorsdk.%s/remote-debug?app_id=";
    private final AFb1gSDK AFInAppEventParameterName;
    private final AppsFlyerProperties AFLogger;
    private final AFd1ySDK afDebugLog;
    private final AFc1sSDK valueOf;

    static {
        values();
        int i10 = afErrorLog + 119;
        afInfoLog = i10 % 128;
        int i11 = i10 % 2;
    }

    public AFc1oSDK(AFc1sSDK aFc1sSDK, AFb1gSDK aFb1gSDK, AppsFlyerProperties appsFlyerProperties, AFd1ySDK aFd1ySDK) {
        this.valueOf = aFc1sSDK;
        this.AFInAppEventParameterName = aFb1gSDK;
        this.AFLogger = appsFlyerProperties;
        this.afDebugLog = aFd1ySDK;
    }

    static void values() {
        afRDLog = 44;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00a7  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFc1qSDK<java.lang.String> AFInAppEventParameterName(java.util.Map<java.lang.String, java.lang.Object> r16, java.lang.String r17, @androidx.annotation.Nullable java.lang.String r18) {
        /*
            r15 = this;
            r1 = r15
            r0 = r18
            r2 = 0
            r3 = 2
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch:{ all -> 0x0103 }
            r5 = 1
            r4[r5] = r17     // Catch:{ all -> 0x0103 }
            r6 = 0
            r4[r6] = r16     // Catch:{ all -> 0x0103 }
            r7 = 59051(0xe6ab, float:8.2748E-41)
            int r8 = android.view.View.MeasureSpec.getSize(r6)     // Catch:{ all -> 0x0103 }
            int r7 = r7 - r8
            char r7 = (char) r7     // Catch:{ all -> 0x0103 }
            java.lang.String r8 = ""
            int r8 = android.view.KeyEvent.keyCodeFromString(r8)     // Catch:{ all -> 0x0103 }
            int r8 = 37 - r8
            long r9 = android.view.ViewConfiguration.getZoomControlsTimeout()     // Catch:{ all -> 0x0103 }
            r11 = 0
            r13 = 75
            int r14 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            int r9 = 75 - r14
            java.lang.Object r7 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r7, r8, r9)     // Catch:{ all -> 0x0103 }
            java.lang.Class r7 = (java.lang.Class) r7     // Catch:{ all -> 0x0103 }
            java.lang.String r8 = "valueOf"
            java.lang.Class[] r9 = new java.lang.Class[r3]     // Catch:{ all -> 0x0103 }
            java.lang.Class<java.util.Map> r10 = java.util.Map.class
            r9[r6] = r10     // Catch:{ all -> 0x0103 }
            java.lang.Class<java.lang.String> r10 = java.lang.String.class
            r9[r5] = r10     // Catch:{ all -> 0x0103 }
            java.lang.reflect.Method r7 = r7.getMethod(r8, r9)     // Catch:{ all -> 0x0103 }
            java.lang.Object r4 = r7.invoke(r2, r4)     // Catch:{ all -> 0x0103 }
            r9 = r4
            byte[] r9 = (byte[]) r9     // Catch:{ all -> 0x0103 }
            com.appsflyer.internal.AFg1wSDK r4 = new com.appsflyer.internal.AFg1wSDK
            com.appsflyer.internal.AFb1gSDK r7 = r1.AFInAppEventParameterName
            r4.<init>(r7)
            if (r0 == 0) goto L_0x0059
            int r7 = r18.length()
            if (r7 != 0) goto L_0x0057
            goto L_0x0059
        L_0x0057:
            r7 = 0
            goto L_0x0063
        L_0x0059:
            int r7 = afInfoLog
            int r7 = r7 + 97
            int r8 = r7 % 128
            afErrorLog = r8
            int r7 = r7 % r3
            r7 = 1
        L_0x0063:
            if (r7 != 0) goto L_0x0086
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "4.?(\\d+)?.?(\\d+)"
            r7.<init>((java.lang.String) r8)
            boolean r7 = r7.g(r0)
            if (r7 != 0) goto L_0x0086
            kotlin.text.Regex r7 = new kotlin.text.Regex
            java.lang.String r8 = "3.?(\\d+)?.?(\\d+)"
            r7.<init>((java.lang.String) r8)
            boolean r0 = r7.g(r0)
            if (r0 == 0) goto L_0x0081
            r0 = 1
            goto L_0x0082
        L_0x0081:
            r0 = 0
        L_0x0082:
            if (r0 == r5) goto L_0x0086
            r0 = 0
            goto L_0x0087
        L_0x0086:
            r0 = 1
        L_0x0087:
            if (r0 == 0) goto L_0x00a7
            int r0 = afInfoLog
            int r0 = r0 + 123
            int r5 = r0 % 128
            afErrorLog = r5
            int r0 = r0 % r3
            if (r0 == 0) goto L_0x00a1
            java.lang.String r0 = com.appsflyer.internal.AFg1wSDK.onResponseErrorNative
            if (r0 != 0) goto L_0x00cf
            com.appsflyer.internal.AFg1xSDK r0 = r4.valueOf
            java.lang.String r2 = com.appsflyer.internal.AFg1wSDK.afInfoLog
            java.lang.String r0 = r0.AFInAppEventParameterName(r2)
            goto L_0x00cf
        L_0x00a1:
            com.appsflyer.internal.AFg1wSDK$AFa1vSDK r0 = com.appsflyer.internal.AFg1wSDK.AFa1vSDK
            throw r2     // Catch:{ all -> 0x00a4 }
        L_0x00a4:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x00a7:
            java.lang.String r0 = com.appsflyer.internal.AFg1wSDK.onResponseNative
            if (r0 != 0) goto L_0x00ac
            r5 = 0
        L_0x00ac:
            if (r5 == 0) goto L_0x00af
            goto L_0x00cf
        L_0x00af:
            int r0 = afInfoLog
            int r0 = r0 + 93
            int r2 = r0 % 128
            afErrorLog = r2
            int r0 = r0 % r3
            if (r0 != 0) goto L_0x00c7
            com.appsflyer.internal.AFg1xSDK r0 = r4.valueOf
            java.lang.String r2 = com.appsflyer.internal.AFg1wSDK.afWarnLog
            java.lang.String r0 = r0.AFInAppEventParameterName(r2)
            int r13 = r13 / r6
            goto L_0x00cf
        L_0x00c4:
            r0 = move-exception
            r2 = r0
            throw r2
        L_0x00c7:
            com.appsflyer.internal.AFg1xSDK r0 = r4.valueOf
            java.lang.String r2 = com.appsflyer.internal.AFg1wSDK.afWarnLog
            java.lang.String r0 = r0.AFInAppEventParameterName(r2)
        L_0x00cf:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            com.appsflyer.internal.AFb1gSDK r0 = r4.AFInAppEventType
            com.appsflyer.internal.AFc1zSDK r0 = r0.values
            android.content.Context r0 = r0.values
            java.lang.String r0 = r0.getPackageName()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            java.lang.String r8 = r4.AFInAppEventParameterName(r0)
            com.appsflyer.internal.AFb1zSDK r0 = new com.appsflyer.internal.AFb1zSDK
            java.util.Map r11 = java.util.Collections.emptyMap()
            r12 = 1
            java.lang.String r10 = "POST"
            r7 = r0
            r7.<init>(r8, r9, r10, r11, r12)
            com.appsflyer.internal.AFc1jSDK r2 = new com.appsflyer.internal.AFc1jSDK
            r2.<init>()
            com.appsflyer.internal.AFc1qSDK r0 = r15.valueOf(r0, r2)
            return r0
        L_0x0103:
            r0 = move-exception
            java.lang.Throwable r3 = r0.getCause()     // Catch:{ Exception -> 0x010c }
            if (r3 == 0) goto L_0x010b
            throw r3     // Catch:{ Exception -> 0x010c }
        L_0x010b:
            throw r0     // Catch:{ Exception -> 0x010c }
        L_0x010c:
            r0 = move-exception
            java.lang.String r3 = "AFFinalizer: reflection init failed"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.AFInAppEventParameterName(java.util.Map, java.lang.String, java.lang.String):com.appsflyer.internal.AFc1qSDK");
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x009e  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFc1qSDK<java.lang.String> AFInAppEventType(java.util.Map<java.lang.String, java.lang.Object> r11, java.lang.String r12, @androidx.annotation.Nullable java.lang.String r13) {
        /*
            r10 = this;
            r0 = 0
            r1 = 2
            java.lang.Object[] r2 = new java.lang.Object[r1]     // Catch:{ all -> 0x00e7 }
            r3 = 1
            r2[r3] = r12     // Catch:{ all -> 0x00e7 }
            r12 = 0
            r2[r12] = r11     // Catch:{ all -> 0x00e7 }
            r11 = 59052(0xe6ac, float:8.275E-41)
            int r4 = android.view.KeyEvent.getModifierMetaStateMask()     // Catch:{ all -> 0x00e7 }
            byte r4 = (byte) r4     // Catch:{ all -> 0x00e7 }
            int r4 = r4 + r11
            char r11 = (char) r4     // Catch:{ all -> 0x00e7 }
            int r4 = android.view.ViewConfiguration.getTapTimeout()     // Catch:{ all -> 0x00e7 }
            int r4 = r4 >> 16
            int r4 = r4 + 37
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x00e7 }
            r7 = 0
            int r9 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            int r5 = 75 - r9
            java.lang.Object r11 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r11, r4, r5)     // Catch:{ all -> 0x00e7 }
            java.lang.Class r11 = (java.lang.Class) r11     // Catch:{ all -> 0x00e7 }
            java.lang.String r4 = "valueOf"
            java.lang.Class[] r5 = new java.lang.Class[r1]     // Catch:{ all -> 0x00e7 }
            java.lang.Class<java.util.Map> r6 = java.util.Map.class
            r5[r12] = r6     // Catch:{ all -> 0x00e7 }
            java.lang.Class<java.lang.String> r6 = java.lang.String.class
            r5[r3] = r6     // Catch:{ all -> 0x00e7 }
            java.lang.reflect.Method r11 = r11.getMethod(r4, r5)     // Catch:{ all -> 0x00e7 }
            java.lang.Object r11 = r11.invoke(r0, r2)     // Catch:{ all -> 0x00e7 }
            r6 = r11
            byte[] r6 = (byte[]) r6     // Catch:{ all -> 0x00e7 }
            com.appsflyer.internal.AFg1wSDK r11 = new com.appsflyer.internal.AFg1wSDK
            com.appsflyer.internal.AFb1gSDK r0 = r10.AFInAppEventParameterName
            r11.<init>(r0)
            if (r13 == 0) goto L_0x0059
            int r0 = r13.length()
            if (r0 != 0) goto L_0x0054
            r0 = 1
            goto L_0x0055
        L_0x0054:
            r0 = 0
        L_0x0055:
            if (r0 == r3) goto L_0x0059
            r0 = 0
            goto L_0x005a
        L_0x0059:
            r0 = 1
        L_0x005a:
            if (r0 != 0) goto L_0x0079
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r2 = "4.?(\\d+)?.?(\\d+)"
            r0.<init>((java.lang.String) r2)
            boolean r0 = r0.g(r13)
            if (r0 != 0) goto L_0x0079
            kotlin.text.Regex r0 = new kotlin.text.Regex
            java.lang.String r2 = "3.?(\\d+)?.?(\\d+)"
            r0.<init>((java.lang.String) r2)
            boolean r13 = r0.g(r13)
            if (r13 == 0) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            r13 = 0
            goto L_0x0083
        L_0x0079:
            int r13 = afInfoLog
            int r13 = r13 + 61
            int r0 = r13 % 128
            afErrorLog = r0
            int r13 = r13 % r1
            r13 = 1
        L_0x0083:
            if (r13 == 0) goto L_0x0086
            r12 = 1
        L_0x0086:
            if (r12 == r3) goto L_0x009e
            java.lang.String r12 = com.appsflyer.internal.AFg1wSDK.onDeepLinkingNative
            if (r12 != 0) goto L_0x00b3
            int r12 = afInfoLog
            int r12 = r12 + 81
            int r13 = r12 % 128
            afErrorLog = r13
            int r12 = r12 % r1
            com.appsflyer.internal.AFg1xSDK r12 = r11.valueOf
            java.lang.String r13 = com.appsflyer.internal.AFg1wSDK.AFLogger$LogLevel
            java.lang.String r12 = r12.AFInAppEventParameterName(r13)
            goto L_0x00b3
        L_0x009e:
            java.lang.String r12 = com.appsflyer.internal.AFg1wSDK.onConversionDataSuccess
            if (r12 != 0) goto L_0x00b3
            com.appsflyer.internal.AFg1xSDK r12 = r11.valueOf
            java.lang.String r13 = com.appsflyer.internal.AFg1wSDK.afRDLog
            java.lang.String r12 = r12.AFInAppEventParameterName(r13)
            int r13 = afErrorLog
            int r13 = r13 + 85
            int r0 = r13 % 128
            afInfoLog = r0
            int r13 = r13 % r1
        L_0x00b3:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r12)
            com.appsflyer.internal.AFb1gSDK r12 = r11.AFInAppEventType
            com.appsflyer.internal.AFc1zSDK r12 = r12.values
            android.content.Context r12 = r12.values
            java.lang.String r12 = r12.getPackageName()
            r13.append(r12)
            java.lang.String r12 = r13.toString()
            java.lang.String r5 = r11.AFInAppEventParameterName(r12)
            com.appsflyer.internal.AFb1zSDK r11 = new com.appsflyer.internal.AFb1zSDK
            java.util.Map r8 = java.util.Collections.emptyMap()
            r9 = 1
            java.lang.String r7 = "POST"
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            com.appsflyer.internal.AFc1jSDK r12 = new com.appsflyer.internal.AFc1jSDK
            r12.<init>()
            com.appsflyer.internal.AFc1qSDK r11 = r10.valueOf(r11, r12)
            return r11
        L_0x00e7:
            r11 = move-exception
            java.lang.Throwable r12 = r11.getCause()     // Catch:{ Exception -> 0x00f0 }
            if (r12 == 0) goto L_0x00ef
            throw r12     // Catch:{ Exception -> 0x00f0 }
        L_0x00ef:
            throw r11     // Catch:{ Exception -> 0x00f0 }
        L_0x00f0:
            r11 = move-exception
            java.lang.String r12 = "AFFinalizer: reflection init failed"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r12, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.AFInAppEventType(java.util.Map, java.lang.String, java.lang.String):com.appsflyer.internal.AFc1qSDK");
    }

    public final AFc1qSDK<Map<String, Object>> AFKeystoreWrapper(String str, String str2) {
        String packageName = this.AFInAppEventParameterName.values.values.getPackageName();
        AFb1gSDK aFb1gSDK = this.AFInAppEventParameterName;
        AFc1qSDK<Map<String, Object>> valueOf2 = valueOf(AFc1iSDK.valueOf(packageName, AFa1aSDK.valueOf(aFb1gSDK.values, aFb1gSDK.valueOf), str, str2), new AFc1mSDK());
        int i10 = afInfoLog + 65;
        afErrorLog = i10 % 128;
        if ((i10 % 2 == 0 ? Matrix.MATRIX_TYPE_RANDOM_LT : 4) == 4) {
            return valueOf2;
        }
        throw null;
    }

    @NonNull
    public final AFc1qSDK<String> valueOf(Map<String, Object> map) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(values, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1bSDK.values().getHostName()}));
        sb2.append(this.AFInAppEventParameterName.values.values.getPackageName());
        AFc1qSDK<String> valueOf2 = valueOf(new AFb1zSDK(sb2.toString(), new JSONObject(map).toString().getBytes(Charset.defaultCharset()), FirebasePerformance.HttpMethod.POST, Collections.emptyMap(), false, false), new AFc1jSDK());
        int i10 = afInfoLog + 39;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        return valueOf2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0090, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0091, code lost:
        r4 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0097, code lost:
        if (r1 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0099, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009a, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00dc, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r1 = r0.getCause();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00e1, code lost:
        if (r1 != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00e3, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00e4, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00e5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e6, code lost:
        com.appsflyer.AFLogger.afErrorLogForExcManagerOnly("AFFinalizer: reflection init failed", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00eb, code lost:
        return null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:6:0x0023, B:23:0x0093, B:29:0x009d] */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFc1qSDK<java.lang.String> values(com.appsflyer.internal.AFa1tSDK r19, java.lang.String r20, com.appsflyer.internal.AFc1zSDK r21) {
        /*
            r18 = this;
            r0 = r19
            java.lang.Class<com.appsflyer.internal.AFc1zSDK> r1 = com.appsflyer.internal.AFc1zSDK.class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Class<com.appsflyer.internal.AFa1tSDK> r3 = com.appsflyer.internal.AFa1tSDK.class
            int r4 = afInfoLog
            int r4 = r4 + 25
            int r5 = r4 % 128
            afErrorLog = r5
            r5 = 2
            int r4 = r4 % r5
            r6 = 49
            if (r4 != 0) goto L_0x0019
            r4 = 11
            goto L_0x001b
        L_0x0019:
            r4 = 49
        L_0x001b:
            java.lang.String r7 = "values"
            r8 = 0
            r9 = 3
            r10 = 1
            r11 = 0
            if (r4 != r6) goto L_0x009b
            java.lang.Object[] r4 = new java.lang.Object[r9]     // Catch:{ all -> 0x0090 }
            r4[r5] = r21     // Catch:{ all -> 0x0090 }
            r4[r10] = r20     // Catch:{ all -> 0x0090 }
            r4[r11] = r0     // Catch:{ all -> 0x0090 }
            r6 = 59051(0xe6ab, float:8.2748E-41)
            int r12 = android.graphics.Color.green(r11)     // Catch:{ all -> 0x0090 }
            int r12 = r12 + r6
            char r6 = (char) r12     // Catch:{ all -> 0x0090 }
            r12 = 0
            int r12 = android.widget.ExpandableListView.getPackedPositionChild(r12)     // Catch:{ all -> 0x0090 }
            int r12 = 36 - r12
            int r13 = android.graphics.Color.alpha(r11)     // Catch:{ all -> 0x0090 }
            int r13 = r13 + 74
            java.lang.Object r6 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r6, r12, r13)     // Catch:{ all -> 0x0090 }
            java.lang.Class r6 = (java.lang.Class) r6     // Catch:{ all -> 0x0090 }
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x0090 }
            r9[r11] = r3     // Catch:{ all -> 0x0090 }
            r9[r10] = r2     // Catch:{ all -> 0x0090 }
            r9[r5] = r1     // Catch:{ all -> 0x0090 }
            java.lang.reflect.Method r1 = r6.getMethod(r7, r9)     // Catch:{ all -> 0x0090 }
            java.lang.Object r1 = r1.invoke(r8, r4)     // Catch:{ all -> 0x0090 }
            r14 = r1
            byte[] r14 = (byte[]) r14     // Catch:{ all -> 0x0090 }
            com.appsflyer.internal.AFb1zSDK r1 = new com.appsflyer.internal.AFb1zSDK
            java.lang.String r13 = r0.AFLogger
            java.util.Map r16 = java.util.Collections.emptyMap()
            boolean r17 = r19.AFInAppEventType()
            java.lang.String r15 = "POST"
            r12 = r1
            r12.<init>(r13, r14, r15, r16, r17)
            com.appsflyer.internal.AFc1jSDK r0 = new com.appsflyer.internal.AFc1jSDK
            r0.<init>()
            r4 = r18
            com.appsflyer.internal.AFc1qSDK r0 = r4.valueOf(r1, r0)
            int r1 = afErrorLog
            int r1 = r1 + 113
            int r2 = r1 % 128
            afInfoLog = r2
            int r1 = r1 % r5
            if (r1 == 0) goto L_0x0085
            r1 = 1
            goto L_0x0086
        L_0x0085:
            r1 = 0
        L_0x0086:
            if (r1 == r10) goto L_0x0089
            return r0
        L_0x0089:
            r1 = 26
            int r1 = r1 / r11
            return r0
        L_0x008d:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x0090:
            r0 = move-exception
            r4 = r18
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x00e5 }
            if (r1 == 0) goto L_0x009a
            throw r1     // Catch:{ Exception -> 0x00e5 }
        L_0x009a:
            throw r0     // Catch:{ Exception -> 0x00e5 }
        L_0x009b:
            r4 = r18
            java.lang.Object[] r6 = new java.lang.Object[r9]     // Catch:{ all -> 0x00dc }
            r6[r5] = r21     // Catch:{ all -> 0x00dc }
            r6[r10] = r20     // Catch:{ all -> 0x00dc }
            r6[r11] = r0     // Catch:{ all -> 0x00dc }
            r0 = 59052(0xe6ac, float:8.275E-41)
            java.lang.String r12 = ""
            r13 = 48
            int r12 = android.text.TextUtils.lastIndexOf(r12, r13, r11, r11)     // Catch:{ all -> 0x00dc }
            int r12 = r12 + r0
            char r0 = (char) r12     // Catch:{ all -> 0x00dc }
            r12 = 16777253(0x1000025, float:2.350999E-38)
            int r13 = android.graphics.Color.rgb(r11, r11, r11)     // Catch:{ all -> 0x00dc }
            int r13 = r13 + r12
            int r12 = android.view.KeyEvent.normalizeMetaState(r11)     // Catch:{ all -> 0x00dc }
            int r12 = 74 - r12
            java.lang.Object r0 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r0, r13, r12)     // Catch:{ all -> 0x00dc }
            java.lang.Class r0 = (java.lang.Class) r0     // Catch:{ all -> 0x00dc }
            java.lang.Class[] r9 = new java.lang.Class[r9]     // Catch:{ all -> 0x00dc }
            r9[r11] = r3     // Catch:{ all -> 0x00dc }
            r9[r10] = r2     // Catch:{ all -> 0x00dc }
            r9[r5] = r1     // Catch:{ all -> 0x00dc }
            java.lang.reflect.Method r0 = r0.getMethod(r7, r9)     // Catch:{ all -> 0x00dc }
            java.lang.Object r0 = r0.invoke(r8, r6)     // Catch:{ all -> 0x00dc }
            byte[] r0 = (byte[]) r0     // Catch:{ all -> 0x00dc }
            throw r8     // Catch:{ all -> 0x00d9 }
        L_0x00d9:
            r0 = move-exception
            r1 = r0
            throw r1
        L_0x00dc:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()     // Catch:{ Exception -> 0x00e5 }
            if (r1 == 0) goto L_0x00e4
            throw r1     // Catch:{ Exception -> 0x00e5 }
        L_0x00e4:
            throw r0     // Catch:{ Exception -> 0x00e5 }
        L_0x00e5:
            r0 = move-exception
            java.lang.String r1 = "AFFinalizer: reflection init failed"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r1, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.values(com.appsflyer.internal.AFa1tSDK, java.lang.String, com.appsflyer.internal.AFc1zSDK):com.appsflyer.internal.AFc1qSDK");
    }

    public final AFc1qSDK<String> AFKeystoreWrapper(@NonNull String str) {
        AFb1zSDK aFb1zSDK = new AFb1zSDK(str, (byte[]) null, FirebasePerformance.HttpMethod.GET, Collections.emptyMap(), false);
        aFb1zSDK.afErrorLog = 10000;
        aFb1zSDK.values = false;
        AFc1qSDK<String> valueOf2 = valueOf(aFb1zSDK, new AFc1jSDK());
        int i10 = afErrorLog + 123;
        afInfoLog = i10 % 128;
        int i11 = i10 % 2;
        return valueOf2;
    }

    private <T> AFc1qSDK<T> valueOf(AFb1zSDK aFb1zSDK, AFc1gSDK<T> aFc1gSDK) {
        int i10 = afInfoLog + 59;
        afErrorLog = i10 % 128;
        if ((i10 % 2 == 0 ? (char) 27 : 31) == 31) {
            return AFKeystoreWrapper(aFb1zSDK, aFc1gSDK, AFInAppEventType());
        }
        AFKeystoreWrapper(aFb1zSDK, aFc1gSDK, AFInAppEventType());
        throw null;
    }

    private <T> AFc1qSDK<T> AFKeystoreWrapper(AFb1zSDK aFb1zSDK, AFc1gSDK<T> aFc1gSDK, boolean z10) {
        int i10 = afErrorLog + 115;
        afInfoLog = i10 % 128;
        if ((i10 % 2 != 0 ? 28 : '.') == '.') {
            aFb1zSDK.valueOf = z10;
            return this.valueOf.values(aFb1zSDK, aFc1gSDK);
        }
        aFb1zSDK.valueOf = z10;
        this.valueOf.values(aFb1zSDK, aFc1gSDK);
        throw null;
    }

    @VisibleForTesting
    private Map<String, Object> valueOf() {
        HashMap hashMap = new HashMap();
        hashMap.put("build_number", "6.12.3");
        hashMap.put("counter", Integer.valueOf(this.AFInAppEventParameterName.valueOf.values("appsFlyerCount", 0)));
        hashMap.put("model", Build.MODEL);
        Object[] objArr = new Object[1];
        valueOf((ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 6, Gravity.getAbsoluteGravity(0, 0) + f.SDK_ASSET_HEADER_UNDER_CONSTRUCTION_VALUE, "￺\u000b￻�\u0007", true, TextUtils.lastIndexOf("", '0') + 4, objArr);
        hashMap.put(((String) objArr[0]).intern(), Build.BRAND);
        hashMap.put("sdk", Integer.toString(Build.VERSION.SDK_INT));
        Context context = this.AFInAppEventParameterName.values.values;
        hashMap.put("app_version_name", AFa1fSDK.AFKeystoreWrapper(context, context.getPackageName()));
        hashMap.put("app_id", this.AFInAppEventParameterName.values.values.getPackageName());
        hashMap.put("platformextension", new AFb1xSDK().values());
        int i10 = afErrorLog + 101;
        afInfoLog = i10 % 128;
        if ((i10 % 2 != 0 ? 'M' : 'O') != 'M') {
            return hashMap;
        }
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @NonNull
    public final AFc1qSDK<AFe1mSDK> AFInAppEventType(boolean z10, boolean z11, @NonNull String str, int i10) {
        String str2;
        AFd1ySDK aFd1ySDK = this.afDebugLog;
        String str3 = !(!z10) ? AFd1ySDK.valueOf : AFd1ySDK.AFInAppEventType;
        String str4 = "";
        if (z11) {
            int i11 = afErrorLog + 83;
            afInfoLog = i11 % 128;
            if (i11 % 2 == 0) {
                str2 = "stg";
            } else {
                throw null;
            }
        } else {
            str2 = str4;
        }
        s0 s0Var = s0.f39155a;
        Object[] objArr = new Object[4];
        if ((AFd1ySDK.AFKeystoreWrapper() ? 8 : '`') == 8) {
            int i12 = afInfoLog + 77;
            afErrorLog = i12 % 128;
            if (i12 % 2 != 0) {
                str4 = (String) aFd1ySDK.values.getValue();
            } else {
                String str5 = (String) aFd1ySDK.values.getValue();
                throw null;
            }
        }
        objArr[0] = str4;
        objArr[1] = str2;
        objArr[2] = aFd1ySDK.valueOf();
        objArr[3] = str;
        AFb1zSDK aFb1zSDK = new AFb1zSDK(String.format(str3, Arrays.copyOf(objArr, 4)), FirebasePerformance.HttpMethod.GET);
        aFb1zSDK.afErrorLog = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        AFc1qSDK<AFe1mSDK> valueOf2 = valueOf(aFb1zSDK, new AFc1eSDK());
        int i13 = afInfoLog + 15;
        afErrorLog = i13 % 128;
        if (i13 % 2 != 0) {
            return valueOf2;
        }
        throw null;
    }

    private static String AFInAppEventParameterName(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String join = TextUtils.join("⁣", (String[]) arrayList.toArray(new String[0]));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str2);
        sb2.append("v2");
        String AFInAppEventParameterName2 = AFc1rSDK.AFInAppEventParameterName(join, sb2.toString());
        int i10 = afInfoLog + 29;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        return AFInAppEventParameterName2;
    }

    public final AFc1qSDK<String> AFInAppEventType(AFe1aSDK aFe1aSDK) {
        AFc1qSDK<String> valueOf2 = valueOf(new AFb1zSDK(aFe1aSDK.AFLogger, aFe1aSDK.values(), FirebasePerformance.HttpMethod.POST, Collections.emptyMap(), true), new AFc1jSDK());
        int i10 = afErrorLog + 15;
        afInfoLog = i10 % 128;
        if ((i10 % 2 != 0 ? 22 : '\'') != 22) {
            return valueOf2;
        }
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: char[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: java.lang.String} */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void valueOf(int r6, int r7, java.lang.String r8, boolean r9, int r10, java.lang.Object[] r11) {
        /*
            if (r8 == 0) goto L_0x0006
            char[] r8 = r8.toCharArray()
        L_0x0006:
            char[] r8 = (char[]) r8
            java.lang.Object r0 = com.appsflyer.internal.AFg1eSDK.valueOf
            monitor-enter(r0)
            char[] r1 = new char[r6]     // Catch:{ all -> 0x0067 }
            r2 = 0
            com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName = r2     // Catch:{ all -> 0x0067 }
        L_0x0010:
            int r3 = com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0067 }
            if (r3 >= r6) goto L_0x002f
            char r3 = r8[r3]     // Catch:{ all -> 0x0067 }
            com.appsflyer.internal.AFg1eSDK.values = r3     // Catch:{ all -> 0x0067 }
            int r3 = com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0067 }
            int r4 = com.appsflyer.internal.AFg1eSDK.values     // Catch:{ all -> 0x0067 }
            int r4 = r4 + r7
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0067 }
            char r4 = r1[r3]     // Catch:{ all -> 0x0067 }
            int r5 = afRDLog     // Catch:{ all -> 0x0067 }
            int r4 = r4 - r5
            char r4 = (char) r4     // Catch:{ all -> 0x0067 }
            r1[r3] = r4     // Catch:{ all -> 0x0067 }
            int r3 = r3 + 1
            com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName = r3     // Catch:{ all -> 0x0067 }
            goto L_0x0010
        L_0x002f:
            if (r10 <= 0) goto L_0x0046
            com.appsflyer.internal.AFg1eSDK.AFInAppEventType = r10     // Catch:{ all -> 0x0067 }
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            java.lang.System.arraycopy(r1, r2, r7, r2, r6)     // Catch:{ all -> 0x0067 }
            int r8 = com.appsflyer.internal.AFg1eSDK.AFInAppEventType     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r8
            java.lang.System.arraycopy(r7, r2, r1, r10, r8)     // Catch:{ all -> 0x0067 }
            int r8 = com.appsflyer.internal.AFg1eSDK.AFInAppEventType     // Catch:{ all -> 0x0067 }
            int r10 = r6 - r8
            java.lang.System.arraycopy(r7, r8, r1, r2, r10)     // Catch:{ all -> 0x0067 }
        L_0x0046:
            if (r9 == 0) goto L_0x005e
            char[] r7 = new char[r6]     // Catch:{ all -> 0x0067 }
            com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName = r2     // Catch:{ all -> 0x0067 }
        L_0x004c:
            int r8 = com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName     // Catch:{ all -> 0x0067 }
            if (r8 >= r6) goto L_0x005d
            int r9 = r6 - r8
            int r9 = r9 + -1
            char r9 = r1[r9]     // Catch:{ all -> 0x0067 }
            r7[r8] = r9     // Catch:{ all -> 0x0067 }
            int r8 = r8 + 1
            com.appsflyer.internal.AFg1eSDK.AFInAppEventParameterName = r8     // Catch:{ all -> 0x0067 }
            goto L_0x004c
        L_0x005d:
            r1 = r7
        L_0x005e:
            java.lang.String r6 = new java.lang.String     // Catch:{ all -> 0x0067 }
            r6.<init>(r1)     // Catch:{ all -> 0x0067 }
            monitor-exit(r0)     // Catch:{ all -> 0x0067 }
            r11[r2] = r6
            return
        L_0x0067:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFc1oSDK.valueOf(int, int, java.lang.String, boolean, int, java.lang.Object[]):void");
    }

    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str, @NonNull Map<String, String> map, @Nullable String str2, @NonNull UUID uuid, @NonNull String str3) {
        String str4 = str2;
        String obj = uuid.toString();
        HashMap hashMap = new HashMap();
        hashMap.put("ttl", "-1");
        hashMap.put("uuid", obj);
        hashMap.put("data", map);
        hashMap.put("meta", valueOf());
        if ((str4 != null ? 23 : 'O') != 'O') {
            int i10 = afErrorLog + 81;
            afInfoLog = i10 % 128;
            int i11 = i10 % 2;
            hashMap.put("brand_domain", str4);
        }
        String jSONObject = AFa1uSDK.valueOf((Map<String, ?>) hashMap).toString();
        HashMap hashMap2 = new HashMap();
        boolean z10 = false;
        Object[] objArr = new Object[1];
        valueOf((ViewConfiguration.getFadingEdgeLength() >> 16) + 12, MotionEvent.axisFromString("") + f.SDK_ASSET_CONNECTIVITY_DOWN_ILLUSTRATION_VALUE, "\u0014\u0001\u000e\u0007\t￳ￍ\u0006￡\u0005\u0012\u0015", true, 9 - Color.green(0), objArr);
        hashMap2.put(((String) objArr[0]).intern(), AFInAppEventParameterName(str3, obj, FirebasePerformance.HttpMethod.POST, jSONObject));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1bSDK.values().getHostName()}));
        sb2.append("/");
        sb2.append(str);
        AFc1qSDK<String> AFKeystoreWrapper2 = AFKeystoreWrapper(new AFb1zSDK(sb2.toString(), jSONObject.getBytes(Charset.defaultCharset()), FirebasePerformance.HttpMethod.POST, hashMap2, false), new AFc1jSDK(), true);
        int i12 = afInfoLog + 3;
        afErrorLog = i12 % 128;
        if (i12 % 2 == 0) {
            z10 = true;
        }
        if (!z10) {
            return AFKeystoreWrapper2;
        }
        try {
            throw null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final AFc1qSDK<Map<String, String>> AFInAppEventType(@NonNull String str, @NonNull String str2, @NonNull UUID uuid, @NonNull String str3) {
        String str4 = str;
        String str5 = str2;
        String obj = uuid.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format(AFInAppEventType, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1bSDK.values().getHostName()}));
        sb2.append("/");
        sb2.append(str4);
        sb2.append("?id=");
        sb2.append(str5);
        String obj2 = sb2.toString();
        Map<String, Object> valueOf2 = valueOf();
        String valueOf3 = String.valueOf(valueOf2.get("build_number"));
        HashMap hashMap = new HashMap();
        hashMap.put("Af-UUID", uuid.toString());
        hashMap.put("Af-Meta-Sdk-Ver", valueOf3);
        hashMap.put("Af-Meta-Counter", String.valueOf(valueOf2.get("counter")));
        hashMap.put("Af-Meta-Model", String.valueOf(valueOf2.get("model")));
        hashMap.put("Af-Meta-Platform", String.valueOf(valueOf2.get("platformextension")));
        hashMap.put("Af-Meta-System-Version", String.valueOf(valueOf2.get("sdk")));
        Object[] objArr = new Object[1];
        valueOf(View.resolveSizeAndState(0, 0, 0) + 12, 140 - Gravity.getAbsoluteGravity(0, 0), "\u0014\u0001\u000e\u0007\t￳ￍ\u0006￡\u0005\u0012\u0015", true, View.MeasureSpec.makeMeasureSpec(0, 0) + 9, objArr);
        hashMap.put(((String) objArr[0]).intern(), AFInAppEventParameterName(str3, obj, FirebasePerformance.HttpMethod.GET, obj, str4, str5, valueOf3));
        AFc1qSDK<Map<String, String>> valueOf4 = valueOf(new AFb1zSDK(obj2, (byte[]) null, FirebasePerformance.HttpMethod.GET, hashMap, false), new AFc1fSDK());
        int i10 = afInfoLog + 23;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        return valueOf4;
    }

    private boolean AFInAppEventType() {
        int i10 = afInfoLog + 87;
        afErrorLog = i10 % 128;
        int i11 = i10 % 2;
        if (this.AFLogger.getBoolean(AppsFlyerProperties.HTTP_CACHE, true)) {
            return false;
        }
        int i12 = afInfoLog + 51;
        afErrorLog = i12 % 128;
        int i13 = i12 % 2;
        return true;
    }
}
