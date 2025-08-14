package com.appsflyer.internal;

import com.appsflyer.AppsFlyerLib;
import org.jetbrains.annotations.NotNull;

public final class AFf1aSDK implements AFg1xSDK {
    @NotNull
    public final String AFInAppEventParameterName(@NotNull String str) {
        return String.format(str, new Object[]{AppsFlyerLib.getInstance().getHostPrefix(), AFa1bSDK.values().getHostName()});
    }
}
