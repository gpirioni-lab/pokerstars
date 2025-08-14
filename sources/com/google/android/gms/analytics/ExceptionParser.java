package com.google.android.gms.analytics;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public interface ExceptionParser {
    @NonNull
    String getDescription(@Nullable String str, @NonNull Throwable th2);
}
