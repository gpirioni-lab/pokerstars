package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import com.urbanairship.UAirship;
import com.urbanairship.json.JsonMap;

class a extends Event {
    a(long j10) {
        super(j10);
    }

    @NonNull
    public final JsonMap getEventData() {
        return JsonMap.newBuilder().put("connection_type", getConnectionType()).put("connection_subtype", getConnectionSubType()).put("push_id", UAirship.shared().getAnalytics().getConversionSendId()).put(TtmlNode.TAG_METADATA, UAirship.shared().getAnalytics().getConversionMetadata()).build();
    }

    @NonNull
    public final String getType() {
        return "app_background";
    }
}
