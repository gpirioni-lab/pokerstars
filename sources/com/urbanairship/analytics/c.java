package com.urbanairship.analytics;

import androidx.annotation.NonNull;
import com.urbanairship.UALog;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import java.util.Map;

class c extends Event {
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, String> f36495c;

    c(@NonNull AssociatedIdentifiers associatedIdentifiers) {
        this.f36495c = associatedIdentifiers.getIds();
    }

    @NonNull
    public JsonMap getEventData() {
        return JsonValue.wrapOpt(this.f36495c).optMap();
    }

    @NonNull
    public String getType() {
        return "associate_identifiers";
    }

    public boolean isValid() {
        boolean z10;
        if (this.f36495c.size() > 100) {
            UALog.e("Associated identifiers exceeds %s", 100);
            z10 = false;
        } else {
            z10 = true;
        }
        for (Map.Entry next : this.f36495c.entrySet()) {
            if (((String) next.getKey()).length() > 255) {
                UALog.e("Associated identifiers key %s exceeds %s characters.", next.getKey(), 255);
                z10 = false;
            }
            if (((String) next.getValue()).length() > 255) {
                UALog.e("Associated identifiers for key %s exceeds %s characters.", next.getKey(), 255);
                z10 = false;
            }
        }
        return z10;
    }
}
