package okhttp3.internal.cache;

import java.io.IOException;
import okio.a0;
import org.jetbrains.annotations.NotNull;

public interface CacheRequest {
    void abort();

    @NotNull
    a0 body() throws IOException;
}
