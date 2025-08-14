package com.urbanairship.contacts;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PendingResult;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.UALog;
import com.urbanairship.UAirship;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.GlobalActivityMonitor;
import com.urbanairship.app.SimpleApplicationListener;
import com.urbanairship.audience.AudienceOverridesProvider;
import com.urbanairship.channel.AirshipChannel;
import com.urbanairship.channel.AttributeEditor;
import com.urbanairship.channel.AttributeMutation;
import com.urbanairship.channel.ChannelRegistrationPayload;
import com.urbanairship.channel.TagGroupsEditor;
import com.urbanairship.channel.TagGroupsMutation;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.contacts.ContactOperation;
import com.urbanairship.http.AuthTokenProvider;
import com.urbanairship.http.RequestException;
import com.urbanairship.http.RequestResult;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.util.CachedValue;
import com.urbanairship.util.Clock;
import com.urbanairship.util.SerialQueue;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.t;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import on.l0;
import org.jetbrains.annotations.NotNull;
import sk.t;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000¨\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 \u00012\u00020\u0001:\u0004\u0001\u0001Ba\b\u0000\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010:\u001a\u000207\u0012\u0006\u0010>\u001a\u00020;\u0012\u0006\u0010B\u001a\u00020?\u0012\u0006\u0010F\u001a\u00020C\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010I\u001a\u00020G\u0012\u0006\u0010L\u001a\u00020J\u0012\u0006\u0010P\u001a\u00020M\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001BI\b\u0017\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010:\u001a\u000207\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010>\u001a\u00020;\u0012\u0006\u0010B\u001a\u00020?\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010F\u001a\u00020C¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0012J\b\u0010\u0004\u001a\u00020\u0002H\u0012J<\u0010\u000b\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u00072\u0006\u0010\u0006\u001a\u00020\u0005H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\u00020\u0005H@ø\u0001\u0002¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0011\u001a\u00020\u0010H\u0017J\u0010\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0014J\u0012\u0010\u0016\u001a\u00020\u00022\b\b\u0001\u0010\u0015\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0002H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u0018\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u001fH\u0016J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020!H\u0016J\u0018\u0010&\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u00052\u0006\u0010%\u001a\u00020$H\u0016J\b\u0010(\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020)H\u0016J\u0018\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+2\u0006\u0010.\u001a\u00020-H\u0017J4\u00102\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b0\u0007H@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002ø\u0001\u0002¢\u0006\u0004\b1\u0010\u000eJ\"\u00104\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b03H\u0016J\"\u00105\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0018\u00010\b03H\u0017J\u0013\u00106\u001a\u00020\u0005H@ø\u0001\u0002¢\u0006\u0004\b6\u0010\u000eR\u0014\u0010:\u001a\u0002078\u0012X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0012X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0012X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0012X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020G8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010HR\u0014\u0010L\u001a\u00020J8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010KR\u0014\u0010P\u001a\u00020M8\u0012X\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010V\u001a\u00020Q8\u0016X\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020X0W8\u0012X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010^\u001a\u00020\\8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010]R\u0014\u0010b\u001a\u00020_8\u0012X\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050c8\u0016X\u0004¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\"\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010j0i8\u0010X\u0004¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR$\u0010w\u001a\u0004\u0018\u00010p8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010|\u001a\u00020x2\u0006\u0010y\u001a\u00020x8R@RX\u000e¢\u0006\f\u001a\u0004\bR\u0010z\"\u0004\b`\u0010{R\u0016\u0010\u001a\u0004\u0018\u00010\u00058VX\u0004¢\u0006\u0006\u001a\u0004\b}\u0010~R\u0019\u0010\u0001\u001a\u0004\u0018\u00010j8PX\u0004¢\u0006\b\u001a\u0006\b\u0001\u0010\u0001\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0001"}, d2 = {"Lcom/urbanairship/contacts/Contact;", "Lcom/urbanairship/AirshipComponent;", "", "i", "n", "", "contactId", "Lsk/t;", "", "", "Lcom/urbanairship/contacts/Scope;", "j", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "stableContactId$urbanairship_core_release", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "stableContactId", "", "getComponentGroup", "", "isEnabled", "onComponentEnableChange", "externalId", "identify", "reset", "Lcom/urbanairship/channel/TagGroupsEditor;", "editTagGroups", "address", "Lcom/urbanairship/contacts/EmailRegistrationOptions;", "options", "registerEmail", "msisdn", "Lcom/urbanairship/contacts/SmsRegistrationOptions;", "registerSms", "Lcom/urbanairship/contacts/OpenChannelRegistrationOptions;", "registerOpenChannel", "channelId", "Lcom/urbanairship/contacts/ChannelType;", "channelType", "associateChannel", "Lcom/urbanairship/channel/AttributeEditor;", "editAttributes", "Lcom/urbanairship/contacts/ScopedSubscriptionListEditor;", "editSubscriptionLists", "Lcom/urbanairship/UAirship;", "airship", "Lcom/urbanairship/job/JobInfo;", "jobInfo", "Lcom/urbanairship/job/JobResult;", "onPerformJob", "fetchSubscriptionLists-IoAF18A", "fetchSubscriptionLists", "Lcom/urbanairship/PendingResult;", "fetchSubscriptionListsPendingResult", "getSubscriptionLists", "getStableContactId", "Lcom/urbanairship/PreferenceDataStore;", "e", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/PrivacyManager;", "f", "Lcom/urbanairship/PrivacyManager;", "privacyManager", "Lcom/urbanairship/channel/AirshipChannel;", "g", "Lcom/urbanairship/channel/AirshipChannel;", "airshipChannel", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "h", "Lcom/urbanairship/audience/AudienceOverridesProvider;", "audienceOverridesProvider", "Lcom/urbanairship/util/Clock;", "Lcom/urbanairship/util/Clock;", "clock", "Lcom/urbanairship/contacts/SubscriptionListApiClient;", "Lcom/urbanairship/contacts/SubscriptionListApiClient;", "subscriptionListApiClient", "Lcom/urbanairship/contacts/ContactManager;", "k", "Lcom/urbanairship/contacts/ContactManager;", "contactManager", "Lcom/urbanairship/http/AuthTokenProvider;", "l", "Lcom/urbanairship/http/AuthTokenProvider;", "getAuthTokenProvider", "()Lcom/urbanairship/http/AuthTokenProvider;", "authTokenProvider", "Lcom/urbanairship/util/CachedValue;", "Lcom/urbanairship/contacts/Contact$b;", "m", "Lcom/urbanairship/util/CachedValue;", "subscriptionListCache", "Lln/m0;", "Lln/m0;", "scope", "Lcom/urbanairship/util/SerialQueue;", "o", "Lcom/urbanairship/util/SerialQueue;", "subscriptionFetchQueue", "Lon/l0;", "p", "Lon/l0;", "getNamedUserIdFlow", "()Lon/l0;", "namedUserIdFlow", "Lon/f;", "Lcom/urbanairship/contacts/ContactIdUpdate;", "q", "Lon/f;", "getContactIdUpdateFlow$urbanairship_core_release", "()Lon/f;", "contactIdUpdateFlow", "Lcom/urbanairship/contacts/ContactConflictListener;", "r", "Lcom/urbanairship/contacts/ContactConflictListener;", "getContactConflictListener", "()Lcom/urbanairship/contacts/ContactConflictListener;", "setContactConflictListener", "(Lcom/urbanairship/contacts/ContactConflictListener;)V", "contactConflictListener", "", "newValue", "()J", "(J)V", "lastResolvedDate", "getNamedUserId", "()Ljava/lang/String;", "namedUserId", "getCurrentContactIdUpdate$urbanairship_core_release", "()Lcom/urbanairship/contacts/ContactIdUpdate;", "currentContactIdUpdate", "Landroid/content/Context;", "context", "Lcom/urbanairship/app/ActivityMonitor;", "activityMonitor", "Lln/j0;", "subscriptionListDispatcher", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/channel/AirshipChannel;Lcom/urbanairship/audience/AudienceOverridesProvider;Lcom/urbanairship/app/ActivityMonitor;Lcom/urbanairship/util/Clock;Lcom/urbanairship/contacts/SubscriptionListApiClient;Lcom/urbanairship/contacts/ContactManager;Lln/j0;)V", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "Lcom/urbanairship/locale/LocaleManager;", "localeManager", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/channel/AirshipChannel;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/audience/AudienceOverridesProvider;)V", "Companion", "b", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class Contact extends AirshipComponent {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f36981s = "com.urbanairship.nameduser.NAMED_USER_ID_KEY";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f36982t = "com.urbanairship.nameduser.ATTRIBUTE_MUTATION_STORE_KEY";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f36983u = "com.urbanairship.nameduser.PENDING_TAG_GROUP_MUTATIONS_KEY";
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f36984v = "ACTION_UPDATE_CONTACT";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final PreferenceDataStore f36985e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final PrivacyManager f36986f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final AirshipChannel f36987g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final AudienceOverridesProvider f36988h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final Clock f36989i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final SubscriptionListApiClient f36990j;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final ContactManager f36991k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final AuthTokenProvider f36992l;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public final CachedValue<b> f36993m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final m0 f36994n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final SerialQueue f36995o;

    /* renamed from: p  reason: collision with root package name */
    private final /* synthetic */ l0<String> f36996p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final on.f<ContactIdUpdate> f36997q;

    /* renamed from: r  reason: collision with root package name */
    private ContactConflictListener f36998r;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$4", f = "Contact.kt", l = {170}, m = "invokeSuspend")
    /* renamed from: com.urbanairship.contacts.Contact$4  reason: invalid class name */
    static final class AnonymousClass4 extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37005q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Contact f37006r;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "b", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.urbanairship.contacts.Contact$4$a */
        static final class a<T> implements on.g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Contact f37007a;

            a(Contact contact) {
                this.f37007a = contact;
            }

            /* renamed from: b */
            public final Object emit(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                this.f37007a.f36987g.updateRegistration();
                return Unit.f39065a;
            }
        }

        {
            this.f37006r = r1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new AnonymousClass4(this.f37006r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((AnonymousClass4) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37005q;
            if (i10 == 0) {
                u.b(obj);
                on.f q10 = on.h.q(new Contact$4$invokeSuspend$$inlined$mapNotNull$1(on.h.r(this.f37006r.f36991k.getContactIdUpdates(), 1)));
                a aVar = new a(this.f37006r);
                this.f37005q = 1;
                if (q10.collect(aVar, this) == f10) {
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

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0000XD¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u00020\u00048\u0000XD¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u00020\u00048\u0000XD¢\u0006\u000e\n\u0000\u0012\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0007R\u001c\u0010\u0011\u001a\u00020\u00048\u0000XD¢\u0006\u000e\n\u0000\u0012\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0007R\u000e\u0010\u0014\u001a\u00020\tXT¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/urbanairship/contacts/Contact$Companion;", "", "()V", "ACTION_UPDATE_CONTACT", "", "getACTION_UPDATE_CONTACT$urbanairship_core_release$annotations", "getACTION_UPDATE_CONTACT$urbanairship_core_release", "()Ljava/lang/String;", "FOREGROUND_RESOLVE_INTERVAL", "", "LAST_RESOLVED_DATE_KEY", "LEGACY_ATTRIBUTE_MUTATION_STORE_KEY", "getLEGACY_ATTRIBUTE_MUTATION_STORE_KEY$urbanairship_core_release$annotations", "getLEGACY_ATTRIBUTE_MUTATION_STORE_KEY$urbanairship_core_release", "LEGACY_NAMED_USER_ID_KEY", "getLEGACY_NAMED_USER_ID_KEY$urbanairship_core_release$annotations", "getLEGACY_NAMED_USER_ID_KEY$urbanairship_core_release", "LEGACY_TAG_GROUP_MUTATIONS_KEY", "getLEGACY_TAG_GROUP_MUTATIONS_KEY$urbanairship_core_release$annotations", "getLEGACY_TAG_GROUP_MUTATIONS_KEY$urbanairship_core_release", "SUBSCRIPTION_CACHE_LIFETIME_MS", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTION_UPDATE_CONTACT$urbanairship_core_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getLEGACY_ATTRIBUTE_MUTATION_STORE_KEY$urbanairship_core_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getLEGACY_NAMED_USER_ID_KEY$urbanairship_core_release$annotations() {
        }

        @VisibleForTesting
        public static /* synthetic */ void getLEGACY_TAG_GROUP_MUTATIONS_KEY$urbanairship_core_release$annotations() {
        }

        @NotNull
        public final String getACTION_UPDATE_CONTACT$urbanairship_core_release() {
            return Contact.f36984v;
        }

        @NotNull
        public final String getLEGACY_ATTRIBUTE_MUTATION_STORE_KEY$urbanairship_core_release() {
            return Contact.f36982t;
        }

        @NotNull
        public final String getLEGACY_NAMED_USER_ID_KEY$urbanairship_core_release() {
            return Contact.f36981s;
        }

        @NotNull
        public final String getLEGACY_TAG_GROUP_MUTATIONS_KEY$urbanairship_core_release() {
            return Contact.f36983u;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$2", f = "Contact.kt", l = {154}, m = "invokeSuspend")
    static final class a extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37008q;

        /* renamed from: r  reason: collision with root package name */
        int f37009r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ Contact f37010s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(Contact contact, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f37010s = contact;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f37010s, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r6.f37009r
                r2 = 1
                if (r1 == 0) goto L_0x001e
                if (r1 != r2) goto L_0x0016
                java.lang.Object r1 = r6.f37008q
                nn.f r1 = (nn.f) r1
                sk.u.b(r7)
                r3 = r1
                r1 = r0
                r0 = r6
                goto L_0x0041
            L_0x0016:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L_0x001e:
                sk.u.b(r7)
                com.urbanairship.contacts.Contact r7 = r6.f37010s
                com.urbanairship.contacts.ContactManager r7 = r7.f36991k
                nn.d r7 = r7.getConflictEvents()
                nn.f r7 = r7.iterator()
                r1 = r7
                r7 = r6
            L_0x0031:
                r7.f37008q = r1
                r7.f37009r = r2
                java.lang.Object r3 = r1.a(r7)
                if (r3 != r0) goto L_0x003c
                return r0
            L_0x003c:
                r5 = r0
                r0 = r7
                r7 = r3
                r3 = r1
                r1 = r5
            L_0x0041:
                java.lang.Boolean r7 = (java.lang.Boolean) r7
                boolean r7 = r7.booleanValue()
                if (r7 == 0) goto L_0x005e
                java.lang.Object r7 = r3.next()
                com.urbanairship.contacts.ConflictEvent r7 = (com.urbanairship.contacts.ConflictEvent) r7
                com.urbanairship.contacts.Contact r4 = r0.f37010s
                com.urbanairship.contacts.ContactConflictListener r4 = r4.getContactConflictListener()
                if (r4 == 0) goto L_0x005a
                r4.onConflict(r7)
            L_0x005a:
                r7 = r0
                r0 = r1
                r1 = r3
                goto L_0x0031
            L_0x005e:
                kotlin.Unit r7 = kotlin.Unit.f39065a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.Contact.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR)\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/urbanairship/contacts/Contact$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "contactId", "", "", "Lcom/urbanairship/contacts/Scope;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "subscriptions", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String f37011a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, Set<Scope>> f37012b;

        public b(@NotNull String str, @NotNull Map<String, ? extends Set<? extends Scope>> map) {
            this.f37011a = str;
            this.f37012b = map;
        }

        @NotNull
        public final String a() {
            return this.f37011a;
        }

        @NotNull
        public final Map<String, Set<Scope>> b() {
            return this.f37012b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.a(this.f37011a, bVar.f37011a) && Intrinsics.a(this.f37012b, bVar.f37012b);
        }

        public int hashCode() {
            return (this.f37011a.hashCode() * 31) + this.f37012b.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subscriptions(contactId=" + this.f37011a + ", subscriptions=" + this.f37012b + ')';
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class c extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final c f37013l = new c();

        c() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Ignoring associate channel request while contacts are disabled.";
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact", f = "Contact.kt", l = {478}, m = "fetchContactSubscriptionList-gIAlu-s")
    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f37014q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Contact f37015r;

        /* renamed from: s  reason: collision with root package name */
        int f37016s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(Contact contact, kotlin.coroutines.d<? super d> dVar) {
            super(dVar);
            this.f37015r = contact;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37014q = obj;
            this.f37016s |= Integer.MIN_VALUE;
            Object r22 = this.f37015r.j((String) null, this);
            return r22 == d.f() ? r22 : sk.t.a(r22);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\u0010\u0005\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00010\u0000H@"}, d2 = {"Lsk/t;", "", "", "", "Lcom/urbanairship/contacts/Scope;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$fetchContactSubscriptionList$2", f = "Contact.kt", l = {484}, m = "invokeSuspend")
    static final class e extends kotlin.coroutines.jvm.internal.l implements Function1<kotlin.coroutines.d<? super sk.t<? extends Map<String, ? extends Set<? extends Scope>>>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37017q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Contact f37018r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ String f37019s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(Contact contact, String str, kotlin.coroutines.d<? super e> dVar) {
            super(1, dVar);
            this.f37018r = contact;
            this.f37019s = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(@NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f37018r, this.f37019s, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37017q;
            if (i10 == 0) {
                u.b(obj);
                b bVar = (b) this.f37018r.f36993m.get();
                if (bVar == null || !Intrinsics.a(bVar.a(), this.f37019s)) {
                    SubscriptionListApiClient access$getSubscriptionListApiClient$p = this.f37018r.f36990j;
                    String str = this.f37019s;
                    this.f37017q = 1;
                    obj = access$getSubscriptionListApiClient$p.getSubscriptionLists(str, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else {
                    t.a aVar = sk.t.f39789b;
                    return sk.t.a(sk.t.b(bVar.b()));
                }
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RequestResult requestResult = (RequestResult) obj;
            if (!requestResult.isSuccessful() || requestResult.getValue() == null) {
                t.a aVar2 = sk.t.f39789b;
                return sk.t.a(sk.t.b(u.a(new RequestException("Failed to fetch subscription lists with status: " + requestResult.getStatus()))));
            }
            this.f37018r.f36993m.set(new b(this.f37019s, (Map) requestResult.getValue()), this.f37018r.f36989i.currentTimeMillis() + AudienceOverridesProvider.EXPIRY_MS);
            t.a aVar3 = sk.t.f39789b;
            return sk.t.a(sk.t.b(requestResult.getValue()));
        }

        /* renamed from: l */
        public final Object invoke(kotlin.coroutines.d<? super sk.t<? extends Map<String, ? extends Set<? extends Scope>>>> dVar) {
            return ((e) create(dVar)).invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact", f = "Contact.kt", l = {417, 420, 429}, m = "fetchSubscriptionLists-IoAF18A$suspendImpl")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37024q;

        /* renamed from: r  reason: collision with root package name */
        Object f37025r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37026s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ Contact f37027t;

        /* renamed from: u  reason: collision with root package name */
        int f37028u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(Contact contact, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f37027t = contact;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37026s = obj;
            this.f37028u |= Integer.MIN_VALUE;
            Object k10 = Contact.k(this.f37027t, this);
            return k10 == d.f() ? k10 : sk.t.a(k10);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$fetchSubscriptionListsPendingResult$1", f = "Contact.kt", l = {449}, m = "invokeSuspend")
    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37029q;

        /* renamed from: r  reason: collision with root package name */
        int f37030r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PendingResult<Map<String, Set<Scope>>> f37031s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ Contact f37032t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(PendingResult<Map<String, Set<Scope>>> pendingResult, Contact contact, kotlin.coroutines.d<? super g> dVar) {
            super(2, dVar);
            this.f37031s = pendingResult;
            this.f37032t = contact;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new g(this.f37031s, this.f37032t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((g) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            PendingResult<Map<String, Set<Scope>>> pendingResult;
            Object f10 = d.f();
            int i10 = this.f37030r;
            if (i10 == 0) {
                u.b(obj);
                PendingResult<Map<String, Set<Scope>>> pendingResult2 = this.f37031s;
                Contact contact = this.f37032t;
                this.f37029q = pendingResult2;
                this.f37030r = 1;
                Object r12 = contact.m78fetchSubscriptionListsIoAF18A(this);
                if (r12 == f10) {
                    return f10;
                }
                pendingResult = pendingResult2;
                obj2 = r12;
            } else if (i10 == 1) {
                pendingResult = (PendingResult) this.f37029q;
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

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$getSubscriptionLists$1", f = "Contact.kt", l = {466}, m = "invokeSuspend")
    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37033q;

        /* renamed from: r  reason: collision with root package name */
        int f37034r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PendingResult<Map<String, Set<Scope>>> f37035s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ Contact f37036t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        h(PendingResult<Map<String, Set<Scope>>> pendingResult, Contact contact, kotlin.coroutines.d<? super h> dVar) {
            super(2, dVar);
            this.f37035s = pendingResult;
            this.f37036t = contact;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new h(this.f37035s, this.f37036t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((h) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object obj2;
            PendingResult<Map<String, Set<Scope>>> pendingResult;
            Object f10 = d.f();
            int i10 = this.f37034r;
            if (i10 == 0) {
                u.b(obj);
                PendingResult<Map<String, Set<Scope>>> pendingResult2 = this.f37035s;
                Contact contact = this.f37036t;
                this.f37033q = pendingResult2;
                this.f37034r = 1;
                Object r12 = contact.m78fetchSubscriptionListsIoAF18A(this);
                if (r12 == f10) {
                    return f10;
                }
                pendingResult = pendingResult2;
                obj2 = r12;
            } else if (i10 == 1) {
                pendingResult = (PendingResult) this.f37033q;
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
    static final class i extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final i f37037l = new i();

        i() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Contacts is disabled, ignoring contact identifying.";
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.contacts.Contact$onPerformJob$result$1", f = "Contact.kt", l = {402}, m = "invokeSuspend")
    static final class j extends kotlin.coroutines.jvm.internal.l implements Function2<m0, kotlin.coroutines.d<? super Boolean>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37038q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ Contact f37039r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        j(Contact contact, kotlin.coroutines.d<? super j> dVar) {
            super(2, dVar);
            this.f37039r = contact;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new j(this.f37039r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Boolean> dVar) {
            return ((j) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37038q;
            if (i10 == 0) {
                u.b(obj);
                ContactManager access$getContactManager$p = this.f37039r.f36991k;
                this.f37038q = 1;
                obj = access$getContactManager$p.performNextOperation(this);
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

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class k extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final k f37040l = new k();

        k() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Ignoring Email registration while contacts are disabled.";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class l extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final l f37041l = new l();

        l() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Ignoring open channel registration while contacts are disabled.";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class m extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final m f37042l = new m();

        m() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Ignoring SMS registration while contacts are disabled.";
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class n extends kotlin.jvm.internal.t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final n f37043l = new n();

        n() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Contacts is disabled, ignoring contact reset.";
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Contact(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull PrivacyManager privacyManager, @NotNull AirshipChannel airshipChannel, @NotNull AudienceOverridesProvider audienceOverridesProvider, @NotNull ActivityMonitor activityMonitor, @NotNull Clock clock, @NotNull SubscriptionListApiClient subscriptionListApiClient, @NotNull ContactManager contactManager, @NotNull j0 j0Var) {
        super(context, preferenceDataStore);
        PrivacyManager privacyManager2 = privacyManager;
        AirshipChannel airshipChannel2 = airshipChannel;
        Clock clock2 = clock;
        ContactManager contactManager2 = contactManager;
        this.f36985e = preferenceDataStore;
        this.f36986f = privacyManager2;
        this.f36987g = airshipChannel2;
        this.f36988h = audienceOverridesProvider;
        this.f36989i = clock2;
        this.f36990j = subscriptionListApiClient;
        this.f36991k = contactManager2;
        this.f36992l = contactManager2;
        this.f36993m = new CachedValue<>(clock2);
        m0 a10 = n0.a(j0Var.plus(v2.b((y1) null, 1, (Object) null)));
        this.f36994n = a10;
        this.f36995o = new SerialQueue();
        this.f36996p = contactManager.getCurrentNamedUserIdUpdates();
        this.f36997q = contactManager.getContactIdUpdates();
        n();
        activityMonitor.addApplicationListener(new SimpleApplicationListener(this) {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Contact f37004a;

            {
                this.f37004a = r1;
            }

            public void onForeground(long j10) {
                if (this.f37004a.f36989i.currentTimeMillis() >= this.f37004a.l() + 86400000) {
                    if (ContactKt.b(this.f37004a.f36986f)) {
                        this.f37004a.f36991k.addOperation$urbanairship_core_release(ContactOperation.Resolve.INSTANCE);
                    }
                    Contact contact = this.f37004a;
                    contact.o(contact.f36989i.currentTimeMillis());
                }
            }
        });
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new a(this, (kotlin.coroutines.d<? super a>) null), 3, (Object) null);
        airshipChannel2.addChannelListener(new qi.a(this));
        y1 unused2 = k.d(a10, (CoroutineContext) null, (o0) null, new AnonymousClass4(this, (kotlin.coroutines.d<? super AnonymousClass4>) null), 3, (Object) null);
        airshipChannel2.addChannelRegistrationPayloadExtender(new qi.b(this));
        privacyManager2.addListener(new qi.c(this));
        i();
        contactManager2.setEnabled$urbanairship_core_release(true);
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-0  reason: not valid java name */
    public static final void m74_init_$lambda0(Contact contact, String str) {
        if (ContactKt.b(contact.f36986f)) {
            contact.f36991k.addOperation$urbanairship_core_release(ContactOperation.Resolve.INSTANCE);
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-1  reason: not valid java name */
    public static final ChannelRegistrationPayload.Builder m75_init_$lambda1(Contact contact, ChannelRegistrationPayload.Builder builder) {
        if (contact.f36986f.isEnabled(64)) {
            builder.setContactId(contact.f36991k.getLastContactId());
        }
        return builder;
    }

    /* access modifiers changed from: private */
    /* renamed from: _init_$lambda-2  reason: not valid java name */
    public static final void m76_init_$lambda2(Contact contact) {
        contact.i();
    }

    private void i() {
        if (ContactKt.b(this.f36986f)) {
            this.f36991k.generateDefaultContactIdIfNotSet$urbanairship_core_release();
        } else {
            this.f36991k.addOperation$urbanairship_core_release(ContactOperation.Reset.INSTANCE);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object j(java.lang.String r6, kotlin.coroutines.d<? super sk.t<? extends java.util.Map<java.lang.String, ? extends java.util.Set<? extends com.urbanairship.contacts.Scope>>>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.urbanairship.contacts.Contact.d
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.contacts.Contact$d r0 = (com.urbanairship.contacts.Contact.d) r0
            int r1 = r0.f37016s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37016s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.Contact$d r0 = new com.urbanairship.contacts.Contact$d
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f37014q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37016s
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
            com.urbanairship.util.SerialQueue r7 = r5.f36995o
            com.urbanairship.contacts.Contact$e r2 = new com.urbanairship.contacts.Contact$e
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.f37016s = r3
            java.lang.Object r7 = r7.run(r2, r0)
            if (r7 != r1) goto L_0x0045
            return r1
        L_0x0045:
            sk.t r7 = (sk.t) r7
            java.lang.Object r6 = r7.j()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.Contact.j(java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x008e A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00da  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object k(com.urbanairship.contacts.Contact r10, kotlin.coroutines.d r11) {
        /*
            boolean r0 = r11 instanceof com.urbanairship.contacts.Contact.f
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.urbanairship.contacts.Contact$f r0 = (com.urbanairship.contacts.Contact.f) r0
            int r1 = r0.f37028u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37028u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.contacts.Contact$f r0 = new com.urbanairship.contacts.Contact$f
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.f37026s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37028u
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L_0x0056
            if (r2 == r5) goto L_0x004e
            if (r2 == r4) goto L_0x003c
            if (r2 != r3) goto L_0x0034
            java.lang.Object r10 = r0.f37024q
            java.util.Map r10 = (java.util.Map) r10
            sk.u.b(r11)
            goto L_0x00f4
        L_0x0034:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L_0x003c:
            java.lang.Object r10 = r0.f37025r
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r2 = r0.f37024q
            com.urbanairship.contacts.Contact r2 = (com.urbanairship.contacts.Contact) r2
            sk.u.b(r11)
            sk.t r11 = (sk.t) r11
            java.lang.Object r11 = r11.j()
            goto L_0x0093
        L_0x004e:
            java.lang.Object r10 = r0.f37024q
            com.urbanairship.contacts.Contact r10 = (com.urbanairship.contacts.Contact) r10
            sk.u.b(r11)
            goto L_0x0080
        L_0x0056:
            sk.u.b(r11)
            com.urbanairship.PrivacyManager r11 = r10.f36986f
            boolean r11 = com.urbanairship.contacts.ContactKt.a(r11)
            if (r11 != 0) goto L_0x0073
            sk.t$a r10 = sk.t.f39789b
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Unable to fetch subscriptions when FEATURE_TAGS_AND_ATTRIBUTES or FEATURE_CONTACTS are disabled"
            r10.<init>(r11)
            java.lang.Object r10 = sk.u.a(r10)
            java.lang.Object r10 = sk.t.b(r10)
            return r10
        L_0x0073:
            com.urbanairship.contacts.ContactManager r11 = r10.f36991k
            r0.f37024q = r10
            r0.f37028u = r5
            java.lang.Object r11 = r11.stableContactId$urbanairship_core_release(r0)
            if (r11 != r1) goto L_0x0080
            return r1
        L_0x0080:
            java.lang.String r11 = (java.lang.String) r11
            r0.f37024q = r10
            r0.f37025r = r11
            r0.f37028u = r4
            java.lang.Object r2 = r10.j(r11, r0)
            if (r2 != r1) goto L_0x008f
            return r1
        L_0x008f:
            r9 = r2
            r2 = r10
            r10 = r11
            r11 = r9
        L_0x0093:
            boolean r4 = sk.t.g(r11)
            r5 = 0
            if (r4 == 0) goto L_0x009c
            r4 = r5
            goto L_0x009d
        L_0x009c:
            r4 = r11
        L_0x009d:
            java.util.Map r4 = (java.util.Map) r4
            if (r4 == 0) goto L_0x00da
            java.util.Map r4 = kotlin.collections.n0.z(r4)
            if (r4 == 0) goto L_0x00da
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            int r7 = r4.size()
            int r7 = kotlin.collections.m0.e(r7)
            r6.<init>(r7)
            java.util.Set r4 = r4.entrySet()
            java.util.Iterator r4 = r4.iterator()
        L_0x00bc:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x00db
            java.lang.Object r7 = r4.next()
            java.util.Map$Entry r7 = (java.util.Map.Entry) r7
            java.lang.Object r8 = r7.getKey()
            java.lang.Object r7 = r7.getValue()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Set r7 = kotlin.collections.z.W0(r7)
            r6.put(r8, r7)
            goto L_0x00bc
        L_0x00da:
            r6 = r5
        L_0x00db:
            boolean r4 = sk.t.g(r11)
            if (r4 != 0) goto L_0x0115
            if (r6 != 0) goto L_0x00e4
            goto L_0x0115
        L_0x00e4:
            com.urbanairship.audience.AudienceOverridesProvider r11 = r2.f36988h
            r0.f37024q = r6
            r0.f37025r = r5
            r0.f37028u = r3
            java.lang.Object r11 = r11.contactOverrides(r10, r0)
            if (r11 != r1) goto L_0x00f3
            return r1
        L_0x00f3:
            r10 = r6
        L_0x00f4:
            com.urbanairship.audience.AudienceOverrides$Contact r11 = (com.urbanairship.audience.AudienceOverrides.Contact) r11
            java.util.List r11 = r11.getSubscriptions()
            if (r11 == 0) goto L_0x0110
            java.util.Iterator r11 = r11.iterator()
        L_0x0100:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x0110
            java.lang.Object r0 = r11.next()
            com.urbanairship.contacts.ScopedSubscriptionListMutation r0 = (com.urbanairship.contacts.ScopedSubscriptionListMutation) r0
            r0.apply(r10)
            goto L_0x0100
        L_0x0110:
            java.lang.Object r10 = sk.t.b(r10)
            return r10
        L_0x0115:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.contacts.Contact.k(com.urbanairship.contacts.Contact, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public long l() {
        return this.f36985e.getLong("com.urbanairship.contacts.LAST_RESOLVED_DATE_KEY", -1);
    }

    private void n() {
        if (ContactKt.b(this.f36986f)) {
            String string = this.f36985e.getString(f36981s, (String) null);
            if (string == null) {
                this.f36991k.generateDefaultContactIdIfNotSet$urbanairship_core_release();
            } else {
                identify(string);
                if (ContactKt.a(this.f36986f)) {
                    List<AttributeMutation> collapseMutations = AttributeMutation.collapseMutations(AttributeMutation.fromJsonList(this.f36985e.getJsonValue(f36982t).optList()));
                    List<TagGroupsMutation> collapseMutations2 = TagGroupsMutation.collapseMutations(TagGroupsMutation.fromJsonList(this.f36985e.getJsonValue(f36983u).optList()));
                    if ((!collapseMutations.isEmpty()) || (!collapseMutations2.isEmpty())) {
                        this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.Update(collapseMutations2, collapseMutations, (List) null, 4, (DefaultConstructorMarker) null));
                    }
                }
            }
        }
        this.f36985e.remove(f36983u);
        this.f36985e.remove(f36982t);
        this.f36985e.remove(f36981s);
    }

    /* access modifiers changed from: private */
    public void o(long j10) {
        this.f36985e.put("com.urbanairship.contacts.LAST_RESOLVED_DATE_KEY", j10);
    }

    public void associateChannel(@NotNull String str, @NotNull ChannelType channelType) {
        if (!ContactKt.b(this.f36986f)) {
            UALog.w$default((Throwable) null, c.f37013l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.AssociateChannel(str, channelType));
        }
    }

    @NotNull
    public AttributeEditor editAttributes() {
        return new Contact$editAttributes$1(this, this.f36989i);
    }

    @NotNull
    public ScopedSubscriptionListEditor editSubscriptionLists() {
        return new Contact$editSubscriptionLists$1(this, this.f36989i);
    }

    @NotNull
    public TagGroupsEditor editTagGroups() {
        return new Contact$editTagGroups$1(this);
    }

    /* renamed from: fetchSubscriptionLists-IoAF18A  reason: not valid java name */
    public /* synthetic */ Object m78fetchSubscriptionListsIoAF18A(kotlin.coroutines.d dVar) {
        return k(this, dVar);
    }

    @NotNull
    public PendingResult<Map<String, Set<Scope>>> fetchSubscriptionListsPendingResult() {
        PendingResult<Map<String, Set<Scope>>> pendingResult = new PendingResult<>();
        y1 unused = k.d(this.f36994n, (CoroutineContext) null, (o0) null, new g(pendingResult, this, (kotlin.coroutines.d<? super g>) null), 3, (Object) null);
        return pendingResult;
    }

    @NotNull
    public AuthTokenProvider getAuthTokenProvider() {
        return this.f36992l;
    }

    public int getComponentGroup() {
        return 9;
    }

    public ContactConflictListener getContactConflictListener() {
        return this.f36998r;
    }

    @NotNull
    public on.f<ContactIdUpdate> getContactIdUpdateFlow$urbanairship_core_release() {
        return this.f36997q;
    }

    public ContactIdUpdate getCurrentContactIdUpdate$urbanairship_core_release() {
        return this.f36991k.getCurrentContactIdUpdate$urbanairship_core_release();
    }

    public String getNamedUserId() {
        return this.f36991k.getNamedUserId$urbanairship_core_release();
    }

    @NotNull
    public l0<String> getNamedUserIdFlow() {
        return this.f36996p;
    }

    public Object getStableContactId(@NotNull kotlin.coroutines.d<? super String> dVar) {
        return this.f36991k.stableContactId$urbanairship_core_release(dVar);
    }

    @NotNull
    public PendingResult<Map<String, Set<Scope>>> getSubscriptionLists() {
        PendingResult<Map<String, Set<Scope>>> pendingResult = new PendingResult<>();
        y1 unused = k.d(this.f36994n, (CoroutineContext) null, (o0) null, new h(pendingResult, this, (kotlin.coroutines.d<? super h>) null), 3, (Object) null);
        return pendingResult;
    }

    public void identify(@NotNull String str) {
        if (!ContactKt.b(this.f36986f)) {
            UALog.d$default((Throwable) null, i.f37037l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.Identify(str));
        }
    }

    /* access modifiers changed from: protected */
    public void onComponentEnableChange(boolean z10) {
        super.onComponentEnableChange(z10);
        if (this.f36991k.isEnabled$urbanairship_core_release() != z10) {
            this.f36991k.setEnabled$urbanairship_core_release(z10);
        }
    }

    @NotNull
    public JobResult onPerformJob(@NotNull UAirship uAirship, @NotNull JobInfo jobInfo) {
        if (!Intrinsics.a(f36984v, jobInfo.getAction())) {
            return JobResult.SUCCESS;
        }
        if (((Boolean) j.b((CoroutineContext) null, new j(this, (kotlin.coroutines.d<? super j>) null), 1, (Object) null)).booleanValue()) {
            return JobResult.SUCCESS;
        }
        return JobResult.FAILURE;
    }

    public void registerEmail(@NotNull String str, @NotNull EmailRegistrationOptions emailRegistrationOptions) {
        if (!ContactKt.b(this.f36986f)) {
            UALog.w$default((Throwable) null, k.f37040l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.RegisterEmail(str, emailRegistrationOptions));
        }
    }

    public void registerOpenChannel(@NotNull String str, @NotNull OpenChannelRegistrationOptions openChannelRegistrationOptions) {
        if (!ContactKt.b(this.f36986f)) {
            UALog.w$default((Throwable) null, l.f37041l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.RegisterOpen(str, openChannelRegistrationOptions));
        }
    }

    public void registerSms(@NotNull String str, @NotNull SmsRegistrationOptions smsRegistrationOptions) {
        if (!ContactKt.b(this.f36986f)) {
            UALog.w$default((Throwable) null, m.f37042l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(new ContactOperation.RegisterSms(str, smsRegistrationOptions));
        }
    }

    public void reset() {
        if (!ContactKt.b(this.f36986f)) {
            UALog.d$default((Throwable) null, n.f37043l, 1, (Object) null);
        } else {
            this.f36991k.addOperation$urbanairship_core_release(ContactOperation.Reset.INSTANCE);
        }
    }

    public void setContactConflictListener(ContactConflictListener contactConflictListener) {
        this.f36998r = contactConflictListener;
    }

    public Object stableContactId$urbanairship_core_release(@NotNull kotlin.coroutines.d<? super String> dVar) {
        return this.f36991k.stableContactId$urbanairship_core_release(dVar);
    }

    public Contact(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull AirshipRuntimeConfig airshipRuntimeConfig, @NotNull PrivacyManager privacyManager, @NotNull AirshipChannel airshipChannel, @NotNull LocaleManager localeManager, @NotNull AudienceOverridesProvider audienceOverridesProvider) {
        this(context, preferenceDataStore, privacyManager, airshipChannel, audienceOverridesProvider, GlobalActivityMonitor.shared(context), Clock.DEFAULT_CLOCK, new SubscriptionListApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null), new ContactManager(preferenceDataStore, airshipChannel, JobDispatcher.shared(context), new ContactApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, (Clock) null, 6, (DefaultConstructorMarker) null), localeManager, audienceOverridesProvider, (Clock) null, (j0) null, 192, (DefaultConstructorMarker) null), AirshipDispatchers.INSTANCE.newSerialDispatcher());
    }
}
