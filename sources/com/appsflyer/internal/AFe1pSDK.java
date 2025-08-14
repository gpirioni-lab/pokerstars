package com.appsflyer.internal;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.internal.AFe1ySDK;
import com.google.firebase.messaging.Constants;
import com.urbanairship.util.PlatformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class AFe1pSDK implements AFe1ySDK.AFa1ySDK {
    @NonNull
    public final AFe1ySDK AFInAppEventParameterName;
    public boolean AFInAppEventType = false;
    public long AFKeystoreWrapper;
    @Nullable
    public volatile String AFLogger;
    private Map<String, Object> afInfoLog;
    public volatile boolean afRDLog = false;
    @NonNull
    public final AFc1zSDK valueOf;
    public volatile String values;

    public AFe1pSDK(@NonNull AFc1zSDK aFc1zSDK, @NonNull AFe1ySDK aFe1ySDK) {
        this.valueOf = aFc1zSDK;
        this.AFInAppEventParameterName = aFe1ySDK;
    }

    private boolean AFInAppEventParameterName() {
        Map<String, Object> map = this.afInfoLog;
        return map != null && !map.isEmpty();
    }

    private void values() {
        this.afInfoLog.put("ttr", Long.valueOf(System.currentTimeMillis() - this.AFKeystoreWrapper));
        this.afInfoLog.put("lvl_timestamp", Long.valueOf(this.AFKeystoreWrapper));
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ac  */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String AFInAppEventType(com.appsflyer.internal.AFb1fSDK r10) {
        /*
            r9 = this;
            java.lang.String r0 = "use cached IMEI: "
            com.appsflyer.AppsFlyerProperties r1 = com.appsflyer.AppsFlyerProperties.getInstance()
            java.lang.String r2 = "collectIMEI"
            r3 = 0
            boolean r1 = r1.getBoolean(r2, r3)
            java.lang.String r2 = "imeiCached"
            r4 = 0
            java.lang.String r5 = r10.AFKeystoreWrapper(r2, r4)
            if (r1 == 0) goto L_0x009a
            java.lang.String r1 = r9.AFLogger
            boolean r1 = com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper(r1)
            if (r1 == 0) goto L_0x009a
            com.appsflyer.internal.AFc1zSDK r1 = r9.valueOf
            android.content.Context r1 = r1.values
            if (r1 == 0) goto L_0x00a1
            boolean r6 = AFKeystoreWrapper(r1)
            if (r6 == 0) goto L_0x00a1
            java.lang.String r6 = "phone"
            java.lang.Object r1 = r1.getSystemService(r6)     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            android.telephony.TelephonyManager r1 = (android.telephony.TelephonyManager) r1     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.Class r6 = r1.getClass()     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.String r7 = "getDeviceId"
            java.lang.Class[] r8 = new java.lang.Class[r3]     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.reflect.Method r6 = r6.getMethod(r7, r8)     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.Object r1 = r6.invoke(r1, r3)     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            java.lang.String r1 = (java.lang.String) r1     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            if (r1 == 0) goto L_0x0049
            goto L_0x00a2
        L_0x0049:
            if (r5 == 0) goto L_0x0053
            java.lang.String r1 = r0.concat(r5)     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            com.appsflyer.AFLogger.afDebugLog(r1)     // Catch:{ InvocationTargetException -> 0x0077, Exception -> 0x0055 }
            goto L_0x0098
        L_0x0053:
            r5 = r4
            goto L_0x0098
        L_0x0055:
            r1 = move-exception
            if (r5 == 0) goto L_0x0060
            java.lang.String r0 = r0.concat(r5)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L_0x0061
        L_0x0060:
            r5 = r4
        L_0x0061:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "WARNING: Can't collect IMEI: other reason: "
            r0.<init>(r3)
            java.lang.String r3 = r1.getMessage()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
            goto L_0x0098
        L_0x0077:
            r1 = move-exception
            if (r5 == 0) goto L_0x0082
            java.lang.String r0 = r0.concat(r5)
            com.appsflyer.AFLogger.afDebugLog(r0)
            goto L_0x0083
        L_0x0082:
            r5 = r4
        L_0x0083:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "WARNING: Can't collect IMEI because of missing permissions: "
            r0.<init>(r3)
            java.lang.String r3 = r1.getMessage()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.appsflyer.AFLogger.afErrorLog(r0, r1)
        L_0x0098:
            r1 = r5
            goto L_0x00a2
        L_0x009a:
            java.lang.String r0 = r9.AFLogger
            if (r0 == 0) goto L_0x00a1
            java.lang.String r1 = r9.AFLogger
            goto L_0x00a2
        L_0x00a1:
            r1 = r4
        L_0x00a2:
            boolean r0 = com.appsflyer.internal.AFb1tSDK.AFKeystoreWrapper(r1)
            if (r0 != 0) goto L_0x00ac
            r10.values((java.lang.String) r2, (java.lang.String) r1)
            return r1
        L_0x00ac:
            java.lang.String r10 = "IMEI was not collected."
            com.appsflyer.AFLogger.afInfoLog(r10)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1pSDK.AFInAppEventType(com.appsflyer.internal.AFb1fSDK):java.lang.String");
    }

    public final boolean AFKeystoreWrapper() {
        return this.afRDLog;
    }

    public final boolean valueOf() {
        return this.AFInAppEventType && !AFInAppEventParameterName();
    }

    private static boolean AFKeystoreWrapper(Context context) {
        if (!(AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_ANDROID_ID_FORCE_BY_USER, false) || AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.COLLECT_IMEI_FORCE_BY_USER, false))) {
            AFa1bSDK.values();
            if (!AFa1bSDK.AFInAppEventParameterName(context)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void AFInAppEventParameterName(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.afInfoLog = concurrentHashMap;
        concurrentHashMap.put("signedData", str);
        this.afInfoLog.put("signature", str2);
        values();
        AFLogger.afInfoLog("Successfully retrieved Google LVL data.");
    }

    public final void values(String str, Exception exc) {
        this.afInfoLog = new ConcurrentHashMap();
        String message = exc.getMessage();
        if (message == null) {
            message = PlatformUtils.UNKNOWN;
        }
        values();
        this.afInfoLog.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, message);
        AFLogger.afErrorLog(str, exc, true, true, false);
    }

    public final Map<String, Object> AFInAppEventType(Map<String, Object> map) {
        try {
            Object[] objArr = new Object[2];
            objArr[1] = this.valueOf.values;
            objArr[0] = map;
            return (Map) ((Class) AFb1mSDK.values(View.MeasureSpec.getSize(0) + 37, (char) KeyEvent.getDeadChar(0, 0), View.getDefaultSize(0, 0) + 89)).getDeclaredConstructor(new Class[]{Map.class, Context.class}).newInstance(objArr);
        } catch (Exception e10) {
            AFLogger.afErrorLogForExcManagerOnly("AFCksmV3: reflection init failed", e10);
            return new HashMap();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @NonNull
    public final Map<String, Object> AFInAppEventType() {
        HashMap hashMap = new HashMap();
        if (AFInAppEventParameterName()) {
            hashMap.put("lvl", this.afInfoLog);
        } else if (this.AFInAppEventType) {
            this.afInfoLog = new HashMap();
            values();
            this.afInfoLog.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, "pending LVL response");
            hashMap.put("lvl", this.afInfoLog);
        }
        return hashMap;
    }
}
