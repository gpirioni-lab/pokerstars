package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class h implements f<ResponseBody, Long> {

    /* renamed from: a  reason: collision with root package name */
    static final h f46744a = new h();

    h() {
    }

    /* renamed from: a */
    public Long convert(ResponseBody responseBody) throws IOException {
        return Long.valueOf(responseBody.string());
    }
}
