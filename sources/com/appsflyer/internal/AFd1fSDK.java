package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public class AFd1fSDK extends AFd1lSDK<String> {
    private static final AFd1tSDK[] AppsFlyer2dXConversionCallback = {AFd1tSDK.DLSDK, AFd1tSDK.ONELINK, AFd1tSDK.MONITORSDK, AFd1tSDK.REGISTER};
    public final AFa1tSDK AFLogger;
    private final AFc1zSDK AFLogger$LogLevel;
    protected final AFb1fSDK AFVersionDeclaration;
    @NonNull
    private final AFb1gSDK afErrorLogForExcManagerOnly;
    private final AFd1ySDK afWarnLog;
    private final AFb1wSDK getLevel;

    public AFd1fSDK(@NonNull AFa1tSDK aFa1tSDK, @NonNull AFc1ySDK aFc1ySDK) {
        this(aFa1tSDK, aFc1ySDK, (String) null);
    }

    @NonNull
    private static Map<String, Object> AFKeystoreWrapper(AFa1tSDK aFa1tSDK) {
        Map<String, Object> map = (Map) aFa1tSDK.AFKeystoreWrapper().get("meta");
        if (map != null) {
            return map;
        }
        HashMap hashMap = new HashMap();
        aFa1tSDK.AFKeystoreWrapper().put("meta", hashMap);
        return hashMap;
    }

    /* access modifiers changed from: protected */
    public void AFInAppEventParameterName(AFa1tSDK aFa1tSDK) {
        boolean z10;
        AFd1zSDK aFd1zSDK;
        if (aFa1tSDK.afErrorLog()) {
            aFa1tSDK.valueOf(new AFb1dSDK(aFa1tSDK.AFKeystoreWrapper(), this.afRDLog.valueOf.values));
            aFa1tSDK.valueOf(this.afRDLog.AFInAppEventType(aFa1tSDK.AFKeystoreWrapper()));
        }
        if (aFa1tSDK.AFLogger()) {
            aFa1tSDK.valueOf(this.afRDLog.AFInAppEventType());
        }
        Set<AFd1tSDK> set = this.valueOf;
        boolean z11 = true;
        if (set.contains(AFd1tSDK.LAUNCH) || set.contains(AFd1tSDK.CONVERSION)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (afErrorLog() && z10) {
            aFa1tSDK.values(this.AFVersionDeclaration.values("appsFlyerCount", 0));
        }
        if (aFa1tSDK.afRDLog()) {
            Map<String, Object> AFKeystoreWrapper = AFKeystoreWrapper(aFa1tSDK);
            AFd1ySDK aFd1ySDK = this.afWarnLog;
            String valueOf = aFd1ySDK.valueOf();
            String AFInAppEventType = aFd1ySDK.AFInAppEventType();
            if (AFd1ySDK.AFKeystoreWrapper()) {
                aFd1zSDK = AFd1zSDK.DEFAULT;
            } else {
                aFd1zSDK = AFd1zSDK.API;
            }
            AFc1aSDK aFc1aSDK = new AFc1aSDK(valueOf, AFInAppEventType, aFd1zSDK);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.NAME, aFc1aSDK.AFInAppEventParameterName);
            AFd1zSDK aFd1zSDK2 = aFc1aSDK.AFInAppEventType;
            if (aFd1zSDK2 != AFd1zSDK.DEFAULT) {
                jSONObject.put(FirebaseAnalytics.Param.METHOD, aFd1zSDK2.valueOf);
            }
            String str = aFc1aSDK.valueOf;
            if (str != null && !r.E(str)) {
                z11 = false;
            }
            if (!z11) {
                jSONObject.put("prefix", aFc1aSDK.valueOf);
            }
            AFKeystoreWrapper.put("host", jSONObject);
        }
        if (this.afErrorLogForExcManagerOnly.AFInAppEventType("AF_PREINSTALL_DISABLED")) {
            AFKeystoreWrapper(aFa1tSDK).put("preinstall_disabled", Boolean.TRUE);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v20, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.lang.String} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00b0 A[SYNTHETIC, Splitter:B:28:0x00b0] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00b6 A[Catch:{ NullPointerException -> 0x00c2, Exception -> 0x00bf, all -> 0x00bc }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x00e4  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x00f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.appsflyer.internal.AFc1qSDK<java.lang.String> AFInAppEventType(@androidx.annotation.NonNull java.lang.String r19) {
        /*
            r18 = this;
            r1 = r18
            java.lang.String r2 = "*Non-printing character*"
            java.lang.String r3 = "JSON toString of eventParams map returns null"
            java.lang.String r4 = "\\p{C}"
            java.lang.String r5 = "Unexpected error"
            java.lang.String r6 = ""
            com.appsflyer.internal.AFa1tSDK r0 = r1.AFLogger
            r1.AFInAppEventParameterName(r0)
            com.appsflyer.internal.AFa1tSDK r0 = r1.AFLogger
            java.util.Map r0 = r0.AFKeystoreWrapper()
            java.lang.String r7 = "meta"
            boolean r0 = r0.containsKey(r7)
            if (r0 == 0) goto L_0x003e
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            com.appsflyer.internal.AFb1wSDK r0 = r1.getLevel     // Catch:{ NullPointerException -> 0x002e }
            com.appsflyer.internal.AFb1uSDK r0 = r0.valueOf     // Catch:{ NullPointerException -> 0x002e }
            com.appsflyer.internal.AFe1mSDK r0 = r0.values     // Catch:{ NullPointerException -> 0x002e }
            com.appsflyer.internal.AFe1wSDK r0 = r0.AFInAppEventParameterName     // Catch:{ NullPointerException -> 0x002e }
            com.appsflyer.internal.AFe1oSDK r0 = r0.AFKeystoreWrapper     // Catch:{ NullPointerException -> 0x002e }
            double r8 = r0.AFInAppEventType     // Catch:{ NullPointerException -> 0x002e }
            goto L_0x002f
        L_0x002e:
        L_0x002f:
            boolean r0 = com.appsflyer.internal.AFa1tSDK.values((double) r8)
            if (r0 == 0) goto L_0x003e
            com.appsflyer.internal.AFa1tSDK r0 = r1.AFLogger
            java.util.Map r0 = r0.AFKeystoreWrapper()
            r0.remove(r7)
        L_0x003e:
            com.appsflyer.internal.AFa1tSDK r0 = r1.AFLogger
            java.lang.String r7 = r0.AFLogger
            java.util.Map r8 = r0.AFKeystoreWrapper()
            r9 = 0
            r10 = 1
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ NullPointerException -> 0x006c, all -> 0x0064 }
            r0.<init>(r8)     // Catch:{ NullPointerException -> 0x006c, all -> 0x0064 }
            java.lang.String r11 = r0.toString()     // Catch:{ NullPointerException -> 0x006c, all -> 0x0064 }
            if (r11 == 0) goto L_0x0059
            java.lang.String r0 = r11.replaceAll(r4, r2)     // Catch:{ NullPointerException -> 0x0062, all -> 0x005f }
            goto L_0x00e1
        L_0x0059:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ NullPointerException -> 0x0062, all -> 0x005f }
            r0.<init>(r3)     // Catch:{ NullPointerException -> 0x0062, all -> 0x005f }
            throw r0     // Catch:{ NullPointerException -> 0x0062, all -> 0x005f }
        L_0x005f:
            r0 = move-exception
            r9 = r11
            goto L_0x0065
        L_0x0062:
            r0 = move-exception
            goto L_0x006e
        L_0x0064:
            r0 = move-exception
        L_0x0065:
            com.appsflyer.AFLogger.afErrorLog(r5, r0, r10)
            r0 = r6
            r11 = r9
            goto L_0x00e1
        L_0x006c:
            r0 = move-exception
            r11 = r9
        L_0x006e:
            java.lang.String r12 = "JSONObject return null String object. Trying to create AFJsonObject."
            com.appsflyer.AFLogger.afErrorLog(r12, r0, r10)
            java.lang.Object[] r0 = new java.lang.Object[r10]     // Catch:{ all -> 0x00c5 }
            r12 = 0
            r0[r12] = r8     // Catch:{ all -> 0x00c5 }
            r8 = 59051(0xe6ab, float:8.2748E-41)
            int r13 = android.view.ViewConfiguration.getLongPressTimeout()     // Catch:{ all -> 0x00c5 }
            int r13 = r13 >> 16
            int r13 = r13 + r8
            char r8 = (char) r13     // Catch:{ all -> 0x00c5 }
            long r13 = android.widget.ExpandableListView.getPackedPositionForChild(r12, r12)     // Catch:{ all -> 0x00c5 }
            r15 = 0
            int r17 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            int r13 = r17 + 38
            r14 = 48
            int r14 = android.text.TextUtils.lastIndexOf(r6, r14)     // Catch:{ all -> 0x00c5 }
            int r14 = 73 - r14
            java.lang.Object r8 = com.appsflyer.internal.AFa1zSDK.AFKeystoreWrapper(r8, r13, r14)     // Catch:{ all -> 0x00c5 }
            java.lang.Class r8 = (java.lang.Class) r8     // Catch:{ all -> 0x00c5 }
            java.lang.String r13 = "values"
            java.lang.Class[] r14 = new java.lang.Class[r10]     // Catch:{ all -> 0x00c5 }
            java.lang.Class<java.util.Map> r15 = java.util.Map.class
            r14[r12] = r15     // Catch:{ all -> 0x00c5 }
            java.lang.reflect.Method r8 = r8.getMethod(r13, r14)     // Catch:{ all -> 0x00c5 }
            java.lang.Object r0 = r8.invoke(r9, r0)     // Catch:{ all -> 0x00c5 }
            r8 = r0
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ all -> 0x00c5 }
            if (r8 == 0) goto L_0x00b6
            java.lang.String r0 = r8.replaceAll(r4, r2)     // Catch:{ NullPointerException -> 0x00c2, Exception -> 0x00bf, all -> 0x00bc }
            r11 = r8
            goto L_0x00e1
        L_0x00b6:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException     // Catch:{ NullPointerException -> 0x00c2, Exception -> 0x00bf, all -> 0x00bc }
            r0.<init>(r3)     // Catch:{ NullPointerException -> 0x00c2, Exception -> 0x00bf, all -> 0x00bc }
            throw r0     // Catch:{ NullPointerException -> 0x00c2, Exception -> 0x00bf, all -> 0x00bc }
        L_0x00bc:
            r0 = move-exception
            r11 = r8
            goto L_0x00cf
        L_0x00bf:
            r0 = move-exception
            r11 = r8
            goto L_0x00d4
        L_0x00c2:
            r0 = move-exception
            r11 = r8
            goto L_0x00db
        L_0x00c5:
            r0 = move-exception
            java.lang.Throwable r2 = r0.getCause()     // Catch:{ NullPointerException -> 0x00da, Exception -> 0x00d3, all -> 0x00ce }
            if (r2 == 0) goto L_0x00cd
            throw r2     // Catch:{ NullPointerException -> 0x00da, Exception -> 0x00d3, all -> 0x00ce }
        L_0x00cd:
            throw r0     // Catch:{ NullPointerException -> 0x00da, Exception -> 0x00d3, all -> 0x00ce }
        L_0x00ce:
            r0 = move-exception
        L_0x00cf:
            com.appsflyer.AFLogger.afErrorLog(r5, r0, r10)
            goto L_0x00e0
        L_0x00d3:
            r0 = move-exception
        L_0x00d4:
            java.lang.String r2 = "AFFinalizer: reflection init failed"
            com.appsflyer.AFLogger.afErrorLogForExcManagerOnly(r2, r0)
            goto L_0x00e0
        L_0x00da:
            r0 = move-exception
        L_0x00db:
            java.lang.String r2 = "AFJsonObject return null String object."
            com.appsflyer.AFLogger.afErrorLog(r2, r0, r10)
        L_0x00e0:
            r0 = r6
        L_0x00e1:
            if (r11 != 0) goto L_0x00e4
            goto L_0x00e5
        L_0x00e4:
            r6 = r11
        L_0x00e5:
            boolean r2 = r0.equals(r6)
            if (r2 != 0) goto L_0x00f1
            java.lang.String r2 = "Payload contains non-printing characters"
            com.appsflyer.AFLogger.afWarnLog(r2)
            goto L_0x00f2
        L_0x00f1:
            r0 = r6
        L_0x00f2:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r1)
            java.lang.String r3 = ": preparing data: "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.appsflyer.internal.AFc1sSDK.values(r2)
            com.appsflyer.internal.AFb1ySDK r2 = r1.afInfoLog
            r2.values(r7, r0)
            com.appsflyer.internal.AFc1oSDK r0 = r1.afErrorLog
            com.appsflyer.internal.AFa1tSDK r2 = r1.AFLogger
            com.appsflyer.internal.AFc1zSDK r3 = r1.AFLogger$LogLevel
            r4 = r19
            com.appsflyer.internal.AFc1qSDK r0 = r0.values(r2, r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1fSDK.AFInAppEventType(java.lang.String):com.appsflyer.internal.AFc1qSDK");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return this.AFLogger.AFKeystoreWrapper;
    }

    /* access modifiers changed from: protected */
    public boolean afRDLog() {
        return true;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AFd1fSDK(@NonNull AFa1tSDK aFa1tSDK, @NonNull AFc1ySDK aFc1ySDK, String str) {
        super(aFa1tSDK.valueOf(), new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, str);
        int i10 = 0;
        this.AFLogger = aFa1tSDK;
        this.afWarnLog = aFc1ySDK.onAppOpenAttributionNative();
        this.AFVersionDeclaration = aFc1ySDK.AFKeystoreWrapper();
        this.getLevel = aFc1ySDK.afInfoLog();
        this.AFLogger$LogLevel = aFc1ySDK.afWarnLog();
        this.afErrorLogForExcManagerOnly = aFc1ySDK.AFInAppEventParameterName();
        AFd1tSDK[] aFd1tSDKArr = AppsFlyer2dXConversionCallback;
        int length = aFd1tSDKArr.length;
        while (i10 < length) {
            if (this.AFInAppEventParameterName != aFd1tSDKArr[i10]) {
                i10++;
            } else {
                return;
            }
        }
        int i11 = this.AFLogger.afInfoLog;
        AFd1tSDK aFd1tSDK = this.AFInAppEventParameterName;
        if (i11 <= 0) {
            AFd1tSDK aFd1tSDK2 = AFd1tSDK.CONVERSION;
            if (aFd1tSDK != aFd1tSDK2) {
                this.valueOf.add(aFd1tSDK2);
                return;
            }
            return;
        }
        this.values.add(AFd1tSDK.CONVERSION);
    }
}
