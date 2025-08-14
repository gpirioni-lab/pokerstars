package com.pokerstars.mpsrv.impl;

import android.annotation.TargetApi;
import android.graphics.Paint;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.pokerstars.mpsrv.Configuration;
import com.pokerstars.mpsrv.Engine;
import com.pokerstars.mpsrv.Logger;
import com.pokerstars.mpsrv.api.StringUtils;
import com.urbanairship.util.PlatformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WebViewUtils {
    public static final Pattern CHROME_PATTERN = Pattern.compile(".*?Chrome/(\\d+)");
    public static final int DEFAULT_NEW_CHROME_VERSION = 76;
    private static final Map<Integer, String> SSL_ERROR_STRINGS = new HashMap<Integer, String>() {
        {
            put(0, "not yet valid");
            put(1, "expired");
            put(2, "id mismatch");
            put(3, "untrusted");
            put(4, "invalid date");
            put(5, PlatformUtils.UNKNOWN);
        }
    };
    private static Boolean hasOldChrome = null;
    public static int newChromeVersion = 76;

    public static class SSLErrorException extends Exception {
        public static final long serialVersionUID = 0;

        public SSLErrorException(String str) {
            super(str);
        }
    }

    private static boolean checkOldChrome(@NonNull WebView webView) {
        int i10;
        if (hasOldChrome == null) {
            hasOldChrome = Boolean.FALSE;
            try {
                String userAgentString = webView.getSettings().getUserAgentString();
                if (!TextUtils.isEmpty(userAgentString)) {
                    Matcher matcher = CHROME_PATTERN.matcher(userAgentString);
                    if (matcher.find()) {
                        boolean z10 = true;
                        String group = matcher.group(1);
                        if (!TextUtils.isEmpty(group)) {
                            try {
                                i10 = Integer.parseInt(group);
                            } catch (Throwable unused) {
                                i10 = 0;
                            }
                            if (i10 > 0) {
                                if (i10 < newChromeVersion) {
                                    hasOldChrome = Boolean.valueOf(z10);
                                }
                            }
                            z10 = false;
                            hasOldChrome = Boolean.valueOf(z10);
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
        }
        return hasOldChrome.booleanValue();
    }

    @TargetApi(26)
    public static void logRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        if (Engine.isStarted() && webView != null && renderProcessGoneDetail != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onRenderProcessGone() reason: ");
            if (renderProcessGoneDetail.didCrash()) {
                str = "render process crashed";
            } else {
                str = "killed by system";
            }
            sb2.append(str);
            sb2.append(" when viewing ");
            sb2.append(safeToLogUrl(webView.getOriginalUrl()));
            Logger.logEvent("WVL", sb2.toString());
        }
    }

    public static void reportHttpError(@NonNull int i10, @NonNull Uri uri) {
        SrvApplicationImpl.getInstance().onHttpError(i10, uri);
    }

    public static void reportPageStarted(@Nullable String str) {
        String safeToLogUrl;
        if (Engine.isStarted() && (safeToLogUrl = safeToLogUrl(str)) != null) {
            Logger.logEvent("WVL", "Started loading " + safeToLogUrl);
        }
    }

    public static void reportSslError(@Nullable SslError sslError) {
        String safeToLogUrl;
        if (sslError != null && Engine.isStarted() && (safeToLogUrl = safeToLogUrl(sslError.getUrl())) != null) {
            String str = SSL_ERROR_STRINGS.get(Integer.valueOf(sslError.getPrimaryError()));
            if (str == null) {
                str = "unknown (" + sslError.getPrimaryError() + ")";
            }
            String str2 = "WVL: SSL " + str + " error for " + safeToLogUrl;
            SrvApplicationImpl.getInstance().onReportError(str2, new SSLErrorException(str2));
        }
    }

    public static void reportWebViewException(@NonNull Throwable th2, @NonNull String str) {
        try {
            SrvApplicationImpl instance = SrvApplicationImpl.getInstance();
            instance.onReportError("reportWebViewException - " + str, th2);
        } catch (Throwable unused) {
        }
    }

    @Nullable
    public static String safeToLogUrl(@Nullable String str) {
        Uri parse;
        String path;
        if (str == null) {
            return null;
        }
        try {
            if (!StringUtils.safeToLowerCase(str).startsWith("http") || (parse = Uri.parse(str)) == null) {
                return null;
            }
            String scheme = parse.getScheme();
            String host = parse.getHost();
            if (scheme == null || host == null) {
                return null;
            }
            String str2 = scheme + "://" + host;
            if (!Configuration.isInternalBuild() || (path = parse.getPath()) == null) {
                return str2;
            }
            return str2 + path;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void setNewChromeVersion(int i10) {
        newChromeVersion = i10;
    }

    public static boolean setSoftwareLayerForOldChrome(@Nullable WebView webView) {
        if (webView == null || !checkOldChrome(webView)) {
            return false;
        }
        webView.setLayerType(1, (Paint) null);
        return true;
    }
}
