package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class b implements f<ResponseBody, Boolean> {

    /* renamed from: a  reason: collision with root package name */
    static final b f46738a = new b();

    b() {
    }

    /* renamed from: a */
    public Boolean convert(ResponseBody responseBody) throws IOException {
        return Boolean.valueOf(responseBody.string());
    }
}
