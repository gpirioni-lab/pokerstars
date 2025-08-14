package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

public final class Internal {
    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String str) {
        return builder.addLenient$okhttp(str);
    }

    public static final void applyConnectionSpec(@NotNull ConnectionSpec connectionSpec, @NotNull SSLSocket sSLSocket, boolean z10) {
        connectionSpec.apply$okhttp(sSLSocket, z10);
    }

    public static final Response cacheGet(@NotNull Cache cache, @NotNull Request request) {
        return cache.get$okhttp(request);
    }

    @NotNull
    public static final String cookieToString(@NotNull Cookie cookie, boolean z10) {
        return cookie.toString$okhttp(z10);
    }

    public static final Cookie parseCookie(long j10, @NotNull HttpUrl httpUrl, @NotNull String str) {
        return Cookie.Companion.parse$okhttp(j10, httpUrl, str);
    }

    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder builder, @NotNull String str, @NotNull String str2) {
        return builder.addLenient$okhttp(str, str2);
    }
}
