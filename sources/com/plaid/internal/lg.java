package com.plaid.internal;

import android.os.Build;
import android.webkit.WebResourceError;
import org.jetbrains.annotations.NotNull;

public final class lg {
    @NotNull
    public static final String a(@NotNull WebResourceError webResourceError) {
        if (Build.VERSION.SDK_INT < 23) {
            return "Could not get description, SDK is less than 23";
        }
        StringBuilder a10 = da.a("WebResourceError { Error Code: ");
        a10.append(webResourceError.getErrorCode());
        a10.append(" ; Description: ");
        a10.append(webResourceError.getDescription());
        a10.append(" }");
        return a10.toString();
    }
}
