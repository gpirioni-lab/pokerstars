package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonMap;

class e extends Event {

    /* renamed from: c  reason: collision with root package name */
    private final String f36527c;

    /* renamed from: d  reason: collision with root package name */
    private final long f36528d;

    /* renamed from: e  reason: collision with root package name */
    private final long f36529e;

    /* renamed from: f  reason: collision with root package name */
    private final String f36530f;

    e(@NonNull String str, @Nullable String str2, long j10, long j11) {
        this.f36527c = str;
        this.f36528d = j10;
        this.f36529e = j11;
        this.f36530f = str2;
    }

    @NonNull
    public final JsonMap getEventData() {
        return JsonMap.newBuilder().put("screen", this.f36527c).put("entered_time", Event.millisecondsToSecondsString(this.f36528d)).put("exited_time", Event.millisecondsToSecondsString(this.f36529e)).put("duration", Event.millisecondsToSecondsString(this.f36529e - this.f36528d)).put("previous_screen", this.f36530f).build();
    }

    @NonNull
    public String getType() {
        return "screen_tracking";
    }

    public boolean isValid() {
        if (this.f36527c.length() > 255 || this.f36527c.length() <= 0) {
            UALog.e("Screen identifier string must be between 1 and 255 characters long.", new Object[0]);
            return false;
        } else if (this.f36528d <= this.f36529e) {
            return true;
        } else {
            UALog.e("Screen tracking duration must be positive or zero.", new Object[0]);
            return false;
        }
    }
}
