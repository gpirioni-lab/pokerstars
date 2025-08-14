package com.urbanairship.channel;

import android.net.Uri;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.config.UrlBuilder;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.http.SuspendingRequestSessionKt;
import com.urbanairship.json.JsonMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001c2\u00020\u0001:\u0001\u0005B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002Ji\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/urbanairship/channel/ChannelBatchUpdateApiClient;", "", "", "channelId", "Landroid/net/Uri;", "a", "", "Lcom/urbanairship/channel/TagGroupsMutation;", "tags", "Lcom/urbanairship/channel/AttributeMutation;", "attributes", "Lcom/urbanairship/channel/SubscriptionListMutation;", "subscriptions", "Lcom/urbanairship/channel/LiveUpdateMutation;", "liveUpdates", "Lcom/urbanairship/http/RequestResult;", "", "update", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "Lcom/urbanairship/http/SuspendingRequestSession;", "b", "Lcom/urbanairship/http/SuspendingRequestSession;", "session", "<init>", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/http/SuspendingRequestSession;)V", "c", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelBatchUpdateApiClient {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f36830c = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final AirshipRuntimeConfig f36831a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SuspendingRequestSession f36832b;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/urbanairship/channel/ChannelBatchUpdateApiClient$a;", "", "", "ATTRIBUTES", "Ljava/lang/String;", "CHANNEL_BULK_UPDATE_PATH", "LIVE_UPDATES", "PLATFORM_AMAZON", "PLATFORM_ANDROID", "PLATFORM_PARAM", "SUBSCRIPTION_LISTS", "TAGS", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.ChannelBatchUpdateApiClient", f = "ChannelBatchUpdateApiClient.kt", l = {52}, m = "update")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f36833q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelBatchUpdateApiClient f36834r;

        /* renamed from: s  reason: collision with root package name */
        int f36835s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelBatchUpdateApiClient channelBatchUpdateApiClient, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36834r = channelBatchUpdateApiClient;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36833q = obj;
            this.f36835s |= Integer.MIN_VALUE;
            return this.f36834r.update((String) null, (List<? extends TagGroupsMutation>) null, (List<? extends AttributeMutation>) null, (List<? extends SubscriptionListMutation>) null, (List<? extends LiveUpdateMutation>) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ String f36836l;

        /* renamed from: m  reason: collision with root package name */
        final /* synthetic */ JsonMap f36837m;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(String str, JsonMap jsonMap) {
            super(0);
            this.f36836l = str;
            this.f36837m = jsonMap;
        }

        @NotNull
        public final String invoke() {
            return "Bulk updating channel (" + this.f36836l + ") with payload: " + this.f36837m;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RequestResult<Unit> f36838l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(RequestResult<Unit> requestResult) {
            super(0);
            this.f36838l = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Bulk finished with response " + this.f36838l;
        }
    }

    public ChannelBatchUpdateApiClient(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull SuspendingRequestSession suspendingRequestSession) {
        this.f36831a = airshipRuntimeConfig;
        this.f36832b = suspendingRequestSession;
    }

    private final Uri a(String str) {
        String str2;
        UrlBuilder appendPath = this.f36831a.getUrlConfig().deviceUrl().appendEncodedPath("api/channels/sdk/batch").appendPath(str);
        int platform = this.f36831a.getPlatform();
        if (platform == 1) {
            str2 = "amazon";
        } else if (platform != 2) {
            str2 = null;
        } else {
            str2 = "android";
        }
        if (str2 != null) {
            appendPath.appendQueryParameter("platform", str2);
        }
        return appendPath.build();
    }

    public static /* synthetic */ Object update$default(ChannelBatchUpdateApiClient channelBatchUpdateApiClient, String str, List list, List list2, List list3, List list4, kotlin.coroutines.d dVar, int i10, Object obj) {
        return channelBatchUpdateApiClient.update(str, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : list2, (i10 & 8) != 0 ? null : list3, (i10 & 16) != 0 ? null : list4, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x007e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00da A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object update(@org.jetbrains.annotations.NotNull java.lang.String r18, java.util.List<? extends com.urbanairship.channel.TagGroupsMutation> r19, java.util.List<? extends com.urbanairship.channel.AttributeMutation> r20, java.util.List<? extends com.urbanairship.channel.SubscriptionListMutation> r21, java.util.List<? extends com.urbanairship.channel.LiveUpdateMutation> r22, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.http.RequestResult<kotlin.Unit>> r23) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r23
            boolean r3 = r2 instanceof com.urbanairship.channel.ChannelBatchUpdateApiClient.b
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.urbanairship.channel.ChannelBatchUpdateApiClient$b r3 = (com.urbanairship.channel.ChannelBatchUpdateApiClient.b) r3
            int r4 = r3.f36835s
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.f36835s = r4
            goto L_0x001e
        L_0x0019:
            com.urbanairship.channel.ChannelBatchUpdateApiClient$b r3 = new com.urbanairship.channel.ChannelBatchUpdateApiClient$b
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.f36833q
            java.lang.Object r4 = vk.d.f()
            int r5 = r3.f36835s
            r6 = 1
            r7 = 0
            if (r5 == 0) goto L_0x0039
            if (r5 != r6) goto L_0x0031
            sk.u.b(r2)
            goto L_0x00db
        L_0x0031:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0039:
            sk.u.b(r2)
            r2 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r2]
            r5 = 0
            if (r19 == 0) goto L_0x0053
            boolean r8 = r19.isEmpty()
            if (r8 == 0) goto L_0x004a
            r8 = r7
            goto L_0x004c
        L_0x004a:
            r8 = r19
        L_0x004c:
            if (r8 == 0) goto L_0x0053
            com.urbanairship.json.JsonMap r8 = com.urbanairship.channel.ChannelBatchUpdateApiClientKt.a(r8)
            goto L_0x0054
        L_0x0053:
            r8 = r7
        L_0x0054:
            java.lang.String r9 = "tags"
            kotlin.Pair r8 = sk.y.a(r9, r8)
            r2[r5] = r8
            if (r20 == 0) goto L_0x0068
            boolean r5 = r20.isEmpty()
            if (r5 == 0) goto L_0x0065
            goto L_0x0068
        L_0x0065:
            r5 = r20
            goto L_0x0069
        L_0x0068:
            r5 = r7
        L_0x0069:
            java.lang.String r8 = "attributes"
            kotlin.Pair r5 = sk.y.a(r8, r5)
            r2[r6] = r5
            r5 = 2
            if (r21 == 0) goto L_0x007e
            boolean r8 = r21.isEmpty()
            if (r8 == 0) goto L_0x007b
            goto L_0x007e
        L_0x007b:
            r8 = r21
            goto L_0x007f
        L_0x007e:
            r8 = r7
        L_0x007f:
            java.lang.String r9 = "subscription_lists"
            kotlin.Pair r8 = sk.y.a(r9, r8)
            r2[r5] = r8
            r5 = 3
            if (r22 == 0) goto L_0x0094
            boolean r8 = r22.isEmpty()
            if (r8 == 0) goto L_0x0091
            goto L_0x0094
        L_0x0091:
            r8 = r22
            goto L_0x0095
        L_0x0094:
            r8 = r7
        L_0x0095:
            java.lang.String r9 = "live_updates"
            kotlin.Pair r8 = sk.y.a(r9, r8)
            r2[r5] = r8
            com.urbanairship.json.JsonMap r2 = com.urbanairship.json.JsonExtensionsKt.jsonMapOf(r2)
            com.urbanairship.channel.ChannelBatchUpdateApiClient$c r5 = new com.urbanairship.channel.ChannelBatchUpdateApiClient$c
            r5.<init>(r1, r2)
            com.urbanairship.UALog.v$default(r7, r5, r6, r7)
            com.urbanairship.http.Request r5 = new com.urbanairship.http.Request
            android.net.Uri r9 = r17.a(r18)
            com.urbanairship.http.RequestAuth$ChannelTokenAuth r11 = new com.urbanairship.http.RequestAuth$ChannelTokenAuth
            r11.<init>(r1)
            com.urbanairship.http.RequestBody$Json r12 = new com.urbanairship.http.RequestBody$Json
            r12.<init>((com.urbanairship.json.JsonSerializable) r2)
            java.lang.String r1 = "Accept"
            java.lang.String r2 = "application/vnd.urbanairship+json; version=3;"
            kotlin.Pair r1 = sk.y.a(r1, r2)
            java.util.Map r13 = kotlin.collections.m0.f(r1)
            r14 = 0
            r15 = 32
            r16 = 0
            java.lang.String r10 = "PUT"
            r8 = r5
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16)
            com.urbanairship.http.SuspendingRequestSession r1 = r0.f36832b
            r3.f36835s = r6
            java.lang.Object r2 = r1.execute(r5, r3)
            if (r2 != r4) goto L_0x00db
            return r4
        L_0x00db:
            r1 = r2
            com.urbanairship.http.RequestResult r1 = (com.urbanairship.http.RequestResult) r1
            com.urbanairship.channel.ChannelBatchUpdateApiClient$d r3 = new com.urbanairship.channel.ChannelBatchUpdateApiClient$d
            r3.<init>(r1)
            com.urbanairship.UALog.v$default(r7, r3, r6, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelBatchUpdateApiClient.update(java.lang.String, java.util.List, java.util.List, java.util.List, java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelBatchUpdateApiClient(AirshipRuntimeConfig airshipRuntimeConfig, SuspendingRequestSession suspendingRequestSession, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(airshipRuntimeConfig, (i10 & 2) != 0 ? SuspendingRequestSessionKt.toSuspendingRequestSession(airshipRuntimeConfig.getRequestSession()) : suspendingRequestSession);
    }
}
