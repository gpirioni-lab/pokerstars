package com.urbanairship.channel;

import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.AuthToken;
import com.urbanairship.http.AuthTokenProvider;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.util.CachedValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.SerialQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B+\b\u0000\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0015¢\u0006\u0004\b!\u0010\"B!\b\u0010\u0012\u0006\u0010$\u001a\u00020#\u0012\u000e\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0015¢\u0006\u0004\b!\u0010%J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J*\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H@ø\u0001\u0002¢\u0006\u0004\b\f\u0010\bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, d2 = {"Lcom/urbanairship/channel/ChannelAuthTokenProvider;", "Lcom/urbanairship/http/AuthTokenProvider;", "", "channelId", "c", "identifier", "Lsk/t;", "fetchToken-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "fetchToken", "token", "", "expireToken", "Lcom/urbanairship/channel/ChannelAuthApiClient;", "a", "Lcom/urbanairship/channel/ChannelAuthApiClient;", "apiClient", "Lcom/urbanairship/util/Clock;", "b", "Lcom/urbanairship/util/Clock;", "clock", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "channelIDProvider", "Lcom/urbanairship/util/CachedValue;", "Lcom/urbanairship/http/AuthToken;", "d", "Lcom/urbanairship/util/CachedValue;", "cachedAuth", "Lcom/urbanairship/util/SerialQueue;", "e", "Lcom/urbanairship/util/SerialQueue;", "queue", "<init>", "(Lcom/urbanairship/channel/ChannelAuthApiClient;Lcom/urbanairship/util/Clock;Lkotlin/jvm/functions/Function0;)V", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "(Lcom/urbanairship/config/AirshipRuntimeConfig;Lkotlin/jvm/functions/Function0;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelAuthTokenProvider implements AuthTokenProvider {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final ChannelAuthApiClient f36819a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Clock f36820b;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Function0<String> f36821c;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public CachedValue<AuthToken> f36822d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private SerialQueue f36823e;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.ChannelAuthTokenProvider", f = "ChannelAuthTokenProvider.kt", l = {47}, m = "fetchToken-gIAlu-s")
    static final class a extends d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f36824q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelAuthTokenProvider f36825r;

        /* renamed from: s  reason: collision with root package name */
        int f36826s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ChannelAuthTokenProvider channelAuthTokenProvider, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f36825r = channelAuthTokenProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36824q = obj;
            this.f36826s |= Integer.MIN_VALUE;
            Object r22 = this.f36825r.m71fetchTokengIAlus((String) null, this);
            return r22 == d.f() ? r22 : t.a(r22);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lsk/t;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.channel.ChannelAuthTokenProvider$fetchToken$2", f = "ChannelAuthTokenProvider.kt", l = {58}, m = "invokeSuspend")
    static final class b extends l implements Function1<kotlin.coroutines.d<? super t<? extends String>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36827q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ ChannelAuthTokenProvider f36828r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f36829s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelAuthTokenProvider channelAuthTokenProvider, String str, kotlin.coroutines.d<? super b> dVar) {
            super(1, dVar);
            this.f36828r = channelAuthTokenProvider;
            this.f36829s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f36828r, this.f36829s, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            Object f10 = d.f();
            int i10 = this.f36827q;
            if (i10 == 0) {
                u.b(obj);
                String str = (String) this.f36828r.f36821c.invoke();
                if (str == null || !Intrinsics.a(this.f36829s, str)) {
                    t.a aVar = t.f39789b;
                    return t.a(t.b(u.a(new RequestException("Channel mismatch."))));
                }
                String access$getCachedToken = this.f36828r.c(this.f36829s);
                if (access$getCachedToken != null) {
                    return t.a(t.b(access$getCachedToken));
                }
                ChannelAuthApiClient access$getApiClient$p = this.f36828r.f36819a;
                this.f36827q = 1;
                obj = access$getApiClient$p.getToken(str, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (!requestResult.isSuccessful() || requestResult.getValue() == null) {
                t.a aVar2 = t.f39789b;
                obj2 = t.b(u.a(new RequestException("Failed to fetch token: " + requestResult.getStatus())));
            } else {
                this.f36828r.f36822d.set(requestResult.getValue(), ((AuthToken) requestResult.getValue()).getExpirationDateMillis());
                t.a aVar3 = t.f39789b;
                obj2 = t.b(((AuthToken) requestResult.getValue()).getToken());
            }
            return t.a(obj2);
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super t<String>> dVar) {
            return ((b) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public ChannelAuthTokenProvider(@NotNull ChannelAuthApiClient channelAuthApiClient, @NotNull Clock clock, @NotNull Function0<String> function0) {
        this.f36819a = channelAuthApiClient;
        this.f36820b = clock;
        this.f36821c = function0;
        this.f36822d = new CachedValue<>(clock);
        this.f36823e = new SerialQueue();
    }

    /* access modifiers changed from: private */
    public static final boolean b(String str, AuthToken authToken) {
        return Intrinsics.a(str, authToken.getToken());
    }

    /* access modifiers changed from: private */
    public final String c(String str) {
        AuthToken authToken = this.f36822d.get();
        if (authToken != null && Intrinsics.a(str, authToken.getIdentifier()) && this.f36820b.currentTimeMillis() <= authToken.getExpirationDateMillis() - ((long) 30000)) {
            return authToken.getToken();
        }
        return null;
    }

    public Object expireToken(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
        this.f36822d.expireIf(new pi.f(str));
        return Unit.f39065a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: fetchToken-gIAlu-s  reason: not valid java name */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object m71fetchTokengIAlus(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super sk.t<java.lang.String>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.urbanairship.channel.ChannelAuthTokenProvider.a
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.channel.ChannelAuthTokenProvider$a r0 = (com.urbanairship.channel.ChannelAuthTokenProvider.a) r0
            int r1 = r0.f36826s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36826s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelAuthTokenProvider$a r0 = new com.urbanairship.channel.ChannelAuthTokenProvider$a
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f36824q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36826s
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
            com.urbanairship.util.SerialQueue r7 = r5.f36823e
            com.urbanairship.channel.ChannelAuthTokenProvider$b r2 = new com.urbanairship.channel.ChannelAuthTokenProvider$b
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f36826s = r3
            java.lang.Object r7 = r7.run(r2, r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            sk.t r7 = (sk.t) r7
            java.lang.Object r6 = r7.j()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelAuthTokenProvider.m71fetchTokengIAlus(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelAuthTokenProvider(ChannelAuthApiClient channelAuthApiClient, Clock clock, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(channelAuthApiClient, (i10 & 2) != 0 ? Clock.DEFAULT_CLOCK : clock, function0);
    }

    public ChannelAuthTokenProvider(@NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull Function0<String> function0) {
        this(new ChannelAuthApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, (Clock) null, 6, (DefaultConstructorMarker) null), (Clock) null, function0, 2, (DefaultConstructorMarker) null);
    }
}
