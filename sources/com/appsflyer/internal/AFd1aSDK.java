package com.appsflyer.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import java.util.HashMap;
import java.util.Map;

public final class AFd1aSDK extends AFd1lSDK<String> {
    private final Map<String, Object> AFLogger;

    public AFd1aSDK(@NonNull Map<String, Object> map, @NonNull AFc1ySDK aFc1ySDK) {
        super(AFd1tSDK.MONITORSDK, new AFd1tSDK[]{AFd1tSDK.RC_CDN}, aFc1ySDK, String.valueOf(map.hashCode()));
        this.AFLogger = new HashMap(map);
    }

    /* access modifiers changed from: protected */
    public final AFc1qSDK<String> AFInAppEventType(@NonNull String str) {
        return this.afErrorLog.valueOf(this.AFLogger);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final AppsFlyerRequestListener AFLogger() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final boolean afRDLog() {
        return false;
    }
}
