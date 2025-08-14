package okhttp3;

import okio.f;
import org.jetbrains.annotations.NotNull;

public final class RequestBody$Companion$toRequestBody$2 extends RequestBody {
    final /* synthetic */ int $byteCount;
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ int $offset;
    final /* synthetic */ byte[] $this_toRequestBody;

    RequestBody$Companion$toRequestBody$2(MediaType mediaType, int i10, byte[] bArr, int i11) {
        this.$contentType = mediaType;
        this.$byteCount = i10;
        this.$this_toRequestBody = bArr;
        this.$offset = i11;
    }

    public long contentLength() {
        return (long) this.$byteCount;
    }

    public MediaType contentType() {
        return this.$contentType;
    }

    public void writeTo(@NotNull f fVar) {
        fVar.write(this.$this_toRequestBody, this.$offset, this.$byteCount);
    }
}
