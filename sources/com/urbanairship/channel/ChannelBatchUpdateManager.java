package com.urbanairship.channel;

import com.google.android.gms.common.util.VisibleForTesting;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.audience.AudienceOverrides;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.json.JsonException;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B\u001f\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010%\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b3\u00104B!\b\u0016\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u00106\u001a\u000205\u0012\u0006\u0010(\u001a\u00020&¢\u0006\u0004\b3\u00107J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u000f\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010JW\u0010\u001c\u001a\u00020\u00052\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00022\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00022\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001e\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001d\u0010\nR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010(\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R0\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028B@BX\u000e¢\u0006\f\u001a\u0004\b \u0010.\"\u0004\b*\u0010/R\u0014\u00102\u001a\u00020\u000e8@X\u0004¢\u0006\u0006\u001a\u0004\b0\u00101\u0002\u0004\n\u0002\b\u0019¨\u00069"}, d2 = {"Lcom/urbanairship/channel/ChannelBatchUpdateManager;", "", "", "Lcom/urbanairship/channel/a;", "updates", "", "c", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "b", "clearPending$urbanairship_core_release", "()V", "clearPending", "", "channelId", "", "uploadPending$urbanairship_core_release", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "uploadPending", "Lcom/urbanairship/channel/TagGroupsMutation;", "tags", "Lcom/urbanairship/channel/AttributeMutation;", "attributes", "Lcom/urbanairship/channel/SubscriptionListMutation;", "subscriptions", "Lcom/urbanairship/channel/LiveUpdateMutation;", "liveUpdates", "addUpdate$urbanairship_core_release", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "addUpdate", "migrateData$urbanairship_core_release", "migrateData", "Lcom/urbanairship/PreferenceDataStore;", "a", "Lcom/urbanairship/PreferenceDataStore;", "dataStore", "Lcom/urbanairship/channel/ChannelBatchUpdateApiClient;", "Lcom/urbanairship/channel/ChannelBatchUpdateApiClient;", "apiClient", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "audienceOverridesProvider", "Ljava/util/concurrent/locks/ReentrantLock;", "d", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "value", "()Ljava/util/List;", "(Ljava/util/List;)V", "getHasPending$urbanairship_core_release", "()Z", "hasPending", "<init>", "(Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/channel/ChannelBatchUpdateApiClient;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "(Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class ChannelBatchUpdateManager {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final PreferenceDataStore f36839a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final ChannelBatchUpdateApiClient f36840b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final AudienceOverridesProvider f36841c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final ReentrantLock f36842d;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/urbanairship/channel/ChannelBatchUpdateManager$Companion;", "", "()V", "ATTRIBUTE_DATASTORE_KEY", "", "SUBSCRIPTION_LISTS_DATASTORE_KEY", "TAG_GROUP_DATASTORE_KEY", "UPDATE_DATASTORE_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "b", "(Ljava/lang/String;)Lcom/urbanairship/audience/AudienceOverrides$Channel;"}, k = 3, mv = {1, 7, 1})
    static final class a extends t implements Function1<String, AudienceOverrides.Channel> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ ChannelBatchUpdateManager f36843l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ChannelBatchUpdateManager channelBatchUpdateManager) {
            super(1);
            this.f36843l = channelBatchUpdateManager;
        }

        @NotNull
        /* renamed from: b */
        public final AudienceOverrides.Channel invoke(@NotNull String str) {
            return this.f36843l.b();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @f(c = "com.urbanairship.channel.ChannelBatchUpdateManager", f = "ChannelBatchUpdateManager.kt", l = {89}, m = "uploadPending$urbanairship_core_release")
    static final class b extends d {

        /* renamed from: q  reason: collision with root package name */
        Object f36844q;

        /* renamed from: r  reason: collision with root package name */
        Object f36845r;

        /* renamed from: s  reason: collision with root package name */
        Object f36846s;

        /* renamed from: t  reason: collision with root package name */
        Object f36847t;

        /* renamed from: u  reason: collision with root package name */
        Object f36848u;

        /* renamed from: v  reason: collision with root package name */
        Object f36849v;

        /* renamed from: w  reason: collision with root package name */
        /* synthetic */ Object f36850w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ ChannelBatchUpdateManager f36851x;

        /* renamed from: y  reason: collision with root package name */
        int f36852y;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(ChannelBatchUpdateManager channelBatchUpdateManager, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36851x = channelBatchUpdateManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36850w = obj;
            this.f36852y |= Integer.MIN_VALUE;
            return this.f36851x.uploadPending$urbanairship_core_release((String) null, this);
        }
    }

    public ChannelBatchUpdateManager(@NotNull PreferenceDataStore preferenceDataStore, @NotNull ChannelBatchUpdateApiClient channelBatchUpdateApiClient, @NotNull AudienceOverridesProvider audienceOverridesProvider) {
        this.f36839a = preferenceDataStore;
        this.f36840b = channelBatchUpdateApiClient;
        this.f36841c = audienceOverridesProvider;
        this.f36842d = new ReentrantLock();
        migrateData$urbanairship_core_release();
        audienceOverridesProvider.setPendingChannelOverridesDelegate(new a(this));
    }

    private final List<a> a() {
        ArrayList arrayList;
        JsonValue optJsonValue = this.f36839a.optJsonValue("com.urbanairship.channel.PENDING_AUDIENCE_UPDATES");
        if (optJsonValue != null) {
            try {
                JsonList<JsonValue> requireList = optJsonValue.requireList();
                arrayList = new ArrayList(s.u(requireList, 10));
                for (JsonValue requireMap : requireList) {
                    arrayList.add(new a(requireMap.requireMap()));
                }
            } catch (JsonException unused) {
                arrayList = null;
            }
            if (arrayList != null) {
                return arrayList;
            }
        }
        return r.j();
    }

    public static /* synthetic */ void addUpdate$urbanairship_core_release$default(ChannelBatchUpdateManager channelBatchUpdateManager, List list, List list2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = null;
        }
        if ((i10 & 2) != 0) {
            list2 = null;
        }
        if ((i10 & 4) != 0) {
            list3 = null;
        }
        if ((i10 & 8) != 0) {
            list4 = null;
        }
        channelBatchUpdateManager.addUpdate$urbanairship_core_release(list, list2, list3, list4);
    }

    /* access modifiers changed from: private */
    public final AudienceOverrides.Channel b() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (a aVar : a()) {
            List<TagGroupsMutation> d10 = aVar.d();
            if (d10 != null) {
                arrayList.addAll(d10);
            }
            List<AttributeMutation> a10 = aVar.a();
            if (a10 != null) {
                arrayList2.addAll(a10);
            }
            List<SubscriptionListMutation> c10 = aVar.c();
            if (c10 != null) {
                arrayList3.addAll(c10);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = null;
        }
        return new AudienceOverrides.Channel(arrayList, arrayList2, arrayList3);
    }

    private final void c(List<a> list) {
        ReentrantLock reentrantLock = this.f36842d;
        reentrantLock.lock();
        try {
            List V0 = z.V0(list);
            for (a a10 : list) {
                if (Intrinsics.a(V0.get(0), a10)) {
                    V0.remove(0);
                }
            }
            d(V0);
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    private final void d(List<a> list) {
        this.f36839a.put("com.urbanairship.channel.PENDING_AUDIENCE_UPDATES", JsonValue.wrap((Object) list));
    }

    public final void addUpdate$urbanairship_core_release(List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends SubscriptionListMutation> list3, List<? extends LiveUpdateMutation> list4) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13 = false;
        if (list == null || list.isEmpty()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (list2 == null || list2.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (list3 == null || list3.isEmpty()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (list4 == null || list4.isEmpty()) {
                        z13 = true;
                    }
                    if (z13) {
                        return;
                    }
                }
            }
        }
        a aVar = new a(list, list2, list3, list4);
        ReentrantLock reentrantLock = this.f36842d;
        reentrantLock.lock();
        try {
            List V0 = z.V0(a());
            V0.add(aVar);
            d(V0);
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void clearPending$urbanairship_core_release() {
        ReentrantLock reentrantLock = this.f36842d;
        reentrantLock.lock();
        try {
            this.f36839a.remove("com.urbanairship.channel.PENDING_AUDIENCE_UPDATES");
            Unit unit = Unit.f39065a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final boolean getHasPending$urbanairship_core_release() {
        return !this.f36839a.getJsonValue("com.urbanairship.channel.PENDING_AUDIENCE_UPDATES").optList().isEmpty();
    }

    @VisibleForTesting
    public final void migrateData$urbanairship_core_release() {
        List list;
        List list2;
        JsonList<JsonValue> list3 = this.f36839a.getJsonValue("com.urbanairship.push.ATTRIBUTE_DATA_STORE").getList();
        ArrayList arrayList = null;
        if (list3 != null) {
            ArrayList arrayList2 = new ArrayList(s.u(list3, 10));
            for (JsonValue optList : list3) {
                arrayList2.add(AttributeMutation.fromJsonList(optList.optList()));
            }
            list = s.w(arrayList2);
        } else {
            list = null;
        }
        JsonList<JsonValue> list4 = this.f36839a.getJsonValue("com.urbanairship.push.PENDING_SUBSCRIPTION_MUTATIONS").getList();
        if (list4 != null) {
            ArrayList arrayList3 = new ArrayList(s.u(list4, 10));
            for (JsonValue optList2 : list4) {
                arrayList3.add(SubscriptionListMutation.fromJsonList(optList2.optList()));
            }
            list2 = s.w(arrayList3);
        } else {
            list2 = null;
        }
        JsonList<JsonValue> list5 = this.f36839a.getJsonValue("com.urbanairship.push.PENDING_TAG_GROUP_MUTATIONS").getList();
        if (list5 != null) {
            arrayList = new ArrayList(s.u(list5, 10));
            for (JsonValue fromJsonValue : list5) {
                arrayList.add(TagGroupsMutation.fromJsonValue(fromJsonValue));
            }
        }
        addUpdate$urbanairship_core_release$default(this, arrayList, list, list2, (List) null, 8, (Object) null);
        this.f36839a.remove("com.urbanairship.push.ATTRIBUTE_DATA_STORE");
        this.f36839a.remove("com.urbanairship.push.PENDING_SUBSCRIPTION_MUTATIONS");
        this.f36839a.remove("com.urbanairship.push.PENDING_TAG_GROUP_MUTATIONS");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object uploadPending$urbanairship_core_release(@org.jetbrains.annotations.NotNull java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super java.lang.Boolean> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.urbanairship.channel.ChannelBatchUpdateManager.b
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.urbanairship.channel.ChannelBatchUpdateManager$b r0 = (com.urbanairship.channel.ChannelBatchUpdateManager.b) r0
            int r1 = r0.f36852y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36852y = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.ChannelBatchUpdateManager$b r0 = new com.urbanairship.channel.ChannelBatchUpdateManager$b
            r0.<init>(r12, r14)
        L_0x0018:
            r7 = r0
            java.lang.Object r14 = r7.f36850w
            java.lang.Object r0 = vk.d.f()
            int r1 = r7.f36852y
            r8 = 1
            if (r1 == 0) goto L_0x004d
            if (r1 != r8) goto L_0x0045
            java.lang.Object r13 = r7.f36849v
            kotlin.jvm.internal.m0 r13 = (kotlin.jvm.internal.m0) r13
            java.lang.Object r0 = r7.f36848u
            kotlin.jvm.internal.m0 r0 = (kotlin.jvm.internal.m0) r0
            java.lang.Object r1 = r7.f36847t
            kotlin.jvm.internal.m0 r1 = (kotlin.jvm.internal.m0) r1
            java.lang.Object r2 = r7.f36846s
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r3 = r7.f36845r
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r4 = r7.f36844q
            com.urbanairship.channel.ChannelBatchUpdateManager r4 = (com.urbanairship.channel.ChannelBatchUpdateManager) r4
            sk.u.b(r14)
            r11 = r13
            r13 = r3
            goto L_0x0152
        L_0x0045:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x004d:
            sk.u.b(r14)
            java.util.List r14 = r12.a()
            kotlin.jvm.internal.m0 r9 = new kotlin.jvm.internal.m0
            r9.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r9.f39149a = r1
            kotlin.jvm.internal.m0 r10 = new kotlin.jvm.internal.m0
            r10.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r10.f39149a = r1
            kotlin.jvm.internal.m0 r11 = new kotlin.jvm.internal.m0
            r11.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r11.f39149a = r1
            kotlin.jvm.internal.m0 r1 = new kotlin.jvm.internal.m0
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r1.f39149a = r2
            java.util.Iterator r2 = r14.iterator()
        L_0x0088:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x00d5
            java.lang.Object r3 = r2.next()
            com.urbanairship.channel.a r3 = (com.urbanairship.channel.a) r3
            java.util.List r4 = r3.d()
            if (r4 == 0) goto L_0x00a5
            T r5 = r9.f39149a
            java.util.List r5 = (java.util.List) r5
            boolean r4 = r5.addAll(r4)
            kotlin.coroutines.jvm.internal.b.a(r4)
        L_0x00a5:
            java.util.List r4 = r3.a()
            if (r4 == 0) goto L_0x00b6
            T r5 = r10.f39149a
            java.util.List r5 = (java.util.List) r5
            boolean r4 = r5.addAll(r4)
            kotlin.coroutines.jvm.internal.b.a(r4)
        L_0x00b6:
            java.util.List r4 = r3.c()
            if (r4 == 0) goto L_0x00c7
            T r5 = r11.f39149a
            java.util.List r5 = (java.util.List) r5
            boolean r4 = r5.addAll(r4)
            kotlin.coroutines.jvm.internal.b.a(r4)
        L_0x00c7:
            java.util.List r3 = r3.b()
            if (r3 == 0) goto L_0x0088
            T r4 = r1.f39149a
            java.util.List r4 = (java.util.List) r4
            r4.addAll(r3)
            goto L_0x0088
        L_0x00d5:
            T r2 = r9.f39149a
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = com.urbanairship.channel.TagGroupsMutation.collapseMutations(r2)
            r9.f39149a = r2
            T r2 = r10.f39149a
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = com.urbanairship.channel.AttributeMutation.collapseMutations(r2)
            r10.f39149a = r2
            T r2 = r11.f39149a
            java.util.List r2 = (java.util.List) r2
            java.util.List r2 = com.urbanairship.channel.SubscriptionListMutation.collapseMutations(r2)
            r11.f39149a = r2
            T r2 = r9.f39149a
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0123
            T r2 = r10.f39149a
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0123
            T r2 = r11.f39149a
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0123
            T r2 = r1.f39149a
            java.util.List r2 = (java.util.List) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0123
            r12.c(r14)
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r8)
            return r13
        L_0x0123:
            com.urbanairship.channel.ChannelBatchUpdateApiClient r2 = r12.f36840b
            T r3 = r9.f39149a
            java.util.List r3 = (java.util.List) r3
            T r4 = r10.f39149a
            java.util.List r4 = (java.util.List) r4
            T r5 = r11.f39149a
            java.util.List r5 = (java.util.List) r5
            T r1 = r1.f39149a
            r6 = r1
            java.util.List r6 = (java.util.List) r6
            r7.f36844q = r12
            r7.f36845r = r13
            r7.f36846s = r14
            r7.f36847t = r9
            r7.f36848u = r10
            r7.f36849v = r11
            r7.f36852y = r8
            r1 = r2
            r2 = r13
            java.lang.Object r1 = r1.update(r2, r3, r4, r5, r6, r7)
            if (r1 != r0) goto L_0x014d
            return r0
        L_0x014d:
            r4 = r12
            r2 = r14
            r14 = r1
            r1 = r9
            r0 = r10
        L_0x0152:
            com.urbanairship.http.RequestResult r14 = (com.urbanairship.http.RequestResult) r14
            boolean r3 = r14.isSuccessful()
            if (r3 != 0) goto L_0x0167
            boolean r3 = r14.isClientError()
            if (r3 == 0) goto L_0x0161
            goto L_0x0167
        L_0x0161:
            r13 = 0
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r13)
            return r13
        L_0x0167:
            boolean r14 = r14.isSuccessful()
            if (r14 == 0) goto L_0x017e
            com.urbanairship.audience.AudienceOverridesProvider r14 = r4.f36841c
            T r1 = r1.f39149a
            java.util.List r1 = (java.util.List) r1
            T r0 = r0.f39149a
            java.util.List r0 = (java.util.List) r0
            T r3 = r11.f39149a
            java.util.List r3 = (java.util.List) r3
            r14.recordChannelUpdate(r13, r1, r0, r3)
        L_0x017e:
            r4.c(r2)
            java.lang.Boolean r13 = kotlin.coroutines.jvm.internal.b.a(r8)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.ChannelBatchUpdateManager.uploadPending$urbanairship_core_release(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    public ChannelBatchUpdateManager(@NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull AudienceOverridesProvider audienceOverridesProvider) {
        this(preferenceDataStore, new ChannelBatchUpdateApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null), audienceOverridesProvider);
    }
}
