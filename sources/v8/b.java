package v8;

import com.liveperson.infra.g;
import okhttp3.Response;
import z8.f;

public class b extends a {
    public b(String str) {
        super(str, f.HTTP_REQUEST);
    }

    public void l(Response response) {
        g gVar = this.f18806f;
        if (gVar == null) {
            return;
        }
        if (response == null) {
            j(new Exception("No Stream Available!"));
        } else {
            gVar.onSuccess(response);
        }
    }
}
