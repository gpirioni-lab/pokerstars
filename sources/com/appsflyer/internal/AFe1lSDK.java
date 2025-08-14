package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.AFLogger;
import java.util.Map;
import org.json.JSONException;

public final class AFe1lSDK extends AFd1uSDK<Void> {
    private final AFb1fSDK AFLogger;
    @Nullable
    private final Throwable afDebugLog;
    @Nullable
    private final AFc1dSDK<String> afInfoLog;

    public AFe1lSDK(AFd1hSDK aFd1hSDK, AFb1fSDK aFb1fSDK) {
        super(AFd1tSDK.GCDSDK, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, "GCD-CHECK");
        this.afDebugLog = aFd1hSDK.afInfoLog();
        this.afInfoLog = aFd1hSDK.afDebugLog;
        this.AFLogger = aFb1fSDK;
    }

    @Nullable
    private Map<String, Object> AFLogger() {
        String AFKeystoreWrapper = this.AFLogger.AFKeystoreWrapper("attributionId", (String) null);
        if (AFKeystoreWrapper == null) {
            return null;
        }
        try {
            new AFc1mSDK();
            return AFc1mSDK.AFKeystoreWrapper(AFKeystoreWrapper);
        } catch (JSONException e10) {
            StringBuilder sb2 = new StringBuilder("[GCD] Failed to parse GCD response: ");
            sb2.append(e10.getMessage());
            AFLogger.afErrorLog(sb2.toString(), e10);
            return null;
        }
    }

    public final long AFInAppEventType() {
        return 1000;
    }

    @NonNull
    public final AFc1bSDK AFKeystoreWrapper() throws Exception {
        AFLogger.afDebugLog("[GCD-A01] Loading conversion data. Counter: ".concat(String.valueOf(this.AFLogger.values("appsFlyerCount", 0))));
        long AFInAppEventParameterName = this.AFLogger.AFInAppEventParameterName("appsflyerConversionDataCacheExpiration", 0);
        if (AFInAppEventParameterName != 0 && System.currentTimeMillis() - AFInAppEventParameterName > 5184000000L) {
            AFLogger.afDebugLog("[GCD-E02] Cached conversion data expired");
            this.AFLogger.valueOf("sixtyDayConversionData", true);
            this.AFLogger.values("attributionId", (String) null);
            this.AFLogger.AFInAppEventType("appsflyerConversionDataCacheExpiration", 0);
        }
        Map<String, Object> AFLogger2 = AFLogger();
        if (AFLogger2 != null) {
            try {
                if (!AFLogger2.containsKey("is_first_launch")) {
                    AFLogger2.put("is_first_launch", Boolean.FALSE);
                }
                AFe1oSDK.AFKeystoreWrapper(AFLogger2);
            } catch (Exception e10) {
                StringBuilder sb2 = new StringBuilder("[GCD] Error executing conversion data callback: ");
                sb2.append(e10.getLocalizedMessage());
                AFLogger.afErrorLog(sb2.toString(), e10);
            }
            return AFc1bSDK.SUCCESS;
        }
        try {
            if (this.afDebugLog != null) {
                StringBuilder sb3 = new StringBuilder("Launch exception: ");
                sb3.append(this.afDebugLog.getMessage());
                AFe1oSDK.AFKeystoreWrapper(sb3.toString());
                return AFc1bSDK.SUCCESS;
            }
            AFc1dSDK<String> aFc1dSDK = this.afInfoLog;
            if (aFc1dSDK != null && !aFc1dSDK.isSuccessful()) {
                StringBuilder sb4 = new StringBuilder("Launch status code: ");
                sb4.append(this.afInfoLog.getStatusCode());
                AFe1oSDK.AFKeystoreWrapper(sb4.toString());
                return AFc1bSDK.SUCCESS;
            }
            return AFc1bSDK.FAILURE;
        } catch (Exception e11) {
            StringBuilder sb5 = new StringBuilder("[GCD] Error executing conversion data callback: ");
            sb5.append(e11.getLocalizedMessage());
            AFLogger.afErrorLog(sb5.toString(), e11);
        }
    }

    public final boolean valueOf() {
        return false;
    }
}
