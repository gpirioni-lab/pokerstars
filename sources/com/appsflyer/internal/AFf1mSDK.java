package com.appsflyer.internal;

import com.appsflyer.internal.platform_extension.Plugin;
import com.appsflyer.internal.platform_extension.PluginInfo;
import com.urbanairship.json.matchers.VersionMatcher;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import sk.y;

public final class AFf1mSDK implements AFf1tSDK {
    @NotNull
    private PluginInfo values = new PluginInfo(Plugin.NATIVE, "6.12.3", (Map) null, 4, (DefaultConstructorMarker) null);

    @NotNull
    public final Map<String, Object> AFInAppEventParameterName() {
        Map<String, Object> m10 = n0.m(y.a("platform", this.values.getPlugin().getPluginName()), y.a(VersionMatcher.ALTERNATE_VERSION_KEY, this.values.getVersion()));
        if (!this.values.getAdditionalParams().isEmpty()) {
            m10.put("extras", this.values.getAdditionalParams());
        }
        return m10;
    }

    public final void values(@NotNull PluginInfo pluginInfo) {
        this.values = pluginInfo;
    }
}
