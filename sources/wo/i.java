package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class i implements f<ResponseBody, Short> {

    /* renamed from: a  reason: collision with root package name */
    static final i f46745a = new i();

    i() {
    }

    /* renamed from: a */
    public Short convert(ResponseBody responseBody) throws IOException {
        return Short.valueOf(responseBody.string());
    }
}
