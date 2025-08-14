package com.appsflyer.internal;

import java.util.HashMap;
import java.util.Map;

public final class AFb1hSDK {
    public final Map<String, Object> valueOf = new HashMap();
    public Map<String, Object> values = new HashMap();

    public final void AFInAppEventType(Map<String, Object> map) {
        if (!this.valueOf.isEmpty()) {
            map.put("partner_data", this.valueOf);
        }
        if (!this.values.isEmpty()) {
            AFa1bSDK.AFInAppEventParameterName(map).put("partner_data", this.values);
            this.values = new HashMap();
        }
    }
}
