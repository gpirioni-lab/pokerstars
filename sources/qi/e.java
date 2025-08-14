package qi;

import com.urbanairship.contacts.ContactApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class e implements ResponseParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ContactApiClient f39659a;

    public /* synthetic */ e(ContactApiClient contactApiClient) {
        this.f39659a = contactApiClient;
    }

    public final Object parseResponse(int i10, Map map, String str) {
        return ContactApiClient.h(this.f39659a, i10, map, str);
    }
}
