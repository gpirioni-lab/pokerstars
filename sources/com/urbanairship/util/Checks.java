package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class Checks {
    public static void checkArgument(boolean z10, @NonNull String str) {
        if (!z10) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void checkNotNull(@Nullable Object obj, @NonNull String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
