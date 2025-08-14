package we;

import android.net.Uri;
import android.os.Environment;
import android.os.StatFs;
import com.google.common.net.HttpHeaders;
import com.pokerstars.mf.d1;
import com.pokerstars.mf.f4;
import com.pokerstars.mf.k1;
import com.pokerstars.mf.w;
import com.pokerstars.mpbba.api.utils.UrlUtils;
import com.pokerstars.mpbba.impl.utils.NetworkHandler;
import gf.g;
import java.net.CookieManager;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s0;
import ld.f0;
import okhttp3.Cache;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.JavaNetCookieJar;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

public final class n0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final n0 f28735a = new n0();

    /* renamed from: b  reason: collision with root package name */
    private static OkHttpClient f28736b;

    public static final class a implements Interceptor {
        @NotNull
        public final Response intercept(@NotNull Interceptor.Chain chain) {
            Request request;
            if (s.W(chain.request().url().encodedPath(), "/clbservice", false, 2, (Object) null)) {
                Request.Builder newBuilder = chain.request().newBuilder();
                HttpUrl.Builder newBuilder2 = chain.request().url().newBuilder();
                newBuilder2.addQueryParameter("caller", "NG");
                newBuilder2.addQueryParameter("caller_os", "ANDROID");
                newBuilder2.addQueryParameter("caller_version", Uri.encode(w.f31748c.c()));
                Unit unit = Unit.f39065a;
                request = newBuilder.url(newBuilder2.build()).build();
            } else {
                request = chain.request();
            }
            return chain.proceed(request);
        }
    }

    public static final class b implements Interceptor {
        @NotNull
        public final Response intercept(@NotNull Interceptor.Chain chain) {
            Request request;
            if (s.W(chain.request().url().encodedPath(), "/auth/session", false, 2, (Object) null) || s.W(chain.request().url().encodedPath(), "/bonus/getCodeInfo", false, 2, (Object) null) || s.W(chain.request().url().encodedPath(), "/user/check/fiscalCode", false, 2, (Object) null) || s.W(chain.request().url().encodedPath(), "/user/get/italyBirthPlace", false, 2, (Object) null)) {
                Request.Builder newBuilder = chain.request().newBuilder();
                f4.b bVar = f4.f31157e;
                String r10 = bVar.a().r("SBTK");
                Request.Builder addHeader = newBuilder.addHeader(HttpHeaders.COOKIE, "SBTK=" + r10);
                String r11 = bVar.a().r("SBSG");
                Request.Builder addHeader2 = addHeader.addHeader(HttpHeaders.COOKIE, "SBSG=" + r11);
                String r12 = bVar.a().r("WBID");
                request = addHeader2.addHeader(HttpHeaders.COOKIE, "WBID=" + r12).addHeader(HttpHeaders.ORIGIN, bVar.a().r("AUTH_ORIGIN")).build();
            } else {
                request = chain.request();
            }
            return chain.proceed(request);
        }
    }

    public static final class c implements Interceptor {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ g f28737a;

        public c(g gVar) {
            this.f28737a = gVar;
        }

        @NotNull
        public final Response intercept(@NotNull Interceptor.Chain chain) {
            Request request;
            if (s.W(chain.request().url().encodedPath(), "/graphql", false, 2, (Object) null)) {
                request = n0.f28735a.b(chain.request().newBuilder(), this.f28737a.e()).build();
            } else {
                request = chain.request();
            }
            return chain.proceed(request);
        }
    }

    private n0() {
    }

    /* access modifiers changed from: private */
    public final Request.Builder b(Request.Builder builder, Map<String, String> map) {
        for (Map.Entry next : map.entrySet()) {
            builder.addHeader((String) next.getKey(), (String) next.getValue());
        }
        return builder;
    }

    @NotNull
    public static final String c(@NotNull String str) {
        return e(str, (String) null, 2, (Object) null);
    }

    @NotNull
    public static final String d(@NotNull String str, @NotNull String str2) {
        boolean z10;
        StringBuilder sb2;
        if (str.length() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || r.R(str, "http", false, 2, (Object) null) || r.R(str, str2, false, 2, (Object) null)) {
            return str;
        }
        if (r.R(str, "//", false, 2, (Object) null)) {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(":");
        } else if (!r.R(str, ":", false, 2, (Object) null)) {
            return str;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str2);
        }
        sb2.append(str);
        return sb2.toString();
    }

    public static /* synthetic */ String e(String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "https";
        }
        return d(str, str2);
    }

    @NotNull
    public static final OkHttpClient f() {
        if (f28736b == null) {
            StatFs statFs = new StatFs(Environment.getRootDirectory().getAbsolutePath());
            long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
            long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
            long j10 = (long) 100;
            long j11 = (blockCountLong / j10) * ((long) 3);
            if (j11 <= 0) {
                j11 = (availableBlocksLong / j10) * ((long) 10);
                if (j11 <= 0) {
                    j11 = NetworkHandler.DISK_CACHE_SIZE;
                }
            }
            OkHttpClient.Builder cache = new OkHttpClient.Builder().cache(new Cache(f0.y0().getCacheDir(), j11));
            cache.addInterceptor(new a());
            cache.addInterceptor(new b());
            g h10 = ff.a.f38392a.a().h();
            if (h10 != null) {
                cache.addInterceptor(new c(h10));
            }
            if (k1.OK_HTTP_COOKIE_HANDLER.on()) {
                cache.cookieJar(new JavaNetCookieJar(new CookieManager()));
            }
            boolean unused = r.B(w.f31748c.e(), "PR", true);
            f28736b = cache.build();
        }
        OkHttpClient okHttpClient = f28736b;
        if (okHttpClient == null) {
            return null;
        }
        return okHttpClient;
    }

    @NotNull
    public static final String g(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        String str4;
        Uri safeParseUri = UrlUtils.safeParseUri("HttpUtils", str);
        Uri.Builder clearQuery = safeParseUri.buildUpon().clearQuery();
        for (String next : safeParseUri.getQueryParameterNames()) {
            if (Intrinsics.a(next, str2)) {
                str4 = str3;
            } else {
                List<String> queryParameters = safeParseUri.getQueryParameters(next);
                str4 = queryParameters.get(queryParameters.size() - 1);
            }
            clearQuery.appendQueryParameter(next, str4);
        }
        return clearQuery.toString();
    }

    @NotNull
    public static final String h(@NotNull String str) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(kotlin.text.b.f43366b));
            StringBuilder sb2 = new StringBuilder();
            for (byte valueOf : digest) {
                s0 s0Var = s0.f39155a;
                sb2.append(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(valueOf)}, 1)));
            }
            return sb2.toString();
        } catch (NoSuchAlgorithmException e10) {
            d1.f(e10);
            return "";
        }
    }
}
