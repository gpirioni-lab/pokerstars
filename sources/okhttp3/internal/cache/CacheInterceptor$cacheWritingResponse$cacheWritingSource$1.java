package okhttp3.internal.cache;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;
import okio.c0;
import okio.d0;
import okio.e;
import okio.f;
import okio.g;
import org.jetbrains.annotations.NotNull;

public final class CacheInterceptor$cacheWritingResponse$cacheWritingSource$1 implements c0 {
    final /* synthetic */ f $cacheBody;
    final /* synthetic */ CacheRequest $cacheRequest;
    final /* synthetic */ g $source;
    private boolean cacheRequestClosed;

    CacheInterceptor$cacheWritingResponse$cacheWritingSource$1(g gVar, CacheRequest cacheRequest, f fVar) {
        this.$source = gVar;
        this.$cacheRequest = cacheRequest;
        this.$cacheBody = fVar;
    }

    public void close() throws IOException {
        if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.cacheRequestClosed = true;
            this.$cacheRequest.abort();
        }
        this.$source.close();
    }

    public long read(@NotNull e eVar, long j10) throws IOException {
        try {
            long read = this.$source.read(eVar, j10);
            if (read == -1) {
                if (!this.cacheRequestClosed) {
                    this.cacheRequestClosed = true;
                    this.$cacheBody.close();
                }
                return -1;
            }
            eVar.u(this.$cacheBody.c(), eVar.size() - read, read);
            this.$cacheBody.C();
            return read;
        } catch (IOException e10) {
            if (!this.cacheRequestClosed) {
                this.cacheRequestClosed = true;
                this.$cacheRequest.abort();
            }
            throw e10;
        }
    }

    @NotNull
    public d0 timeout() {
        return this.$source.timeout();
    }
}
