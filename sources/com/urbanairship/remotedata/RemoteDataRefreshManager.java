package com.urbanairship.remotedata;

import com.urbanairship.AirshipDispatchers;
import com.urbanairship.PrivacyManager;
import com.urbanairship.job.JobDispatcher;
import com.urbanairship.job.JobInfo;
import com.urbanairship.job.JobResult;
import com.urbanairship.remotedata.RemoteDataProvider;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.i;
import ln.m0;
import on.b0;
import on.d0;
import on.h;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b)\u0010*J9\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R)\u0010(\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001f0\u001d0#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\u0002\u0004\n\u0002\b\u0019¨\u0006+"}, d2 = {"Lcom/urbanairship/remotedata/RemoteDataRefreshManager;", "", "", "changeToken", "Ljava/util/Locale;", "locale", "", "randomValue", "", "Lcom/urbanairship/remotedata/RemoteDataProvider;", "providers", "Lcom/urbanairship/job/JobResult;", "performRefresh", "(Ljava/lang/String;Ljava/util/Locale;ILjava/util/List;Lkotlin/coroutines/d;)Ljava/lang/Object;", "", "dispatchRefreshJob", "Lcom/urbanairship/job/JobDispatcher;", "a", "Lcom/urbanairship/job/JobDispatcher;", "jobDispatcher", "Lcom/urbanairship/PrivacyManager;", "b", "Lcom/urbanairship/PrivacyManager;", "privacyManager", "Ljava/util/concurrent/atomic/AtomicBoolean;", "c", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshPending", "Lon/w;", "Lkotlin/Pair;", "Lcom/urbanairship/remotedata/RemoteDataSource;", "Lcom/urbanairship/remotedata/RemoteDataProvider$RefreshResult;", "d", "Lon/w;", "_refreshFlow", "Lon/b0;", "e", "Lon/b0;", "getRefreshFlow", "()Lon/b0;", "refreshFlow", "<init>", "(Lcom/urbanairship/job/JobDispatcher;Lcom/urbanairship/PrivacyManager;)V", "urbanairship-core_release"}, k = 1, mv = {1, 7, 1})
public final class RemoteDataRefreshManager {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final JobDispatcher f37971a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final PrivacyManager f37972b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f37973c = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public final w<Pair<RemoteDataSource, RemoteDataProvider.RefreshResult>> f37974d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final b0<Pair<RemoteDataSource, RemoteDataProvider.RefreshResult>> f37975e;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/job/JobResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.urbanairship.remotedata.RemoteDataRefreshManager$performRefresh$2", f = "RemoteDataRefreshManager.kt", l = {42, 53}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super JobResult>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f37976q;

        /* renamed from: r  reason: collision with root package name */
        int f37977r;

        /* renamed from: s  reason: collision with root package name */
        private /* synthetic */ Object f37978s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ RemoteDataRefreshManager f37979t;

        /* renamed from: u  reason: collision with root package name */
        final /* synthetic */ List<RemoteDataProvider> f37980u;

        /* renamed from: v  reason: collision with root package name */
        final /* synthetic */ String f37981v;

        /* renamed from: w  reason: collision with root package name */
        final /* synthetic */ Locale f37982w;

        /* renamed from: x  reason: collision with root package name */
        final /* synthetic */ int f37983x;

        @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "Lcom/urbanairship/remotedata/RemoteDataProvider$RefreshResult;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
        @f(c = "com.urbanairship.remotedata.RemoteDataRefreshManager$performRefresh$2$result$1$1", f = "RemoteDataRefreshManager.kt", l = {49, 50}, m = "invokeSuspend")
        /* renamed from: com.urbanairship.remotedata.RemoteDataRefreshManager$a$a  reason: collision with other inner class name */
        static final class C0656a extends l implements Function2<m0, d<? super RemoteDataProvider.RefreshResult>, Object> {

            /* renamed from: q  reason: collision with root package name */
            Object f37984q;

            /* renamed from: r  reason: collision with root package name */
            int f37985r;

            /* renamed from: s  reason: collision with root package name */
            final /* synthetic */ RemoteDataProvider f37986s;

            /* renamed from: t  reason: collision with root package name */
            final /* synthetic */ String f37987t;

            /* renamed from: u  reason: collision with root package name */
            final /* synthetic */ Locale f37988u;

            /* renamed from: v  reason: collision with root package name */
            final /* synthetic */ int f37989v;

            /* renamed from: w  reason: collision with root package name */
            final /* synthetic */ RemoteDataRefreshManager f37990w;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            C0656a(RemoteDataProvider remoteDataProvider, String str, Locale locale, int i10, RemoteDataRefreshManager remoteDataRefreshManager, d<? super C0656a> dVar) {
                super(2, dVar);
                this.f37986s = remoteDataProvider;
                this.f37987t = str;
                this.f37988u = locale;
                this.f37989v = i10;
                this.f37990w = remoteDataRefreshManager;
            }

            @NotNull
            public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
                return new C0656a(this.f37986s, this.f37987t, this.f37988u, this.f37989v, this.f37990w, dVar);
            }

            public final Object invoke(@NotNull m0 m0Var, d<? super RemoteDataProvider.RefreshResult> dVar) {
                return ((C0656a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
            }

            public final Object invokeSuspend(@NotNull Object obj) {
                Object f10 = d.f();
                int i10 = this.f37985r;
                if (i10 == 0) {
                    u.b(obj);
                    RemoteDataProvider remoteDataProvider = this.f37986s;
                    String str = this.f37987t;
                    Locale locale = this.f37988u;
                    int i11 = this.f37989v;
                    this.f37985r = 1;
                    obj = remoteDataProvider.refresh(str, locale, i11, this);
                    if (obj == f10) {
                        return f10;
                    }
                } else if (i10 == 1) {
                    u.b(obj);
                } else if (i10 == 2) {
                    RemoteDataProvider.RefreshResult refreshResult = (RemoteDataProvider.RefreshResult) this.f37984q;
                    u.b(obj);
                    return refreshResult;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                RemoteDataProvider.RefreshResult refreshResult2 = (RemoteDataProvider.RefreshResult) obj;
                w access$get_refreshFlow$p = this.f37990w.f37974d;
                Pair pair = new Pair(this.f37986s.getSource(), refreshResult2);
                this.f37984q = refreshResult2;
                this.f37985r = 2;
                if (access$get_refreshFlow$p.emit(pair, this) == f10) {
                    return f10;
                }
                return refreshResult2;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(RemoteDataRefreshManager remoteDataRefreshManager, List<? extends RemoteDataProvider> list, String str, Locale locale, int i10, d<? super a> dVar) {
            super(2, dVar);
            this.f37979t = remoteDataRefreshManager;
            this.f37980u = list;
            this.f37981v = str;
            this.f37982w = locale;
            this.f37983x = i10;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            a aVar = new a(this.f37979t, this.f37980u, this.f37981v, this.f37982w, this.f37983x, dVar);
            aVar.f37978s = obj;
            return aVar;
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super JobResult> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        /* JADX WARNING: Removed duplicated region for block: B:28:0x00d4  */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x00d7  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
            /*
                r20 = this;
                r0 = r20
                java.lang.Object r1 = vk.d.f()
                int r2 = r0.f37977r
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L_0x002b
                if (r2 == r4) goto L_0x001f
                if (r2 != r3) goto L_0x0017
                sk.u.b(r21)
                r2 = r21
                goto L_0x00ca
            L_0x0017:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r2)
                throw r1
            L_0x001f:
                java.lang.Object r2 = r0.f37976q
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r3 = r0.f37978s
                com.urbanairship.remotedata.RemoteDataRefreshManager r3 = (com.urbanairship.remotedata.RemoteDataRefreshManager) r3
                sk.u.b(r21)
                goto L_0x0046
            L_0x002b:
                sk.u.b(r21)
                java.lang.Object r2 = r0.f37978s
                ln.m0 r2 = (ln.m0) r2
                com.urbanairship.remotedata.RemoteDataRefreshManager r5 = r0.f37979t
                com.urbanairship.PrivacyManager r5 = r5.f37972b
                boolean r5 = r5.isAnyFeatureEnabled()
                if (r5 != 0) goto L_0x0072
                java.util.List<com.urbanairship.remotedata.RemoteDataProvider> r2 = r0.f37980u
                com.urbanairship.remotedata.RemoteDataRefreshManager r3 = r0.f37979t
                java.util.Iterator r2 = r2.iterator()
            L_0x0046:
                r5 = r0
            L_0x0047:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto L_0x006f
                java.lang.Object r6 = r2.next()
                com.urbanairship.remotedata.RemoteDataProvider r6 = (com.urbanairship.remotedata.RemoteDataProvider) r6
                on.w r7 = r3.f37974d
                kotlin.Pair r8 = new kotlin.Pair
                com.urbanairship.remotedata.RemoteDataSource r6 = r6.getSource()
                com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r9 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.SKIPPED
                r8.<init>(r6, r9)
                r5.f37978s = r3
                r5.f37976q = r2
                r5.f37977r = r4
                java.lang.Object r6 = r7.emit(r8, r5)
                if (r6 != r1) goto L_0x0047
                return r1
            L_0x006f:
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.SUCCESS
                return r1
            L_0x0072:
                java.util.List<com.urbanairship.remotedata.RemoteDataProvider> r4 = r0.f37980u
                java.lang.String r12 = r0.f37981v
                java.util.Locale r13 = r0.f37982w
                int r14 = r0.f37983x
                com.urbanairship.remotedata.RemoteDataRefreshManager r15 = r0.f37979t
                java.util.ArrayList r11 = new java.util.ArrayList
                r5 = 10
                int r5 = kotlin.collections.s.u(r4, r5)
                r11.<init>(r5)
                java.util.Iterator r4 = r4.iterator()
            L_0x008b:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L_0x00bf
                java.lang.Object r5 = r4.next()
                r6 = r5
                com.urbanairship.remotedata.RemoteDataProvider r6 = (com.urbanairship.remotedata.RemoteDataProvider) r6
                r16 = 0
                r17 = 0
                com.urbanairship.remotedata.RemoteDataRefreshManager$a$a r18 = new com.urbanairship.remotedata.RemoteDataRefreshManager$a$a
                r19 = 0
                r5 = r18
                r7 = r12
                r8 = r13
                r9 = r14
                r10 = r15
                r3 = r11
                r11 = r19
                r5.<init>(r6, r7, r8, r9, r10, r11)
                r9 = 3
                r10 = 0
                r5 = r2
                r6 = r16
                r7 = r17
                r8 = r18
                ln.t0 r5 = ln.k.b(r5, r6, r7, r8, r9, r10)
                r3.add(r5)
                r11 = r3
                r3 = 2
                goto L_0x008b
            L_0x00bf:
                r3 = r11
                r5 = 2
                r0.f37977r = r5
                java.lang.Object r2 = ln.f.a(r3, r0)
                if (r2 != r1) goto L_0x00ca
                return r1
            L_0x00ca:
                java.util.List r2 = (java.util.List) r2
                com.urbanairship.remotedata.RemoteDataProvider$RefreshResult r1 = com.urbanairship.remotedata.RemoteDataProvider.RefreshResult.FAILED
                boolean r1 = r2.contains(r1)
                if (r1 == 0) goto L_0x00d7
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.RETRY
                goto L_0x00d9
            L_0x00d7:
                com.urbanairship.job.JobResult r1 = com.urbanairship.job.JobResult.SUCCESS
            L_0x00d9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.urbanairship.remotedata.RemoteDataRefreshManager.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public RemoteDataRefreshManager(@NotNull JobDispatcher jobDispatcher, @NotNull PrivacyManager privacyManager) {
        this.f37971a = jobDispatcher;
        this.f37972b = privacyManager;
        w<Pair<RemoteDataSource, RemoteDataProvider.RefreshResult>> b10 = d0.b(0, 0, (nn.a) null, 7, (Object) null);
        this.f37974d = b10;
        this.f37975e = h.a(b10);
    }

    public final void dispatchRefreshJob() {
        if (this.f37973c.compareAndSet(false, true)) {
            this.f37971a.dispatch(JobInfo.newBuilder().setAction(RemoteData.ACTION_REFRESH).setNetworkAccessRequired(true).setAirshipComponent(RemoteData.class).setConflictStrategy(0).build());
        }
    }

    @NotNull
    public final b0<Pair<RemoteDataSource, RemoteDataProvider.RefreshResult>> getRefreshFlow() {
        return this.f37975e;
    }

    public final Object performRefresh(@NotNull String str, @NotNull Locale locale, int i10, @NotNull List<? extends RemoteDataProvider> list, @NotNull d<? super JobResult> dVar) {
        this.f37973c.set(false);
        return i.g(AirshipDispatchers.INSTANCE.getIO(), new a(this, list, str, locale, i10, (d<? super a>) null), dVar);
    }
}
