package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLinkResult;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

public final class AFe1hSDK {
    public final Map<String, Object> AFInAppEventParameterName;
    public final AFb1fSDK AFInAppEventType;
    public final Map<String, Object> AFKeystoreWrapper;
    public long AFLogger = 0;
    public long AFLogger$LogLevel;
    public long AFVersionDeclaration = 0;
    public long afDebugLog = 0;
    public final long[] afErrorLog = new long[2];
    public final long[] afInfoLog = new long[2];
    public final long[] afRDLog = new long[2];
    public final Map<String, Object> valueOf;
    public long values = 0;

    public AFe1hSDK(AFb1fSDK aFb1fSDK) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.AFInAppEventParameterName = concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        this.valueOf = concurrentHashMap2;
        ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
        this.AFKeystoreWrapper = concurrentHashMap3;
        this.AFInAppEventType = aFb1fSDK;
        concurrentHashMap.putAll(valueOf("first_launch"));
        concurrentHashMap2.putAll(valueOf("ddl"));
        concurrentHashMap3.putAll(valueOf("gcd"));
        this.AFLogger$LogLevel = aFb1fSDK.AFInAppEventParameterName("prev_session_dur", 0);
    }

    private Map<String, Object> valueOf(String str) {
        Map<String, Object> emptyMap = Collections.emptyMap();
        String AFKeystoreWrapper2 = this.AFInAppEventType.AFKeystoreWrapper(str, (String) null);
        if (AFKeystoreWrapper2 == null) {
            return emptyMap;
        }
        try {
            return AFa1uSDK.valueOf(new JSONObject(AFKeystoreWrapper2));
        } catch (Exception e10) {
            AFLogger.afErrorLog("Error while parsing cached json data", e10, true);
            return emptyMap;
        }
    }

    public final void AFInAppEventParameterName(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        this.AFLogger = currentTimeMillis;
        if (i10 == 1) {
            long j10 = this.afDebugLog;
            if (j10 != 0) {
                this.AFInAppEventParameterName.put("from_fg", Long.valueOf(currentTimeMillis - j10));
                this.AFInAppEventType.values("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: fg ts is missing");
        }
    }

    public final void AFInAppEventType(int i10) {
        long currentTimeMillis = System.currentTimeMillis();
        long j10 = this.AFVersionDeclaration;
        if (j10 != 0) {
            this.AFKeystoreWrapper.put("net", Long.valueOf(currentTimeMillis - j10));
        } else {
            AFLogger.afInfoLog("Metrics: gcdStart ts is missing");
        }
        this.AFKeystoreWrapper.put("retries", Integer.valueOf(i10));
        this.AFInAppEventType.values("gcd", new JSONObject(this.AFKeystoreWrapper).toString());
    }

    public final void AFKeystoreWrapper() {
        this.afDebugLog = System.currentTimeMillis();
        if (AFInAppEventType()) {
            long j10 = this.values;
            if (j10 != 0) {
                this.AFInAppEventParameterName.put("init_to_fg", Long.valueOf(this.afDebugLog - j10));
                this.AFInAppEventType.values("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
                return;
            }
            AFLogger.afInfoLog("Metrics: init ts is missing");
        }
    }

    public final void values(AFe1kSDK aFe1kSDK) {
        if (AFInAppEventType()) {
            this.AFInAppEventParameterName.put("start_with", aFe1kSDK.toString());
            this.AFInAppEventType.values("first_launch", new JSONObject(this.AFInAppEventParameterName).toString());
        }
    }

    public final void AFInAppEventParameterName(DeepLinkResult deepLinkResult, long j10) {
        this.valueOf.put("status", deepLinkResult.getStatus().toString());
        this.valueOf.put("timeout_value", Long.valueOf(j10));
        this.AFInAppEventType.values("ddl", new JSONObject(this.valueOf).toString());
    }

    public final boolean AFInAppEventType() {
        return this.AFInAppEventType.values("appsFlyerCount", 0) == 0;
    }
}
