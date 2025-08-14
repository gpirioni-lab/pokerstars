package com.urbanairship.contacts;

import androidx.annotation.NonNull;
import com.sumsub.sentry.a;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Locale;

public enum Scope implements JsonSerializable {
    APP(a.f32726h),
    WEB("web"),
    EMAIL("email"),
    SMS("sms");
    
    @NonNull
    private final String value;

    private Scope(@NonNull String str) {
        this.value = str;
    }

    @NonNull
    public static Scope fromJson(@NonNull JsonValue jsonValue) throws JsonException {
        String optString = jsonValue.optString();
        for (Scope scope : values()) {
            if (scope.value.equalsIgnoreCase(optString)) {
                return scope;
            }
        }
        throw new JsonException("Invalid scope: " + jsonValue);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrapOpt(this.value);
    }

    @NonNull
    public String toString() {
        return name().toLowerCase(Locale.ROOT);
    }
}
