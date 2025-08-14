package com.pokerstars.mpbba.api.utils;

import android.net.Uri;
import com.pokerstars.mpbba.api.PlatformApplication;
import com.pokerstars.mpbba.impl.components.WebComponentsConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class UrlUtils {
    @NotNull
    public static final UrlUtils INSTANCE = new UrlUtils();

    private UrlUtils() {
    }

    public static final boolean isNotAboutBlank(@NotNull Uri uri) {
        return !Intrinsics.a(uri.toString(), WebComponentsConstants.ABOUT_BLANK);
    }

    @NotNull
    public static final Uri safeParseUri(@NotNull String str, String str2) {
        boolean z10;
        if (str2 == null || r.E(str2)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return Uri.parse(str2);
        }
        String str3 = "UrlUtils: " + str + " is trying to parse an invalid URL with value: " + str2;
        PlatformApplication.getInstance().onReportError(str3, new Throwable(str3));
        return Uri.parse(WebComponentsConstants.ABOUT_BLANK);
    }
}
