package com.urbanairship.analytics.data;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.UALog;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestSession;
import com.urbanairship.http.Response;
import com.urbanairship.json.JsonValue;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import oi.a;

public class EventApiClient {

    /* renamed from: a  reason: collision with root package name */
    private final RequestSession f36501a;

    /* renamed from: b  reason: collision with root package name */
    private final AirshipRuntimeConfig f36502b;

    public EventApiClient(@NonNull AirshipRuntimeConfig airshipRuntimeConfig) {
        this(airshipRuntimeConfig, airshipRuntimeConfig.getRequestSession());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ a b(int i10, Map map, String str) throws Exception {
        return new a(map);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Response<a> c(@NonNull String str, @NonNull List<JsonValue> list, @NonNull Map<String, String> map) throws RequestException {
        HashMap hashMap = new HashMap(map);
        hashMap.put("X-UA-Sent-At", String.format(Locale.US, "%.3f", new Object[]{Double.valueOf(((double) System.currentTimeMillis()) / 1000.0d)}));
        Request request = new Request(this.f36502b.getUrlConfig().analyticsUrl().appendEncodedPath("warp9/").build(), FirebasePerformance.HttpMethod.POST, new RequestAuth.ChannelTokenAuth(str), new RequestBody.GzippedJson(JsonValue.wrapOpt(list)), hashMap);
        UALog.d("Sending analytics events. Request: %s Events: %s", request, list);
        Response<a> execute = this.f36501a.execute(request, new a());
        UALog.d("Analytics event response: %s", execute);
        return execute;
    }

    @VisibleForTesting
    EventApiClient(@NonNull AirshipRuntimeConfig airshipRuntimeConfig, @NonNull RequestSession requestSession) {
        this.f36502b = airshipRuntimeConfig;
        this.f36501a = requestSession;
    }
}
