package okhttp3.logging;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Call;
import okhttp3.Connection;
import okhttp3.EventListener;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.jetbrains.annotations.NotNull;

public final class LoggingEventListener extends EventListener {
    @NotNull
    private final HttpLoggingInterceptor.Logger logger;
    private long startNs;

    private LoggingEventListener(HttpLoggingInterceptor.Logger logger2) {
        this.logger = logger2;
    }

    public /* synthetic */ LoggingEventListener(HttpLoggingInterceptor.Logger logger2, DefaultConstructorMarker defaultConstructorMarker) {
        this(logger2);
    }

    private final void logWithTime(String str) {
        long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this.startNs);
        HttpLoggingInterceptor.Logger logger2 = this.logger;
        logger2.log('[' + millis + " ms] " + str);
    }

    public void cacheConditionalHit(@NotNull Call call, @NotNull Response response) {
        logWithTime("cacheConditionalHit: " + response);
    }

    public void cacheHit(@NotNull Call call, @NotNull Response response) {
        logWithTime("cacheHit: " + response);
    }

    public void cacheMiss(@NotNull Call call) {
        logWithTime("cacheMiss");
    }

    public void callEnd(@NotNull Call call) {
        logWithTime("callEnd");
    }

    public void callFailed(@NotNull Call call, @NotNull IOException iOException) {
        logWithTime("callFailed: " + iOException);
    }

    public void callStart(@NotNull Call call) {
        this.startNs = System.nanoTime();
        logWithTime("callStart: " + call.request());
    }

    public void canceled(@NotNull Call call) {
        logWithTime("canceled");
    }

    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol) {
        logWithTime("connectEnd: " + protocol);
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol, @NotNull IOException iOException) {
        logWithTime("connectFailed: " + protocol + ' ' + iOException);
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
        logWithTime("connectStart: " + inetSocketAddress + ' ' + proxy);
    }

    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
        logWithTime("connectionAcquired: " + connection);
    }

    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
        logWithTime("connectionReleased");
    }

    public void dnsEnd(@NotNull Call call, @NotNull String str, @NotNull List<? extends InetAddress> list) {
        logWithTime("dnsEnd: " + list);
    }

    public void dnsStart(@NotNull Call call, @NotNull String str) {
        logWithTime("dnsStart: " + str);
    }

    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl httpUrl, @NotNull List<? extends Proxy> list) {
        logWithTime("proxySelectEnd: " + list);
    }

    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl httpUrl) {
        logWithTime("proxySelectStart: " + httpUrl);
    }

    public void requestBodyEnd(@NotNull Call call, long j10) {
        logWithTime("requestBodyEnd: byteCount=" + j10);
    }

    public void requestBodyStart(@NotNull Call call) {
        logWithTime("requestBodyStart");
    }

    public void requestFailed(@NotNull Call call, @NotNull IOException iOException) {
        logWithTime("requestFailed: " + iOException);
    }

    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
        logWithTime("requestHeadersEnd");
    }

    public void requestHeadersStart(@NotNull Call call) {
        logWithTime("requestHeadersStart");
    }

    public void responseBodyEnd(@NotNull Call call, long j10) {
        logWithTime("responseBodyEnd: byteCount=" + j10);
    }

    public void responseBodyStart(@NotNull Call call) {
        logWithTime("responseBodyStart");
    }

    public void responseFailed(@NotNull Call call, @NotNull IOException iOException) {
        logWithTime("responseFailed: " + iOException);
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
        logWithTime("responseHeadersEnd: " + response);
    }

    public void responseHeadersStart(@NotNull Call call) {
        logWithTime("responseHeadersStart");
    }

    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
        logWithTime("satisfactionFailure: " + response);
    }

    public void secureConnectEnd(@NotNull Call call, Handshake handshake) {
        logWithTime("secureConnectEnd: " + handshake);
    }

    public void secureConnectStart(@NotNull Call call) {
        logWithTime("secureConnectStart");
    }

    public static class Factory implements EventListener.Factory {
        @NotNull
        private final HttpLoggingInterceptor.Logger logger;

        public Factory() {
            this((HttpLoggingInterceptor.Logger) null, 1, (DefaultConstructorMarker) null);
        }

        public Factory(@NotNull HttpLoggingInterceptor.Logger logger2) {
            this.logger = logger2;
        }

        @NotNull
        public EventListener create(@NotNull Call call) {
            return new LoggingEventListener(this.logger, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Factory(HttpLoggingInterceptor.Logger logger2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? HttpLoggingInterceptor.Logger.DEFAULT : logger2);
        }
    }
}
