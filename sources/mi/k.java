package mi;

import com.urbanairship.actions.WalletLoadingActivity;
import com.urbanairship.http.ResponseParser;
import java.util.Map;

public final /* synthetic */ class k implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return WalletLoadingActivity.x(i10, map, str);
    }
}
