package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class EventListener {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final EventListener NONE = new EventListener$Companion$NONE$1();

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public interface Factory {
        @NotNull
        EventListener create(@NotNull Call call);
    }

    public void cacheConditionalHit(@NotNull Call call, @NotNull Response response) {
    }

    public void cacheHit(@NotNull Call call, @NotNull Response response) {
    }

    public void cacheMiss(@NotNull Call call) {
    }

    public void callEnd(@NotNull Call call) {
    }

    public void callFailed(@NotNull Call call, @NotNull IOException iOException) {
    }

    public void callStart(@NotNull Call call) {
    }

    public void canceled(@NotNull Call call) {
    }

    public void connectEnd(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol) {
    }

    public void connectFailed(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy, Protocol protocol, @NotNull IOException iOException) {
    }

    public void connectStart(@NotNull Call call, @NotNull InetSocketAddress inetSocketAddress, @NotNull Proxy proxy) {
    }

    public void connectionAcquired(@NotNull Call call, @NotNull Connection connection) {
    }

    public void connectionReleased(@NotNull Call call, @NotNull Connection connection) {
    }

    public void dnsEnd(@NotNull Call call, @NotNull String str, @NotNull List<InetAddress> list) {
    }

    public void dnsStart(@NotNull Call call, @NotNull String str) {
    }

    public void proxySelectEnd(@NotNull Call call, @NotNull HttpUrl httpUrl, @NotNull List<Proxy> list) {
    }

    public void proxySelectStart(@NotNull Call call, @NotNull HttpUrl httpUrl) {
    }

    public void requestBodyEnd(@NotNull Call call, long j10) {
    }

    public void requestBodyStart(@NotNull Call call) {
    }

    public void requestFailed(@NotNull Call call, @NotNull IOException iOException) {
    }

    public void requestHeadersEnd(@NotNull Call call, @NotNull Request request) {
    }

    public void requestHeadersStart(@NotNull Call call) {
    }

    public void responseBodyEnd(@NotNull Call call, long j10) {
    }

    public void responseBodyStart(@NotNull Call call) {
    }

    public void responseFailed(@NotNull Call call, @NotNull IOException iOException) {
    }

    public void responseHeadersEnd(@NotNull Call call, @NotNull Response response) {
    }

    public void responseHeadersStart(@NotNull Call call) {
    }

    public void satisfactionFailure(@NotNull Call call, @NotNull Response response) {
    }

    public void secureConnectEnd(@NotNull Call call, Handshake handshake) {
    }

    public void secureConnectStart(@NotNull Call call) {
    }
}
