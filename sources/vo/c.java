package vo;

import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.Parser;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class c<T extends MessageLite> implements f<ResponseBody, T> {

    /* renamed from: a  reason: collision with root package name */
    private final Parser<T> f46688a;

    /* renamed from: b  reason: collision with root package name */
    private final ExtensionRegistryLite f46689b;

    c(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) {
        this.f46688a = parser;
        this.f46689b = extensionRegistryLite;
    }

    /* renamed from: a */
    public T convert(ResponseBody responseBody) throws IOException {
        T t10;
        try {
            if (this.f46689b == null) {
                t10 = (MessageLite) this.f46688a.parseFrom(responseBody.byteStream());
            } else {
                t10 = (MessageLite) this.f46688a.parseFrom(responseBody.byteStream(), this.f46689b);
            }
            responseBody.close();
            return t10;
        } catch (InvalidProtocolBufferException e10) {
            throw new RuntimeException(e10);
        } catch (Throwable th2) {
            responseBody.close();
            throw th2;
        }
    }
}
