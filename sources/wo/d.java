package wo;

import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.f;

final class d implements f<ResponseBody, Character> {

    /* renamed from: a  reason: collision with root package name */
    static final d f46740a = new d();

    d() {
    }

    /* renamed from: a */
    public Character convert(ResponseBody responseBody) throws IOException {
        String string = responseBody.string();
        if (string.length() == 1) {
            return Character.valueOf(string.charAt(0));
        }
        throw new IOException("Expected body of length 1 for Character conversion but was " + string.length());
    }
}
