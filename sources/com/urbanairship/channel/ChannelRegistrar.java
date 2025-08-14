package com.urbanairship.channel;

import android.content.Context;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.base.Extender;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import com.urbanairship.util.Clock;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import on.l0;
import on.n0;
import on.x;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \n2\u00020\u0001:\u0001\u0003B)\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010\"\u001a\u00020 \u0012\u0006\u0010&\u001a\u00020#\u0012\b\b\u0002\u0010*\u001a\u00020'¢\u0006\u0004\bA\u0010BB!\b\u0016\u0012\u0006\u0010D\u001a\u00020C\u0012\u0006\u0010\u001f\u001a\u00020\u001d\u0012\u0006\u0010F\u001a\u00020E¢\u0006\u0004\bA\u0010GJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\"\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u001a\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0002H\u0002J\u0013\u0010\u000e\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0018\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0000¢\u0006\u0004\b\u0019\u0010\u0017J\u0013\u0010\u001c\u001a\u00020\rH@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u000fR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070+8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010,R\u001f\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R \u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u0012048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R(\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u00108\u001a\u0004\u0018\u00010\u00078@@BX\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b/\u0010;R\u0014\u0010=\u001a\u00020\t8BX\u0004¢\u0006\u0006\u001a\u0004\b(\u0010<R(\u0010@\u001a\u0004\u0018\u00010\u00052\b\u00108\u001a\u0004\u0018\u00010\u00058B@BX\u000e¢\u0006\f\u001a\u0004\b$\u0010>\"\u0004\b5\u0010?\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lcom/urbanairship/channel/ChannelRegistrar;", "", "Lcom/urbanairship/channel/ChannelRegistrationPayload;", "a", "payload", "Lcom/urbanairship/channel/b;", "lastRegistrationInfo", "", "location", "", "h", "channelId", "e", "Lcom/urbanairship/channel/RegistrationResult;", "b", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "i", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/base/Extender;", "Lcom/urbanairship/channel/ChannelRegistrationPayload$Builder;", "extender", "", "addChannelRegistrationPayloadExtender$urbanairship_core_release", "(Lcom/urbanairship/base/Extender;)V", "addChannelRegistrationPayloadExtender", "removeChannelRegistrationPayloadExtender$urbanairship_core_release", "removeChannelRegistrationPayloadExtender", "updateRegistration$urbanairship_core_release", "updateRegistration", "Lcom/urbanairship/PreferenceDataStore;", "Lcom/urbanairship/PreferenceDataStore;", "dataStore", "Lcom/urbanairship/channel/ChannelApiClient;", "Lcom/urbanairship/channel/ChannelApiClient;", "channelApiClient", "Lcom/urbanairship/app/ActivityMonitor;", "c", "Lcom/urbanairship/app/ActivityMonitor;", "activityMonitor", "Lcom/urbanairship/util/Clock;", "d", "Lcom/urbanairship/util/Clock;", "clock", "Lon/x;", "Lon/x;", "_channelIdFlow", "Lon/l0;", "f", "Lon/l0;", "getChannelIdFlow", "()Lon/l0;", "channelIdFlow", "", "g", "Ljava/util/List;", "channelRegistrationPayloadExtenders", "value", "getChannelId$urbanairship_core_release", "()Ljava/lang/String;", "(Ljava/lang/String;)V", "()Z", "isUpToDate", "()Lcom/urbanairship/channel/b;", "(Lcom/urbanairship/channel/b;)V", "lastChannelRegistrationInfo", "<init>", "(Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/channel/ChannelApiClient;Lcom/urbanairship/app/ActivityMonitor;Lcom/urbanairship/util/Clock;)V", "Landroid/content/Context;", "context", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelRegistrar {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final a f36853h = new a((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36854a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ChannelApiClient f36855b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final ActivityMonitor f36856c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Clock f36857d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final x<String> f36858e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final l0<String> f36859f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<Extender<ChannelRegistrationPayload.Builder>> f36860g;

    @Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004¨\u0006\u000b"}, d2 = {"Lcom/urbanairship/channel/ChannelRegistrar$a;", "", "", "CHANNEL_ID_KEY", "Ljava/lang/String;", "", "CHANNEL_REREGISTRATION_INTERVAL_MS", "J", "LAST_CHANNEL_REGISTRATION_INFO", "<init>", "()V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.ChannelRegistrar", f = "ChannelRegistrar.kt", l = {130}, m = "createChannel")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36861q;

        /* renamed from: r  reason: collision with root package name */
        Object f36862r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36863s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ChannelRegistrar f36864t;

        /* renamed from: u  reason: collision with root package name */
        int f36865u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelRegistrar channelRegistrar, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36864t = channelRegistrar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36863s = obj;
            this.f36865u |= Integer.MIN_VALUE;
            return this.f36864t.b(this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RequestResult<Channel> f36866l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(RequestResult<Channel> requestResult) {
            super(0);
            this.f36866l = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Channel registration finished with result: " + this.f36866l;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RequestResult<Channel> f36867l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(RequestResult<Channel> requestResult) {
            super(0);
            this.f36867l = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Airship channel created: " + this.f36867l.getValue().getIdentifier();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.ChannelRegistrar", f = "ChannelRegistrar.kt", l = {164, 185}, m = "updateChannel")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36868q;

        /* renamed from: r  reason: collision with root package name */
        Object f36869r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36870s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ChannelRegistrar f36871t;

        /* renamed from: u  reason: collision with root package name */
        int f36872u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(ChannelRegistrar channelRegistrar, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f36871t = channelRegistrar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36870s = obj;
            this.f36872u |= Integer.MIN_VALUE;
            return this.f36871t.i((String) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f36873l = new f();

        f() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Channel already up to date.";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class g extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ RequestResult<Channel> f36874l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(RequestResult<Channel> requestResult) {
            super(0);
            this.f36874l = requestResult;
        }

        @NotNull
        public final String invoke() {
            return "Channel registration finished with result " + this.f36874l;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class h extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final h f36875l = new h();

        h() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Airship channel updated";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class i extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f36876l = new i();

        i() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Channel registration conflict, will recreate channel.";
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.ChannelRegistrar", f = "ChannelRegistrar.kt", l = {58, 58}, m = "updateRegistration$urbanairship_core_release")
    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36877q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f36878r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ ChannelRegistrar f36879s;

        /* renamed from: t  reason: collision with root package name */
        int f36880t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(ChannelRegistrar channelRegistrar, kotlin.coroutines.d<? super j> dVar) {
            super(dVar);
            this.f36879s = channelRegistrar;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36878r = obj;
            this.f36880t |= Integer.MIN_VALUE;
            return this.f36879s.updateRegistration$urbanairship_core_release(this);
        }
    }

    public ChannelRegistrar(@NotNull PreferenceDataStore preferenceDataStore, @NotNull ChannelApiClient channelApiClient, @NotNull ActivityMonitor activityMonitor, @NotNull Clock clock) {
        this.f36854a = preferenceDataStore;
        this.f36855b = channelApiClient;
        this.f36856c = activityMonitor;
        this.f36857d = clock;
        x<String> a10 = n0.a(getChannelId$urbanairship_core_release());
        this.f36858e = a10;
        this.f36859f = on.h.b(a10);
        this.f36860g = new CopyOnWriteArrayList();
    }

    private final ChannelRegistrationPayload a() {
        ChannelRegistrationPayload.Builder builder = new ChannelRegistrationPayload.Builder();
        for (Extender<ChannelRegistrationPayload.Builder> extend : this.f36860g) {
            builder = (ChannelRegistrationPayload.Builder) extend.extend(builder);
        }
        return builder.build();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(kotlin.coroutines.d<? super com.urbanairship.channel.RegistrationResult> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.urbanairship.channel.ChannelRegistrar.b
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.channel.ChannelRegistrar$b r0 = (com.urbanairship.channel.ChannelRegistrar.b) r0
            int r1 = r0.f36865u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36865u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelRegistrar$b r0 = new com.urbanairship.channel.ChannelRegistrar$b
            r0.<init>(r6, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f36863s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36865u
            r3 = 1
            if (r2 == 0) goto L_0x0039
            if (r2 != r3) goto L_0x0031
            java.lang.Object r1 = r0.f36862r
            com.urbanairship.channel.ChannelRegistrationPayload r1 = (com.urbanairship.channel.ChannelRegistrationPayload) r1
            java.lang.Object r0 = r0.f36861q
            com.urbanairship.channel.ChannelRegistrar r0 = (com.urbanairship.channel.ChannelRegistrar) r0
            sk.u.b(r7)
            goto L_0x0052
        L_0x0031:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x0039:
            sk.u.b(r7)
            com.urbanairship.channel.ChannelRegistrationPayload r7 = r6.a()
            com.urbanairship.channel.ChannelApiClient r2 = r6.f36855b
            r0.f36861q = r6
            r0.f36862r = r7
            r0.f36865u = r3
            java.lang.Object r0 = r2.createChannel(r7, r0)
            if (r0 != r1) goto L_0x004f
            return r1
        L_0x004f:
            r1 = r7
            r7 = r0
            r0 = r6
        L_0x0052:
            com.urbanairship.http.RequestResult r7 = (com.urbanairship.http.RequestResult) r7
            com.urbanairship.channel.ChannelRegistrar$c r2 = new com.urbanairship.channel.ChannelRegistrar$c
            r2.<init>(r7)
            r4 = 0
            com.urbanairship.UALog.i$default(r4, r2, r3, r4)
            boolean r2 = r7.isSuccessful()
            if (r2 == 0) goto L_0x00b1
            java.lang.Object r2 = r7.getValue()
            if (r2 == 0) goto L_0x00b1
            com.urbanairship.channel.ChannelRegistrar$d r2 = new com.urbanairship.channel.ChannelRegistrar$d
            r2.<init>(r7)
            com.urbanairship.UALog.i$default(r4, r2, r3, r4)
            java.lang.Object r2 = r7.getValue()
            com.urbanairship.channel.Channel r2 = (com.urbanairship.channel.Channel) r2
            java.lang.String r2 = r2.getIdentifier()
            r0.f(r2)
            com.urbanairship.channel.b r2 = new com.urbanairship.channel.b
            com.urbanairship.util.Clock r3 = r0.f36857d
            long r3 = r3.currentTimeMillis()
            java.lang.Object r5 = r7.getValue()
            com.urbanairship.channel.Channel r5 = (com.urbanairship.channel.Channel) r5
            java.lang.String r5 = r5.getLocation()
            r2.<init>(r3, r1, r5)
            r0.g(r2)
            on.x<java.lang.String> r1 = r0.f36858e
            java.lang.Object r7 = r7.getValue()
            com.urbanairship.channel.Channel r7 = (com.urbanairship.channel.Channel) r7
            java.lang.String r7 = r7.getIdentifier()
            r1.a(r7)
            boolean r7 = r0.d()
            if (r7 == 0) goto L_0x00ae
            com.urbanairship.channel.RegistrationResult r7 = com.urbanairship.channel.RegistrationResult.SUCCESS
            goto L_0x00b0
        L_0x00ae:
            com.urbanairship.channel.RegistrationResult r7 = com.urbanairship.channel.RegistrationResult.NEEDS_UPDATE
        L_0x00b0:
            return r7
        L_0x00b1:
            boolean r0 = r7.isServerError()
            if (r0 != 0) goto L_0x00c7
            boolean r0 = r7.isTooManyRequestsError()
            if (r0 != 0) goto L_0x00c7
            java.lang.Throwable r7 = r7.getException()
            if (r7 == 0) goto L_0x00c4
            goto L_0x00c7
        L_0x00c4:
            com.urbanairship.channel.RegistrationResult r7 = com.urbanairship.channel.RegistrationResult.SUCCESS
            return r7
        L_0x00c7:
            com.urbanairship.channel.RegistrationResult r7 = com.urbanairship.channel.RegistrationResult.FAILED
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelRegistrar.b(kotlin.coroutines.d):java.lang.Object");
    }

    private final b c() {
        JsonValue optJsonValue = this.f36854a.optJsonValue("com.urbanairship.channel.LAST_CHANNEL_REGISTRATION_INFO");
        if (optJsonValue == null) {
            return null;
        }
        try {
            return new b(optJsonValue.requireMap());
        } catch (JsonException unused) {
            return null;
        }
    }

    private final boolean d() {
        String channelId$urbanairship_core_release = getChannelId$urbanairship_core_release();
        if (channelId$urbanairship_core_release != null && !h(a(), c(), String.valueOf(this.f36855b.createLocation$urbanairship_core_release(channelId$urbanairship_core_release)))) {
            return true;
        }
        return false;
    }

    private final ChannelRegistrationPayload e(String str, ChannelRegistrationPayload channelRegistrationPayload) {
        b c10 = c();
        if (c10 == null) {
            return channelRegistrationPayload;
        }
        String valueOf = String.valueOf(this.f36855b.createLocation$urbanairship_core_release(str));
        if (!Intrinsics.a(valueOf, c10.b())) {
            return channelRegistrationPayload;
        }
        if (h(channelRegistrationPayload, c10, valueOf)) {
            return channelRegistrationPayload.minimizedPayload(c10.c());
        }
        return null;
    }

    private final void f(String str) {
        this.f36854a.put("com.urbanairship.push.CHANNEL_ID", str);
    }

    private final void g(b bVar) {
        this.f36854a.put("com.urbanairship.channel.LAST_CHANNEL_REGISTRATION_INFO", (JsonSerializable) bVar);
    }

    private final boolean h(ChannelRegistrationPayload channelRegistrationPayload, b bVar, String str) {
        if (bVar == null || !Intrinsics.a(bVar.b(), str)) {
            return true;
        }
        long currentTimeMillis = this.f36857d.currentTimeMillis() - bVar.a();
        if (currentTimeMillis < 0) {
            return true;
        }
        if (!this.f36856c.isAppForegrounded() || currentTimeMillis <= 86400000) {
            return !channelRegistrationPayload.equals(bVar.c(), false);
        }
        return true;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object i(java.lang.String r9, kotlin.coroutines.d<? super com.urbanairship.channel.RegistrationResult> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.urbanairship.channel.ChannelRegistrar.e
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.urbanairship.channel.ChannelRegistrar$e r0 = (com.urbanairship.channel.ChannelRegistrar.e) r0
            int r1 = r0.f36872u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36872u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelRegistrar$e r0 = new com.urbanairship.channel.ChannelRegistrar$e
            r0.<init>(r8, r10)
        L_0x0018:
            java.lang.Object r10 = r0.f36870s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36872u
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            sk.u.b(r10)
            goto L_0x00d0
        L_0x002e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x0036:
            java.lang.Object r9 = r0.f36869r
            com.urbanairship.channel.ChannelRegistrationPayload r9 = (com.urbanairship.channel.ChannelRegistrationPayload) r9
            java.lang.Object r2 = r0.f36868q
            com.urbanairship.channel.ChannelRegistrar r2 = (com.urbanairship.channel.ChannelRegistrar) r2
            sk.u.b(r10)
            goto L_0x006a
        L_0x0042:
            sk.u.b(r10)
            com.urbanairship.channel.ChannelRegistrationPayload r10 = r8.a()
            com.urbanairship.channel.ChannelRegistrationPayload r2 = r8.e(r9, r10)
            if (r2 != 0) goto L_0x0057
            com.urbanairship.channel.ChannelRegistrar$f r9 = com.urbanairship.channel.ChannelRegistrar.f.f36873l
            com.urbanairship.UALog.v$default(r5, r9, r4, r5)
            com.urbanairship.channel.RegistrationResult r9 = com.urbanairship.channel.RegistrationResult.SUCCESS
            return r9
        L_0x0057:
            com.urbanairship.channel.ChannelApiClient r6 = r8.f36855b
            r0.f36868q = r8
            r0.f36869r = r10
            r0.f36872u = r4
            java.lang.Object r9 = r6.updateChannel(r9, r2, r0)
            if (r9 != r1) goto L_0x0066
            return r1
        L_0x0066:
            r2 = r8
            r7 = r10
            r10 = r9
            r9 = r7
        L_0x006a:
            com.urbanairship.http.RequestResult r10 = (com.urbanairship.http.RequestResult) r10
            com.urbanairship.channel.ChannelRegistrar$g r6 = new com.urbanairship.channel.ChannelRegistrar$g
            r6.<init>(r10)
            com.urbanairship.UALog.i$default(r5, r6, r4, r5)
            boolean r6 = r10.isSuccessful()
            if (r6 == 0) goto L_0x00a9
            java.lang.Object r6 = r10.getValue()
            if (r6 == 0) goto L_0x00a9
            com.urbanairship.channel.ChannelRegistrar$h r0 = com.urbanairship.channel.ChannelRegistrar.h.f36875l
            com.urbanairship.UALog.i$default(r5, r0, r4, r5)
            com.urbanairship.channel.b r0 = new com.urbanairship.channel.b
            com.urbanairship.util.Clock r1 = r2.f36857d
            long r3 = r1.currentTimeMillis()
            java.lang.Object r10 = r10.getValue()
            com.urbanairship.channel.Channel r10 = (com.urbanairship.channel.Channel) r10
            java.lang.String r10 = r10.getLocation()
            r0.<init>(r3, r9, r10)
            r2.g(r0)
            boolean r9 = r2.d()
            if (r9 == 0) goto L_0x00a6
            com.urbanairship.channel.RegistrationResult r9 = com.urbanairship.channel.RegistrationResult.SUCCESS
            goto L_0x00e9
        L_0x00a6:
            com.urbanairship.channel.RegistrationResult r9 = com.urbanairship.channel.RegistrationResult.NEEDS_UPDATE
            goto L_0x00e9
        L_0x00a9:
            java.lang.Integer r9 = r10.getStatus()
            r6 = 409(0x199, float:5.73E-43)
            if (r9 != 0) goto L_0x00b2
            goto L_0x00d1
        L_0x00b2:
            int r9 = r9.intValue()
            if (r9 != r6) goto L_0x00d1
            com.urbanairship.channel.ChannelRegistrar$i r9 = com.urbanairship.channel.ChannelRegistrar.i.f36876l
            com.urbanairship.UALog.d$default(r5, r9, r4, r5)
            r2.g(r5)
            r2.f(r5)
            r0.f36868q = r5
            r0.f36869r = r5
            r0.f36872u = r3
            java.lang.Object r10 = r2.b(r0)
            if (r10 != r1) goto L_0x00d0
            return r1
        L_0x00d0:
            return r10
        L_0x00d1:
            boolean r9 = r10.isServerError()
            if (r9 != 0) goto L_0x00e7
            boolean r9 = r10.isTooManyRequestsError()
            if (r9 != 0) goto L_0x00e7
            java.lang.Throwable r9 = r10.getException()
            if (r9 == 0) goto L_0x00e4
            goto L_0x00e7
        L_0x00e4:
            com.urbanairship.channel.RegistrationResult r9 = com.urbanairship.channel.RegistrationResult.SUCCESS
            goto L_0x00e9
        L_0x00e7:
            com.urbanairship.channel.RegistrationResult r9 = com.urbanairship.channel.RegistrationResult.FAILED
        L_0x00e9:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelRegistrar.i(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public final void addChannelRegistrationPayloadExtender$urbanairship_core_release(@NotNull Extender<ChannelRegistrationPayload.Builder> extender) {
        this.f36860g.add(extender);
    }

    public final String getChannelId$urbanairship_core_release() {
        return this.f36854a.getString("com.urbanairship.push.CHANNEL_ID", (String) null);
    }

    @NotNull
    public final l0<String> getChannelIdFlow() {
        return this.f36859f;
    }

    public final void removeChannelRegistrationPayloadExtender$urbanairship_core_release(@NotNull Extender<ChannelRegistrationPayload.Builder> extender) {
        this.f36860g.remove(extender);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0056 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0063 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064 A[PHI: r6 
      PHI: (r6v2 java.lang.Object) = (r6v4 java.lang.Object), (r6v1 java.lang.Object) binds: [B:25:0x0061, B:10:0x0028] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object updateRegistration$urbanairship_core_release(@org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.channel.RegistrationResult> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.urbanairship.channel.ChannelRegistrar.j
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.urbanairship.channel.ChannelRegistrar$j r0 = (com.urbanairship.channel.ChannelRegistrar.j) r0
            int r1 = r0.f36880t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36880t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelRegistrar$j r0 = new com.urbanairship.channel.ChannelRegistrar$j
            r0.<init>(r5, r6)
        L_0x0018:
            java.lang.Object r6 = r0.f36878r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36880t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003c
            if (r2 == r4) goto L_0x0034
            if (r2 != r3) goto L_0x002c
            sk.u.b(r6)
            goto L_0x0064
        L_0x002c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x0034:
            java.lang.Object r2 = r0.f36877q
            com.urbanairship.channel.ChannelRegistrar r2 = (com.urbanairship.channel.ChannelRegistrar) r2
            sk.u.b(r6)
            goto L_0x0051
        L_0x003c:
            sk.u.b(r6)
            java.lang.String r6 = r5.getChannelId$urbanairship_core_release()
            if (r6 == 0) goto L_0x0057
            r0.f36877q = r5
            r0.f36880t = r4
            java.lang.Object r6 = r5.i(r6, r0)
            if (r6 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r2 = r5
        L_0x0051:
            com.urbanairship.channel.RegistrationResult r6 = (com.urbanairship.channel.RegistrationResult) r6
            if (r6 != 0) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            return r6
        L_0x0057:
            r2 = r5
        L_0x0058:
            r6 = 0
            r0.f36877q = r6
            r0.f36880t = r3
            java.lang.Object r6 = r2.b(r0)
            if (r6 != r1) goto L_0x0064
            return r1
        L_0x0064:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelRegistrar.updateRegistration$urbanairship_core_release(kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ChannelRegistrar(PreferenceDataStore preferenceDataStore, ChannelApiClient channelApiClient, ActivityMonitor activityMonitor, Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(preferenceDataStore, channelApiClient, activityMonitor, (i10 & 8) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }

    public ChannelRegistrar(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig) {
        this(preferenceDataStore, new ChannelApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null), GlobalActivityMonitor.shared(context), (Clock) null, 8, (DefaultConstructorMarker) null);
    }
}
