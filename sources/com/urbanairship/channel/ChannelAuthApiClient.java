package com.urbanairship.channel;

import android.net.Uri;
import com.google.firebase.perf.FirebasePerformance;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.AuthToken;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestAuth;
import com.urbanairship.http.RequestBody;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import pi.e;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/channel/ChannelAuthApiClient;", "", "", "channelId", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/http/AuthToken;", "getToken", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "requestSession", "Lcom/urbanairship/util/Clock;", "c", "Lcom/urbanairship/util/Clock;", "clock", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;Lcom/urbanairship/util/Clock;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelAuthApiClient {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f36816a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f36817b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Clock f36818c;

    public ChannelAuthApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession, @NotNull Clock clock) {
        this.f36816a = airshipRuntimeConfig;
        this.f36817b = suspendingRequestSession;
        this.f36818c = clock;
    }

    /* access modifiers changed from: private */
    public static final AuthToken b(String str, long j10, int i10, Map map, String str2) {
        if (!UAHttpStatusUtil.inSuccessRange(i10)) {
            return null;
        }
        JsonMap requireMap = JsonValue.parseString(str2).requireMap();
        return new AuthToken(str, requireMap.require("token").requireString(), j10 + requireMap.require("expires_in").getLong(0));
    }

    public final Object getToken(@NotNull String str, @NotNull d<? super RequestResult<AuthToken>> dVar) {
        Uri build = this.f36816a.getUrlConfig().deviceUrl().appendEncodedPath("api/auth/device").build();
        long currentTimeMillis = this.f36818c.currentTimeMillis();
        return this.f36817b.execute(new Request(build, FirebasePerformance.HttpMethod.GET, new RequestAuth.GeneratedChannelToken(str), (RequestBody) null, (Map) null, false, 56, (DefaultConstructorMarker) null), new e(str, currentTimeMillis), dVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelAuthApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession, (i10 & 4) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }
}
