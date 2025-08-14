package com.urbanairship.json;

import androidx.annotation.NonNull;

public interface JsonSerializable {
    @NonNull
    JsonValue toJsonValue();
}
