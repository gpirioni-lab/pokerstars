package ri;

import com.urbanairship.http.DefaultRequestSession;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class a implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return DefaultRequestSession.c(i10, map, str);
    }
}
