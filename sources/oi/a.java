package oi;

import com.urbanairship.analytics.data.EventApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class a implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return EventApiClient.b(i10, map, str);
    }
}
