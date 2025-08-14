package okio;

import java.io.Closeable;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public interface c0 extends Closeable {
    void close() throws IOException;

    long read(@NotNull e eVar, long j10) throws IOException;

    @NotNull
    d0 timeout();
}
