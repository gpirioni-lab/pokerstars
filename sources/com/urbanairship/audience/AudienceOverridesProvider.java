package com.urbanairship.audience;

import com.urbanairship.audience.AudienceOverrides;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.SubscriptionListMutation;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.contacts.Scope;
import com.urbanairship.contacts.ScopedSubscriptionListMutation;
import com.urbanairship.util.CachedList;
import com.urbanairship.util.Clock;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 62\u00020\u0001:\u00026\u0006B\u0011\u0012\b\b\u0002\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0014\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007JD\u0010\u0012\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002JD\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00022\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00022\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\bH\u0007J\u001d\u0010\u0017\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\bH@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH\u0007J'\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bH@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cR=\u0010$\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u001d8\u0006@\u0006X\u000eø\u0001\u0000¢\u0006\u0012\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R0\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001e\u00101\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030.0-8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100\u0002\u0004\n\u0002\b\u0019¨\u00067"}, d2 = {"Lcom/urbanairship/audience/AudienceOverridesProvider;", "", "", "Lcom/urbanairship/contacts/ScopedSubscriptionListMutation;", "scoped", "Lcom/urbanairship/channel/SubscriptionListMutation;", "a", "Lkotlin/Function0;", "", "delegate", "", "setSyncStableContactIdDelegate", "contactId", "Lcom/urbanairship/channel/TagGroupsMutation;", "tags", "Lcom/urbanairship/channel/AttributeMutation;", "attributes", "subscriptions", "recordContactUpdate", "channelId", "recordChannelUpdate", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "contactOverridesSync", "contactOverrides", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "channelOverridesSync", "channelOverrides", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lkotlin/coroutines/d;", "Lkotlin/jvm/functions/Function1;", "getStableContactIdDelegate", "()Lkotlin/jvm/functions/Function1;", "setStableContactIdDelegate", "(Lkotlin/jvm/functions/Function1;)V", "stableContactIdDelegate", "b", "getPendingChannelOverridesDelegate", "setPendingChannelOverridesDelegate", "pendingChannelOverridesDelegate", "c", "getPendingContactOverridesDelegate", "setPendingContactOverridesDelegate", "pendingContactOverridesDelegate", "Lcom/urbanairship/util/CachedList;", "Lcom/urbanairship/audience/AudienceOverridesProvider$a;", "d", "Lcom/urbanairship/util/CachedList;", "updates", "Lcom/urbanairship/util/Clock;", "clock", "<init>", "(Lcom/urbanairship/util/Clock;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class AudienceOverridesProvider {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final long EXPIRY_MS = 600000;

    /* renamed from: a  reason: collision with root package name */
    private Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> f36593a;

    /* renamed from: b  reason: collision with root package name */
    private Function1<? super String, AudienceOverrides.Channel> f36594b;

    /* renamed from: c  reason: collision with root package name */
    private Function1<? super String, AudienceOverrides.Contact> f36595c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final CachedList<a<?>> f36596d;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/audience/AudienceOverridesProvider$Companion;", "", "()V", "EXPIRY_MS", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0007\u001a\u00020\u0006HÖ\u0001J\u0013\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0003HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\rR\u0017\u0010\u0012\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/audience/AudienceOverridesProvider$a;", "Lcom/urbanairship/audience/AudienceOverrides;", "T", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "identifier", "b", "Lcom/urbanairship/audience/AudienceOverrides;", "()Lcom/urbanairship/audience/AudienceOverrides;", "overrides", "<init>", "(Ljava/lang/String;Lcom/urbanairship/audience/AudienceOverrides;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a<T extends AudienceOverrides> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f36597a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final T f36598b;

        public a(@NotNull String str, @NotNull T t10) {
            this.f36597a = str;
            this.f36598b = t10;
        }

        @NotNull
        public final String a() {
            return this.f36597a;
        }

        @NotNull
        public final T b() {
            return this.f36598b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.a(this.f36597a, aVar.f36597a) && Intrinsics.a(this.f36598b, aVar.f36598b);
        }

        public int hashCode() {
            return (this.f36597a.hashCode() * 31) + this.f36598b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Record(identifier=" + this.f36597a + ", overrides=" + this.f36598b + ')';
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.AudienceOverridesProvider", f = "AudienceOverridesProvider.kt", l = {113}, m = "channelOverrides")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36599q;

        /* renamed from: r  reason: collision with root package name */
        Object f36600r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f36601s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ AudienceOverridesProvider f36602t;

        /* renamed from: u  reason: collision with root package name */
        int f36603u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(AudienceOverridesProvider audienceOverridesProvider, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36602t = audienceOverridesProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36601s = obj;
            this.f36603u |= Integer.MIN_VALUE;
            return this.f36602t.channelOverrides((String) null, (String) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/audience/AudienceOverrides$Channel;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.AudienceOverridesProvider$channelOverridesSync$1", f = "AudienceOverridesProvider.kt", l = {108}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super AudienceOverrides.Channel>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36604q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ AudienceOverridesProvider f36605r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f36606s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ String f36607t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(AudienceOverridesProvider audienceOverridesProvider, String str, String str2, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f36605r = audienceOverridesProvider;
            this.f36606s = str;
            this.f36607t = str2;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f36605r, this.f36606s, this.f36607t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super AudienceOverrides.Channel> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36604q;
            if (i10 == 0) {
                u.b(obj);
                AudienceOverridesProvider audienceOverridesProvider = this.f36605r;
                String str = this.f36606s;
                String str2 = this.f36607t;
                this.f36604q = 1;
                obj = audienceOverridesProvider.channelOverrides(str, str2, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.AudienceOverridesProvider", f = "AudienceOverridesProvider.kt", l = {77}, m = "contactOverrides")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36608q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f36609r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ AudienceOverridesProvider f36610s;

        /* renamed from: t  reason: collision with root package name */
        int f36611t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(AudienceOverridesProvider audienceOverridesProvider, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f36610s = audienceOverridesProvider;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36609r = obj;
            this.f36611t |= Integer.MIN_VALUE;
            return this.f36610s.contactOverrides((String) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/audience/AudienceOverrides$Contact;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.AudienceOverridesProvider$contactOverridesSync$1", f = "AudienceOverridesProvider.kt", l = {72}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super AudienceOverrides.Contact>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36612q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ AudienceOverridesProvider f36613r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f36614s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(AudienceOverridesProvider audienceOverridesProvider, String str, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f36613r = audienceOverridesProvider;
            this.f36614s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f36613r, this.f36614s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super AudienceOverrides.Contact> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36612q;
            if (i10 == 0) {
                u.b(obj);
                AudienceOverridesProvider audienceOverridesProvider = this.f36613r;
                String str = this.f36614s;
                this.f36612q = 1;
                obj = audienceOverridesProvider.contactOverrides(str, this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return obj;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0006\n\u0002\u0010\u000e\n\u0000\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.audience.AudienceOverridesProvider$setSyncStableContactIdDelegate$1", f = "AudienceOverridesProvider.kt", l = {}, m = "invokeSuspend")
    static final class f extends l implements Function1<kotlin.coroutines.d<? super String>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36615q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Function0<String> f36616r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(Function0<String> function0, kotlin.coroutines.d<? super f> dVar) {
            super(1, dVar);
            this.f36616r = function0;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new f(this.f36616r, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f36615q == 0) {
                u.b(obj);
                return this.f36616r.invoke();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super String> dVar) {
            return ((f) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    public AudienceOverridesProvider() {
        this((Clock) null, 1, (DefaultConstructorMarker) null);
    }

    public AudienceOverridesProvider(@NotNull Clock clock) {
        this.f36596d = new CachedList<>(clock);
    }

    private final List<SubscriptionListMutation> a(List<? extends ScopedSubscriptionListMutation> list) {
        SubscriptionListMutation subscriptionListMutation;
        ArrayList arrayList = new ArrayList();
        for (ScopedSubscriptionListMutation scopedSubscriptionListMutation : list) {
            if (scopedSubscriptionListMutation.getScope() == Scope.APP) {
                subscriptionListMutation = new SubscriptionListMutation(scopedSubscriptionListMutation.getAction(), scopedSubscriptionListMutation.getListId(), scopedSubscriptionListMutation.getTimestamp());
            } else {
                subscriptionListMutation = null;
            }
            if (subscriptionListMutation != null) {
                arrayList.add(subscriptionListMutation);
            }
        }
        return arrayList;
    }

    public static /* synthetic */ Object channelOverrides$default(AudienceOverridesProvider audienceOverridesProvider, String str, String str2, kotlin.coroutines.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return audienceOverridesProvider.channelOverrides(str, str2, dVar);
    }

    public static /* synthetic */ AudienceOverrides.Channel channelOverridesSync$default(AudienceOverridesProvider audienceOverridesProvider, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = null;
        }
        return audienceOverridesProvider.channelOverridesSync(str, str2);
    }

    public static /* synthetic */ void recordChannelUpdate$default(AudienceOverridesProvider audienceOverridesProvider, String str, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        if ((i10 & 8) != 0) {
            list3 = null;
        }
        audienceOverridesProvider.recordChannelUpdate(str, list, list2, list3);
    }

    public static /* synthetic */ void recordContactUpdate$default(AudienceOverridesProvider audienceOverridesProvider, String str, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            list = null;
        }
        if ((i10 & 4) != 0) {
            list2 = null;
        }
        if ((i10 & 8) != 0) {
            list3 = null;
        }
        audienceOverridesProvider.recordContactUpdate(str, list, list2, list3);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x003a  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x016e  */
    /* JADX WARNING: Removed duplicated region for block: B:93:0x0176  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object channelOverrides(@org.jetbrains.annotations.NotNull java.lang.String r12, java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.audience.AudienceOverrides.Channel> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof com.urbanairship.audience.AudienceOverridesProvider.b
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.urbanairship.audience.AudienceOverridesProvider$b r0 = (com.urbanairship.audience.AudienceOverridesProvider.b) r0
            int r1 = r0.f36603u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36603u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.AudienceOverridesProvider$b r0 = new com.urbanairship.audience.AudienceOverridesProvider$b
            r0.<init>(r11, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f36601s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36603u
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            java.lang.Object r12 = r0.f36600r
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r13 = r0.f36599q
            com.urbanairship.audience.AudienceOverridesProvider r13 = (com.urbanairship.audience.AudienceOverridesProvider) r13
            sk.u.b(r14)
            goto L_0x0051
        L_0x0032:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x003a:
            sk.u.b(r14)
            if (r13 != 0) goto L_0x005a
            kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super java.lang.String>, ? extends java.lang.Object> r13 = r11.f36593a
            if (r13 == 0) goto L_0x0057
            r0.f36599q = r11
            r0.f36600r = r12
            r0.f36603u = r3
            java.lang.Object r14 = r13.invoke(r0)
            if (r14 != r1) goto L_0x0050
            return r1
        L_0x0050:
            r13 = r11
        L_0x0051:
            java.lang.String r14 = (java.lang.String) r14
            r10 = r14
            r14 = r13
            r13 = r10
            goto L_0x005b
        L_0x0057:
            r14 = r11
            r13 = r4
            goto L_0x005b
        L_0x005a:
            r14 = r11
        L_0x005b:
            kotlin.jvm.functions.Function1<? super java.lang.String, com.urbanairship.audience.AudienceOverrides$Channel> r0 = r14.f36594b
            if (r0 == 0) goto L_0x0066
            java.lang.Object r0 = r0.invoke(r12)
            com.urbanairship.audience.AudienceOverrides$Channel r0 = (com.urbanairship.audience.AudienceOverrides.Channel) r0
            goto L_0x0067
        L_0x0066:
            r0 = r4
        L_0x0067:
            if (r13 == 0) goto L_0x0074
            kotlin.jvm.functions.Function1<? super java.lang.String, com.urbanairship.audience.AudienceOverrides$Contact> r1 = r14.f36595c
            if (r1 == 0) goto L_0x0074
            java.lang.Object r1 = r1.invoke(r13)
            com.urbanairship.audience.AudienceOverrides$Contact r1 = (com.urbanairship.audience.AudienceOverrides.Contact) r1
            goto L_0x0075
        L_0x0074:
            r1 = r4
        L_0x0075:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.urbanairship.util.CachedList<com.urbanairship.audience.AudienceOverridesProvider$a<?>> r6 = r14.f36596d
            java.util.List r6 = r6.getValues()
            java.util.Iterator r6 = r6.iterator()
        L_0x008e:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L_0x011b
            java.lang.Object r7 = r6.next()
            com.urbanairship.audience.AudienceOverridesProvider$a r7 = (com.urbanairship.audience.AudienceOverridesProvider.a) r7
            com.urbanairship.audience.AudienceOverrides r8 = r7.b()
            boolean r9 = r8 instanceof com.urbanairship.audience.AudienceOverrides.Channel
            if (r9 == 0) goto L_0x00da
            java.lang.String r8 = r7.a()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r12)
            if (r8 == 0) goto L_0x008e
            com.urbanairship.audience.AudienceOverrides r8 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Channel r8 = (com.urbanairship.audience.AudienceOverrides.Channel) r8
            java.util.List r8 = r8.getTags()
            if (r8 == 0) goto L_0x00bb
            boolean unused = kotlin.collections.w.z(r2, r8)
        L_0x00bb:
            com.urbanairship.audience.AudienceOverrides r8 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Channel r8 = (com.urbanairship.audience.AudienceOverrides.Channel) r8
            java.util.List r8 = r8.getAttributes()
            if (r8 == 0) goto L_0x00ca
            boolean unused = kotlin.collections.w.z(r3, r8)
        L_0x00ca:
            com.urbanairship.audience.AudienceOverrides r7 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Channel r7 = (com.urbanairship.audience.AudienceOverrides.Channel) r7
            java.util.List r7 = r7.getSubscriptions()
            if (r7 == 0) goto L_0x008e
            boolean unused = kotlin.collections.w.z(r5, r7)
            goto L_0x008e
        L_0x00da:
            boolean r8 = r8 instanceof com.urbanairship.audience.AudienceOverrides.Contact
            if (r8 == 0) goto L_0x008e
            java.lang.String r8 = r7.a()
            boolean r8 = kotlin.jvm.internal.Intrinsics.a(r8, r13)
            if (r8 == 0) goto L_0x008e
            com.urbanairship.audience.AudienceOverrides r8 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Contact r8 = (com.urbanairship.audience.AudienceOverrides.Contact) r8
            java.util.List r8 = r8.getTags()
            if (r8 == 0) goto L_0x00f7
            boolean unused = kotlin.collections.w.z(r2, r8)
        L_0x00f7:
            com.urbanairship.audience.AudienceOverrides r8 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Contact r8 = (com.urbanairship.audience.AudienceOverrides.Contact) r8
            java.util.List r8 = r8.getAttributes()
            if (r8 == 0) goto L_0x0106
            boolean unused = kotlin.collections.w.z(r3, r8)
        L_0x0106:
            com.urbanairship.audience.AudienceOverrides r7 = r7.b()
            com.urbanairship.audience.AudienceOverrides$Contact r7 = (com.urbanairship.audience.AudienceOverrides.Contact) r7
            java.util.List r7 = r7.getSubscriptions()
            if (r7 == 0) goto L_0x008e
            java.util.List r7 = r14.a(r7)
            boolean unused = kotlin.collections.w.z(r5, r7)
            goto L_0x008e
        L_0x011b:
            if (r0 == 0) goto L_0x0126
            java.util.List r12 = r0.getTags()
            if (r12 == 0) goto L_0x0126
            boolean unused = kotlin.collections.w.z(r2, r12)
        L_0x0126:
            if (r0 == 0) goto L_0x0131
            java.util.List r12 = r0.getAttributes()
            if (r12 == 0) goto L_0x0131
            boolean unused = kotlin.collections.w.z(r3, r12)
        L_0x0131:
            if (r0 == 0) goto L_0x013c
            java.util.List r12 = r0.getSubscriptions()
            if (r12 == 0) goto L_0x013c
            boolean unused = kotlin.collections.w.z(r5, r12)
        L_0x013c:
            if (r1 == 0) goto L_0x0147
            java.util.List r12 = r1.getTags()
            if (r12 == 0) goto L_0x0147
            boolean unused = kotlin.collections.w.z(r2, r12)
        L_0x0147:
            if (r1 == 0) goto L_0x0152
            java.util.List r12 = r1.getAttributes()
            if (r12 == 0) goto L_0x0152
            boolean unused = kotlin.collections.w.z(r3, r12)
        L_0x0152:
            if (r1 == 0) goto L_0x0161
            java.util.List r12 = r1.getSubscriptions()
            if (r12 == 0) goto L_0x0161
            java.util.List r12 = r14.a(r12)
            boolean unused = kotlin.collections.w.z(r5, r12)
        L_0x0161:
            boolean r12 = r2.isEmpty()
            if (r12 == 0) goto L_0x0168
            r2 = r4
        L_0x0168:
            boolean r12 = r3.isEmpty()
            if (r12 == 0) goto L_0x016f
            r3 = r4
        L_0x016f:
            boolean r12 = r5.isEmpty()
            if (r12 == 0) goto L_0x0176
            goto L_0x0177
        L_0x0176:
            r4 = r5
        L_0x0177:
            com.urbanairship.audience.AudienceOverrides$Channel r12 = new com.urbanairship.audience.AudienceOverrides$Channel
            r12.<init>(r2, r3, r4)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.AudienceOverridesProvider.channelOverrides(java.lang.String, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public final AudienceOverrides.Channel channelOverridesSync(@NotNull String str) {
        return channelOverridesSync$default(this, str, (String) null, 2, (Object) null);
    }

    @NotNull
    public final AudienceOverrides.Channel channelOverridesSync(@NotNull String str, String str2) {
        return (AudienceOverrides.Channel) j.b((CoroutineContext) null, new c(this, str, str2, (kotlin.coroutines.d<? super c>) null), 1, (Object) null);
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008d  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object contactOverrides(java.lang.String r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.d<? super com.urbanairship.audience.AudienceOverrides.Contact> r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.urbanairship.audience.AudienceOverridesProvider.d
            if (r0 == 0) goto L_0x0013
            r0 = r14
            com.urbanairship.audience.AudienceOverridesProvider$d r0 = (com.urbanairship.audience.AudienceOverridesProvider.d) r0
            int r1 = r0.f36611t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36611t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.audience.AudienceOverridesProvider$d r0 = new com.urbanairship.audience.AudienceOverridesProvider$d
            r0.<init>(r12, r14)
        L_0x0018:
            java.lang.Object r14 = r0.f36609r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36611t
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r13 = r0.f36608q
            com.urbanairship.audience.AudienceOverridesProvider r13 = (com.urbanairship.audience.AudienceOverridesProvider) r13
            sk.u.b(r14)
            goto L_0x004b
        L_0x002e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0036:
            sk.u.b(r14)
            if (r13 != 0) goto L_0x0061
            kotlin.jvm.functions.Function1<? super kotlin.coroutines.d<? super java.lang.String>, ? extends java.lang.Object> r13 = r12.f36593a
            if (r13 == 0) goto L_0x0051
            r0.f36608q = r12
            r0.f36611t = r3
            java.lang.Object r14 = r13.invoke(r0)
            if (r14 != r1) goto L_0x004a
            return r1
        L_0x004a:
            r13 = r12
        L_0x004b:
            java.lang.String r14 = (java.lang.String) r14
            r11 = r14
            r14 = r13
            r13 = r11
            goto L_0x0053
        L_0x0051:
            r14 = r12
            r13 = r4
        L_0x0053:
            if (r13 != 0) goto L_0x0062
            com.urbanairship.audience.AudienceOverrides$Contact r13 = new com.urbanairship.audience.AudienceOverrides$Contact
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 7
            r10 = 0
            r5 = r13
            r5.<init>(r6, r7, r8, r9, r10)
            return r13
        L_0x0061:
            r14 = r12
        L_0x0062:
            kotlin.jvm.functions.Function1<? super java.lang.String, com.urbanairship.audience.AudienceOverrides$Contact> r0 = r14.f36595c
            if (r0 == 0) goto L_0x006d
            java.lang.Object r0 = r0.invoke(r13)
            com.urbanairship.audience.AudienceOverrides$Contact r0 = (com.urbanairship.audience.AudienceOverrides.Contact) r0
            goto L_0x006e
        L_0x006d:
            r0 = r4
        L_0x006e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.urbanairship.util.CachedList<com.urbanairship.audience.AudienceOverridesProvider$a<?>> r14 = r14.f36596d
            java.util.List r14 = r14.getValues()
            java.util.Iterator r14 = r14.iterator()
        L_0x0087:
            boolean r5 = r14.hasNext()
            if (r5 == 0) goto L_0x00d3
            java.lang.Object r5 = r14.next()
            com.urbanairship.audience.AudienceOverridesProvider$a r5 = (com.urbanairship.audience.AudienceOverridesProvider.a) r5
            com.urbanairship.audience.AudienceOverrides r6 = r5.b()
            boolean r6 = r6 instanceof com.urbanairship.audience.AudienceOverrides.Contact
            if (r6 == 0) goto L_0x0087
            java.lang.String r6 = r5.a()
            boolean r6 = kotlin.jvm.internal.Intrinsics.a(r6, r13)
            if (r6 == 0) goto L_0x0087
            com.urbanairship.audience.AudienceOverrides r6 = r5.b()
            com.urbanairship.audience.AudienceOverrides$Contact r6 = (com.urbanairship.audience.AudienceOverrides.Contact) r6
            java.util.List r6 = r6.getTags()
            if (r6 == 0) goto L_0x00b4
            boolean unused = kotlin.collections.w.z(r1, r6)
        L_0x00b4:
            com.urbanairship.audience.AudienceOverrides r6 = r5.b()
            com.urbanairship.audience.AudienceOverrides$Contact r6 = (com.urbanairship.audience.AudienceOverrides.Contact) r6
            java.util.List r6 = r6.getAttributes()
            if (r6 == 0) goto L_0x00c3
            boolean unused = kotlin.collections.w.z(r2, r6)
        L_0x00c3:
            com.urbanairship.audience.AudienceOverrides r5 = r5.b()
            com.urbanairship.audience.AudienceOverrides$Contact r5 = (com.urbanairship.audience.AudienceOverrides.Contact) r5
            java.util.List r5 = r5.getSubscriptions()
            if (r5 == 0) goto L_0x0087
            boolean unused = kotlin.collections.w.z(r3, r5)
            goto L_0x0087
        L_0x00d3:
            if (r0 == 0) goto L_0x00de
            java.util.List r13 = r0.getTags()
            if (r13 == 0) goto L_0x00de
            boolean unused = kotlin.collections.w.z(r1, r13)
        L_0x00de:
            if (r0 == 0) goto L_0x00e9
            java.util.List r13 = r0.getAttributes()
            if (r13 == 0) goto L_0x00e9
            boolean unused = kotlin.collections.w.z(r2, r13)
        L_0x00e9:
            if (r0 == 0) goto L_0x00f4
            java.util.List r13 = r0.getSubscriptions()
            if (r13 == 0) goto L_0x00f4
            boolean unused = kotlin.collections.w.z(r3, r13)
        L_0x00f4:
            boolean r13 = r1.isEmpty()
            if (r13 == 0) goto L_0x00fb
            r1 = r4
        L_0x00fb:
            boolean r13 = r2.isEmpty()
            if (r13 == 0) goto L_0x0102
            r2 = r4
        L_0x0102:
            boolean r13 = r3.isEmpty()
            if (r13 == 0) goto L_0x0109
            goto L_0x010a
        L_0x0109:
            r4 = r3
        L_0x010a:
            com.urbanairship.audience.AudienceOverrides$Contact r13 = new com.urbanairship.audience.AudienceOverrides$Contact
            r13.<init>(r1, r2, r4)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.audience.AudienceOverridesProvider.contactOverrides(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    @NotNull
    public final AudienceOverrides.Contact contactOverridesSync(@NotNull String str) {
        return (AudienceOverrides.Contact) j.b((CoroutineContext) null, new e(this, str, (kotlin.coroutines.d<? super e>) null), 1, (Object) null);
    }

    public final Function1<String, AudienceOverrides.Channel> getPendingChannelOverridesDelegate() {
        return this.f36594b;
    }

    public final Function1<String, AudienceOverrides.Contact> getPendingContactOverridesDelegate() {
        return this.f36595c;
    }

    public final Function1<kotlin.coroutines.d<? super String>, Object> getStableContactIdDelegate() {
        return this.f36593a;
    }

    public final void recordChannelUpdate(@NotNull String str, List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends SubscriptionListMutation> list3) {
        this.f36596d.append(new a(str, new AudienceOverrides.Channel(list, list2, list3)), EXPIRY_MS);
    }

    public final void recordContactUpdate(@NotNull String str, List<? extends TagGroupsMutation> list, List<? extends AttributeMutation> list2, List<? extends ScopedSubscriptionListMutation> list3) {
        this.f36596d.append(new a(str, new AudienceOverrides.Contact(list, list2, list3)), EXPIRY_MS);
    }

    public final void setPendingChannelOverridesDelegate(Function1<? super String, AudienceOverrides.Channel> function1) {
        this.f36594b = function1;
    }

    public final void setPendingContactOverridesDelegate(Function1<? super String, AudienceOverrides.Contact> function1) {
        this.f36595c = function1;
    }

    public final void setStableContactIdDelegate(Function1<? super kotlin.coroutines.d<? super String>, ? extends Object> function1) {
        this.f36593a = function1;
    }

    public final void setSyncStableContactIdDelegate(@NotNull Function0<String> function0) {
        this.f36593a = new f(function0, (kotlin.coroutines.d<? super f>) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AudienceOverridesProvider(Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }
}
