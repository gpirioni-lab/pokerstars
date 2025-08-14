package u8;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Callback;
import okhttp3.CertificatePinner;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.jetbrains.annotations.NotNull;
import u7.c;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J&\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007J\b\u0010\u000b\u001a\u00020\tH\u0007J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0007J\b\u0010\u0011\u001a\u00020\u0010H\u0002R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0016"}, d2 = {"Lu8/a;", "", "Lokhttp3/Request;", "request", "", "", "keys", "Lokhttp3/Callback;", "callback", "", "d", "b", "Lokhttp3/WebSocketListener;", "listener", "Lokhttp3/WebSocket;", "c", "Lokhttp3/OkHttpClient;", "a", "Lokhttp3/OkHttpClient;", "_okHttpClient", "<init>", "()V", "infra_release"}, k = 1, mv = {1, 6, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f18795a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static OkHttpClient f18796b;

    static {
        a aVar = new a();
        f18795a = aVar;
        f18796b = aVar.a();
    }

    private a() {
    }

    private final OkHttpClient a() {
        OkHttpClient.Builder pingInterval = new OkHttpClient.Builder().addInterceptor(new b()).pingInterval(20000, TimeUnit.MILLISECONDS);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        return pingInterval.connectTimeout(1, timeUnit).readTimeout(1, timeUnit).writeTimeout(1, timeUnit).followRedirects(true).build();
    }

    public static final synchronized void b() {
        synchronized (a.class) {
            f18796b.dispatcher().cancelAll();
        }
    }

    @NotNull
    public static final synchronized WebSocket c(@NotNull Request request, @NotNull WebSocketListener webSocketListener) {
        WebSocket newWebSocket;
        synchronized (a.class) {
            newWebSocket = f18796b.newWebSocket(request, webSocketListener);
        }
        return newWebSocket;
    }

    public static final synchronized void d(@NotNull Request request, @NotNull List<String> list, @NotNull Callback callback) {
        synchronized (a.class) {
            CertificatePinner.Builder builder = new CertificatePinner.Builder();
            for (String str : list) {
                builder = builder.add(StyleConstants.SpecialSymbols.WILD_CARD, str);
            }
            CertificatePinner build = builder.build();
            if (Intrinsics.a(f18796b.certificatePinner().getPins(), build.getPins())) {
                c.f17176a.a("OkHttpClientHolder", "Pinning keys are the same. Skipping building new client.");
            } else {
                f18796b = f18796b.newBuilder().certificatePinner(build).build();
            }
            FirebasePerfOkHttpClient.enqueue(f18796b.newCall(request), callback);
        }
    }
}
