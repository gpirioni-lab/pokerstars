package qi;

import com.urbanairship.contacts.SubscriptionListApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class g implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return SubscriptionListApiClient.b(i10, map, str);
    }
}
