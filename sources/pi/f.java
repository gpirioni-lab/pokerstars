package pi;

import androidx.core.util.j;
import com.urbanairship.channel.ChannelAuthTokenProvider;
import com.urbanairship.http.AuthToken;

public final /* synthetic */ class f implements j {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f39463a;

    public /* synthetic */ f(String str) {
        this.f39463a = str;
    }

    public final boolean test(Object obj) {
        return ChannelAuthTokenProvider.b(this.f39463a, (AuthToken) obj);
    }
}
