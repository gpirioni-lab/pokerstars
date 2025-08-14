package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.PluginInfo;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public interface AFf1tSDK {
    @NotNull
    Map<String, Object> AFInAppEventParameterName();

    void values(@NotNull PluginInfo pluginInfo);
}
