package wo;

import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.f;

final class a<T> implements f<T, RequestBody> {

    /* renamed from: a  reason: collision with root package name */
    static final a<Object> f46736a = new a<>();

    /* renamed from: b  reason: collision with root package name */
    private static final MediaType f46737b = MediaType.get("text/plain; charset=UTF-8");

    private a() {
    }

    /* renamed from: a */
    public RequestBody convert(T t10) throws IOException {
        return RequestBody.create(f46737b, String.valueOf(t10));
    }
}
