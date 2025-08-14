package com.urbanairship.channel;

import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.util.CachedValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.SerialQueue;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 #2\u00020\u0001:\u0001\u0006B!\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001e\u0010\u001fB\u0019\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u001e\u0010\"J0\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\b\u0010\u0007R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/urbanairship/channel/ChannelSubscriptions;", "", "", "channelId", "Lsk/t;", "", "a", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fetchSubscriptionLists-gIAlu-s", "fetchSubscriptionLists", "Lcom/urbanairship/channel/SubscriptionListApiClient;", "Lcom/urbanairship/channel/SubscriptionListApiClient;", "subscriptionListApiClient", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "b", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "audienceOverridesProvider", "Lcom/urbanairship/util/Clock;", "c", "Lcom/urbanairship/util/Clock;", "clock", "Lcom/urbanairship/util/SerialQueue;", "d", "Lcom/urbanairship/util/SerialQueue;", "subscriptionFetchQueue", "Lcom/urbanairship/util/CachedValue;", "Lcom/urbanairship/channel/c;", "e", "Lcom/urbanairship/util/CachedValue;", "subscriptionListCache", "<init>", "(Lcom/urbanairship/channel/SubscriptionListApiClient;Lcom/urbanairship/audience/AudienceOverridesProvider;Lcom/urbanairship/util/Clock;)V", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "f", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelSubscriptions {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final a f36902f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final SubscriptionListApiClient f36903a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AudienceOverridesProvider f36904b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Clock f36905c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SerialQueue f36906d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final CachedValue<c> f36907e;

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/urbanairship/channel/ChannelSubscriptions$a;", "", "", "SUBSCRIPTION_CACHE_LIFETIME_MS", "J", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.ChannelSubscriptions", f = "ChannelSubscriptions.kt", l = {25, 32}, m = "fetchSubscriptionLists-gIAlu-s")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36908q;

        /* renamed from: r  reason: collision with root package name */
        Object f36909r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36910s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ChannelSubscriptions f36911t;

        /* renamed from: u  reason: collision with root package name */
        int f36912u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelSubscriptions channelSubscriptions, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36911t = channelSubscriptions;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36910s = obj;
            this.f36912u |= Integer.MIN_VALUE;
            Object r22 = this.f36911t.m73fetchSubscriptionListsgIAlus((String) null, this);
            return r22 == d.f() ? r22 : t.a(r22);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.ChannelSubscriptions", f = "ChannelSubscriptions.kt", l = {42}, m = "resolveSubscriptionLists-gIAlu-s")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f36913q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelSubscriptions f36914r;

        /* renamed from: s  reason: collision with root package name */
        int f36915s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(ChannelSubscriptions channelSubscriptions, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f36914r = channelSubscriptions;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36913q = obj;
            this.f36915s |= Integer.MIN_VALUE;
            Object r22 = this.f36914r.a((String) null, this);
            return r22 == d.f() ? r22 : t.a(r22);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H@"}, d2 = {"Lsk/t;", "", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.channel.ChannelSubscriptions$resolveSubscriptionLists$2", f = "ChannelSubscriptions.kt", l = {48}, m = "invokeSuspend")
    static final class d extends l implements Function1<kotlin.coroutines.d<? super t<? extends Set<? extends String>>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36916q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelSubscriptions f36917r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f36918s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(ChannelSubscriptions channelSubscriptions, String str, kotlin.coroutines.d<? super d> dVar) {
            super(1, dVar);
            this.f36917r = channelSubscriptions;
            this.f36918s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f36917r, this.f36918s, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36916q;
            if (i10 == 0) {
                u.b(obj);
                c cVar = (c) this.f36917r.f36907e.get();
                if (cVar == null || !Intrinsics.a(cVar.a(), this.f36918s)) {
                    SubscriptionListApiClient access$getSubscriptionListApiClient$p = this.f36917r.f36903a;
                    String str = this.f36918s;
                    this.f36916q = 1;
                    obj = access$getSubscriptionListApiClient$p.getSubscriptionLists(str, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else {
                    t.a aVar = t.f39789b;
                    return t.a(t.b(cVar.b()));
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (!requestResult.isSuccessful() || requestResult.getValue() == null) {
                t.a aVar2 = t.f39789b;
                return t.a(t.b(u.a(new RequestException("Failed to fetch subscription lists with status: " + requestResult.getStatus()))));
            }
            this.f36917r.f36907e.set(new c(this.f36918s, (Set) requestResult.getValue()), this.f36917r.f36905c.currentTimeMillis() + AudienceOverridesProvider.EXPIRY_MS);
            t.a aVar3 = t.f39789b;
            return t.a(t.b(requestResult.getValue()));
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super t<? extends Set<String>>> dVar) {
            return ((d) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public ChannelSubscriptions(@NotNull SubscriptionListApiClient subscriptionListApiClient, @NotNull AudienceOverridesProvider audienceOverridesProvider, @NotNull Clock clock) {
        this.f36903a = subscriptionListApiClient;
        this.f36904b = audienceOverridesProvider;
        this.f36905c = clock;
        this.f36906d = new SerialQueue();
        this.f36907e = new CachedValue<>(clock);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object a(java.lang.String r6, kotlin.coroutines.d<? super sk.t<? extends java.util.Set<java.lang.String>>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.urbanairship.channel.ChannelSubscriptions.c
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.channel.ChannelSubscriptions$c r0 = (com.urbanairship.channel.ChannelSubscriptions.c) r0
            int r1 = r0.f36915s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36915s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelSubscriptions$c r0 = new com.urbanairship.channel.ChannelSubscriptions$c
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f36913q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36915s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x0045
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            sk.u.b(r7)
            com.urbanairship.util.SerialQueue r7 = r5.f36906d
            com.urbanairship.channel.ChannelSubscriptions$d r2 = new com.urbanairship.channel.ChannelSubscriptions$d
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f36915s = r3
            java.lang.Object r7 = r7.run(r2, r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            sk.t r7 = (sk.t) r7
            java.lang.Object r6 = r7.j()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelSubscriptions.a(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: fetchSubscriptionLists-gIAlu-s  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m73fetchSubscriptionListsgIAlus(@org.jetbrains.annotations.NotNull java.lang.String r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<? extends java.util.Set<java.lang.String>>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.urbanairship.channel.ChannelSubscriptions.b
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.urbanairship.channel.ChannelSubscriptions$b r0 = (com.urbanairship.channel.ChannelSubscriptions.b) r0
            int r1 = r0.f36912u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36912u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelSubscriptions$b r0 = new com.urbanairship.channel.ChannelSubscriptions$b
            r0.<init>(r8, r10)
        L_0x0018:
            r4 = r0
            java.lang.Object r10 = r4.f36910s
            java.lang.Object r0 = vk.d.f()
            int r1 = r4.f36912u
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x004b
            if (r1 == r3) goto L_0x0039
            if (r1 != r2) goto L_0x0031
            java.lang.Object r9 = r4.f36908q
            java.util.Set r9 = (java.util.Set) r9
            sk.u.b(r10)
            goto L_0x008f
        L_0x0031:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0039:
            java.lang.Object r9 = r4.f36909r
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r1 = r4.f36908q
            com.urbanairship.channel.ChannelSubscriptions r1 = (com.urbanairship.channel.ChannelSubscriptions) r1
            sk.u.b(r10)
            sk.t r10 = (sk.t) r10
            java.lang.Object r10 = r10.j()
            goto L_0x005c
        L_0x004b:
            sk.u.b(r10)
            r4.f36908q = r8
            r4.f36909r = r9
            r4.f36912u = r3
            java.lang.Object r10 = r8.a(r9, r4)
            if (r10 != r0) goto L_0x005b
            return r0
        L_0x005b:
            r1 = r8
        L_0x005c:
            boolean r3 = sk.t.g(r10)
            r5 = 0
            if (r3 == 0) goto L_0x0065
            r3 = r5
            goto L_0x0066
        L_0x0065:
            r3 = r10
        L_0x0066:
            java.util.Set r3 = (java.util.Set) r3
            if (r3 == 0) goto L_0x0070
            java.util.Set r3 = kotlin.collections.z.W0(r3)
            r7 = r3
            goto L_0x0071
        L_0x0070:
            r7 = r5
        L_0x0071:
            boolean r3 = sk.t.g(r10)
            if (r3 != 0) goto L_0x00b0
            if (r7 != 0) goto L_0x007a
            goto L_0x00b0
        L_0x007a:
            com.urbanairship.audience.AudienceOverridesProvider r1 = r1.f36904b
            r3 = 0
            r10 = 2
            r6 = 0
            r4.f36908q = r7
            r4.f36909r = r5
            r4.f36912u = r2
            r2 = r9
            r5 = r10
            java.lang.Object r10 = com.urbanairship.audience.AudienceOverridesProvider.channelOverrides$default(r1, r2, r3, r4, r5, r6)
            if (r10 != r0) goto L_0x008e
            return r0
        L_0x008e:
            r9 = r7
        L_0x008f:
            com.urbanairship.audience.AudienceOverrides$Channel r10 = (com.urbanairship.audience.AudienceOverrides.Channel) r10
            java.util.List r10 = r10.getSubscriptions()
            if (r10 == 0) goto L_0x00ab
            java.util.Iterator r10 = r10.iterator()
        L_0x009b:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x00ab
            java.lang.Object r0 = r10.next()
            com.urbanairship.channel.SubscriptionListMutation r0 = (com.urbanairship.channel.SubscriptionListMutation) r0
            r0.apply(r9)
            goto L_0x009b
        L_0x00ab:
            java.lang.Object r9 = sk.t.b(r9)
            return r9
        L_0x00b0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelSubscriptions.m73fetchSubscriptionListsgIAlus(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelSubscriptions(SubscriptionListApiClient subscriptionListApiClient, AudienceOverridesProvider audienceOverridesProvider, Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(subscriptionListApiClient, audienceOverridesProvider, (i10 & 4) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }

    public ChannelSubscriptions(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull AudienceOverridesProvider audienceOverridesProvider) {
        this(new SubscriptionListApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null), audienceOverridesProvider, (Clock) null, 4, (DefaultConstructorMarker) null);
    }
}
