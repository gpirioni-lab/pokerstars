package bp;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.h;
import zo.a;

public class f extends d {

    /* renamed from: e  reason: collision with root package name */
    private final String f41463e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final Map<String, String> f41464f;

    /* renamed from: g  reason: collision with root package name */
    private final OkHttpClient f41465g;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    public WebSocket f41466h;

    class a extends WebSocketListener {
        a() {
        }

        public void onClosed(@NonNull WebSocket webSocket, int i10, @NonNull String str) {
            f.this.f41466h = null;
            f.this.e(new zo.a(a.C0883a.CLOSED));
        }

        public void onClosing(@NonNull WebSocket webSocket, int i10, @NonNull String str) {
            webSocket.close(i10, str);
        }

        public void onFailure(@NonNull WebSocket webSocket, @NonNull Throwable th2, Response response) {
            f.this.e(new zo.a(a.C0883a.ERROR, new Exception(th2)));
            f.this.f41466h = null;
            f.this.e(new zo.a(a.C0883a.CLOSED));
        }

        public void onMessage(@NonNull WebSocket webSocket, @NonNull String str) {
            f.this.f(str);
        }

        public void onOpen(@NonNull WebSocket webSocket, @NonNull Response response) {
            zo.a aVar = new zo.a(a.C0883a.OPENED);
            aVar.c(f.this.p(response));
            f.this.e(aVar);
        }

        public void onMessage(@NonNull WebSocket webSocket, @NonNull h hVar) {
            f.this.f(hVar.C());
        }
    }

    public f(String str, @Nullable Map<String, String> map, OkHttpClient okHttpClient, boolean z10) {
        super.l(z10);
        this.f41463e = str;
        this.f41464f = map == null ? new HashMap<>() : map;
        this.f41465g = okHttpClient;
    }

    private void o(@NonNull Request.Builder builder, @NonNull Map<String, String> map) {
        for (Map.Entry next : map.entrySet()) {
            builder.addHeader((String) next.getKey(), (String) next.getValue());
        }
    }

    /* access modifiers changed from: private */
    @NonNull
    public TreeMap<String, String> p(@NonNull Response response) {
        TreeMap<String, String> treeMap = new TreeMap<>();
        Headers headers = response.headers();
        for (String next : headers.names()) {
            treeMap.put(next, headers.get(next));
        }
        return treeMap;
    }

    /* access modifiers changed from: protected */
    public void d() {
        Request.Builder url = new Request.Builder().url(this.f41463e);
        o(url, this.f41464f);
        this.f41466h = this.f41465g.newWebSocket(url.build(), new a());
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Object g() {
        return this.f41466h;
    }

    public void j() {
        WebSocket webSocket = this.f41466h;
        if (webSocket != null) {
            webSocket.close(1000, "");
        }
    }

    /* access modifiers changed from: protected */
    public void k(String str) {
        WebSocket webSocket = this.f41466h;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }
}
