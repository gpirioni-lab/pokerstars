package okhttp3.internal.http;

import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.g;
import org.jetbrains.annotations.NotNull;

public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    private final String contentTypeString;
    @NotNull
    private final g source;

    public RealResponseBody(String str, long j10, @NotNull g gVar) {
        this.contentTypeString = str;
        this.contentLength = j10;
        this.source = gVar;
    }

    public long contentLength() {
        return this.contentLength;
    }

    public MediaType contentType() {
        String str = this.contentTypeString;
        if (str != null) {
            return MediaType.Companion.parse(str);
        }
        return null;
    }

    @NotNull
    public g source() {
        return this.source;
    }
}
