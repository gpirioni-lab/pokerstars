package com.urbanairship.remotedata;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import cl.n;
import com.urbanairship.AirshipComponent;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.PrivacyManager;
import com.urbanairship.PushProviders;
import com.urbanairship.UAirship;
import com.urbanairship.app.ActivityMonitor;
import com.urbanairship.app.ApplicationListener;
import com.urbanairship.base.Supplier;
import com.urbanairship.config.AirshipRuntimeConfig;
import com.urbanairship.contacts.Contact;
import com.urbanairship.http.SuspendingRequestSession;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.locale.LocaleChangedListener;
import com.urbanairship.locale.LocaleManager;
import com.urbanairship.push.PushListener;
import com.urbanairship.push.PushManager;
import com.urbanairship.push.PushMessage;
import com.urbanairship.remotedata.RemoteDataProvider;
import com.urbanairship.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import on.g;
import on.h;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00012\u00020\u0001:\u0004\u0001\u0001Bu\b\u0001\u0012\u0006\u0010u\u001a\u00020t\u0012\u0006\u0010+\u001a\u00020(\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204\u0012\u0006\u0010:\u001a\u000208\u0012\f\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\u0014\u0012\u0006\u0010B\u001a\u00020?\u0012\u0006\u0010F\u001a\u00020C\u0012\b\b\u0002\u0010J\u001a\u00020G\u0012\b\b\u0002\u0010M\u001a\u00020K\u0012\b\b\u0002\u0010w\u001a\u00020v¢\u0006\u0004\bx\u0010yBO\b\u0016\u0012\u0006\u0010u\u001a\u00020t\u0012\u0006\u0010{\u001a\u00020z\u0012\u0006\u0010+\u001a\u00020(\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204\u0012\f\u0010~\u001a\b\u0012\u0004\u0012\u00020}0|\u0012\u0006\u0010:\u001a\u000208¢\u0006\u0004\bx\u0010J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017J\u000e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011J'\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u001a\u001a\u00020\u0015H@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u0005H@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010 J!\u0010\u001c\u001a\u00020\u00052\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u0014H@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0019J\u001a\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140\"2\u0006\u0010\u001a\u001a\u00020\u0015J \u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00140\"2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014J\b\u0010$\u001a\u00020\u0002H\u0017J\u000e\u0010%\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011J\u001b\u0010'\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001eH@ø\u0001\u0000¢\u0006\u0004\b'\u0010 R\u0014\u0010+\u001a\u00020(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010M\u001a\u00020K8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bR\u0010AR\u0014\u0010W\u001a\u00020T8\u0002X\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010i\u001a\u00020\u00158BX\u0004¢\u0006\u0006\u001a\u0004\b<\u0010hR$\u0010o\u001a\u00020?2\u0006\u0010j\u001a\u00020?8F@FX\u000e¢\u0006\f\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0011\u0010s\u001a\u00020p8F¢\u0006\u0006\u001a\u0004\bq\u0010r\u0002\u0004\n\u0002\b\u0019¨\u0006\u0001"}, d2 = {"Lcom/urbanairship/remotedata/RemoteData;", "Lcom/urbanairship/AirshipComponent;", "", "i", "n", "", "enabled", "setContactSourceEnabled$urbanairship_core_release", "(Z)V", "setContactSourceEnabled", "tearDown", "Lcom/urbanairship/UAirship;", "airship", "Lcom/urbanairship/job/JobInfo;", "jobInfo", "Lcom/urbanairship/job/JobResult;", "onPerformJob", "Lcom/urbanairship/remotedata/RemoteDataInfo;", "remoteDataInfo", "notifyOutdated", "", "", "types", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "payloads", "(Ljava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "type", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "refresh", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Lcom/urbanairship/remotedata/RemoteDataSource;", "source", "(Lcom/urbanairship/remotedata/RemoteDataSource;Lkotlin/coroutines/d;)Ljava/lang/Object;", "sources", "Lon/f;", "payloadFlow", "onUrlConfigUpdated", "isCurrent", "Lcom/urbanairship/remotedata/RemoteData$Status;", "status", "Lcom/urbanairship/PreferenceDataStore;", "e", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/PrivacyManager;", "f", "Lcom/urbanairship/PrivacyManager;", "privacyManager", "Lcom/urbanairship/locale/LocaleManager;", "g", "Lcom/urbanairship/locale/LocaleManager;", "localeManager", "Lcom/urbanairship/push/PushManager;", "h", "Lcom/urbanairship/push/PushManager;", "pushManager", "Lcom/urbanairship/contacts/Contact;", "Lcom/urbanairship/contacts/Contact;", "contact", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "j", "Ljava/util/List;", "providers", "", "k", "J", "appVersion", "Lcom/urbanairship/remotedata/RemoteDataRefreshManager;", "l", "Lcom/urbanairship/remotedata/RemoteDataRefreshManager;", "refreshManager", "Lcom/urbanairship/app/ActivityMonitor;", "m", "Lcom/urbanairship/app/ActivityMonitor;", "activityMonitor", "Lcom/urbanairship/util/Clock;", "Lcom/urbanairship/util/Clock;", "clock", "Lln/m0;", "o", "Lln/m0;", "scope", "p", "lastForegroundDispatchTime", "Ljava/util/concurrent/locks/Lock;", "q", "Ljava/util/concurrent/locks/Lock;", "changeTokenLock", "Lcom/urbanairship/app/ApplicationListener;", "r", "Lcom/urbanairship/app/ApplicationListener;", "applicationListener", "Lcom/urbanairship/locale/LocaleChangedListener;", "s", "Lcom/urbanairship/locale/LocaleChangedListener;", "localeChangedListener", "Lcom/urbanairship/push/PushListener;", "t", "Lcom/urbanairship/push/PushListener;", "pushListener", "Lcom/urbanairship/PrivacyManager$Listener;", "u", "Lcom/urbanairship/PrivacyManager$Listener;", "privacyListener", "()Ljava/lang/String;", "changeToken", "milliseconds", "getForegroundRefreshInterval", "()J", "setForegroundRefreshInterval", "(J)V", "foregroundRefreshInterval", "", "getRandomValue", "()I", "randomValue", "Landroid/content/Context;", "context", "Lln/j0;", "coroutineDispatcher", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/push/PushManager;Lcom/urbanairship/contacts/Contact;Ljava/util/List;JLcom/urbanairship/remotedata/RemoteDataRefreshManager;Lcom/urbanairship/app/ActivityMonitor;Lcom/urbanairship/util/Clock;Lln/j0;)V", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "Lcom/urbanairship/base/Supplier;", "Lcom/urbanairship/PushProviders;", "pushProviders", "(Landroid/content/Context;Lcom/urbanairship/config/AirshipRuntimeConfig;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/PrivacyManager;Lcom/urbanairship/locale/LocaleManager;Lcom/urbanairship/push/PushManager;Lcom/urbanairship/base/Supplier;Lcom/urbanairship/contacts/Contact;)V", "Companion", "Status", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteData extends AirshipComponent {
    @NotNull
    public static final String ACTION_REFRESH = "ACTION_REFRESH";
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    public static final long DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS = 10000;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final PreferenceDataStore f37851e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final PrivacyManager f37852f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final LocaleManager f37853g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final PushManager f37854h;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final Contact f37855i;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public final List<RemoteDataProvider> f37856j;

    /* renamed from: k  reason: collision with root package name */
    private final long f37857k;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final RemoteDataRefreshManager f37858l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final ActivityMonitor f37859m;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public final Clock f37860n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final m0 f37861o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public long f37862p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final Lock f37863q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private final ApplicationListener f37864r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private final LocaleChangedListener f37865s;
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private final PushListener f37866t;
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private final PrivacyManager.Listener f37867u;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData$1", f = "RemoteData.kt", l = {144}, m = "invokeSuspend")
    /* renamed from: com.urbanairship.remotedata.RemoteData$1  reason: invalid class name */
    static final class AnonymousClass1 extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37908q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteData f37909r;

        @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "b", "(Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
        /* renamed from: com.urbanairship.remotedata.RemoteData$1$a */
        static final class a<T> implements g {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ RemoteData f37910a;

            a(RemoteData remoteData) {
                this.f37910a = remoteData;
            }

            /* renamed from: b */
            public final Object emit(@NotNull String str, @NotNull kotlin.coroutines.d<? super Unit> dVar) {
                this.f37910a.i();
                return Unit.f39065a;
            }
        }

        {
            this.f37909r = r1;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new AnonymousClass1(this.f37909r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((AnonymousClass1) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37908q;
            if (i10 == 0) {
                u.b(obj);
                on.f q10 = h.q(new RemoteData$1$invokeSuspend$$inlined$mapNotNull$1(this.f37909r.f37855i.getContactIdUpdateFlow$urbanairship_core_release()));
                a aVar = new a(this.f37909r);
                this.f37908q = 1;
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

    @Metadata(bv = {}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u0014J<\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002R\u001a\u0010\u0011\u001a\u00020\u00108\u0000XT¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00108\u0002XT¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00168\u0006XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00108\u0002XT¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00108\u0002XT¢\u0006\u0006\n\u0004\b\u001d\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/urbanairship/remotedata/RemoteData$Companion;", "", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "preferenceDataStore", "Lcom/urbanairship/config/AirshipRuntimeConfig;", "config", "Lcom/urbanairship/base/Supplier;", "Lcom/urbanairship/PushProviders;", "pushProviders", "Lcom/urbanairship/contacts/Contact;", "contact", "", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "a", "", "ACTION_REFRESH", "Ljava/lang/String;", "getACTION_REFRESH$urbanairship_core_release$annotations", "()V", "CHANGE_TOKEN_KEY", "", "DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS", "J", "FOREGROUND_REFRESH_INTERVAL_KEY", "", "MAX_RANDOM_VALUE", "I", "RANDOM_VALUE_KEY", "<init>", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final List<RemoteDataProvider> a(Context context, PreferenceDataStore preferenceDataStore, AirshipRuntimeConfig airshipRuntimeConfig, Supplier<PushProviders> supplier, Contact contact) {
            RemoteDataApiClient remoteDataApiClient = new RemoteDataApiClient(airshipRuntimeConfig, (SuspendingRequestSession) null, 2, (DefaultConstructorMarker) null);
            RemoteDataUrlFactory remoteDataUrlFactory = new RemoteDataUrlFactory(airshipRuntimeConfig, supplier);
            Context context2 = context;
            PreferenceDataStore preferenceDataStore2 = preferenceDataStore;
            AirshipRuntimeConfig airshipRuntimeConfig2 = airshipRuntimeConfig;
            return r.m(new AppRemoteDataProvider(context2, preferenceDataStore2, airshipRuntimeConfig2, remoteDataApiClient, remoteDataUrlFactory), new ContactRemoteDataProvider(context2, preferenceDataStore2, airshipRuntimeConfig2, contact, remoteDataApiClient, remoteDataUrlFactory));
        }

        @VisibleForTesting
        public static /* synthetic */ void getACTION_REFRESH$urbanairship_core_release$annotations() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/urbanairship/remotedata/RemoteData$Status;", "", "(Ljava/lang/String;I)V", "UP_TO_DATE", "STALE", "OUT_OF_DATE", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Status {
        UP_TO_DATE,
        STALE,
        OUT_OF_DATE
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/job/JobResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData$onPerformJob$1", f = "RemoteData.kt", l = {167}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, kotlin.coroutines.d<? super JobResult>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37911q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteData f37912r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(RemoteData remoteData, kotlin.coroutines.d<? super a> dVar) {
            super(2, dVar);
            this.f37912r = remoteData;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new a(this.f37912r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super JobResult> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f37911q;
            if (i10 == 0) {
                u.b(obj);
                RemoteDataRefreshManager access$getRefreshManager$p = this.f37912r.f37858l;
                String access$getChangeToken = this.f37912r.j();
                Locale locale = this.f37912r.f37853g.getLocale();
                int randomValue = this.f37912r.getRandomValue();
                List access$getProviders$p = this.f37912r.f37856j;
                this.f37911q = 1;
                obj = access$getRefreshManager$p.performRefresh(access$getChangeToken, locale, randomValue, access$getProviders$p, this);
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

    @Metadata(bv = {}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "", "Lcom/urbanairship/remotedata/RemoteDataPayload;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData$payloadFlow$3", f = "RemoteData.kt", l = {259, 259}, m = "invokeSuspend")
    static final class b extends l implements Function2<g<? super List<? extends RemoteDataPayload>>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37914q;

        /* renamed from: r  reason: collision with root package name */
        private /* synthetic */ Object f37915r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ RemoteData f37916s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ List<String> f37917t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(RemoteData remoteData, List<String> list, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f37916s = remoteData;
            this.f37917t = list;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            b bVar = new b(this.f37916s, this.f37917t, dVar);
            bVar.f37915r = obj;
            return bVar;
        }

        public final Object invoke(@NotNull g<? super List<RemoteDataPayload>> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = vk.d.f()
                int r1 = r5.f37914q
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L_0x0022
                if (r1 == r3) goto L_0x001a
                if (r1 != r2) goto L_0x0012
                sk.u.b(r6)
                goto L_0x0045
            L_0x0012:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L_0x001a:
                java.lang.Object r1 = r5.f37915r
                on.g r1 = (on.g) r1
                sk.u.b(r6)
                goto L_0x0039
            L_0x0022:
                sk.u.b(r6)
                java.lang.Object r6 = r5.f37915r
                r1 = r6
                on.g r1 = (on.g) r1
                com.urbanairship.remotedata.RemoteData r6 = r5.f37916s
                java.util.List<java.lang.String> r4 = r5.f37917t
                r5.f37915r = r1
                r5.f37914q = r3
                java.lang.Object r6 = r6.payloads((java.util.List<java.lang.String>) r4, (kotlin.coroutines.d<? super java.util.List<com.urbanairship.remotedata.RemoteDataPayload>>) r5)
                if (r6 != r0) goto L_0x0039
                return r0
            L_0x0039:
                r3 = 0
                r5.f37915r = r3
                r5.f37914q = r2
                java.lang.Object r6 = r1.emit(r6, r5)
                if (r6 != r0) goto L_0x0045
                return r0
            L_0x0045:
                kotlin.Unit r6 = kotlin.Unit.f39065a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData", f = "RemoteData.kt", l = {212}, m = "payloads")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37918q;

        /* renamed from: r  reason: collision with root package name */
        Object f37919r;

        /* renamed from: s  reason: collision with root package name */
        Object f37920s;

        /* renamed from: t  reason: collision with root package name */
        /* synthetic */ Object f37921t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ RemoteData f37922u;

        /* renamed from: v  reason: collision with root package name */
        int f37923v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(RemoteData remoteData, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f37922u = remoteData;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37921t = obj;
            this.f37923v |= Integer.MIN_VALUE;
            return this.f37922u.payloads((List<String>) null, (kotlin.coroutines.d<? super List<RemoteDataPayload>>) this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0003H@"}, d2 = {"", "Lcom/urbanairship/remotedata/RemoteDataProvider$RefreshResult;", "acc", "Lkotlin/Pair;", "Lcom/urbanairship/remotedata/RemoteDataSource;", "value", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData$refresh$6", f = "RemoteData.kt", l = {}, m = "invokeSuspend")
    static final class d extends l implements n<List<RemoteDataProvider.RefreshResult>, Pair<? extends RemoteDataSource, ? extends RemoteDataProvider.RefreshResult>, kotlin.coroutines.d<? super List<RemoteDataProvider.RefreshResult>>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37924q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37925r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37926s;

        d(kotlin.coroutines.d<? super d> dVar) {
            super(3, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37924q == 0) {
                u.b(obj);
                List list = (List) this.f37925r;
                list.add(((Pair) this.f37926s).d());
                return list;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* renamed from: l */
        public final Object invoke(@NotNull List<RemoteDataProvider.RefreshResult> list, @NotNull Pair<? extends RemoteDataSource, ? extends RemoteDataProvider.RefreshResult> pair, kotlin.coroutines.d<? super List<RemoteDataProvider.RefreshResult>> dVar) {
            d dVar2 = new d(dVar);
            dVar2.f37925r = list;
            dVar2.f37926s = pair;
            return dVar2.invokeSuspend(Unit.f39065a);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H@"}, d2 = {"Lon/g;", "", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData$refresh$9", f = "RemoteData.kt", l = {}, m = "invokeSuspend")
    static final class e extends l implements Function2<g<? super Boolean>, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f37927q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteData f37928r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(RemoteData remoteData, kotlin.coroutines.d<? super e> dVar) {
            super(2, dVar);
            this.f37928r = remoteData;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new e(this.f37928r, dVar);
        }

        public final Object invoke(@NotNull g<? super Boolean> gVar, kotlin.coroutines.d<? super Unit> dVar) {
            return ((e) create(gVar, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f37927q == 0) {
                u.b(obj);
                this.f37928r.i();
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.remotedata.RemoteData", f = "RemoteData.kt", l = {301}, m = "status")
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        /* synthetic */ Object f37929q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ RemoteData f37930r;

        /* renamed from: s  reason: collision with root package name */
        int f37931s;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(RemoteData remoteData, kotlin.coroutines.d<? super f> dVar) {
            super(dVar);
            this.f37930r = remoteData;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37929q = obj;
            this.f37931s |= Integer.MIN_VALUE;
            return this.f37930r.status((RemoteDataSource) null, this);
        }
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ RemoteData(android.content.Context r17, com.urbanairship.PreferenceDataStore r18, com.urbanairship.PrivacyManager r19, com.urbanairship.locale.LocaleManager r20, com.urbanairship.push.PushManager r21, com.urbanairship.contacts.Contact r22, java.util.List r23, long r24, com.urbanairship.remotedata.RemoteDataRefreshManager r26, com.urbanairship.app.ActivityMonitor r27, com.urbanairship.util.Clock r28, ln.j0 r29, int r30, kotlin.jvm.internal.DefaultConstructorMarker r31) {
        /*
            r16 = this;
            r0 = r30
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x000c
            com.urbanairship.app.GlobalActivityMonitor r1 = com.urbanairship.app.GlobalActivityMonitor.shared(r17)
            r13 = r1
            goto L_0x000e
        L_0x000c:
            r13 = r27
        L_0x000e:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x0016
            com.urbanairship.util.Clock r1 = com.urbanairship.util.Clock.DEFAULT_CLOCK
            r14 = r1
            goto L_0x0018
        L_0x0016:
            r14 = r28
        L_0x0018:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x0024
            com.urbanairship.AirshipDispatchers r0 = com.urbanairship.AirshipDispatchers.INSTANCE
            ln.j0 r0 = r0.getIO()
            r15 = r0
            goto L_0x0026
        L_0x0024:
            r15 = r29
        L_0x0026:
            r2 = r16
            r3 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r7 = r21
            r8 = r22
            r9 = r23
            r10 = r24
            r12 = r26
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData.<init>(android.content.Context, com.urbanairship.PreferenceDataStore, com.urbanairship.PrivacyManager, com.urbanairship.locale.LocaleManager, com.urbanairship.push.PushManager, com.urbanairship.contacts.Contact, java.util.List, long, com.urbanairship.remotedata.RemoteDataRefreshManager, com.urbanairship.app.ActivityMonitor, com.urbanairship.util.Clock, ln.j0, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* access modifiers changed from: private */
    public final void i() {
        this.f37858l.dispatchRefreshJob();
    }

    /* access modifiers changed from: private */
    public final String j() {
        boolean z10;
        Lock lock = this.f37863q;
        lock.lock();
        try {
            String string = c().getString("com.urbanairship.remotedata.CHANGE_TOKEN", "");
            if (string.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                string = UUID.randomUUID().toString();
                c().put("com.urbanairship.remotedata.CHANGE_TOKEN", string);
            }
            return string + ':' + this.f37857k;
        } finally {
            lock.unlock();
        }
    }

    /* access modifiers changed from: private */
    public static final void k(RemoteData remoteData, Locale locale) {
        remoteData.i();
    }

    /* access modifiers changed from: private */
    public static final void l(RemoteData remoteData) {
        remoteData.i();
    }

    /* access modifiers changed from: private */
    public static final void m(RemoteData remoteData, PushMessage pushMessage, boolean z10) {
        if (pushMessage.isRemoteDataUpdate()) {
            remoteData.n();
            remoteData.i();
        }
    }

    /* access modifiers changed from: private */
    public final void n() {
        Lock lock = this.f37863q;
        lock.lock();
        try {
            c().put("com.urbanairship.remotedata.CHANGE_TOKEN", UUID.randomUUID().toString());
            Unit unit = Unit.f39065a;
        } finally {
            lock.unlock();
        }
    }

    public final long getForegroundRefreshInterval() {
        return this.f37851e.getLong("com.urbanairship.remotedata.FOREGROUND_REFRESH_INTERVAL", DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS);
    }

    public final int getRandomValue() {
        int i10 = this.f37851e.getInt("com.urbanairship.remotedata.RANDOM_VALUE", -1);
        if (i10 != -1) {
            return i10;
        }
        int nextInt = new Random().nextInt(10000);
        this.f37851e.put("com.urbanairship.remotedata.RANDOM_VALUE", nextInt);
        return nextInt;
    }

    public final boolean isCurrent(@NotNull RemoteDataInfo remoteDataInfo) {
        T t10;
        boolean z10;
        Iterator<T> it = this.f37856j.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((RemoteDataProvider) t10).getSource() == remoteDataInfo.getSource()) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        RemoteDataProvider remoteDataProvider = (RemoteDataProvider) t10;
        if (remoteDataProvider != null) {
            return remoteDataProvider.isCurrent(this.f37853g.getLocale(), getRandomValue());
        }
        return false;
    }

    public final void notifyOutdated(@NotNull RemoteDataInfo remoteDataInfo) {
        T t10;
        boolean z10;
        Iterator<T> it = this.f37856j.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((RemoteDataProvider) t10).getSource() == remoteDataInfo.getSource()) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                break;
            }
        }
        RemoteDataProvider remoteDataProvider = (RemoteDataProvider) t10;
        if (remoteDataProvider != null) {
            remoteDataProvider.notifyOutdated(remoteDataInfo);
        }
    }

    @NotNull
    public JobResult onPerformJob(@NotNull UAirship uAirship, @NotNull JobInfo jobInfo) {
        if (!this.f37852f.isAnyFeatureEnabled()) {
            return JobResult.SUCCESS;
        }
        if (Intrinsics.a(ACTION_REFRESH, jobInfo.getAction())) {
            return (JobResult) j.b((CoroutineContext) null, new a(this, (kotlin.coroutines.d<? super a>) null), 1, (Object) null);
        }
        return JobResult.SUCCESS;
    }

    public void onUrlConfigUpdated() {
        n();
        i();
    }

    @NotNull
    public final on.f<List<RemoteDataPayload>> payloadFlow(@NotNull String str) {
        return payloadFlow((List<String>) q.e(str));
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object payloads(java.util.List<java.lang.String> r7, kotlin.coroutines.d<? super java.util.List<com.urbanairship.remotedata.RemoteDataPayload>> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.urbanairship.remotedata.RemoteData.c
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.urbanairship.remotedata.RemoteData$c r0 = (com.urbanairship.remotedata.RemoteData.c) r0
            int r1 = r0.f37923v
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37923v = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.remotedata.RemoteData$c r0 = new com.urbanairship.remotedata.RemoteData$c
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.f37921t
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37923v
            r3 = 1
            if (r2 == 0) goto L_0x003d
            if (r2 != r3) goto L_0x0035
            java.lang.Object r7 = r0.f37920s
            java.util.Iterator r7 = (java.util.Iterator) r7
            java.lang.Object r2 = r0.f37919r
            java.util.Collection r2 = (java.util.Collection) r2
            java.lang.Object r4 = r0.f37918q
            java.util.List r4 = (java.util.List) r4
            sk.u.b(r8)
            goto L_0x0077
        L_0x0035:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003d:
            sk.u.b(r8)
            boolean r8 = r7.isEmpty()
            if (r8 == 0) goto L_0x004b
            java.util.List r7 = kotlin.collections.r.j()
            return r7
        L_0x004b:
            java.util.List<com.urbanairship.remotedata.RemoteDataProvider> r8 = r6.f37856j
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r8 = r8.iterator()
            r5 = r8
            r8 = r7
            r7 = r5
        L_0x0059:
            boolean r4 = r7.hasNext()
            if (r4 == 0) goto L_0x007e
            java.lang.Object r4 = r7.next()
            com.urbanairship.remotedata.RemoteDataProvider r4 = (com.urbanairship.remotedata.RemoteDataProvider) r4
            r0.f37918q = r8
            r0.f37919r = r2
            r0.f37920s = r7
            r0.f37923v = r3
            java.lang.Object r4 = r4.payloads(r8, r0)
            if (r4 != r1) goto L_0x0074
            return r1
        L_0x0074:
            r5 = r4
            r4 = r8
            r8 = r5
        L_0x0077:
            java.util.Set r8 = (java.util.Set) r8
            boolean unused = kotlin.collections.w.z(r2, r8)
            r8 = r4
            goto L_0x0059
        L_0x007e:
            java.util.List r2 = (java.util.List) r2
            com.urbanairship.remotedata.RemoteData$payloads$$inlined$sortedBy$1 r7 = new com.urbanairship.remotedata.RemoteData$payloads$$inlined$sortedBy$1
            r7.<init>(r8)
            java.util.List r7 = kotlin.collections.z.L0(r2, r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData.payloads(java.util.List, kotlin.coroutines.d):java.lang.Object");
    }

    public final Object refresh(@NotNull kotlin.coroutines.d<? super Boolean> dVar) {
        List<RemoteDataProvider> list = this.f37856j;
        ArrayList arrayList = new ArrayList(s.u(list, 10));
        for (RemoteDataProvider source : list) {
            arrayList.add(source.getSource());
        }
        return refresh((List<? extends RemoteDataSource>) arrayList, dVar);
    }

    public final void setContactSourceEnabled$urbanairship_core_release(boolean z10) {
        T t10;
        boolean z11;
        Iterator<T> it = this.f37856j.iterator();
        while (true) {
            if (!it.hasNext()) {
                t10 = null;
                break;
            }
            t10 = it.next();
            if (((RemoteDataProvider) t10).getSource() == RemoteDataSource.CONTACT) {
                z11 = true;
                continue;
            } else {
                z11 = false;
                continue;
            }
            if (z11) {
                break;
            }
        }
        RemoteDataProvider remoteDataProvider = (RemoteDataProvider) t10;
        if (remoteDataProvider != null && remoteDataProvider.isEnabled() != z10) {
            remoteDataProvider.setEnabled(z10);
            i();
        }
    }

    public final void setForegroundRefreshInterval(long j10) {
        this.f37851e.put("com.urbanairship.remotedata.FOREGROUND_REFRESH_INTERVAL", j10);
    }

    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object status(com.urbanairship.remotedata.RemoteDataSource r6, kotlin.coroutines.d<? super com.urbanairship.remotedata.RemoteData.Status> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.urbanairship.remotedata.RemoteData.f
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.remotedata.RemoteData$f r0 = (com.urbanairship.remotedata.RemoteData.f) r0
            int r1 = r0.f37931s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37931s = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.remotedata.RemoteData$f r0 = new com.urbanairship.remotedata.RemoteData$f
            r0.<init>(r5, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f37929q
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37931s
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            sk.u.b(r7)
            goto L_0x006f
        L_0x0029:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0031:
            sk.u.b(r7)
            java.util.List<com.urbanairship.remotedata.RemoteDataProvider> r7 = r5.f37856j
            java.util.Iterator r7 = r7.iterator()
        L_0x003a:
            boolean r2 = r7.hasNext()
            if (r2 == 0) goto L_0x0053
            java.lang.Object r2 = r7.next()
            r4 = r2
            com.urbanairship.remotedata.RemoteDataProvider r4 = (com.urbanairship.remotedata.RemoteDataProvider) r4
            com.urbanairship.remotedata.RemoteDataSource r4 = r4.getSource()
            if (r4 != r6) goto L_0x004f
            r4 = 1
            goto L_0x0050
        L_0x004f:
            r4 = 0
        L_0x0050:
            if (r4 == 0) goto L_0x003a
            goto L_0x0054
        L_0x0053:
            r2 = 0
        L_0x0054:
            com.urbanairship.remotedata.RemoteDataProvider r2 = (com.urbanairship.remotedata.RemoteDataProvider) r2
            if (r2 == 0) goto L_0x0074
            java.lang.String r6 = r5.j()
            com.urbanairship.locale.LocaleManager r7 = r5.f37853g
            java.util.Locale r7 = r7.getLocale()
            int r4 = r5.getRandomValue()
            r0.f37931s = r3
            java.lang.Object r7 = r2.status(r6, r7, r4, r0)
            if (r7 != r1) goto L_0x006f
            return r1
        L_0x006f:
            com.urbanairship.remotedata.RemoteData$Status r7 = (com.urbanairship.remotedata.RemoteData.Status) r7
            if (r7 == 0) goto L_0x0074
            goto L_0x0076
        L_0x0074:
            com.urbanairship.remotedata.RemoteData$Status r7 = com.urbanairship.remotedata.RemoteData.Status.OUT_OF_DATE
        L_0x0076:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData.status(com.urbanairship.remotedata.RemoteDataSource, kotlin.coroutines.d):java.lang.Object");
    }

    public void tearDown() {
        this.f37854h.removePushListener(this.f37866t);
        this.f37859m.removeApplicationListener(this.f37864r);
        this.f37853g.removeListener(this.f37865s);
        this.f37852f.removeListener(this.f37867u);
    }

    @NotNull
    public final on.f<List<RemoteDataPayload>> payloadFlow(@NotNull List<String> list) {
        return h.H(new RemoteData$payloadFlow$$inlined$map$1(new RemoteData$payloadFlow$$inlined$filter$1(this.f37858l.getRefreshFlow()), this, list), new b(this, list, (kotlin.coroutines.d<? super b>) null));
    }

    @VisibleForTesting
    public RemoteData(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull PrivacyManager privacyManager, @NotNull LocaleManager localeManager, @NotNull PushManager pushManager, @NotNull Contact contact, @NotNull List<? extends RemoteDataProvider> list, long j10, @NotNull RemoteDataRefreshManager remoteDataRefreshManager, @NotNull ActivityMonitor activityMonitor, @NotNull Clock clock, @NotNull j0 j0Var) {
        super(context, preferenceDataStore);
        this.f37851e = preferenceDataStore;
        this.f37852f = privacyManager;
        this.f37853g = localeManager;
        this.f37854h = pushManager;
        this.f37855i = contact;
        this.f37856j = list;
        this.f37857k = j10;
        this.f37858l = remoteDataRefreshManager;
        this.f37859m = activityMonitor;
        this.f37860n = clock;
        m0 a10 = n0.a(j0Var.plus(v2.b((y1) null, 1, (Object) null)));
        this.f37861o = a10;
        this.f37863q = new ReentrantLock();
        RemoteData$applicationListener$1 remoteData$applicationListener$1 = new RemoteData$applicationListener$1(this);
        this.f37864r = remoteData$applicationListener$1;
        xi.a aVar = new xi.a(this);
        this.f37865s = aVar;
        xi.b bVar = new xi.b(this);
        this.f37866t = bVar;
        xi.c cVar = new xi.c(this);
        this.f37867u = cVar;
        activityMonitor.addApplicationListener(remoteData$applicationListener$1);
        pushManager.addInternalPushListener(bVar);
        localeManager.addListener(aVar);
        privacyManager.addListener(cVar);
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new AnonymousClass1(this, (kotlin.coroutines.d<? super AnonymousClass1>) null), 3, (Object) null);
        remoteDataRefreshManager.dispatchRefreshJob();
    }

    public final Object refresh(@NotNull RemoteDataSource remoteDataSource, @NotNull kotlin.coroutines.d<? super Boolean> dVar) {
        return refresh((List<? extends RemoteDataSource>) q.e(remoteDataSource), dVar);
    }

    public final Object refresh(@NotNull List<? extends RemoteDataSource> list, @NotNull kotlin.coroutines.d<? super Boolean> dVar) {
        List<RemoteDataProvider> list2 = this.f37856j;
        ArrayList arrayList = new ArrayList(s.u(list2, 10));
        for (RemoteDataProvider source : list2) {
            arrayList.add(source.getSource());
        }
        Set n02 = z.n0(list, z.X0(arrayList));
        if (n02.isEmpty()) {
            return kotlin.coroutines.jvm.internal.b.a(false);
        }
        return h.x(h.H(new RemoteData$refresh$$inlined$map$1(new RemoteData$refresh$$inlined$filter$2(h.K(new RemoteData$refresh$$inlined$filter$1(this.f37858l.getRefreshFlow(), n02), new ArrayList(), new d((kotlin.coroutines.d<? super d>) null)), n02)), new e(this, (kotlin.coroutines.d<? super e>) null)), dVar);
    }

    public final Object payloads(@NotNull String str, @NotNull kotlin.coroutines.d<? super List<RemoteDataPayload>> dVar) {
        return payloads((List<String>) q.e(str), dVar);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RemoteData(@org.jetbrains.annotations.NotNull android.content.Context r18, @org.jetbrains.annotations.NotNull com.urbanairship.config.AirshipRuntimeConfig r19, @org.jetbrains.annotations.NotNull com.urbanairship.PreferenceDataStore r20, @org.jetbrains.annotations.NotNull com.urbanairship.PrivacyManager r21, @org.jetbrains.annotations.NotNull com.urbanairship.locale.LocaleManager r22, @org.jetbrains.annotations.NotNull com.urbanairship.push.PushManager r23, @org.jetbrains.annotations.NotNull com.urbanairship.base.Supplier<com.urbanairship.PushProviders> r24, @org.jetbrains.annotations.NotNull com.urbanairship.contacts.Contact r25) {
        /*
            r17 = this;
            com.urbanairship.remotedata.RemoteData$Companion r0 = Companion
            r1 = r18
            r2 = r20
            r3 = r19
            r4 = r24
            r5 = r25
            java.util.List r8 = r0.a(r1, r2, r3, r4, r5)
            long r9 = com.urbanairship.UAirship.getAppVersion()
            com.urbanairship.remotedata.RemoteDataRefreshManager r11 = new com.urbanairship.remotedata.RemoteDataRefreshManager
            com.urbanairship.job.JobDispatcher r0 = com.urbanairship.job.JobDispatcher.shared(r18)
            r4 = r21
            r11.<init>(r0, r4)
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 3584(0xe00, float:5.022E-42)
            r16 = 0
            r1 = r17
            r2 = r18
            r3 = r20
            r5 = r22
            r6 = r23
            r7 = r25
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15, r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteData.<init>(android.content.Context, com.urbanairship.config.AirshipRuntimeConfig, com.urbanairship.PreferenceDataStore, com.urbanairship.PrivacyManager, com.urbanairship.locale.LocaleManager, com.urbanairship.push.PushManager, com.urbanairship.base.Supplier, com.urbanairship.contacts.Contact):void");
    }
}
