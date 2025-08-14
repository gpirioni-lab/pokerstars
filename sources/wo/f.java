package wo;

import java.io.IOException;
import okhttp3.ResponseBody;

final class f implements retrofit2.f<ResponseBody, Float> {

    /* renamed from: a  reason: collision with root package name */
    static final f f46742a = new f();

    f() {
    }

    /* renamed from: a */
    public Float convert(ResponseBody responseBody) throws IOException {
        return Float.valueOf(responseBody.string());
    }
}
