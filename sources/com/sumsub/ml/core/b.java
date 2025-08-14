package com.sumsub.ml.core;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.sumsub.ml.core.c;
import com.sumsub.sns.core.analytics.Action;
import com.sumsub.sns.core.common.x0;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.t;
import ln.i;
import ln.m0;
import ln.o1;
import ln.q1;
import org.jetbrains.annotations.NotNull;
import org.tensorflow.lite.InterpreterApi;
import sk.m;
import sk.u;
import sk.y;

@Metadata(bv = {}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000 \u000f*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0005B\u0007¢\u0006\u0004\b5\u00106J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00028\u0000H$¢\u0006\u0004\b\u0005\u0010\fJ\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\rH$J\u001f\u0010\u0005\u001a\u00028\u00012\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H$¢\u0006\u0004\b\u0005\u0010\u0012J!\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00132\u0006\u0010\t\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0014J\u0013\u0010\u0005\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0015J\b\u0010\u0016\u001a\u00020\u0007H\u0004J\u0010\u0010\u0005\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0004H\u0014J\b\u0010\u0019\u001a\u00020\u0018H\u0014R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010#\u001a\u00020\u00108\u0014XD¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R#\u0010)\u001a\n %*\u0004\u0018\u00010$0$8BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010-\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b\u001d\u0010,R\u0014\u00100\u001a\u00020.8$X¤\u0004¢\u0006\u0006\u001a\u0004\b+\u0010/R\u0014\u00104\u001a\u0002018$X¤\u0004¢\u0006\u0006\u001a\u0004\b2\u00103\u0002\u0004\n\u0002\b\u0019¨\u00067"}, d2 = {"Lcom/sumsub/ml/core/b;", "Input", "Output", "Lcom/sumsub/ml/core/c;", "Lorg/tensorflow/lite/InterpreterApi;", "a", "i", "", "j", "input", "", "", "(Ljava/lang/Object;)[Ljava/lang/Object;", "", "", "f", "", "executionTimeMs", "(Ljava/lang/Object;J)Ljava/lang/Object;", "Lcom/sumsub/ml/core/c$a;", "(Ljava/lang/Object;Lkotlin/coroutines/d;)Ljava/lang/Object;", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "finalize", "interpreterApi", "Lorg/tensorflow/lite/InterpreterApi$Options;", "d", "Lcom/sumsub/sns/core/common/x0;", "Lcom/sumsub/sns/core/common/x0;", "timeMeasure", "b", "Lorg/tensorflow/lite/InterpreterApi;", "interpreter", "c", "J", "()J", "executionTimeoutMs", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "Lsk/m;", "h", "()Ljava/util/concurrent/ExecutorService;", "workExecutor", "Lln/o1;", "e", "()Lln/o1;", "coroutineDispatcher", "Lcom/sumsub/ml/core/a;", "()Lcom/sumsub/ml/core/a;", "mlModel", "", "g", "()Ljava/lang/String;", "solutionName", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
public abstract class b<Input, Output> implements c<Input, Output> {
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final a f32529f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final x0 f32530a = new x0();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public InterpreterApi f32531b;

    /* renamed from: c  reason: collision with root package name */
    private final long f32532c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final m f32533d = o.a(new g(this));
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final m f32534e = o.a(new c(this));

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/sumsub/ml/core/b$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "idensic-mobile-sdk-internal-core_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H@"}, d2 = {"Input", "Output", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.ml.core.MlSolution$close$2", f = "MlSolution.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.sumsub.ml.core.b$b  reason: collision with other inner class name */
    static final class C0504b extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f32535a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b<Input, Output> f32536b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0504b(b<Input, Output> bVar, kotlin.coroutines.d<? super C0504b> dVar) {
            super(2, dVar);
            this.f32536b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((C0504b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new C0504b(this.f32536b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object unused = d.f();
            if (this.f32535a == 0) {
                u.b(obj);
                this.f32536b.j();
                InterpreterApi b10 = this.f32536b.f32531b;
                if (b10 != null) {
                    b10.close();
                }
                this.f32536b.f32531b = null;
                return Unit.f39065a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H@"}, d2 = {"Input", "Output", "Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @kotlin.coroutines.jvm.internal.f(c = "com.sumsub.ml.core.MlSolution$finalize$1", f = "MlSolution.kt", l = {96}, m = "invokeSuspend")
    static final class d extends l implements Function2<m0, kotlin.coroutines.d<? super Unit>, Object> {

        /* renamed from: a  reason: collision with root package name */
        int f32538a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b<Input, Output> f32539b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        d(b<Input, Output> bVar, kotlin.coroutines.d<? super d> dVar) {
            super(2, dVar);
            this.f32539b = bVar;
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, kotlin.coroutines.d<? super Unit> dVar) {
            return ((d) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        @NotNull
        public final kotlin.coroutines.d<Unit> create(Object obj, @NotNull kotlin.coroutines.d<?> dVar) {
            return new d(this.f32539b, dVar);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f32538a;
            if (i10 == 0) {
                u.b(obj);
                b<Input, Output> bVar = this.f32539b;
                this.f32538a = 1;
                if (bVar.a((kotlin.coroutines.d<? super Unit>) this) == f10) {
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

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class e extends p implements Function2<m0, kotlin.coroutines.d<? super c.a<Output>>, Object> {
        e(Object obj) {
            super(2, obj, Intrinsics.a.class, "suspendConversion0", "run$suspendConversion0(Lkotlin/jvm/functions/Function1;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        /* renamed from: a */
        public final Object invoke(@NotNull m0 m0Var, @NotNull kotlin.coroutines.d<? super c.a<Output>> dVar) {
            return ((Function1) this.receiver).invoke(m0Var);
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Input", "Output", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "()Ljava/util/concurrent/ExecutorService;"}, k = 3, mv = {1, 7, 1})
    static final class g extends t implements Function0<ExecutorService> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<Input, Output> f32544a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        g(b<Input, Output> bVar) {
            super(0);
            this.f32544a = bVar;
        }

        /* renamed from: a */
        public final ExecutorService invoke() {
            return Executors.newSingleThreadExecutor(new f(this.f32544a));
        }

        /* access modifiers changed from: private */
        public static final Thread a(b bVar, Runnable runnable) {
            return new Thread(runnable, bVar.g() + "Thread");
        }
    }

    /* access modifiers changed from: private */
    public final ExecutorService h() {
        return (ExecutorService) this.f32533d.getValue();
    }

    private final InterpreterApi i() {
        return org.tensorflow.lite.b.b(e().a(), d());
    }

    /* access modifiers changed from: private */
    public final void j() {
        ch.a.a(com.sumsub.sns.core.analytics.f.a(0, 1, (Object) null).a(Action.MlModelExecution).j().a((Pair<String, ? extends Object>[]) new Pair[]{y.a(AppMeasurementSdk.ConditionalUserProperty.NAME, g()), y.a("average", this.f32530a.a()), y.a("median", Long.valueOf(this.f32530a.c())), y.a("p99", Long.valueOf(this.f32530a.e())), y.a("p100", Long.valueOf(this.f32530a.d()))}), false, 1, (Object) null);
        this.f32530a.f();
    }

    /* access modifiers changed from: protected */
    public abstract Output a(Input input, long j10);

    public Object a(Input input, @NotNull kotlin.coroutines.d<? super c.a<Output>> dVar) throws Throwable {
        return i.g(b(), new e(new f(this, input)), dVar);
    }

    public Object a(@NotNull kotlin.coroutines.d<? super Unit> dVar) throws Throwable {
        return a(this, (kotlin.coroutines.d) dVar);
    }

    /* access modifiers changed from: protected */
    public void a(@NotNull InterpreterApi interpreterApi) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Object[] a(Input input);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract a e();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract Map<Integer, Object> f();

    /* access modifiers changed from: protected */
    public final void finalize() {
        Object unused = j.b((CoroutineContext) null, new d(this, (kotlin.coroutines.d<? super d>) null), 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String g();

    @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Input", "Output", "Lln/o1;", "a", "()Lln/o1;"}, k = 3, mv = {1, 7, 1})
    static final class c extends t implements Function0<o1> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<Input, Output> f32537a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        c(b<Input, Output> bVar) {
            super(0);
            this.f32537a = bVar;
        }

        @NotNull
        /* renamed from: a */
        public final o1 invoke() {
            return q1.b(Executors.newSingleThreadExecutor(new d(this.f32537a)));
        }

        /* access modifiers changed from: private */
        public static final Thread a(b bVar, Runnable runnable) {
            return new Thread(runnable, bVar.g() + "CoroutineThread");
        }
    }

    private final o1 b() {
        return (o1) this.f32534e.getValue();
    }

    /* access modifiers changed from: protected */
    public long c() {
        return this.f32532c;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public InterpreterApi.Options d() {
        InterpreterApi.Options options = new InterpreterApi.Options();
        options.setNumThreads(-1);
        options.setCancellable(true);
        return options;
    }

    static /* synthetic */ Object a(b bVar, kotlin.coroutines.d dVar) throws Throwable {
        Object g10 = i.g(bVar.b(), new C0504b(bVar, (kotlin.coroutines.d<? super C0504b>) null), dVar);
        return g10 == d.f() ? g10 : Unit.f39065a;
    }

    @Metadata(bv = {}, d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Input", "Output", "Lln/m0;", "Lcom/sumsub/ml/core/c$a;", "a", "(Lln/m0;)Lcom/sumsub/ml/core/c$a;"}, k = 3, mv = {1, 7, 1})
    static final class f extends t implements Function1<m0, c.a<Output>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ b<Input, Output> f32540a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Input f32541b;

        @Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Input", "Output", "", "a", "()V"}, k = 3, mv = {1, 7, 1})
        static final class a extends t implements Function0<Unit> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ b<Input, Output> f32542a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Input f32543b;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(b<Input, Output> bVar, Input input) {
                super(0);
                this.f32542a = bVar;
                this.f32543b = input;
            }

            public final void a() {
                this.f32542a.a().runForMultipleInputsOutputs(this.f32542a.a(this.f32543b), this.f32542a.f());
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.f39065a;
            }
        }

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(b<Input, Output> bVar, Input input) {
            super(1);
            this.f32540a = bVar;
            this.f32541b = input;
        }

        @NotNull
        /* renamed from: a */
        public final c.a<Output> invoke(@NotNull m0 m0Var) {
            Future submit = this.f32540a.h().submit(new e(this.f32540a, this.f32541b));
            if (this.f32540a.c() <= 0) {
                return (c.a) submit.get();
            }
            try {
                return (c.a) submit.get(this.f32540a.c(), TimeUnit.MILLISECONDS);
            } catch (TimeoutException unused) {
                com.sumsub.log.a aVar = com.sumsub.log.a.f32454a;
                com.sumsub.log.b.b(aVar, "MlSolution", "MlSolution timeout (" + this.f32540a.g() + ')', (Throwable) null, 4, (Object) null);
                return new c.a.d();
            }
        }

        /* access modifiers changed from: private */
        public static final c.a a(b bVar, Object obj) {
            try {
                return new c.a.C0507c(bVar.a(obj, bVar.f32530a.a((Function0<Unit>) new a(bVar, obj))));
            } catch (Throwable th2) {
                com.sumsub.log.b.b(com.sumsub.log.a.f32454a, "MlSolution", "Error while executing ML model", th2);
                return new c.a.C0506a(th2);
            }
        }
    }

    /* access modifiers changed from: private */
    public final InterpreterApi a() {
        InterpreterApi interpreterApi = this.f32531b;
        if (interpreterApi != null) {
            return interpreterApi;
        }
        InterpreterApi i10 = i();
        this.f32531b = i10;
        a(i10);
        return i10;
    }
}
