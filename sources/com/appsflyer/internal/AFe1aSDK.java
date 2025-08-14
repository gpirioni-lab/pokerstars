package com.appsflyer.internal;

import androidx.annotation.Nullable;

public final class AFe1aSDK extends AFa1tSDK {
    @Nullable
    public final AFd1tSDK AFLogger$LogLevel;

    @Deprecated
    public AFe1aSDK() {
        this.AFLogger$LogLevel = null;
    }

    public final AFd1tSDK valueOf() {
        AFd1tSDK aFd1tSDK = this.AFLogger$LogLevel;
        if (aFd1tSDK != null) {
            return aFd1tSDK;
        }
        return AFd1tSDK.CACHED_EVENT;
    }

    public AFe1aSDK(String str, byte[] bArr, String str2, @Nullable AFd1tSDK aFd1tSDK) {
        super((String) null, str, Boolean.FALSE);
        this.valueOf = str2;
        AFInAppEventParameterName(bArr);
        this.AFLogger$LogLevel = aFd1tSDK;
    }
}
