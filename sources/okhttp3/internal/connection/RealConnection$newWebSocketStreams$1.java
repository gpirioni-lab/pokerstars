package okhttp3.internal.connection;

import okhttp3.internal.ws.RealWebSocket;
import okio.f;
import okio.g;

public final class RealConnection$newWebSocketStreams$1 extends RealWebSocket.Streams {
    final /* synthetic */ Exchange $exchange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RealConnection$newWebSocketStreams$1(g gVar, f fVar, Exchange exchange) {
        super(true, gVar, fVar);
        this.$exchange = exchange;
    }

    public void close() {
        this.$exchange.bodyComplete(-1, true, true, null);
    }
}
