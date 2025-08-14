package com.urbanairship.channel;

import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.Request;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0011\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0012X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000f\u001a\u00020\f8\u0012X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/urbanairship/channel/SubscriptionListApiClient;", "", "", "channelId", "Lcom/urbanairship/http/RequestResult;", "", "getSubscriptionLists", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class SubscriptionListApiClient {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f36926a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f36927b;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.SubscriptionListApiClient", f = "SubscriptionListApiClient.kt", l = {42}, m = "getSubscriptionLists$suspendImpl")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f36928q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f36929r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ SubscriptionListApiClient f36930s;

        /* renamed from: t  reason: collision with root package name */
        int f36931t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(SubscriptionListApiClient subscriptionListApiClient, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f36930s = subscriptionListApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36929r = obj;
            this.f36931t |= Integer.MIN_VALUE;
            return SubscriptionListApiClient.c(this.f36930s, (String) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36932l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Request f36933m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(String str, Request request) {
            super(0);
            this.f36932l = str;
            this.f36933m = request;
        }

        @NotNull
        public final String invoke() {
            return "Fetching contact subscription lists for " + this.f36932l + " request: " + this.f36933m;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36934l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<Set<String>> f36935m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, RequestResult<Set<String>> requestResult) {
            super(0);
            this.f36934l = str;
            this.f36935m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Fetching contact subscription lists for " + this.f36934l + " finished with result: " + this.f36935m;
        }
    }

    public SubscriptionListApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession) {
        this.f36926a = airshipRuntimeConfig;
        this.f36927b = suspendingRequestSession;
    }

    /* access modifiers changed from: private */
    public static final Set b(int i10, Map map, String str) {
        JsonList jsonList;
        JsonList<JsonValue> jsonList2 = null;
        if (!UAHttpStatusUtil.inSuccessRange(i10)) {
            return null;
        }
        JsonValue jsonValue = JsonValue.parseString(str).requireMap().get("list_ids");
        if (jsonValue != null) {
            kotlin.reflect.d b10 = n0.b(JsonList.class);
            if (Intrinsics.a(b10, n0.b(String.class))) {
                String optString = jsonValue.optString();
                if (optString != null) {
                    jsonList = (JsonList) optString;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonList");
                }
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                jsonList = (JsonList) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                jsonList = (JsonList) Long.valueOf(jsonValue.getLong(0));
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                jsonList = (JsonList) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
                jsonList = (JsonList) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                jsonList = jsonValue.optList();
                if (jsonList == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonList");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                JsonMap optMap = jsonValue.optMap();
                if (optMap != null) {
                    jsonList = (JsonList) optMap;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonList");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                JsonValue jsonValue2 = jsonValue.toJsonValue();
                if (jsonValue2 != null) {
                    jsonList = (JsonList) jsonValue2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.urbanairship.json.JsonList");
                }
            } else {
                throw new JsonException("Invalid type '" + JsonList.class.getSimpleName() + "' for field '" + "list_ids" + '\'');
            }
            jsonList2 = jsonList;
        }
        if (jsonList2 != null) {
            ArrayList arrayList = new ArrayList(s.u(jsonList2, 10));
            for (JsonValue requireString : jsonList2) {
                arrayList.add(requireString.requireString());
            }
            Set X0 = z.X0(arrayList);
            if (X0 != null) {
                return X0;
            }
        }
        return t0.e();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object c(com.urbanairship.channel.SubscriptionListApiClient r13, java.lang.String r14, kotlin.coroutines.d r15) {
        /*
            boolean r0 = r15 instanceof com.urbanairship.channel.SubscriptionListApiClient.a
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.urbanairship.channel.SubscriptionListApiClient$a r0 = (com.urbanairship.channel.SubscriptionListApiClient.a) r0
            int r1 = r0.f36931t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36931t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.SubscriptionListApiClient$a r0 = new com.urbanairship.channel.SubscriptionListApiClient$a
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f36929r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36931t
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r13 = r0.f36928q
            r14 = r13
            java.lang.String r14 = (java.lang.String) r14
            sk.u.b(r15)
            goto L_0x0095
        L_0x002e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0036:
            sk.u.b(r15)
            com.urbanairship.config.AirshipRuntimeConfig r15 = r13.f36926a
            com.urbanairship.config.AirshipUrlConfig r15 = r15.getUrlConfig()
            com.urbanairship.config.UrlBuilder r15 = r15.deviceUrl()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "api/subscription_lists/channels/"
            r2.append(r4)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            com.urbanairship.config.UrlBuilder r15 = r15.appendEncodedPath(r2)
            android.net.Uri r5 = r15.build()
            java.lang.String r15 = "Accept"
            java.lang.String r2 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r15 = sk.y.a(r15, r2)
            java.util.Map r9 = kotlin.collections.m0.f(r15)
            com.urbanairship.http.Request r15 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$ChannelTokenAuth r7 = new com.urbanairship.http.RequestAuth$ChannelTokenAuth
            r7.<init>(r14)
            r8 = 0
            r10 = 0
            r11 = 40
            r12 = 0
            java.lang.String r6 = "GET"
            r4 = r15
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            com.urbanairship.channel.SubscriptionListApiClient$b r2 = new com.urbanairship.channel.SubscriptionListApiClient$b
            r2.<init>(r14, r15)
            r4 = 0
            com.urbanairship.UALog.d$default(r4, r2, r3, r4)
            com.urbanairship.http.SuspendingRequestSession r13 = r13.f36927b
            pi.g r2 = new pi.g
            r2.<init>()
            r0.f36928q = r14
            r0.f36931t = r3
            java.lang.Object r15 = r13.execute(r15, r2, r0)
            if (r15 != r1) goto L_0x0095
            return r1
        L_0x0095:
            r13 = r15
            com.urbanairship.http.RequestResult r13 = (com.urbanairship.http.RequestResult) r13
            com.urbanairship.channel.SubscriptionListApiClient$c r0 = new com.urbanairship.channel.SubscriptionListApiClient$c
            r0.<init>(r14, r13)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r13, r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.SubscriptionListApiClient.c(com.urbanairship.channel.SubscriptionListApiClient, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public Object getSubscriptionLists(@NotNull String str, @NotNull kotlin.coroutines.d<? super RequestResult<Set<String>>> dVar) {
        return c(this, str, dVar);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SubscriptionListApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }
}
