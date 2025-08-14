package com.urbanairship.channel;

import android.net.Uri;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonMap;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.UAHttpStatusUtil;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001b\b\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, d2 = {"Lcom/urbanairship/channel/ChannelApiClient;", "", "Lcom/urbanairship/channel/ChannelRegistrationPayload;", "channelPayload", "Lcom/urbanairship/http/RequestResult;", "Lcom/urbanairship/channel/Channel;", "createChannel", "(Lcom/urbanairship/channel/ChannelRegistrationPayload;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "channelId", "updateChannel", "(Ljava/lang/String;Lcom/urbanairship/channel/ChannelRegistrationPayload;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroid/net/Uri;", "createLocation$urbanairship_core_release", "(Ljava/lang/String;)Landroid/net/Uri;", "createLocation", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "a", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelApiClient {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f36798a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f36799b;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/channel/ChannelApiClient$Companion;", "", "()V", "CHANNEL_API_PATH", "", "CHANNEL_ID_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.ChannelApiClient", f = "ChannelApiClient.kt", l = {41}, m = "createChannel")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f36800q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelApiClient f36801r;

        /* renamed from: s  reason: collision with root package name */
        int f36802s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ChannelApiClient channelApiClient, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f36801r = channelApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36800q = obj;
            this.f36802s |= Integer.MIN_VALUE;
            return this.f36801r.createChannel((ChannelRegistrationPayload) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class b extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ChannelRegistrationPayload f36803l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelRegistrationPayload channelRegistrationPayload) {
            super(0);
            this.f36803l = channelRegistrationPayload;
        }

        @NotNull
        public final String invoke() {
            return "Creating channel with payload: " + this.f36803l;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RequestResult<Channel> f36804l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(RequestResult<Channel> requestResult) {
            super(0);
            this.f36804l = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Creating channel finished with result: " + this.f36804l;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.ChannelApiClient", f = "ChannelApiClient.kt", l = {71}, m = "updateChannel")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36805q;

        /* renamed from: r  reason: collision with root package name */
        Object f36806r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36807s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ChannelApiClient f36808t;

        /* renamed from: u  reason: collision with root package name */
        int f36809u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(ChannelApiClient channelApiClient, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f36808t = channelApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36807s = obj;
            this.f36809u |= Integer.MIN_VALUE;
            return this.f36808t.updateChannel((String) null, (ChannelRegistrationPayload) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class e extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36810l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ ChannelRegistrationPayload f36811m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(String str, ChannelRegistrationPayload channelRegistrationPayload) {
            super(0);
            this.f36810l = str;
            this.f36811m = channelRegistrationPayload;
        }

        @NotNull
        public final String invoke() {
            return "Updating channel " + this.f36810l + " with payload: " + this.f36811m;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/channel/Channel;", "a", "(Lkotlin/Unit;)Lcom/urbanairship/channel/Channel;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function1<Unit, Channel> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36812l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ Uri f36813m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, Uri uri) {
            super(1);
            this.f36812l = str;
            this.f36813m = uri;
        }

        /* renamed from: a */
        public final Channel invoke(Unit unit) {
            return new Channel(this.f36812l, String.valueOf(this.f36813m));
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36814l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ RequestResult<Channel> f36815m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(String str, RequestResult<Channel> requestResult) {
            super(0);
            this.f36814l = str;
            this.f36815m = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Updating channel " + this.f36814l + " finished with result: " + this.f36815m;
        }
    }

    @VisibleForTesting
    public ChannelApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession) {
        this.f36798a = airshipRuntimeConfig;
        this.f36799b = suspendingRequestSession;
    }

    /* access modifiers changed from: private */
    public static final Channel b(UrlBuilder urlBuilder, int i10, Map map, String str) {
        String str2;
        Class<String> cls = String.class;
        if (!UAHttpStatusUtil.inSuccessRange(i10)) {
            return null;
        }
        JsonValue jsonValue = JsonValue.parseString(str).requireMap().get("channel_id");
        if (jsonValue != null) {
            kotlin.reflect.d b10 = n0.b(cls);
            if (Intrinsics.a(b10, n0.b(cls))) {
                str2 = jsonValue.optString();
                if (str2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(Boolean.TYPE))) {
                str2 = (String) Boolean.valueOf(jsonValue.getBoolean(false));
            } else if (Intrinsics.a(b10, n0.b(Long.TYPE))) {
                str2 = (String) Long.valueOf(jsonValue.getLong(0));
            } else if (Intrinsics.a(b10, n0.b(Double.TYPE))) {
                str2 = (String) Double.valueOf(jsonValue.getDouble(0.0d));
            } else if (Intrinsics.a(b10, n0.b(Integer.class))) {
                str2 = (String) Integer.valueOf(jsonValue.getInt(0));
            } else if (Intrinsics.a(b10, n0.b(JsonList.class))) {
                JsonList optList = jsonValue.optList();
                if (optList != null) {
                    str2 = (String) optList;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonMap.class))) {
                JsonMap optMap = jsonValue.optMap();
                if (optMap != null) {
                    str2 = (String) optMap;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else if (Intrinsics.a(b10, n0.b(JsonValue.class))) {
                JsonValue jsonValue2 = jsonValue.toJsonValue();
                if (jsonValue2 != null) {
                    str2 = (String) jsonValue2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } else {
                throw new JsonException("Invalid type '" + cls.getSimpleName() + "' for field '" + "channel_id" + '\'');
            }
            return new Channel(str2, String.valueOf(urlBuilder.appendPath(str2).build()));
        }
        throw new JsonException("Missing required field: '" + "channel_id" + '\'');
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object createChannel(@org.jetbrains.annotations.NotNull com.urbanairship.channel.ChannelRegistrationPayload r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<com.urbanairship.channel.Channel>> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof com.urbanairship.channel.ChannelApiClient.a
            if (r0 == 0) goto L_0x0013
            r0 = r15
            com.urbanairship.channel.ChannelApiClient$a r0 = (com.urbanairship.channel.ChannelApiClient.a) r0
            int r1 = r0.f36802s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36802s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelApiClient$a r0 = new com.urbanairship.channel.ChannelApiClient$a
            r0.<init>(r13, r15)
        L_0x0018:
            java.lang.Object r15 = r0.f36800q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36802s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r15)
            goto L_0x0080
        L_0x0029:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L_0x0031:
            sk.u.b(r15)
            com.urbanairship.channel.ChannelApiClient$b r15 = new com.urbanairship.channel.ChannelApiClient$b
            r15.<init>(r14)
            r2 = 0
            com.urbanairship.UALog.d$default(r2, r15, r3, r2)
            com.urbanairship.config.AirshipRuntimeConfig r15 = r13.f36798a
            com.urbanairship.config.AirshipUrlConfig r15 = r15.getUrlConfig()
            com.urbanairship.config.UrlBuilder r15 = r15.deviceUrl()
            java.lang.String r2 = "api/channels/"
            com.urbanairship.config.UrlBuilder r15 = r15.appendEncodedPath(r2)
            com.urbanairship.http.Request r2 = new com.urbanairship.http.Request
            android.net.Uri r5 = r15.build()
            com.urbanairship.http.RequestAuth$GeneratedAppToken r7 = com.urbanairship.http.RequestAuth.GeneratedAppToken.INSTANCE
            com.urbanairship.http.RequestBody$Json r8 = new com.urbanairship.http.RequestBody$Json
            r8.<init>((com.urbanairship.json.JsonSerializable) r14)
            java.lang.String r14 = "Accept"
            java.lang.String r4 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r14 = sk.y.a(r14, r4)
            java.util.Map r9 = kotlin.collections.m0.f(r14)
            r10 = 0
            r11 = 32
            r12 = 0
            java.lang.String r6 = "POST"
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            com.urbanairship.http.SuspendingRequestSession r14 = r13.f36799b
            pi.d r4 = new pi.d
            r4.<init>(r15)
            r0.f36802s = r3
            java.lang.Object r15 = r14.execute(r2, r4, r0)
            if (r15 != r1) goto L_0x0080
            return r1
        L_0x0080:
            r14 = r15
            com.urbanairship.http.RequestResult r14 = (com.urbanairship.http.RequestResult) r14
            com.urbanairship.channel.ChannelApiClient$c r0 = new com.urbanairship.channel.ChannelApiClient$c
            r0.<init>(r14)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r14, r0)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelApiClient.createChannel(com.urbanairship.channel.ChannelRegistrationPayload, kotlin.coroutines.d):java.lang.Object");
    }

    public final Uri createLocation$urbanairship_core_release(@NotNull String str) {
        return this.f36798a.getUrlConfig().deviceUrl().appendEncodedPath("api/channels/").appendPath(str).build();
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object updateChannel(@org.jetbrains.annotations.NotNull java.lang.String r19, @org.jetbrains.annotations.NotNull com.urbanairship.channel.ChannelRegistrationPayload r20, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<com.urbanairship.channel.Channel>> r21) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = r3 instanceof com.urbanairship.channel.ChannelApiClient.d
            if (r4 == 0) goto L_0x001b
            r4 = r3
            com.urbanairship.channel.ChannelApiClient$d r4 = (com.urbanairship.channel.ChannelApiClient.d) r4
            int r5 = r4.f36809u
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L_0x001b
            int r5 = r5 - r6
            r4.f36809u = r5
            goto L_0x0020
        L_0x001b:
            com.urbanairship.channel.ChannelApiClient$d r4 = new com.urbanairship.channel.ChannelApiClient$d
            r4.<init>(r0, r3)
        L_0x0020:
            java.lang.Object r3 = r4.f36807s
            java.lang.Object r5 = vk.d.f()
            int r6 = r4.f36809u
            r7 = 1
            if (r6 == 0) goto L_0x0047
            if (r6 != r7) goto L_0x003f
            java.lang.Object r1 = r4.f36806r
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.Object r2 = r4.f36805q
            java.lang.String r2 = (java.lang.String) r2
            sk.u.b(r3)
            r17 = r3
            r3 = r1
            r1 = r2
            r2 = r17
            goto L_0x008a
        L_0x003f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0047:
            sk.u.b(r3)
            com.urbanairship.channel.ChannelApiClient$e r3 = new com.urbanairship.channel.ChannelApiClient$e
            r3.<init>(r1, r2)
            r6 = 0
            com.urbanairship.UALog.d$default(r6, r3, r7, r6)
            android.net.Uri r3 = r18.createLocation$urbanairship_core_release(r19)
            com.urbanairship.http.Request r6 = new com.urbanairship.http.Request
            com.urbanairship.http.RequestAuth$ChannelTokenAuth r11 = new com.urbanairship.http.RequestAuth$ChannelTokenAuth
            r11.<init>(r1)
            com.urbanairship.http.RequestBody$Json r12 = new com.urbanairship.http.RequestBody$Json
            r12.<init>((com.urbanairship.json.JsonSerializable) r2)
            java.lang.String r2 = "Accept"
            java.lang.String r8 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r2 = sk.y.a(r2, r8)
            java.util.Map r13 = kotlin.collections.m0.f(r2)
            r14 = 0
            r15 = 32
            r16 = 0
            java.lang.String r10 = "PUT"
            r8 = r6
            r9 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            com.urbanairship.http.SuspendingRequestSession r2 = r0.f36799b
            r4.f36805q = r1
            r4.f36806r = r3
            r4.f36809u = r7
            java.lang.Object r2 = r2.execute(r6, r4)
            if (r2 != r5) goto L_0x008a
            return r5
        L_0x008a:
            com.urbanairship.http.RequestResult r2 = (com.urbanairship.http.RequestResult) r2
            com.urbanairship.channel.ChannelApiClient$f r4 = new com.urbanairship.channel.ChannelApiClient$f
            r4.<init>(r1, r3)
            com.urbanairship.http.RequestResult r2 = r2.map(r4)
            com.urbanairship.channel.ChannelApiClient$g r3 = new com.urbanairship.channel.ChannelApiClient$g
            r3.<init>(r1, r2)
            com.urbanairship.http.SuspendingRequestSessionKt.log(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelApiClient.updateChannel(java.lang.String, com.urbanairship.channel.ChannelRegistrationPayload, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }
}
