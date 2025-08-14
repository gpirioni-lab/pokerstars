package vo;

import com.google.protobuf.MessageLite;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.f;

final class b<T extends MessageLite> implements f<T, RequestBody> {

    /* renamed from: a  reason: collision with root package name */
    private static final MediaType f46687a = MediaType.get("application/x-protobuf");

    b() {
    }

    /* renamed from: a */
    public RequestBody convert(T t10) throws IOException {
        return RequestBody.create(f46687a, t10.toByteArray());
    }
}
