package com.urbanairship.json;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class JsonException extends Exception {
    public JsonException(@NonNull String str) {
        super(str);
    }

    public JsonException(@NonNull String str, @Nullable Throwable th2) {
        super(str, th2);
    }
}
