package okhttp3.logging;

import al.c;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s0;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import okio.e;
import okio.g;
import okio.m;
import org.jetbrains.annotations.NotNull;

public final class HttpLoggingInterceptor implements Interceptor {
    @NotNull
    private volatile Set<String> headersToRedact;
    @NotNull
    private volatile Level level;
    @NotNull
    private final Logger logger;

    public enum Level {
        NONE,
        BASIC,
        HEADERS,
        BODY
    }

    public interface Logger {
        @NotNull
        public static final Companion Companion = Companion.$$INSTANCE;
        @NotNull
        public static final Logger DEFAULT = new Companion.DefaultLogger();

        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private static final class DefaultLogger implements Logger {
                public void log(@NotNull String str) {
                    Platform.log$default(Platform.Companion.get(), str, 0, (Throwable) null, 6, (Object) null);
                }
            }

            private Companion() {
            }
        }

        void log(@NotNull String str);
    }

    public HttpLoggingInterceptor() {
        this((Logger) null, 1, (DefaultConstructorMarker) null);
    }

    public HttpLoggingInterceptor(@NotNull Logger logger2) {
        this.logger = logger2;
        this.headersToRedact = t0.e();
        this.level = Level.NONE;
    }

    private final boolean bodyHasUnknownEncoding(Headers headers) {
        String str = headers.get("Content-Encoding");
        if (str != null && !r.B(str, "identity", true) && !r.B(str, "gzip", true)) {
            return true;
        }
        return false;
    }

    private final void logHeader(Headers headers, int i10) {
        String str;
        if (this.headersToRedact.contains(headers.name(i10))) {
            str = "██";
        } else {
            str = headers.value(i10);
        }
        Logger logger2 = this.logger;
        logger2.log(headers.name(i10) + ": " + str);
    }

    @NotNull
    /* renamed from: -deprecated_level  reason: not valid java name */
    public final Level m215deprecated_level() {
        return this.level;
    }

    @NotNull
    public final Level getLevel() {
        return this.level;
    }

    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) throws IOException {
        boolean z10;
        boolean z11;
        String str;
        String str2;
        boolean z12;
        long j10;
        char c10;
        String str3;
        String str4;
        Charset charset;
        Throwable th2;
        Charset charset2;
        Interceptor.Chain chain2 = chain;
        Level level2 = this.level;
        Request request = chain.request();
        if (level2 == Level.NONE) {
            return chain2.proceed(request);
        }
        if (level2 == Level.BODY) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 || level2 == Level.HEADERS) {
            z11 = true;
        } else {
            z11 = false;
        }
        RequestBody body = request.body();
        Connection connection = chain.connection();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request.method());
        sb2.append(' ');
        sb2.append(request.url());
        if (connection != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            sb3.append(connection.protocol());
            str = sb3.toString();
        } else {
            str = "";
        }
        sb2.append(str);
        String sb4 = sb2.toString();
        if (!z11 && body != null) {
            sb4 = sb4 + " (" + body.contentLength() + "-byte body)";
        }
        this.logger.log(sb4);
        if (z11) {
            Headers headers = request.headers();
            if (body != null) {
                MediaType contentType = body.contentType();
                if (contentType != null && headers.get("Content-Type") == null) {
                    this.logger.log("Content-Type: " + contentType);
                }
                if (body.contentLength() != -1 && headers.get("Content-Length") == null) {
                    this.logger.log("Content-Length: " + body.contentLength());
                }
            }
            int size = headers.size();
            for (int i10 = 0; i10 < size; i10++) {
                logHeader(headers, i10);
            }
            if (!z10 || body == null) {
                this.logger.log("--> END " + request.method());
            } else if (bodyHasUnknownEncoding(request.headers())) {
                this.logger.log("--> END " + request.method() + " (encoded body omitted)");
            } else if (body.isDuplex()) {
                this.logger.log("--> END " + request.method() + " (duplex request body omitted)");
            } else if (body.isOneShot()) {
                this.logger.log("--> END " + request.method() + " (one-shot body omitted)");
            } else {
                e eVar = new e();
                body.writeTo(eVar);
                MediaType contentType2 = body.contentType();
                if (contentType2 == null || (charset2 = contentType2.charset(StandardCharsets.UTF_8)) == null) {
                    charset2 = StandardCharsets.UTF_8;
                }
                this.logger.log("");
                if (Utf8Kt.isProbablyUtf8(eVar)) {
                    this.logger.log(eVar.D0(charset2));
                    this.logger.log("--> END " + request.method() + " (" + body.contentLength() + "-byte body)");
                } else {
                    this.logger.log("--> END " + request.method() + " (binary " + body.contentLength() + "-byte body omitted)");
                }
            }
        }
        long nanoTime = System.nanoTime();
        try {
            Response proceed = chain2.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - nanoTime);
            ResponseBody body2 = proceed.body();
            long contentLength = body2.contentLength();
            if (contentLength != -1) {
                str2 = contentLength + "-byte";
            } else {
                str2 = "unknown-length";
            }
            Logger logger2 = this.logger;
            StringBuilder sb5 = new StringBuilder();
            String str5 = "-byte body)";
            sb5.append("<-- ");
            sb5.append(proceed.code());
            if (proceed.message().length() == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                str3 = "";
                j10 = contentLength;
                c10 = ' ';
            } else {
                String message = proceed.message();
                j10 = contentLength;
                StringBuilder sb6 = new StringBuilder();
                c10 = ' ';
                sb6.append(' ');
                sb6.append(message);
                str3 = sb6.toString();
            }
            sb5.append(str3);
            sb5.append(c10);
            sb5.append(proceed.request().url());
            sb5.append(" (");
            sb5.append(millis);
            sb5.append("ms");
            if (!z11) {
                str4 = ", " + str2 + " body";
            } else {
                str4 = "";
            }
            sb5.append(str4);
            sb5.append(')');
            logger2.log(sb5.toString());
            if (z11) {
                Headers headers2 = proceed.headers();
                int size2 = headers2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    logHeader(headers2, i11);
                }
                if (!z10 || !HttpHeaders.promisesBody(proceed)) {
                    this.logger.log("<-- END HTTP");
                } else if (bodyHasUnknownEncoding(proceed.headers())) {
                    this.logger.log("<-- END HTTP (encoded body omitted)");
                } else {
                    g source = body2.source();
                    source.request(Long.MAX_VALUE);
                    e c11 = source.c();
                    Long l10 = null;
                    if (r.B("gzip", headers2.get("Content-Encoding"), true)) {
                        Long valueOf = Long.valueOf(c11.size());
                        m mVar = new m(c11.clone());
                        try {
                            c11 = new e();
                            c11.T(mVar);
                            c.a(mVar, (Throwable) null);
                            l10 = valueOf;
                        } catch (Throwable th3) {
                            Throwable th4 = th3;
                            c.a(mVar, th2);
                            throw th4;
                        }
                    }
                    MediaType contentType3 = body2.contentType();
                    if (contentType3 == null || (charset = contentType3.charset(StandardCharsets.UTF_8)) == null) {
                        charset = StandardCharsets.UTF_8;
                    }
                    if (!Utf8Kt.isProbablyUtf8(c11)) {
                        this.logger.log("");
                        this.logger.log("<-- END HTTP (binary " + c11.size() + "-byte body omitted)");
                        return proceed;
                    }
                    if (j10 != 0) {
                        this.logger.log("");
                        this.logger.log(c11.clone().D0(charset));
                    }
                    if (l10 != null) {
                        this.logger.log("<-- END HTTP (" + c11.size() + "-byte, " + l10 + "-gzipped-byte body)");
                    } else {
                        this.logger.log("<-- END HTTP (" + c11.size() + str5);
                    }
                }
            }
            return proceed;
        } catch (Exception e10) {
            Exception exc = e10;
            this.logger.log("<-- HTTP FAILED: " + exc);
            throw exc;
        }
    }

    public final void level(@NotNull Level level2) {
        this.level = level2;
    }

    public final void redactHeader(@NotNull String str) {
        TreeSet treeSet = new TreeSet(r.D(s0.f39155a));
        boolean unused = w.z(treeSet, this.headersToRedact);
        treeSet.add(str);
        this.headersToRedact = treeSet;
    }

    @NotNull
    public final HttpLoggingInterceptor setLevel(@NotNull Level level2) {
        this.level = level2;
        return this;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HttpLoggingInterceptor(Logger logger2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Logger.DEFAULT : logger2);
    }
}
