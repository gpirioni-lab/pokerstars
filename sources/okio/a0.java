package okio;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import org.jetbrains.annotations.NotNull;

public interface a0 extends Closeable, Flushable {
    void close() throws IOException;

    void flush() throws IOException;

    @NotNull
    d0 timeout();

    void write(@NotNull e eVar, long j10) throws IOException;
}
