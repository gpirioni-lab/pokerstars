package com.urbanairship.permission;

import androidx.annotation.NonNull;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Locale;

public enum PermissionStatus implements JsonSerializable {
    GRANTED("granted"),
    DENIED("denied"),
    NOT_DETERMINED("not_determined");
    
    @NonNull
    private final String value;

    private PermissionStatus(@NonNull String str) {
        this.value = str;
    }

    @NonNull
    public static PermissionStatus fromJson(@NonNull JsonValue jsonValue) throws JsonException {
        String optString = jsonValue.optString();
        for (PermissionStatus permissionStatus : values()) {
            if (permissionStatus.value.equalsIgnoreCase(optString)) {
                return permissionStatus;
            }
        }
        throw new JsonException("Invalid permission status: " + jsonValue);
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
