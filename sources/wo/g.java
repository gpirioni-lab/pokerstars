package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class g implements f<ResponseBody, Integer> {

    /* renamed from: a  reason: collision with root package name */
    static final g f46743a = new g();

    g() {
    }

    /* renamed from: a */
    public Integer convert(ResponseBody responseBody) throws IOException {
        return Integer.valueOf(responseBody.string());
    }
}
