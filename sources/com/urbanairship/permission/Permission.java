package com.urbanairship.permission;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Locale;

public enum Permission implements JsonSerializable {
    DISPLAY_NOTIFICATIONS("display_notifications"),
    LOCATION("location");
    
    @NonNull
    private final String value;

    private Permission(@NonNull String str) {
        this.value = str;
    }

    @NonNull
    public static Permission fromJson(@NonNull JsonValue jsonValue) throws JsonException {
        String optString = jsonValue.optString();
        for (Permission permission : values()) {
            if (permission.value.equalsIgnoreCase(optString)) {
                return permission;
            }
        }
        throw new JsonException("Invalid permission: " + jsonValue);
    }

    @NonNull
    public String getValue() {
        return this.value;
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
