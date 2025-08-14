package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonMap;

class d extends Event {

    /* renamed from: c  reason: collision with root package name */
    private final String f36496c;

    public d(@NonNull String str) {
        this.f36496c = str;
    }

    @NonNull
    public JsonMap getEventData() {
        return JsonMap.newBuilder().put("google_play_referrer", this.f36496c).build();
    }

    @NonNull
    public String getType() {
        return "install_attribution";
    }
}
