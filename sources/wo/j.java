package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class j implements f<ResponseBody, String> {

    /* renamed from: a  reason: collision with root package name */
    static final j f46746a = new j();

    j() {
    }

    /* renamed from: a */
    public String convert(ResponseBody responseBody) throws IOException {
        return responseBody.string();
    }
}
