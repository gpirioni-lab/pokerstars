package okhttp3.internal.http2;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public final class StreamResetException extends IOException {
    @NotNull
    public final ErrorCode errorCode;

    public StreamResetException(@NotNull ErrorCode errorCode2) {
        super("stream was reset: " + errorCode2);
        this.errorCode = errorCode2;
    }
}
