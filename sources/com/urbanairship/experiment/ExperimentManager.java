package com.urbanairship.experiment;

import android.content.Context;
import cl.o;
import com.urbanairship.AirshipComponent;
import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PendingResult;
import com.urbanairship.PreferenceDataStore;
import com.urbanairship.annotation.OpenForTesting;
import com.urbanairship.audience.DeviceInfoProvider;
import com.urbanairship.remotedata.RemoteData;
import com.urbanairship.util.Clock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.v2;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.r;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0017\u0018\u0000 32\u00020\u0001:\u00013B3\b\u0000\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u00100\u001a\u00020/\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010(\u001a\u00020&¢\u0006\u0004\b1\u00102JB\u0010\n\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0012ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u000fJ!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u0017\u001a\u00020\u0016H\u0017J%\u0010\u001b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001aJ$\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001e2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010#\u001a\u00020 8\u0012X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\f\u001a\u00020\u00058\u0012X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020&8\u0012X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010'R\u0014\u0010,\u001a\u00020)8\u0012X\u0004¢\u0006\u0006\n\u0004\b*\u0010+\u0002\u0004\n\u0002\b\u0019¨\u00064"}, d2 = {"Lcom/urbanairship/experiment/ExperimentManager;", "Lcom/urbanairship/AirshipComponent;", "Lcom/urbanairship/experiment/Experiment;", "experiment", "Lkotlin/Function4;", "Lcom/urbanairship/audience/DeviceInfoProvider;", "", "Lkotlin/coroutines/d;", "", "", "i", "(Lcom/urbanairship/experiment/Experiment;)Lcl/o;", "infoProvider", "contactId", "j", "(Lcom/urbanairship/experiment/Experiment;Lcom/urbanairship/audience/DeviceInfoProvider;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "k", "Lcom/urbanairship/experiment/MessageInfo;", "messageInfo", "", "g", "(Lcom/urbanairship/experiment/MessageInfo;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "getComponentGroup", "id", "getExperimentWithId$urbanairship_core_release", "(Lcom/urbanairship/experiment/MessageInfo;Ljava/lang/String;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getExperimentWithId", "Lcom/urbanairship/experiment/ExperimentResult;", "evaluateExperiments", "Lcom/urbanairship/PendingResult;", "evaluateGlobalHoldoutsPendingResult", "Lcom/urbanairship/remotedata/RemoteData;", "e", "Lcom/urbanairship/remotedata/RemoteData;", "remoteData", "f", "Lcom/urbanairship/audience/DeviceInfoProvider;", "Lcom/urbanairship/util/Clock;", "Lcom/urbanairship/util/Clock;", "clock", "Lln/m0;", "h", "Lln/m0;", "scope", "Landroid/content/Context;", "context", "Lcom/urbanairship/PreferenceDataStore;", "dataStore", "<init>", "(Landroid/content/Context;Lcom/urbanairship/PreferenceDataStore;Lcom/urbanairship/remotedata/RemoteData;Lcom/urbanairship/audience/DeviceInfoProvider;Lcom/urbanairship/util/Clock;)V", "Companion", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
@OpenForTesting
public class ExperimentManager extends AirshipComponent {
    @NotNull
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    @NotNull
    public static final String PAYLOAD_TYPE = "experiments";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final RemoteData f37250e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final DeviceInfoProvider f37251f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Clock f37252g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final m0 f37253h;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/urbanairship/experiment/ExperimentManager$Companion;", "", "()V", "PAYLOAD_TYPE", "", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResolutionType.values().length];
            iArr[ResolutionType.STATIC.ordinal()] = 1;
            iArr[ResolutionType.DEFERRED.ordinal()] = 2;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.experiment.ExperimentManager", f = "ExperimentManager.kt", l = {67, 75, 82}, m = "evaluateExperiments$suspendImpl")
    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37254q;

        /* renamed from: r  reason: collision with root package name */
        Object f37255r;

        /* renamed from: s  reason: collision with root package name */
        Object f37256s;

        /* renamed from: t  reason: collision with root package name */
        Object f37257t;

        /* renamed from: u  reason: collision with root package name */
        Object f37258u;

        /* renamed from: v  reason: collision with root package name */
        Object f37259v;

        /* renamed from: w  reason: collision with root package name */
        /* synthetic */ Object f37260w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ ExperimentManager f37261x;

        /* renamed from: y  reason: collision with root package name */
        int f37262y;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(ExperimentManager experimentManager, kotlin.coroutines.d<? super a> dVar) {
            super(dVar);
            this.f37261x = experimentManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37260w = obj;
            this.f37262y |= Integer.MIN_VALUE;
            return ExperimentManager.f(this.f37261x, (MessageInfo) null, (String) null, this);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.experiment.ExperimentManager$evaluateGlobalHoldoutsPendingResult$1", f = "ExperimentManager.kt", l = {108}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37263q;

        /* renamed from: r  reason: collision with root package name */
        int f37264r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ PendingResult<ExperimentResult> f37265s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ExperimentManager f37266t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ MessageInfo f37267u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ String f37268v;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(PendingResult<ExperimentResult> pendingResult, ExperimentManager experimentManager, MessageInfo messageInfo, String str, kotlin.coroutines.d<? super b> dVar) {
            super(2, dVar);
            this.f37265s = pendingResult;
            this.f37266t = experimentManager;
            this.f37267u = messageInfo;
            this.f37268v = str;
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new b(this.f37265s, this.f37266t, this.f37267u, this.f37268v, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            PendingResult<ExperimentResult> pendingResult;
            Object f10 = d.f();
            int i10 = this.f37264r;
            if (i10 == 0) {
                u.b(obj);
                PendingResult<ExperimentResult> pendingResult2 = this.f37265s;
                ExperimentManager experimentManager = this.f37266t;
                MessageInfo messageInfo = this.f37267u;
                String str = this.f37268v;
                this.f37263q = pendingResult2;
                this.f37264r = 1;
                Object evaluateExperiments = experimentManager.evaluateExperiments(messageInfo, str, this);
                if (evaluateExperiments == f10) {
                    return f10;
                }
                pendingResult = pendingResult2;
                obj = evaluateExperiments;
            } else if (i10 == 1) {
                pendingResult = (PendingResult) this.f37263q;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            pendingResult.setResult(obj);
            return Unit.f39065a;
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.experiment.ExperimentManager", f = "ExperimentManager.kt", l = {138}, m = "getActiveExperiments")
    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37269q;

        /* renamed from: r  reason: collision with root package name */
        Object f37270r;

        /* renamed from: s  reason: collision with root package name */
        /* synthetic */ Object f37271s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ ExperimentManager f37272t;

        /* renamed from: u  reason: collision with root package name */
        int f37273u;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(ExperimentManager experimentManager, kotlin.coroutines.d<? super c> dVar) {
            super(dVar);
            this.f37272t = experimentManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37271s = obj;
            this.f37273u |= Integer.MIN_VALUE;
            return this.f37272t.g((MessageInfo) null, this);
        }
    }

    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    static final class d extends t implements Function0<String> {

        /* renamed from: l  reason: collision with root package name */
        public static final d f37274l = new d();

        d() {
            super(0);
        }

        @NotNull
        public final String invoke() {
            return "Failed to parse experiments from remoteData payload";
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @kotlin.coroutines.jvm.internal.f(c = "com.urbanairship.experiment.ExperimentManager", f = "ExperimentManager.kt", l = {53}, m = "getExperimentWithId$suspendImpl")
    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* renamed from: q  reason: collision with root package name */
        Object f37275q;

        /* renamed from: r  reason: collision with root package name */
        /* synthetic */ Object f37276r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ ExperimentManager f37277s;

        /* renamed from: t  reason: collision with root package name */
        int f37278t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        e(ExperimentManager experimentManager, kotlin.coroutines.d<? super e> dVar) {
            super(dVar);
            this.f37277s = experimentManager;
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37276r = obj;
            this.f37278t |= Integer.MIN_VALUE;
            return ExperimentManager.h(this.f37277s, (MessageInfo) null, (String) null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class f extends p implements o<Experiment, DeviceInfoProvider, String, kotlin.coroutines.d<? super Boolean>, Object> {
        f(Object obj) {
            super(4, obj, ExperimentManager.class, "resolveStatic", "resolveStatic(Lcom/urbanairship/experiment/Experiment;Lcom/urbanairship/audience/DeviceInfoProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* renamed from: j */
        public final Object m(@NotNull Experiment experiment, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull String str, @NotNull kotlin.coroutines.d<? super Boolean> dVar) {
            return ((ExperimentManager) this.receiver).k(experiment, deviceInfoProvider, str, dVar);
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class g extends p implements o<Experiment, DeviceInfoProvider, String, kotlin.coroutines.d<? super Boolean>, Object> {
        g(Object obj) {
            super(4, obj, ExperimentManager.class, "resolveDeferred", "resolveDeferred(Lcom/urbanairship/experiment/Experiment;Lcom/urbanairship/audience/DeviceInfoProvider;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* renamed from: j */
        public final Object m(@NotNull Experiment experiment, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull String str, @NotNull kotlin.coroutines.d<? super Boolean> dVar) {
            return ((ExperimentManager) this.receiver).j(experiment, deviceInfoProvider, str, dVar);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ExperimentManager(Context context, PreferenceDataStore preferenceDataStore, RemoteData remoteData, DeviceInfoProvider deviceInfoProvider, Clock clock, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, preferenceDataStore, remoteData, deviceInfoProvider, (i10 & 16) != 0 ? Clock.DEFAULT_CLOCK : clock);
    }

    public static /* synthetic */ Object evaluateExperiments$default(ExperimentManager experimentManager, MessageInfo messageInfo, String str, kotlin.coroutines.d dVar, int i10, Object obj) throws NullPointerException {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return experimentManager.evaluateExperiments(messageInfo, str, dVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateExperiments");
    }

    public static /* synthetic */ PendingResult evaluateGlobalHoldoutsPendingResult$default(ExperimentManager experimentManager, MessageInfo messageInfo, String str, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                str = null;
            }
            return experimentManager.evaluateGlobalHoldoutsPendingResult(messageInfo, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: evaluateGlobalHoldoutsPendingResult");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00f1, code lost:
        if (r1 == false) goto L_0x00bd;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00fb  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0102  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object f(com.urbanairship.experiment.ExperimentManager r14, com.urbanairship.experiment.MessageInfo r15, java.lang.String r16, kotlin.coroutines.d r17) throws java.lang.NullPointerException {
        /*
            r0 = r14
            r1 = r17
            boolean r2 = r1 instanceof com.urbanairship.experiment.ExperimentManager.a
            if (r2 == 0) goto L_0x0016
            r2 = r1
            com.urbanairship.experiment.ExperimentManager$a r2 = (com.urbanairship.experiment.ExperimentManager.a) r2
            int r3 = r2.f37262y
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0016
            int r3 = r3 - r4
            r2.f37262y = r3
            goto L_0x001b
        L_0x0016:
            com.urbanairship.experiment.ExperimentManager$a r2 = new com.urbanairship.experiment.ExperimentManager$a
            r2.<init>(r14, r1)
        L_0x001b:
            java.lang.Object r1 = r2.f37260w
            java.lang.Object r3 = vk.d.f()
            int r4 = r2.f37262y
            r5 = 3
            r6 = 2
            r7 = 0
            r8 = 1
            if (r4 == 0) goto L_0x0074
            if (r4 == r8) goto L_0x0064
            if (r4 == r6) goto L_0x0054
            if (r4 != r5) goto L_0x004c
            java.lang.Object r0 = r2.f37259v
            com.urbanairship.experiment.Experiment r0 = (com.urbanairship.experiment.Experiment) r0
            java.lang.Object r4 = r2.f37258u
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r6 = r2.f37257t
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r9 = r2.f37256s
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r10 = r2.f37255r
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r2.f37254q
            com.urbanairship.experiment.ExperimentManager r11 = (com.urbanairship.experiment.ExperimentManager) r11
            sk.u.b(r1)
            goto L_0x00e4
        L_0x004c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0054:
            java.lang.Object r0 = r2.f37256s
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r2.f37255r
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r6 = r2.f37254q
            com.urbanairship.experiment.ExperimentManager r6 = (com.urbanairship.experiment.ExperimentManager) r6
            sk.u.b(r1)
            goto L_0x00ad
        L_0x0064:
            java.lang.Object r0 = r2.f37255r
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r4 = r2.f37254q
            com.urbanairship.experiment.ExperimentManager r4 = (com.urbanairship.experiment.ExperimentManager) r4
            sk.u.b(r1)
            r13 = r1
            r1 = r0
            r0 = r4
            r4 = r13
            goto L_0x0087
        L_0x0074:
            sk.u.b(r1)
            r2.f37254q = r0
            r1 = r16
            r2.f37255r = r1
            r2.f37262y = r8
            r4 = r15
            java.lang.Object r4 = r14.g(r15, r2)
            if (r4 != r3) goto L_0x0087
            return r3
        L_0x0087:
            java.util.List r4 = (java.util.List) r4
            boolean r9 = r4.isEmpty()
            if (r9 == 0) goto L_0x0090
            return r7
        L_0x0090:
            com.urbanairship.audience.DeviceInfoProvider r9 = r0.f37251f
            java.lang.String r9 = r9.getChannelId()
            if (r9 == 0) goto L_0x010b
            if (r1 != 0) goto L_0x00b1
            com.urbanairship.audience.DeviceInfoProvider r1 = r0.f37251f
            r2.f37254q = r0
            r2.f37255r = r4
            r2.f37256s = r9
            r2.f37262y = r6
            java.lang.Object r1 = r1.getStableContactId(r2)
            if (r1 != r3) goto L_0x00ab
            return r3
        L_0x00ab:
            r6 = r0
            r0 = r9
        L_0x00ad:
            java.lang.String r1 = (java.lang.String) r1
            r9 = r0
            r0 = r6
        L_0x00b1:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
            r11 = r0
            r10 = r9
            r9 = r1
        L_0x00bd:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L_0x00f4
            java.lang.Object r0 = r4.next()
            com.urbanairship.experiment.Experiment r0 = (com.urbanairship.experiment.Experiment) r0
            cl.o r1 = r11.i(r0)
            com.urbanairship.audience.DeviceInfoProvider r12 = r11.f37251f
            r2.f37254q = r11
            r2.f37255r = r10
            r2.f37256s = r9
            r2.f37257t = r6
            r2.f37258u = r4
            r2.f37259v = r0
            r2.f37262y = r5
            java.lang.Object r1 = r1.m(r0, r12, r9, r2)
            if (r1 != r3) goto L_0x00e4
            return r3
        L_0x00e4:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            com.urbanairship.json.JsonMap r12 = r0.getReportingMetadata()
            r6.add(r12)
            if (r1 == 0) goto L_0x00bd
            goto L_0x00f5
        L_0x00f4:
            r0 = r7
        L_0x00f5:
            r3 = r9
            r2 = r10
            com.urbanairship.experiment.ExperimentResult r9 = new com.urbanairship.experiment.ExperimentResult
            if (r0 == 0) goto L_0x00ff
            java.lang.String r7 = r0.getId()
        L_0x00ff:
            r4 = r7
            if (r0 == 0) goto L_0x0104
            r5 = 1
            goto L_0x0106
        L_0x0104:
            r8 = 0
            r5 = 0
        L_0x0106:
            r1 = r9
            r1.<init>(r2, r3, r4, r5, r6)
            return r9
        L_0x010b:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Channel ID missing, unable to evaluate hold out groups."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.experiment.ExperimentManager.f(com.urbanairship.experiment.ExperimentManager, com.urbanairship.experiment.MessageInfo, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f A[Catch:{ JsonException -> 0x0132 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0098 A[Catch:{ JsonException -> 0x0132 }, LOOP:1: B:30:0x0092->B:32:0x0098, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b7 A[Catch:{ JsonException -> 0x0132 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00d6 A[Catch:{ JsonException -> 0x0132 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00fc A[Catch:{ JsonException -> 0x0132 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object g(com.urbanairship.experiment.MessageInfo r8, kotlin.coroutines.d<? super java.util.List<com.urbanairship.experiment.Experiment>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.urbanairship.experiment.ExperimentManager.c
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.urbanairship.experiment.ExperimentManager$c r0 = (com.urbanairship.experiment.ExperimentManager.c) r0
            int r1 = r0.f37273u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37273u = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.experiment.ExperimentManager$c r0 = new com.urbanairship.experiment.ExperimentManager$c
            r0.<init>(r7, r9)
        L_0x0018:
            java.lang.Object r9 = r0.f37271s
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37273u
            java.lang.String r3 = "experiments"
            r4 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 != r4) goto L_0x0033
            java.lang.Object r8 = r0.f37270r
            com.urbanairship.experiment.MessageInfo r8 = (com.urbanairship.experiment.MessageInfo) r8
            java.lang.Object r0 = r0.f37269q
            com.urbanairship.experiment.ExperimentManager r0 = (com.urbanairship.experiment.ExperimentManager) r0
            sk.u.b(r9)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x004e
        L_0x0033:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x003b:
            sk.u.b(r9)
            com.urbanairship.remotedata.RemoteData r9 = r7.f37250e     // Catch:{ JsonException -> 0x0132 }
            r0.f37269q = r7     // Catch:{ JsonException -> 0x0132 }
            r0.f37270r = r8     // Catch:{ JsonException -> 0x0132 }
            r0.f37273u = r4     // Catch:{ JsonException -> 0x0132 }
            java.lang.Object r9 = r9.payloads((java.lang.String) r3, (kotlin.coroutines.d<? super java.util.List<com.urbanairship.remotedata.RemoteDataPayload>>) r0)     // Catch:{ JsonException -> 0x0132 }
            if (r9 != r1) goto L_0x004d
            return r1
        L_0x004d:
            r0 = r7
        L_0x004e:
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch:{ JsonException -> 0x0132 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0132 }
            r1.<init>()     // Catch:{ JsonException -> 0x0132 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x0059:
            boolean r2 = r9.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r2 == 0) goto L_0x007f
            java.lang.Object r2 = r9.next()     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.remotedata.RemoteDataPayload r2 = (com.urbanairship.remotedata.RemoteDataPayload) r2     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonMap r2 = r2.getData()     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonValue r2 = r2.opt(r3)     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonList r2 = r2.getList()     // Catch:{ JsonException -> 0x0132 }
            if (r2 == 0) goto L_0x0078
            java.util.List r2 = r2.getList()     // Catch:{ JsonException -> 0x0132 }
            goto L_0x0079
        L_0x0078:
            r2 = 0
        L_0x0079:
            if (r2 == 0) goto L_0x0059
            r1.add(r2)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x0059
        L_0x007f:
            java.util.List r9 = kotlin.collections.s.w(r1)     // Catch:{ JsonException -> 0x0132 }
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0132 }
            r2 = 10
            int r2 = kotlin.collections.s.u(r9, r2)     // Catch:{ JsonException -> 0x0132 }
            r1.<init>(r2)     // Catch:{ JsonException -> 0x0132 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x0092:
            boolean r2 = r9.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r2 == 0) goto L_0x00a6
            java.lang.Object r2 = r9.next()     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonValue r2 = (com.urbanairship.json.JsonValue) r2     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonMap r2 = r2.optMap()     // Catch:{ JsonException -> 0x0132 }
            r1.add(r2)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x0092
        L_0x00a6:
            com.urbanairship.experiment.Experiment$Companion r9 = com.urbanairship.experiment.Experiment.Companion     // Catch:{ JsonException -> 0x0132 }
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0132 }
            r2.<init>()     // Catch:{ JsonException -> 0x0132 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x00b1:
            boolean r3 = r1.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x00c7
            java.lang.Object r3 = r1.next()     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.json.JsonMap r3 = (com.urbanairship.json.JsonMap) r3     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.experiment.Experiment r3 = r9.fromJson$urbanairship_core_release(r3)     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x00b1
            r2.add(r3)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x00b1
        L_0x00c7:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0132 }
            r9.<init>()     // Catch:{ JsonException -> 0x0132 }
            java.util.Iterator r1 = r2.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x00d0:
            boolean r2 = r1.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r2 == 0) goto L_0x00ed
            java.lang.Object r2 = r1.next()     // Catch:{ JsonException -> 0x0132 }
            r3 = r2
            com.urbanairship.experiment.Experiment r3 = (com.urbanairship.experiment.Experiment) r3     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.util.Clock r5 = r0.f37252g     // Catch:{ JsonException -> 0x0132 }
            long r5 = r5.currentTimeMillis()     // Catch:{ JsonException -> 0x0132 }
            boolean r3 = r3.isActive(r5)     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x00d0
            r9.add(r2)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x00d0
        L_0x00ed:
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch:{ JsonException -> 0x0132 }
            r0.<init>()     // Catch:{ JsonException -> 0x0132 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x00f6:
            boolean r1 = r9.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r1 == 0) goto L_0x013c
            java.lang.Object r1 = r9.next()     // Catch:{ JsonException -> 0x0132 }
            r2 = r1
            com.urbanairship.experiment.Experiment r2 = (com.urbanairship.experiment.Experiment) r2     // Catch:{ JsonException -> 0x0132 }
            java.util.List r2 = r2.getExclusions()     // Catch:{ JsonException -> 0x0132 }
            boolean r3 = r2 instanceof java.util.Collection     // Catch:{ JsonException -> 0x0132 }
            r5 = 0
            if (r3 == 0) goto L_0x0113
            boolean r3 = r2.isEmpty()     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x0113
            goto L_0x012a
        L_0x0113:
            java.util.Iterator r2 = r2.iterator()     // Catch:{ JsonException -> 0x0132 }
        L_0x0117:
            boolean r3 = r2.hasNext()     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x012a
            java.lang.Object r3 = r2.next()     // Catch:{ JsonException -> 0x0132 }
            com.urbanairship.experiment.MessageCriteria r3 = (com.urbanairship.experiment.MessageCriteria) r3     // Catch:{ JsonException -> 0x0132 }
            boolean r3 = r3.evaluate(r8)     // Catch:{ JsonException -> 0x0132 }
            if (r3 == 0) goto L_0x0117
            r5 = 1
        L_0x012a:
            r2 = r5 ^ 1
            if (r2 == 0) goto L_0x00f6
            r0.add(r1)     // Catch:{ JsonException -> 0x0132 }
            goto L_0x00f6
        L_0x0132:
            r8 = move-exception
            com.urbanairship.experiment.ExperimentManager$d r9 = com.urbanairship.experiment.ExperimentManager.d.f37274l
            com.urbanairship.UALog.e((java.lang.Throwable) r8, (kotlin.jvm.functions.Function0<java.lang.String>) r9)
            java.util.List r0 = kotlin.collections.r.j()
        L_0x013c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.experiment.ExperimentManager.g(com.urbanairship.experiment.MessageInfo, kotlin.coroutines.d):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static /* synthetic */ java.lang.Object h(com.urbanairship.experiment.ExperimentManager r4, com.urbanairship.experiment.MessageInfo r5, java.lang.String r6, kotlin.coroutines.d r7) {
        /*
            boolean r0 = r7 instanceof com.urbanairship.experiment.ExperimentManager.e
            if (r0 == 0) goto L_0x0013
            r0 = r7
            com.urbanairship.experiment.ExperimentManager$e r0 = (com.urbanairship.experiment.ExperimentManager.e) r0
            int r1 = r0.f37278t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.f37278t = r1
            goto L_0x0018
        L_0x0013:
            com.urbanairship.experiment.ExperimentManager$e r0 = new com.urbanairship.experiment.ExperimentManager$e
            r0.<init>(r4, r7)
        L_0x0018:
            java.lang.Object r7 = r0.f37276r
            java.lang.Object r1 = vk.d.f()
            int r2 = r0.f37278t
            r3 = 1
            if (r2 == 0) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            java.lang.Object r4 = r0.f37275q
            r6 = r4
            java.lang.String r6 = (java.lang.String) r6
            sk.u.b(r7)
            goto L_0x0044
        L_0x002e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0036:
            sk.u.b(r7)
            r0.f37275q = r6
            r0.f37278t = r3
            java.lang.Object r7 = r4.g(r5, r0)
            if (r7 != r1) goto L_0x0044
            return r1
        L_0x0044:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.util.Iterator r4 = r7.iterator()
        L_0x004a:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0062
            java.lang.Object r5 = r4.next()
            r7 = r5
            com.urbanairship.experiment.Experiment r7 = (com.urbanairship.experiment.Experiment) r7
            java.lang.String r7 = r7.getId()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r6)
            if (r7 == 0) goto L_0x004a
            goto L_0x0063
        L_0x0062:
            r5 = 0
        L_0x0063:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.experiment.ExperimentManager.h(com.urbanairship.experiment.ExperimentManager, com.urbanairship.experiment.MessageInfo, java.lang.String, kotlin.coroutines.d):java.lang.Object");
    }

    private o<Experiment, DeviceInfoProvider, String, kotlin.coroutines.d<? super Boolean>, Object> i(Experiment experiment) {
        int i10 = WhenMappings.$EnumSwitchMapping$0[experiment.getResolutionType().ordinal()];
        if (i10 == 1) {
            return new f(this);
        }
        if (i10 == 2) {
            return new g(this);
        }
        throw new r();
    }

    /* access modifiers changed from: private */
    public Object j(Experiment experiment, DeviceInfoProvider deviceInfoProvider, String str, kotlin.coroutines.d<? super Boolean> dVar) {
        return kotlin.coroutines.jvm.internal.b.a(false);
    }

    /* access modifiers changed from: private */
    public Object k(Experiment experiment, DeviceInfoProvider deviceInfoProvider, String str, kotlin.coroutines.d<? super Boolean> dVar) {
        return experiment.getAudience().evaluate(b(), experiment.getCreated(), deviceInfoProvider, str, dVar);
    }

    public Object evaluateExperiments(@NotNull MessageInfo messageInfo, String str, @NotNull kotlin.coroutines.d<? super ExperimentResult> dVar) throws NullPointerException {
        return f(this, messageInfo, str, dVar);
    }

    @NotNull
    public PendingResult<ExperimentResult> evaluateGlobalHoldoutsPendingResult(@NotNull MessageInfo messageInfo, String str) {
        PendingResult<ExperimentResult> pendingResult = new PendingResult<>();
        y1 unused = k.d(this.f37253h, (CoroutineContext) null, (o0) null, new b(pendingResult, this, messageInfo, str, (kotlin.coroutines.d<? super b>) null), 3, (Object) null);
        return pendingResult;
    }

    public int getComponentGroup() {
        return 12;
    }

    public Object getExperimentWithId$urbanairship_core_release(@NotNull MessageInfo messageInfo, @NotNull String str, @NotNull kotlin.coroutines.d<? super Experiment> dVar) {
        return h(this, messageInfo, str, dVar);
    }

    public ExperimentManager(@NotNull Context context, @NotNull PreferenceDataStore preferenceDataStore, @NotNull RemoteData remoteData, @NotNull DeviceInfoProvider deviceInfoProvider, @NotNull Clock clock) {
        super(context, preferenceDataStore);
        this.f37250e = remoteData;
        this.f37251f = deviceInfoProvider;
        this.f37252g = clock;
        this.f37253h = n0.a(AirshipDispatchers.INSTANCE.getIO().plus(v2.b((y1) null, 1, (Object) null)));
    }
}
