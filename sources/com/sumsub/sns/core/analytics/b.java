package com.sumsub.sns.core.analytics;

import com.sumsub.sns.core.data.model.SNSTrackEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.q1;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b.\u0010/J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\u0016\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u0002J\u0016\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eJ\u0006\u0010\u0012\u001a\u00020\u0002R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0014j\b\u0012\u0004\u0012\u00020\u0006`\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100\u00188\u0000X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR0\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0002\u0018\u00010!8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010$\"\u0004\b\n\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010(R*\u0010-\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\b8\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\r\u0010*\u001a\u0004\b\"\u0010+\"\u0004\b\n\u0010,¨\u00060"}, d2 = {"Lcom/sumsub/sns/core/analytics/b;", "", "", "i", "d", "e", "Lcom/sumsub/sns/core/data/model/SNSTrackEvents;", "event", "", "immediately", "a", "Lcom/sumsub/sns/core/data/source/analythic/a;", "analyticRepository", "j", "Lcom/sumsub/sns/core/analytics/GlobalStatePayload;", "key", "", "value", "c", "Lcom/sumsub/sns/core/data/source/analythic/a;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "inMemoryAnalyticEvents", "Ljava/util/concurrent/ConcurrentHashMap;", "f", "Ljava/util/concurrent/ConcurrentHashMap;", "()Ljava/util/concurrent/ConcurrentHashMap;", "analyticState", "Lln/m0;", "g", "Lln/m0;", "AnalyticSendScope", "Lkotlin/Function1;", "h", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "onSendCallback", "Ljava/util/Timer;", "Ljava/util/Timer;", "timer", "Z", "()Z", "(Z)V", "isEnabled", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final b f33346a = new b();
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static com.sumsub.sns.core.data.source.analythic.a f33347d;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final ArrayList<SNSTrackEvents> f33348e = new ArrayList<>();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final ConcurrentHashMap<GlobalStatePayload, String> f33349f = new ConcurrentHashMap<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final m0 f33350g = n0.a(q1.b(Executors.newSingleThreadExecutor()));

    /* renamed from: h  reason: collision with root package name */
    private static Function1<? super SNSTrackEvents, Unit> f33351h;

    /* renamed from: i  reason: collision with root package name */
    private static Timer f33352i;

    /* renamed from: j  reason: collision with root package name */
    private static boolean f33353j = true;

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.analytics.Analytics$flush$1", f = "Analytics.kt", l = {87}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33354a;

        a(d<? super a> dVar) {
            super(2, dVar);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f33354a;
            if (i10 == 0) {
                u.b(obj);
                if (!b.f33348e.isEmpty()) {
                    List V0 = z.V0(b.f33348e);
                    b.f33348e.clear();
                    com.sumsub.sns.core.data.source.analythic.a a10 = b.f33347d;
                    if (a10 != null) {
                        this.f33354a = 1;
                        obj = a10.a(V0, this);
                        if (obj == f10) {
                            return f10;
                        }
                    }
                }
                com.sumsub.log.cacher.d.f32462a.b();
                return Unit.f39065a;
            } else if (i10 == 1) {
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Boolean bool = (Boolean) obj;
            com.sumsub.log.cacher.d.f32462a.b();
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/sumsub/sns/core/analytics/b$b", "Ljava/util/TimerTask;", "", "run", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.sumsub.sns.core.analytics.b$b  reason: collision with other inner class name */
    public static final class C0535b extends TimerTask {
        C0535b() {
        }

        public void run() {
            b.f33346a.e();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "com.sumsub.sns.core.analytics.Analytics$send$1", f = "Analytics.kt", l = {}, m = "invokeSuspend")
    static final class c extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f33355a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SNSTrackEvents f33356b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f33357c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(SNSTrackEvents sNSTrackEvents, boolean z10, d<? super c> dVar) {
            super(2, dVar);
            this.f33356b = sNSTrackEvents;
            this.f33357c = z10;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((c) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new c(this.f33356b, this.f33357c, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f33355a == 0) {
                u.b(obj);
                try {
                    Function1<SNSTrackEvents, Unit> g10 = b.f33346a.g();
                    if (g10 != null) {
                        g10.invoke(this.f33356b);
                    }
                } catch (Throwable unused2) {
                }
                b.f33348e.add(this.f33356b);
                if (((long) b.f33348e.size()) >= 50 || this.f33357c) {
                    b.f33346a.e();
                } else {
                    b.f33346a.i();
                }
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private b() {
    }

    private final void d() {
        Timer timer = f33352i;
        if (timer != null) {
            timer.cancel();
        }
        f33352i = null;
    }

    /* access modifiers changed from: private */
    public final void e() {
        y1 unused = k.d(f33350g, (CoroutineContext) null, (o0) null, new a((d<? super a>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void i() {
        if (f33352i != null) {
            d();
        }
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new C0535b(), 5000, 5000);
        f33352i = timer;
    }

    public final void c() {
        f33349f.clear();
    }

    @NotNull
    public final ConcurrentHashMap<GlobalStatePayload, String> f() {
        return f33349f;
    }

    public final Function1<SNSTrackEvents, Unit> g() {
        return f33351h;
    }

    public final boolean h() {
        return f33353j;
    }

    public final void j() {
        f33351h = null;
        d();
    }

    public final void a(Function1<? super SNSTrackEvents, Unit> function1) {
        f33351h = function1;
    }

    public final void a(boolean z10) {
        if (!z10) {
            f33353j = true;
            f.a(0, 1, (Object) null).a(SdkEvent.TrackingDisabled).a((Map<String, ? extends Object>) n0.i()).a(true);
        }
        f33353j = z10;
    }

    public final void a(@NotNull SNSTrackEvents sNSTrackEvents, boolean z10) {
        if (f33353j || s.W(sNSTrackEvents.getActivity(), SdkEvent.TrackingDisabled.getText(), false, 2, (Object) null)) {
            y1 unused = k.d(f33350g, (CoroutineContext) null, (o0) null, new c(sNSTrackEvents, z10, (d<? super c>) null), 3, (Object) null);
        }
    }

    public final void a(@NotNull com.sumsub.sns.core.data.source.analythic.a aVar) {
        f33347d = aVar;
    }

    public final void a(@NotNull GlobalStatePayload globalStatePayload, @NotNull String str) {
        f33349f.put(globalStatePayload, str);
    }

    public final void a(@NotNull GlobalStatePayload globalStatePayload) {
        f33349f.remove(globalStatePayload);
    }
}
