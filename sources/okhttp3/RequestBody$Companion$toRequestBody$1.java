package okhttp3;

import okio.f;
import okio.h;
import org.jetbrains.annotations.NotNull;

public final class RequestBody$Companion$toRequestBody$1 extends RequestBody {
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ h $this_toRequestBody;

    RequestBody$Companion$toRequestBody$1(MediaType mediaType, h hVar) {
        this.$contentType = mediaType;
        this.$this_toRequestBody = hVar;
    }

    public long contentLength() {
        return (long) this.$this_toRequestBody.size();
    }

    public MediaType contentType() {
        return this.$contentType;
    }

    public void writeTo(@NotNull f fVar) {
        fVar.O0(this.$this_toRequestBody);
    }
}
