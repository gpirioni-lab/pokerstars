package qi;

import com.urbanairship.contacts.ContactApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class d implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return ContactApiClient.j(i10, map, str);
    }
}
