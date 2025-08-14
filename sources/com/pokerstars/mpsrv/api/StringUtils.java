package com.pokerstars.mpsrv.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Locale;

public class StringUtils {
    @NonNull
    public static String safeToLowerCase(@Nullable String str) {
        return safeToLowerCase(str, Locale.getDefault());
    }

    @NonNull
    public static String safeToLowerCase(@Nullable String str, @NonNull Locale locale) {
        return str != null ? str.toLowerCase(locale) : "";
    }
}
