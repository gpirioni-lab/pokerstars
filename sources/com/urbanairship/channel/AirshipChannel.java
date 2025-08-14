package com.urbanairship.channel;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.util.Log;
import com.urbanairship.AirshipComponent;
import com.urbanairship.PendingResult;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.SimpleApplicationListener;
import com.urbanairship.base.Extender;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.http.AuthTokenProvider;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.json.JsonList;
import com.urbanairship.json.JsonValue;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.util.Clock;
import com.urbanairship.util.Network;
import com.urbanairship.util.UAStringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.t;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import on.g;
import on.l0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001By\b\u0000\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u00104\u001a\u000202\u0012\u0006\u00108\u001a\u000205\u0012\u0006\u0010<\u001a\u000209\u0012\u0006\u0010@\u001a\u00020=\u0012\u0006\u0010C\u001a\u00020A\u0012\u0006\u0010F\u001a\u00020D\u0012\b\b\u0002\u0010J\u001a\u00020G\u0012\b\b\u0002\u0010N\u001a\u00020K\u0012\b\b\u0002\u0010R\u001a\u00020O\u0012\n\b\u0002\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001BA\b\u0010\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u00104\u001a\u000202\u0012\u0006\u00108\u001a\u000205\u0012\u0006\u0010<\u001a\u000209\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0012J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0012J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0014J\u0016\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0017J\u0016\u0010\u000f\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\fH\u0017J\u0018\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0017J\b\u0010\u0014\u001a\u00020\u0002H\u0017J\u0010\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0017J\b\u0010\u0018\u001a\u00020\u0004H\u0016J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\b\u0010\"\u001a\u00020!H\u0016J\u0014\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#H\u0016J(\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0'H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b(\u0010)J\b\u0010,\u001a\u00020+H\u0016J\b\u0010-\u001a\u00020\u0004H\u0016J\u0010\u00100\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.H\u0017J\b\u00101\u001a\u00020\u0004H\u0017R\u0014\u00104\u001a\u0002028\u0012X\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u00108\u001a\u0002058\u0012X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010<\u001a\u0002098\u0012X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0012X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010C\u001a\u00020A8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010F\u001a\u00020D8\u0012X\u0004¢\u0006\u0006\n\u0004\b\b\u0010ER\u0014\u0010J\u001a\u00020G8\u0012X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0012X\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0012X\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00190S8\u0012X\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0012X\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0012X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001a\u0010d\u001a\u00020_8\u0016X\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\"\u0010k\u001a\u00020\u00158\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\be\u0010f\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020\u00158\u0012@\u0012X\u000e¢\u0006\u0006\n\u0004\bl\u0010fR*\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0n8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0014\u0010v\u001a\u00020\u00158RX\u0004¢\u0006\u0006\u001a\u0004\bL\u0010hR\u0014\u0010w\u001a\u00020\u00158VX\u0004¢\u0006\u0006\u001a\u0004\bw\u0010hR\u0016\u0010z\u001a\u0004\u0018\u00010%8VX\u0004¢\u0006\u0006\u001a\u0004\bx\u0010yR0\u0010{\u001a\b\u0012\u0004\u0012\u00020%0$2\f\u0010{\u001a\b\u0012\u0004\u0012\u00020%0$8V@VX\u000e¢\u0006\f\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0001"}, d2 = {"Lcom/urbanairship/channel/AirshipChannel;", "Lcom/urbanairship/AirshipComponent;", "", "conflictStrategy", "", "i", "Lcom/urbanairship/channel/ChannelRegistrationPayload$Builder;", "builder", "j", "Lcom/urbanairship/UAirship;", "airship", "e", "Lcom/urbanairship/base/Extender;", "extender", "addChannelRegistrationPayloadExtender", "removeChannelRegistrationPayloadExtender", "Lcom/urbanairship/job/JobInfo;", "jobInfo", "Lcom/urbanairship/job/JobResult;", "onPerformJob", "getComponentGroup", "", "isEnabled", "onComponentEnableChange", "onUrlConfigUpdated", "Lcom/urbanairship/channel/AirshipChannelListener;", "listener", "addChannelListener", "removeChannelListener", "Lcom/urbanairship/channel/TagEditor;", "editTags", "Lcom/urbanairship/channel/TagGroupsEditor;", "editTagGroups", "Lcom/urbanairship/channel/AttributeEditor;", "editAttributes", "Lcom/urbanairship/PendingResult;", "", "", "fetchSubscriptionListsPendingResult", "Lsk/t;", "fetchSubscriptionLists-IoAF18A", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "fetchSubscriptionLists", "Lcom/urbanairship/channel/SubscriptionListEditor;", "editSubscriptionLists", "enableChannelCreation", "Lcom/urbanairship/channel/LiveUpdateMutation;", "mutation", "trackLiveUpdateMutation", "updateRegistration", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "runtimeConfig", "Lcom/urbanairship/PrivacyManager;", "f", "Lcom/urbanairship/PrivacyManager;", "privacyManager", "Lcom/urbanairship/locale/LocaleManager;", "g", "Lcom/urbanairship/locale/LocaleManager;", "localeManager", "Lcom/urbanairship/channel/ChannelSubscriptions;", "h", "Lcom/urbanairship/channel/ChannelSubscriptions;", "channelSubscriptions", "Lcom/urbanairship/channel/ChannelBatchUpdateManager;", "Lcom/urbanairship/channel/ChannelBatchUpdateManager;", "channelManager", "Lcom/urbanairship/channel/ChannelRegistrar;", "Lcom/urbanairship/channel/ChannelRegistrar;", "channelRegistrar", "Lcom/urbanairship/app/ActivityMonitor;", "k", "Lcom/urbanairship/app/ActivityMonitor;", "activityMonitor", "Lcom/urbanairship/job/JobDispatcher;", "l", "Lcom/urbanairship/job/JobDispatcher;", "jobDispatcher", "Lcom/urbanairship/util/Clock;", "m", "Lcom/urbanairship/util/Clock;", "clock", "", "n", "Ljava/util/List;", "airshipChannelListeners", "Ljava/util/concurrent/locks/ReentrantLock;", "o", "Ljava/util/concurrent/locks/ReentrantLock;", "tagLock", "Lln/m0;", "p", "Lln/m0;", "scope", "Lcom/urbanairship/http/AuthTokenProvider;", "q", "Lcom/urbanairship/http/AuthTokenProvider;", "getAuthTokenProvider", "()Lcom/urbanairship/http/AuthTokenProvider;", "authTokenProvider", "r", "Z", "getChannelTagRegistrationEnabled", "()Z", "setChannelTagRegistrationEnabled", "(Z)V", "channelTagRegistrationEnabled", "s", "_isChannelCreationDelayEnabled", "Lon/l0;", "t", "Lon/l0;", "getChannelIdFlow", "()Lon/l0;", "setChannelIdFlow", "(Lon/l0;)V", "channelIdFlow", "isRegistrationAllowed", "isChannelCreationDelayEnabled", "getId", "()Ljava/lang/String;", "id", "tags", "getTags", "()Ljava/util/Set;", "setTags", "(Ljava/util/Set;)V", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "dataStore", "Lln/j0;", "updateDispatcher", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/channel/ChannelSubscriptions;Lcom/urbanairship/channel/ChannelBatchUpdateManager;Lcom/urbanairship/channel/ChannelRegistrar;Lcom/urbanairship/app/ActivityMonitor;Lcom/urbanairship/job/JobDispatcher;Lcom/urbanairship/util/Clock;Lln/j0;)V", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "audienceOverridesProvider", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class AirshipChannel extends AirshipComponent {
    @NotNull
    public static final String ACTION_CHANNEL_CREATED = "com.urbanairship.CHANNEL_CREATED";
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final AirshipRuntimeConfig f36727e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final PrivacyManager f36728f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final LocaleManager f36729g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final ChannelSubscriptions f36730h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final ChannelBatchUpdateManager f36731i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final ChannelRegistrar f36732j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final ActivityMonitor f36733k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final JobDispatcher f36734l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Clock f36735m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final List<AirshipChannelListener> f36736n;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final ReentrantLock f36737o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final m0 f36738p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final AuthTokenProvider f36739q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f36740r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f36741s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private l0<String> f36742t;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.AirshipChannel$6", f = "AirshipChannel.kt", l = {156}, m = "invokeSuspend")
    /* renamed from: com.urbanairship.channel.AirshipChannel$6  reason: invalid class name */
    static final class AnonymousClass6 extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f36761q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ AirshipChannel f36762r;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "channelId", "", "b", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.urbanairship.channel.AirshipChannel$6$a */
        static final class a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AirshipChannel f36765a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Context f36766b;

            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
            /* renamed from: com.urbanairship.channel.AirshipChannel$6$a$a  reason: collision with other inner class name */
            static final class C0649a extends t implements Function0<String> {

                /* renamed from: l  reason: collision with root package name */
                public static final C0649a f36767l = new C0649a();

                C0649a() {
                    super(0);
                }

                @NotNull
                public final String invoke() {
                    return "Failed to send channel create intent";
                }
            }

            a(AirshipChannel airshipChannel, Context context) {
                this.f36765a = airshipChannel;
                this.f36766b = context;
            }

            /* renamed from: b */
            public final Object emit(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                if (this.f36765a.f36727e.getConfigOptions().extendedBroadcastsEnabled) {
                    try {
                        this.f36766b.sendBroadcast(new Intent(AirshipChannel.ACTION_CHANNEL_CREATED).setPackage(UAirship.getPackageName()).addCategory(UAirship.getPackageName()).putExtra("channel_id", str));
                    } catch (Exception e10) {
                        UALog.e((Throwable) e10, (Function0<String>) C0649a.f36767l);
                    }
                }
                for (AirshipChannelListener onChannelCreated : this.f36765a.f36736n) {
                    onChannelCreated.onChannelCreated(str);
                }
                return Unit.f39065a;
            }
        }

        {
            this.f36762r = r1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new AnonymousClass6(this.f36762r, channelId$urbanairship_core_release2, context, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((AnonymousClass6) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f36761q;
            if (i10 == 0) {
                u.b(obj);
                AirshipChannel$6$invokeSuspend$$inlined$filter$1 airshipChannel$6$invokeSuspend$$inlined$filter$1 = new AirshipChannel$6$invokeSuspend$$inlined$filter$1(new AirshipChannel$6$invokeSuspend$$inlined$mapNotNull$1(this.f36762r.f36732j.getChannelIdFlow()), channelId$urbanairship_core_release2);
                a aVar = new a(this.f36762r, context);
                this.f36761q = 1;
                if (airshipChannel$6$invokeSuspend$$inlined$filter$1.collect(aVar, this) == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.f39065a;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/urbanairship/channel/AirshipChannel$Companion;", "", "()V", "ACTION_CHANNEL_CREATED", "", "ACTION_UPDATE_CHANNEL", "DEFAULT_TAG_GROUP", "TAGS_KEY", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class a extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        final /* synthetic */ AirshipChannel f36768l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(AirshipChannel airshipChannel) {
            super(0);
            this.f36768l = airshipChannel;
        }

        public final String invoke() {
            return this.f36768l.getId();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.AirshipChannel", f = "AirshipChannel.kt", l = {452, 453}, m = "fetchSubscriptionLists-IoAF18A$suspendImpl")
    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f36769q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f36770r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ AirshipChannel f36771s;

        /* renamed from: t  reason: collision with root package name */
        int f36772t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(AirshipChannel airshipChannel, kotlin.coroutines.d<? super b> dVar) {
            super(dVar);
            this.f36771s = airshipChannel;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f36770r = obj;
            this.f36772t |= Integer.MIN_VALUE;
            Object k10 = AirshipChannel.k(this.f36771s, this);
            return k10 == d.f() ? k10 : sk.t.a(k10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.AirshipChannel$fetchSubscriptionListsPendingResult$1", f = "AirshipChannel.kt", l = {426}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f36773q;

        /* renamed from: r  reason: collision with root package name */
        int f36774r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PendingResult<Set<String>> f36775s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ AirshipChannel f36776t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(PendingResult<Set<String>> pendingResult, AirshipChannel airshipChannel, kotlin.coroutines.d<? super c> dVar) {
            super(2, dVar);
            this.f36775s = pendingResult;
            this.f36776t = airshipChannel;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new c(this.f36775s, this.f36776t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            PendingResult<Set<String>> pendingResult;
            Object f10 = d.f();
            int i10 = this.f36774r;
            if (i10 == 0) {
                u.b(obj);
                PendingResult<Set<String>> pendingResult2 = this.f36775s;
                AirshipChannel airshipChannel = this.f36776t;
                this.f36773q = pendingResult2;
                this.f36774r = 1;
                Object r12 = airshipChannel.m70fetchSubscriptionListsIoAF18A(this);
                if (r12 == f10) {
                    return f10;
                }
                pendingResult = pendingResult2;
                obj2 = r12;
            } else if (i10 == 1) {
                pendingResult = (PendingResult) this.f36773q;
                u.b(obj);
                obj2 = ((sk.t) obj).j();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (sk.t.g(obj2)) {
                obj2 = null;
            }
            pendingResult.setResult(obj2);
            return Unit.f39065a;
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f36777l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Channel registration is currently disabled.";
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/job/JobResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.channel.AirshipChannel$onPerformJob$2", f = "AirshipChannel.kt", l = {227, 234}, m = "invokeSuspend")
    static final class e extends l implements Function2<m0, kotlin.coroutines.d<? super JobResult>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f36778q;

        /* renamed from: r  reason: collision with root package name */
        int f36779r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ AirshipChannel f36780s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(AirshipChannel airshipChannel, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f36780s = airshipChannel;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f36780s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super JobResult> dVar) {
            return ((e) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r4.f36779r
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                java.lang.Object r0 = r4.f36778q
                com.urbanairship.channel.RegistrationResult r0 = (com.urbanairship.channel.RegistrationResult) r0
                sk.u.b(r5)
                goto L_0x005f
            L_0x0016:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L_0x001e:
                sk.u.b(r5)
                goto L_0x0034
            L_0x0022:
                sk.u.b(r5)
                com.urbanairship.channel.AirshipChannel r5 = r4.f36780s
                com.urbanairship.channel.ChannelRegistrar r5 = r5.f36732j
                r4.f36779r = r3
                java.lang.Object r5 = r5.updateRegistration$urbanairship_core_release(r4)
                if (r5 != r0) goto L_0x0034
                return r0
            L_0x0034:
                com.urbanairship.channel.RegistrationResult r5 = (com.urbanairship.channel.RegistrationResult) r5
                com.urbanairship.channel.RegistrationResult r1 = com.urbanairship.channel.RegistrationResult.FAILED
                if (r5 != r1) goto L_0x003d
                com.urbanairship.job.JobResult r5 = com.urbanairship.job.JobResult.FAILURE
                return r5
            L_0x003d:
                com.urbanairship.channel.AirshipChannel r1 = r4.f36780s
                com.urbanairship.channel.ChannelRegistrar r1 = r1.f36732j
                java.lang.String r1 = r1.getChannelId$urbanairship_core_release()
                if (r1 != 0) goto L_0x004c
                com.urbanairship.job.JobResult r5 = com.urbanairship.job.JobResult.SUCCESS
                return r5
            L_0x004c:
                com.urbanairship.channel.AirshipChannel r3 = r4.f36780s
                com.urbanairship.channel.ChannelBatchUpdateManager r3 = r3.f36731i
                r4.f36778q = r5
                r4.f36779r = r2
                java.lang.Object r1 = r3.uploadPending$urbanairship_core_release(r1, r4)
                if (r1 != r0) goto L_0x005d
                return r0
            L_0x005d:
                r0 = r5
                r5 = r1
            L_0x005f:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto L_0x006a
                com.urbanairship.job.JobResult r5 = com.urbanairship.job.JobResult.FAILURE
                return r5
            L_0x006a:
                com.urbanairship.channel.RegistrationResult r5 = com.urbanairship.channel.RegistrationResult.NEEDS_UPDATE
                if (r0 == r5) goto L_0x007a
                com.urbanairship.channel.AirshipChannel r5 = r4.f36780s
                com.urbanairship.channel.ChannelBatchUpdateManager r5 = r5.f36731i
                boolean r5 = r5.getHasPending$urbanairship_core_release()
                if (r5 == 0) goto L_0x0080
            L_0x007a:
                com.urbanairship.channel.AirshipChannel r5 = r4.f36780s
                r0 = 0
                r5.i(r0)
            L_0x0080:
                com.urbanairship.job.JobResult r5 = com.urbanairship.job.JobResult.SUCCESS
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.AirshipChannel.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class f extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final f f36790l = new f();

        f() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "AirshipChannel - Unable to apply attribute edits when opted out of tags and attributes.";
        }
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AirshipChannel(android.content.Context r16, com.urbanairship.PreferenceDataStore r17, com.urbanairship.config.AirshipRuntimeConfig r18, com.urbanairship.PrivacyManager r19, com.urbanairship.locale.LocaleManager r20, com.urbanairship.channel.ChannelSubscriptions r21, com.urbanairship.channel.ChannelBatchUpdateManager r22, com.urbanairship.channel.ChannelRegistrar r23, com.urbanairship.app.ActivityMonitor r24, com.urbanairship.job.JobDispatcher r25, com.urbanairship.util.Clock r26, ln.j0 r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
        /*
            r15 = this;
            r0 = r28
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x000c
            com.urbanairship.app.GlobalActivityMonitor r1 = com.urbanairship.app.GlobalActivityMonitor.shared(r16)
            r11 = r1
            goto L_0x000e
        L_0x000c:
            r11 = r24
        L_0x000e:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0018
            com.urbanairship.job.JobDispatcher r1 = com.urbanairship.job.JobDispatcher.shared(r16)
            r12 = r1
            goto L_0x001a
        L_0x0018:
            r12 = r25
        L_0x001a:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0022
            com.urbanairship.util.Clock r1 = com.urbanairship.util.Clock.DEFAULT_CLOCK
            r13 = r1
            goto L_0x0024
        L_0x0022:
            r13 = r26
        L_0x0024:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0030
            com.urbanairship.AirshipDispatchers r0 = com.urbanairship.AirshipDispatchers.INSTANCE
            ln.j0 r0 = r0.getIO()
            r14 = r0
            goto L_0x0032
        L_0x0030:
            r14 = r27
        L_0x0032:
            r2 = r15
            r3 = r16
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r8 = r21
            r9 = r22
            r10 = r23
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.AirshipChannel.<init>(android.content.Context, com.urbanairship.PreferenceDataStore, com.urbanairship.config.AirshipRuntimeConfig, com.urbanairship.PrivacyManager, com.urbanairship.locale.LocaleManager, com.urbanairship.channel.ChannelSubscriptions, com.urbanairship.channel.ChannelBatchUpdateManager, com.urbanairship.channel.ChannelRegistrar, com.urbanairship.app.ActivityMonitor, com.urbanairship.job.JobDispatcher, com.urbanairship.util.Clock, ln.j0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-1  reason: not valid java name */
    public static final ChannelRegistrationPayload.Builder m67_init_$lambda1(AirshipChannel airshipChannel, ChannelRegistrationPayload.Builder builder) {
        return airshipChannel.j(builder);
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-3  reason: not valid java name */
    public static final void m68_init_$lambda3(AirshipChannel airshipChannel, PreferenceDataStore preferenceDataStore) {
        if (!airshipChannel.f36728f.isEnabled(32)) {
            ReentrantLock reentrantLock = airshipChannel.f36737o;
            reentrantLock.lock();
            try {
                preferenceDataStore.remove("com.urbanairship.push.TAGS");
                Unit unit = Unit.f39065a;
                reentrantLock.unlock();
                airshipChannel.f36731i.clearPending$urbanairship_core_release();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }
        airshipChannel.updateRegistration();
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-4  reason: not valid java name */
    public static final void m69_init_$lambda4(AirshipChannel airshipChannel, Locale locale) {
        airshipChannel.updateRegistration();
    }

    /* access modifiers changed from: private */
    public void i(int i10) {
        if (l() && this.f36727e.getUrlConfig().isDeviceUrlAvailable()) {
            this.f36734l.dispatch(JobInfo.newBuilder().setAction("ACTION_UPDATE_CHANNEL").setNetworkAccessRequired(true).setAirshipComponent(AirshipChannel.class).setConflictStrategy(i10).build());
        }
    }

    private ChannelRegistrationPayload.Builder j(ChannelRegistrationPayload.Builder builder) {
        Set<String> set;
        String str;
        boolean channelTagRegistrationEnabled = getChannelTagRegistrationEnabled();
        if (channelTagRegistrationEnabled) {
            set = getTags();
        } else {
            set = null;
        }
        builder.setTags(channelTagRegistrationEnabled, set).setIsActive(this.f36733k.isAppForegrounded());
        int platform = this.f36727e.getPlatform();
        if (platform == 1) {
            builder.setDeviceType("amazon");
        } else if (platform == 2) {
            builder.setDeviceType("android");
        } else {
            throw new IllegalStateException("Unable to get platform");
        }
        if (this.f36728f.isEnabled(16)) {
            PackageInfo packageInfo = UAirship.getPackageInfo();
            if (!(packageInfo == null || (str = packageInfo.versionName) == null)) {
                builder.setAppVersion(str);
            }
            builder.setCarrier(Network.getCarrier());
            builder.setDeviceModel(Build.MODEL);
            builder.setApiVersion(Integer.valueOf(Build.VERSION.SDK_INT));
        }
        if (this.f36728f.isAnyFeatureEnabled()) {
            builder.setTimezone(TimeZone.getDefault().getID());
            Locale locale = this.f36729g.getLocale();
            if (!UAStringUtil.isEmpty(locale.getCountry())) {
                builder.setCountry(locale.getCountry());
            }
            if (!UAStringUtil.isEmpty(locale.getLanguage())) {
                builder.setLanguage(locale.getLanguage());
            }
            builder.setSdkVersion(UAirship.getVersion());
        }
        return builder;
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object k(com.urbanairship.channel.AirshipChannel r7, kotlin.coroutines.d r8) {
        /*
            boolean r0 = r8 instanceof com.urbanairship.channel.AirshipChannel.b
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.urbanairship.channel.AirshipChannel$b r0 = (com.urbanairship.channel.AirshipChannel.b) r0
            int r1 = r0.f36772t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f36772t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.channel.AirshipChannel$b r0 = new com.urbanairship.channel.AirshipChannel$b
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f36770r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f36772t
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x0042
            if (r2 == r4) goto L_0x003a
            if (r2 != r3) goto L_0x0032
            sk.u.b(r8)
            sk.t r8 = (sk.t) r8
            java.lang.Object r7 = r8.j()
            goto L_0x00a2
        L_0x0032:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003a:
            java.lang.Object r7 = r0.f36769q
            com.urbanairship.channel.AirshipChannel r7 = (com.urbanairship.channel.AirshipChannel) r7
            sk.u.b(r8)
            goto L_0x0092
        L_0x0042:
            sk.u.b(r8)
            com.urbanairship.PrivacyManager r8 = r7.f36728f
            int[] r2 = new int[r4]
            r5 = 0
            r6 = 32
            r2[r5] = r6
            boolean r8 = r8.isEnabled(r2)
            if (r8 != 0) goto L_0x0066
            sk.t$a r7 = sk.t.f39789b
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Unable to fetch subscriptions when FEATURE_TAGS_AND_ATTRIBUTES are disabled"
            r7.<init>(r8)
            java.lang.Object r7 = sk.u.a(r7)
            java.lang.Object r7 = sk.t.b(r7)
            return r7
        L_0x0066:
            boolean r8 = r7.l()
            if (r8 != 0) goto L_0x007e
            sk.t$a r7 = sk.t.f39789b
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "Unable to fetch subscriptions when channel registration is disabled"
            r7.<init>(r8)
            java.lang.Object r7 = sk.u.a(r7)
            java.lang.Object r7 = sk.t.b(r7)
            return r7
        L_0x007e:
            on.l0 r8 = r7.getChannelIdFlow()
            com.urbanairship.channel.AirshipChannel$fetchSubscriptionLists-IoAF18A$suspendImpl$$inlined$mapNotNull$1 r2 = new com.urbanairship.channel.AirshipChannel$fetchSubscriptionLists-IoAF18A$suspendImpl$$inlined$mapNotNull$1
            r2.<init>(r8)
            r0.f36769q = r7
            r0.f36772t = r4
            java.lang.Object r8 = on.h.x(r2, r0)
            if (r8 != r1) goto L_0x0092
            return r1
        L_0x0092:
            java.lang.String r8 = (java.lang.String) r8
            com.urbanairship.channel.ChannelSubscriptions r7 = r7.f36730h
            r2 = 0
            r0.f36769q = r2
            r0.f36772t = r3
            java.lang.Object r7 = r7.m73fetchSubscriptionListsgIAlus(r8, r0)
            if (r7 != r1) goto L_0x00a2
            return r1
        L_0x00a2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.AirshipChannel.k(com.urbanairship.channel.AirshipChannel, kotlin.coroutines.d):java.lang.Object");
    }

    private boolean l() {
        if (!isComponentEnabled()) {
            return false;
        }
        if (getId() != null) {
            return true;
        }
        if (isChannelCreationDelayEnabled() || !this.f36728f.isAnyFeatureEnabled()) {
            return false;
        }
        return true;
    }

    public void addChannelListener(@NotNull AirshipChannelListener airshipChannelListener) {
        this.f36736n.add(airshipChannelListener);
    }

    public void addChannelRegistrationPayloadExtender(@NotNull Extender<ChannelRegistrationPayload.Builder> extender) {
        this.f36732j.addChannelRegistrationPayloadExtender$urbanairship_core_release(extender);
    }

    /* access modifiers changed from: protected */
    public void e(@NotNull UAirship uAirship) {
        super.e(uAirship);
        updateRegistration();
    }

    @NotNull
    public AttributeEditor editAttributes() {
        return new AirshipChannel$editAttributes$1(this, this.f36735m);
    }

    @NotNull
    public SubscriptionListEditor editSubscriptionLists() {
        return new AirshipChannel$editSubscriptionLists$1(this, this.f36735m);
    }

    @NotNull
    public TagGroupsEditor editTagGroups() {
        return new AirshipChannel$editTagGroups$1(this);
    }

    @NotNull
    public TagEditor editTags() {
        return new AirshipChannel$editTags$1(this);
    }

    public void enableChannelCreation() {
        if (isChannelCreationDelayEnabled()) {
            this.f36741s = false;
            updateRegistration();
        }
    }

    /* renamed from: fetchSubscriptionLists-IoAF18A  reason: not valid java name */
    public /* synthetic */ Object m70fetchSubscriptionListsIoAF18A(kotlin.coroutines.d dVar) {
        return k(this, dVar);
    }

    @NotNull
    public PendingResult<Set<String>> fetchSubscriptionListsPendingResult() {
        PendingResult<Set<String>> pendingResult = new PendingResult<>();
        y1 unused = k.d(this.f36738p, (CoroutineContext) null, (o0) null, new c(pendingResult, this, (kotlin.coroutines.d<? super c>) null), 3, (Object) null);
        return pendingResult;
    }

    @NotNull
    public AuthTokenProvider getAuthTokenProvider() {
        return this.f36739q;
    }

    @NotNull
    public l0<String> getChannelIdFlow() {
        return this.f36742t;
    }

    public boolean getChannelTagRegistrationEnabled() {
        return this.f36740r;
    }

    public int getComponentGroup() {
        return 7;
    }

    public String getId() {
        return this.f36732j.getChannelId$urbanairship_core_release();
    }

    @NotNull
    public Set<String> getTags() {
        ReentrantLock reentrantLock = this.f36737o;
        reentrantLock.lock();
        try {
            if (!this.f36728f.isEnabled(32)) {
                return t0.e();
            }
            JsonList<JsonValue> optList = c().getJsonValue("com.urbanairship.push.TAGS").optList();
            ArrayList arrayList = new ArrayList();
            for (JsonValue string : optList) {
                String string2 = string.getString();
                if (string2 != null) {
                    arrayList.add(string2);
                }
            }
            Set X0 = z.X0(arrayList);
            Set<String> b10 = d.b(X0);
            if (X0.size() != b10.size()) {
                setTags(b10);
            }
            reentrantLock.unlock();
            return b10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean isChannelCreationDelayEnabled() {
        return this.f36741s;
    }

    public void onComponentEnableChange(boolean z10) {
    }

    @NotNull
    public JobResult onPerformJob(@NotNull UAirship uAirship, @NotNull JobInfo jobInfo) {
        if (l()) {
            return (JobResult) j.b((CoroutineContext) null, new e(this, (kotlin.coroutines.d<? super e>) null), 1, (Object) null);
        }
        UALog.d$default((Throwable) null, d.f36777l, 1, (Object) null);
        return JobResult.SUCCESS;
    }

    public void onUrlConfigUpdated() {
        updateRegistration();
    }

    public void removeChannelListener(@NotNull AirshipChannelListener airshipChannelListener) {
        this.f36736n.remove(airshipChannelListener);
    }

    public void removeChannelRegistrationPayloadExtender(@NotNull Extender<ChannelRegistrationPayload.Builder> extender) {
        this.f36732j.removeChannelRegistrationPayloadExtender$urbanairship_core_release(extender);
    }

    public void setChannelIdFlow(@NotNull l0<String> l0Var) {
        this.f36742t = l0Var;
    }

    public void setChannelTagRegistrationEnabled(boolean z10) {
        this.f36740r = z10;
    }

    public void setTags(@NotNull Set<String> set) {
        ReentrantLock reentrantLock = this.f36737o;
        reentrantLock.lock();
        try {
            if (!this.f36728f.isEnabled(32)) {
                UALog.w$default((Throwable) null, f.f36790l, 1, (Object) null);
                return;
            }
            c().put("com.urbanairship.push.TAGS", JsonValue.wrapOpt(d.b(set)));
            Unit unit = Unit.f39065a;
            reentrantLock.unlock();
            updateRegistration();
        } finally {
            reentrantLock.unlock();
        }
    }

    public void trackLiveUpdateMutation(@NotNull LiveUpdateMutation liveUpdateMutation) {
        ChannelBatchUpdateManager.addUpdate$urbanairship_core_release$default(this.f36731i, (List) null, (List) null, (List) null, q.e(liveUpdateMutation), 7, (Object) null);
        updateRegistration();
    }

    public void updateRegistration() {
        i(2);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AirshipChannel(@NotNull final Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull PrivacyManager privacyManager, @NotNull LocaleManager localeManager, @NotNull ChannelSubscriptions channelSubscriptions, @NotNull ChannelBatchUpdateManager channelBatchUpdateManager, @NotNull ChannelRegistrar channelRegistrar, @NotNull ActivityMonitor activityMonitor, @NotNull JobDispatcher jobDispatcher, @NotNull Clock clock, @NotNull j0 j0Var) {
        super(context, preferenceDataStore);
        AirshipRuntimeConfig airshipRuntimeConfig2 = airshipRuntimeConfig;
        PrivacyManager privacyManager2 = privacyManager;
        LocaleManager localeManager2 = localeManager;
        ChannelRegistrar channelRegistrar2 = channelRegistrar;
        ActivityMonitor activityMonitor2 = activityMonitor;
        this.f36727e = airshipRuntimeConfig2;
        this.f36728f = privacyManager2;
        this.f36729g = localeManager2;
        this.f36730h = channelSubscriptions;
        this.f36731i = channelBatchUpdateManager;
        this.f36732j = channelRegistrar2;
        this.f36733k = activityMonitor2;
        this.f36734l = jobDispatcher;
        this.f36735m = clock;
        this.f36736n = new CopyOnWriteArrayList();
        this.f36737o = new ReentrantLock();
        boolean z10 = true;
        m0 a10 = n0.a(j0Var.plus(v2.b((y1) null, 1, (Object) null)));
        this.f36738p = a10;
        this.f36739q = new ChannelAuthTokenProvider(airshipRuntimeConfig2, new a(this));
        this.f36740r = true;
        this.f36742t = channelRegistrar.getChannelIdFlow();
        String channelId$urbanairship_core_release = channelRegistrar.getChannelId$urbanairship_core_release();
        if (channelId$urbanairship_core_release != null && UALog.getLogLevel() < 7) {
            if (channelId$urbanairship_core_release.length() > 0) {
                Log.d(UAirship.getAppName() + " Channel ID", channelId$urbanairship_core_release);
            }
        }
        channelRegistrar2.addChannelRegistrationPayloadExtender$urbanairship_core_release(new pi.a(this));
        this.f36741s = (channelRegistrar.getChannelId$urbanairship_core_release() != null || !airshipRuntimeConfig.getConfigOptions().channelCreationDelayEnabled) ? false : z10;
        PreferenceDataStore preferenceDataStore2 = preferenceDataStore;
        privacyManager2.addListener(new pi.b(this, preferenceDataStore));
        activityMonitor2.addApplicationListener(new SimpleApplicationListener(this) {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AirshipChannel f36760a;

            {
                this.f36760a = r1;
            }

            public void onForeground(long j10) {
                this.f36760a.updateRegistration();
            }
        });
        localeManager2.addListener(new pi.c(this));
        final String channelId$urbanairship_core_release2 = channelRegistrar.getChannelId$urbanairship_core_release();
        Context context2 = context;
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new AnonymousClass6(this, (kotlin.coroutines.d<? super AnonymousClass6>) null), 3, (Object) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AirshipChannel(@org.jetbrains.annotations.NotNull android.content.Context r16, @org.jetbrains.annotations.NotNull com.urbanairship.PreferenceDataStore r17, @org.jetbrains.annotations.NotNull com.urbanairship.config.AirshipRuntimeConfig r18, @org.jetbrains.annotations.NotNull com.urbanairship.PrivacyManager r19, @org.jetbrains.annotations.NotNull com.urbanairship.locale.LocaleManager r20, @org.jetbrains.annotations.NotNull com.urbanairship.audience.AudienceOverridesProvider r21) {
        /*
            r15 = this;
            r2 = r17
            r3 = r18
            r0 = r21
            com.urbanairship.channel.ChannelSubscriptions r6 = new com.urbanairship.channel.ChannelSubscriptions
            r6.<init>(r3, r0)
            com.urbanairship.channel.ChannelBatchUpdateManager r7 = new com.urbanairship.channel.ChannelBatchUpdateManager
            r7.<init>((com.urbanairship.PreferenceDataStore) r2, (com.urbanairship.config.AirshipRuntimeConfig) r3, (com.urbanairship.audience.AudienceOverridesProvider) r0)
            com.urbanairship.channel.ChannelRegistrar r8 = new com.urbanairship.channel.ChannelRegistrar
            r1 = r16
            r8.<init>(r1, r2, r3)
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 3840(0xf00, float:5.381E-42)
            r14 = 0
            r0 = r15
            r4 = r19
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.channel.AirshipChannel.<init>(android.content.Context, com.urbanairship.PreferenceDataStore, com.urbanairship.config.AirshipRuntimeConfig, com.urbanairship.PrivacyManager, com.urbanairship.locale.LocaleManager, com.urbanairship.audience.AudienceOverridesProvider):void");
    }
}
