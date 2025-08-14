package com.pokerstars.mpbba.api.utils;

import android.net.Uri;
import com.pokerstars.mpbba.api.PlatformApplication;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class UrlOverrideUtils {
    @NotNull
    public static final UrlOverrideUtils INSTANCE = new UrlOverrideUtils();

    private UrlOverrideUtils() {
    }

    @NotNull
    public static final String overrideUrl(@NotNull String str, @NotNull String str2) {
        try {
            Uri safeParseUri = UrlUtils.safeParseUri("overrideUrl()", str2);
            Uri.Builder buildUpon = UrlUtils.safeParseUri("overrideUrl()", str).buildUpon();
            UrlOverrideUtils urlOverrideUtils = INSTANCE;
            urlOverrideUtils.setIfNotEmpty(safeParseUri.getScheme(), new UrlOverrideUtils$overrideUrl$1(buildUpon));
            urlOverrideUtils.setIfNotEmpty(safeParseUri.getAuthority(), new UrlOverrideUtils$overrideUrl$2(buildUpon));
            urlOverrideUtils.setIfNotEmpty(safeParseUri.getPath(), new UrlOverrideUtils$overrideUrl$3(buildUpon));
            for (String next : safeParseUri.getQueryParameterNames()) {
                buildUpon.appendQueryParameter(next, safeParseUri.getQueryParameter(next));
            }
            return buildUpon.build().toString();
        } catch (Throwable th2) {
            PlatformApplication.getInstance().onReportError("overrideUrl failed", th2);
            return "";
        }
    }

    public final void setIfNotEmpty(String str, @NotNull Function1<? super String, Uri.Builder> function1) {
        boolean z10;
        if (str != null) {
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                function1.invoke(str);
            }
        }
    }
}
