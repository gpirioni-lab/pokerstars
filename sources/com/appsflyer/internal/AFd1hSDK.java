package com.appsflyer.internal;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.iid.InstanceID;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public final class AFd1hSDK extends AFd1fSDK {
    @NonNull
    private final AFf1iSDK AFLogger$LogLevel;
    @NonNull
    private final AFe1hSDK afErrorLogForExcManagerOnly;
    public Map<String, Object> afWarnLog;
    @NonNull
    private final AFb1fSDK getLevel;
    @NonNull
    private final AFb1wSDK onInstallConversionDataLoadedNative;
    @NonNull
    private final AppsFlyerProperties onInstallConversionFailureNative = AppsFlyerProperties.getInstance();

    /* renamed from: com.appsflyer.internal.AFd1hSDK$2  reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] AFKeystoreWrapper;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK[] r0 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                AFKeystoreWrapper = r0
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK r1 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.FINISHED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = AFKeystoreWrapper     // Catch:{ NoSuchFieldError -> 0x001d }
                com.appsflyer.internal.AFf1jSDK$AFa1vSDK r1 = com.appsflyer.internal.AFf1jSDK.AFa1vSDK.STARTED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFd1hSDK.AnonymousClass2.<clinit>():void");
        }
    }

    public AFd1hSDK(@NonNull AFa1tSDK aFa1tSDK, @NonNull AFc1ySDK aFc1ySDK) {
        super(aFa1tSDK, aFc1ySDK);
        this.AFLogger$LogLevel = aFc1ySDK.AFVersionDeclaration();
        this.getLevel = aFc1ySDK.AFKeystoreWrapper();
        this.afErrorLogForExcManagerOnly = aFc1ySDK.afErrorLog();
        this.onInstallConversionDataLoadedNative = aFc1ySDK.afInfoLog();
        this.values.add(AFd1tSDK.RESOLVE_ESP);
        this.values.add(AFd1tSDK.DLSDK);
    }

    /* access modifiers changed from: protected */
    public final void AFInAppEventParameterName(AFa1tSDK aFa1tSDK) {
        super.AFInAppEventParameterName(aFa1tSDK);
        int i10 = aFa1tSDK.afInfoLog;
        this.afErrorLogForExcManagerOnly.AFInAppEventParameterName(i10);
        Map map = (Map) aFa1tSDK.AFKeystoreWrapper().get("meta");
        if (map == null) {
            map = new HashMap();
            aFa1tSDK.AFKeystoreWrapper().put("meta", map);
        }
        AFf1ySDK AFInAppEventType = this.onInstallConversionDataLoadedNative.AFInAppEventType();
        if (AFInAppEventType != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("cdn_token", AFInAppEventType.AFInAppEventType);
            String str = AFInAppEventType.valueOf;
            if (str != null) {
                hashMap.put("c_ver", str);
            }
            long j10 = AFInAppEventType.values;
            if (j10 > 0) {
                hashMap.put("latency", Long.valueOf(j10));
            }
            long j11 = AFInAppEventType.AFInAppEventParameterName;
            if (j11 > 0) {
                hashMap.put("delay", Long.valueOf(j11));
            }
            int i11 = AFInAppEventType.AFKeystoreWrapper;
            if (i11 > 0) {
                hashMap.put("res_code", Integer.valueOf(i11));
            }
            if (AFInAppEventType.afRDLog != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFInAppEventType.afRDLog.getClass().getSimpleName());
                sb2.append(": ");
                sb2.append(AFInAppEventType.afRDLog.getMessage());
                hashMap.put(Constants.IPC_BUNDLE_KEY_SEND_ERROR, sb2.toString());
            }
            AFf1qSDK aFf1qSDK = AFInAppEventType.AFLogger;
            if (aFf1qSDK != null) {
                hashMap.put("sig", aFf1qSDK.toString());
            }
            String str2 = AFInAppEventType.afDebugLog;
            if (str2 != null) {
                hashMap.put("cdn_cache_status", str2);
            }
            map.put("rc", hashMap);
        }
        if (i10 == 1) {
            if (this.onInstallConversionFailureNative.getBoolean(AppsFlyerProperties.AF_WAITFOR_CUSTOMERID, false)) {
                aFa1tSDK.AFKeystoreWrapper().put("wait_cid", Boolean.toString(true));
            }
            HashMap hashMap2 = new HashMap(this.afErrorLogForExcManagerOnly.valueOf);
            this.afErrorLogForExcManagerOnly.AFInAppEventType.AFInAppEventParameterName("ddl");
            if (!hashMap2.isEmpty()) {
                map.put("ddl", hashMap2);
            }
            HashMap hashMap3 = new HashMap(this.afErrorLogForExcManagerOnly.AFInAppEventParameterName);
            if (!hashMap3.isEmpty()) {
                map.put("first_launch", hashMap3);
            }
        } else if (i10 == 2) {
            HashMap hashMap4 = new HashMap(this.afErrorLogForExcManagerOnly.AFInAppEventParameterName);
            if (!hashMap4.isEmpty()) {
                map.put("first_launch", hashMap4);
            }
            this.afErrorLogForExcManagerOnly.AFInAppEventType.AFInAppEventParameterName("first_launch");
        }
        if (map.isEmpty()) {
            aFa1tSDK.AFKeystoreWrapper().remove("meta");
        }
        if (i10 <= 2) {
            ArrayList arrayList = new ArrayList();
            for (AFf1jSDK aFf1jSDK : this.AFLogger$LogLevel.AFKeystoreWrapper()) {
                boolean z10 = aFf1jSDK instanceof AFf1lSDK;
                int i12 = AnonymousClass2.AFKeystoreWrapper[aFf1jSDK.afDebugLog.ordinal()];
                if (i12 == 1) {
                    if (z10) {
                        aFa1tSDK.AFInAppEventType("rfr", ((AFf1lSDK) aFf1jSDK).AFInAppEventType);
                        this.getLevel.valueOf(AppsFlyerProperties.NEW_REFERRER_SENT, true);
                    }
                    arrayList.add(aFf1jSDK.valueOf);
                } else if (i12 == 2 && i10 == 2 && !z10) {
                    HashMap hashMap5 = new HashMap();
                    hashMap5.put("source", aFf1jSDK.values);
                    hashMap5.put("response", InstanceID.ERROR_TIMEOUT);
                    hashMap5.put(SessionDescription.ATTR_TYPE, aFf1jSDK.afInfoLog);
                    arrayList.add(hashMap5);
                }
            }
            if (!arrayList.isEmpty()) {
                aFa1tSDK.AFInAppEventType("referrers", arrayList);
            }
            Map<String, Object> map2 = this.afWarnLog;
            if (map2 != null) {
                aFa1tSDK.AFInAppEventType("fb_ddl", map2);
            }
        }
    }

    public final void values() {
        super.values();
        AFe1hSDK aFe1hSDK = this.afErrorLogForExcManagerOnly;
        int i10 = this.AFLogger.afInfoLog;
        long currentTimeMillis = System.currentTimeMillis();
        if (i10 == 1) {
            long j10 = aFe1hSDK.AFLogger;
            if (j10 != 0) {
                aFe1hSDK.AFInAppEventParameterName.put("net", Long.valueOf(currentTimeMillis - j10));
                aFe1hSDK.AFInAppEventType.values("first_launch", new JSONObject(aFe1hSDK.AFInAppEventParameterName).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: launch start ts is missing");
        }
    }
}
