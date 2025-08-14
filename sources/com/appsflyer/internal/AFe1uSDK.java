package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import java.util.concurrent.TimeUnit;

public final class AFe1uSDK {
    private static final long values = TimeUnit.HOURS.toSeconds(24);
    private final AFb1uSDK AFKeystoreWrapper;
    private final AFb1gSDK valueOf;

    public AFe1uSDK(AFb1gSDK aFb1gSDK, AFb1uSDK aFb1uSDK) {
        this.valueOf = aFb1gSDK;
        this.AFKeystoreWrapper = aFb1uSDK;
    }

    public final boolean AFInAppEventParameterName() {
        return Boolean.parseBoolean(this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.staging"));
    }

    public final long AFInAppEventType() {
        String AFInAppEventParameterName = this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.cache.max-age-fallback");
        if (AFInAppEventParameterName == null) {
            return values;
        }
        try {
            return Long.parseLong(AFInAppEventParameterName);
        } catch (NumberFormatException e10) {
            StringBuilder sb2 = new StringBuilder("Can't read maxAgeFallback from Manifest: ");
            sb2.append(e10.getMessage());
            AFLogger.afErrorLog(sb2.toString(), e10);
            return values;
        }
    }

    public final boolean AFKeystoreWrapper() {
        return Boolean.parseBoolean(this.valueOf.AFInAppEventParameterName("com.appsflyer.rc.sandbox"));
    }

    public final boolean valueOf() {
        if (this.AFKeystoreWrapper.values == null) {
            AFLogger.afInfoLog("CFG: active config is missing - fetching from CDN");
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        AFb1uSDK aFb1uSDK = this.AFKeystoreWrapper;
        if (currentTimeMillis - aFb1uSDK.AFInAppEventType > TimeUnit.SECONDS.toMillis(aFb1uSDK.valueOf)) {
            return true;
        }
        return false;
    }
}
