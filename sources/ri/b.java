package ri;

import com.urbanairship.http.ResponseParser;
import com.urbanairship.http.SuspendingRequestSession;
import java.util.Map;

public final /* synthetic */ class b implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return SuspendingRequestSession.b(i10, map, str);
    }
}
