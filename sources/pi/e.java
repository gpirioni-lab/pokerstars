package pi;

import com.urbanairship.channel.ChannelAuthApiClient;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class e implements ResponseParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f39461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f39462b;

    public /* synthetic */ e(String str, long j10) {
        this.f39461a = str;
        this.f39462b = j10;
    }

    public final Object parseResponse(int i10, Map map, String str) {
        return ChannelAuthApiClient.b(this.f39461a, this.f39462b, i10, map, str);
    }
}
