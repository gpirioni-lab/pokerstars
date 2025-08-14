package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class e implements f<ResponseBody, Double> {

    /* renamed from: a  reason: collision with root package name */
    static final e f46741a = new e();

    e() {
    }

    /* renamed from: a */
    public Double convert(ResponseBody responseBody) throws IOException {
        return Double.valueOf(responseBody.string());
    }
}
