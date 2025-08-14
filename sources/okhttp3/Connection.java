package okhttp3;

import java.net.Socket;
import org.jetbrains.annotations.NotNull;

public interface Connection {
    Handshake handshake();

    @NotNull
    Protocol protocol();

    @NotNull
    Route route();

    @NotNull
    Socket socket();
}
