package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class c implements f<ResponseBody, Byte> {

    /* renamed from: a  reason: collision with root package name */
    static final c f46739a = new c();

    c() {
    }

    /* renamed from: a */
    public Byte convert(ResponseBody responseBody) throws IOException {
        return Byte.valueOf(responseBody.string());
    }
}
