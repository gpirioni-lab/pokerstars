package xi;

import com.urbanairship.http.ResponseParser;
import com.urbanairship.remotedata.RemoteDataApiClient;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class d implements ResponseParser {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1 f40805a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RemoteDataApiClient f40806b;

    public /* synthetic */ d(Function1 function1, RemoteDataApiClient remoteDataApiClient) {
        this.f40805a = function1;
        this.f40806b = remoteDataApiClient;
    }

    public final Object parseResponse(int i10, Map map, String str) {
        return RemoteDataApiClient.b(this.f40805a, this.f40806b, i10, map, str);
    }
}
