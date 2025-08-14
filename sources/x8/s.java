package x8;

import android.text.TextUtils;
import java.net.ProtocolException;
import java.util.Map;
import javax.net.ssl.SSLPeerUnverifiedException;
import n8.i;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.h;
import u7.c;

public class s implements e {

    /* renamed from: a  reason: collision with root package name */
    private WebSocket f18925a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public d f18926b;

    public s(d dVar) {
        this.f18926b = dVar;
        dVar.a(p.INIT);
    }

    public void a(i iVar) throws IllegalArgumentException {
        String str;
        Request.Builder url = new Request.Builder().url(iVar.d());
        for (Map.Entry next : iVar.c().entrySet()) {
            url.addHeader((String) next.getKey(), (String) next.getValue());
        }
        Request build = url.build();
        if (iVar.b() != null) {
            str = " with Pinning Keys " + c.f17176a.m(TextUtils.join(",", iVar.b()));
        } else {
            str = " with no Pinning Keys";
        }
        c.f17176a.a("SocketWrapperOK", "Socket connecting...." + str);
        this.f18925a = u8.a.c(build, new a());
        this.f18926b.a(p.CONNECTING);
    }

    public void disconnect() {
        c.f17176a.a("SocketWrapperOK", "Socket disconnect was called");
        if (this.f18925a != null) {
            this.f18926b.a(p.CLOSING);
            this.f18925a.close(1000, "Disconnected by device");
        }
    }

    public void send(String str) {
        c cVar = c.f17176a;
        cVar.a("SocketWrapperOK", "Socket send " + cVar.m(str));
        WebSocket webSocket = this.f18925a;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    public class a extends WebSocketListener {
        public a() {
        }

        public void a(Throwable th2, String str) {
            s.this.f18926b.a(p.CLOSED);
            if (th2 instanceof SSLPeerUnverifiedException) {
                s.this.f18926b.onDisconnected(th2.getMessage(), 1200);
            } else if ((th2 instanceof ProtocolException) && !str.isEmpty()) {
                if (str.contains("HTTP_PROXY_AUTH (407)")) {
                    s.this.f18926b.onDisconnected("identity token is invalid", 4407);
                } else if (str.contains("401")) {
                    s.this.f18926b.onDisconnected("identity token is invalid", 4401);
                }
            }
        }

        public void onClosed(WebSocket webSocket, int i10, String str) {
            c cVar = c.f17176a;
            cVar.i("SocketWrapperOK", "onClosed() called with: code = [" + i10 + "], reason = [" + str + "]");
            s.this.f18926b.a(p.CLOSED);
        }

        public void onClosing(WebSocket webSocket, int i10, String str) {
            c cVar = c.f17176a;
            cVar.i("SocketWrapperOK", "onClosing() called with: code = [" + i10 + "], reason = [" + str + "]");
            s.this.f18926b.onDisconnected(str, i10);
            s.this.f18926b.a(p.CLOSING);
        }

        public void onFailure(WebSocket webSocket, Throwable th2, Response response) {
            String str;
            if (th2 != null) {
                str = th2.getMessage();
            } else {
                str = "";
            }
            c cVar = c.f17176a;
            cVar.i("SocketWrapperOK", "onFailure() called with: webSocket = [" + webSocket + "], throwable = [" + th2 + "], response = [" + response + "]ErrorMessage = " + str);
            a(th2, str);
        }

        public void onMessage(WebSocket webSocket, String str) {
            c cVar = c.f17176a;
            cVar.i("SocketWrapperOK", "---- Socket onMessage callback with text: " + cVar.m(str));
            s.this.f18926b.b(str);
        }

        public void onOpen(WebSocket webSocket, Response response) {
            c cVar = c.f17176a;
            cVar.i("SocketWrapperOK", "onOpen() called with: response = [" + response + "]");
            s.this.f18926b.a(p.OPEN);
        }

        public void onMessage(WebSocket webSocket, h hVar) {
            c.f17176a.i("SocketWrapperOK", "Socket onMessage callback with ByteString");
        }
    }
}
