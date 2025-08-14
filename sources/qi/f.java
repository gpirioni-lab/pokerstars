package qi;

import com.urbanairship.contacts.ChannelType;
import com.urbanairship.contacts.ContactApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class f implements ResponseParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f39660a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ChannelType f39661b;

    public /* synthetic */ f(String str, ChannelType channelType) {
        this.f39660a = str;
        this.f39661b = channelType;
    }

    public final Object parseResponse(int i10, Map map, String str) {
        return ContactApiClient.d(this.f39660a, this.f39661b, i10, map, str);
    }
}
