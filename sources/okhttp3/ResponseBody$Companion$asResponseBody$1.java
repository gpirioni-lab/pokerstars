package okhttp3;

import okio.g;
import org.jetbrains.annotations.NotNull;

public final class ResponseBody$Companion$asResponseBody$1 extends ResponseBody {
    final /* synthetic */ long $contentLength;
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ g $this_asResponseBody;

    ResponseBody$Companion$asResponseBody$1(MediaType mediaType, long j10, g gVar) {
        this.$contentType = mediaType;
        this.$contentLength = j10;
        this.$this_asResponseBody = gVar;
    }

    public long contentLength() {
        return this.$contentLength;
    }

    public MediaType contentType() {
        return this.$contentType;
    }

    @NotNull
    public g source() {
        return this.$this_asResponseBody;
    }
}
