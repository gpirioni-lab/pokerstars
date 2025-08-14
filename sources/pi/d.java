package pi;

import com.urbanairship.channel.ChannelApiClient;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class d implements ResponseParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UrlBuilder f39460a;

    public /* synthetic */ d(UrlBuilder urlBuilder) {
        this.f39460a = urlBuilder;
    }

    public final Object parseResponse(int i10, Map map, String str) {
        return ChannelApiClient.b(this.f39460a, i10, map, str);
    }
}
