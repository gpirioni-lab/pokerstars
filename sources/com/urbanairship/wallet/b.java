package com.urbanairship.wallet;

import com.urbanairship.http.ResponseParser;
import com.urbanairship.wallet.PassRequest;
import java.util.Map;

public final /* synthetic */ class b implements ResponseParser {
    public final Object parseResponse(int i10, Map map, String str) {
        return PassRequest.a.b(i10, map, str);
    }
}
