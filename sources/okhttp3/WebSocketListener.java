package okhttp3;

import okio.h;
import org.jetbrains.annotations.NotNull;

public abstract class WebSocketListener {
    public void onClosed(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
    }

    public void onClosing(@NotNull WebSocket webSocket, int i10, @NotNull String str) {
    }

    public void onFailure(@NotNull WebSocket webSocket, @NotNull Throwable th2, Response response) {
    }

    public void onMessage(@NotNull WebSocket webSocket, @NotNull String str) {
    }

    public void onMessage(@NotNull WebSocket webSocket, @NotNull h hVar) {
    }

    public void onOpen(@NotNull WebSocket webSocket, @NotNull Response response) {
    }
}
