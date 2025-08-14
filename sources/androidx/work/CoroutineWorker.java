package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.c;
import androidx.work.o;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.h;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.a0;
import ln.c1;
import ln.j0;
import ln.m0;
import ln.n0;
import ln.o0;
import ln.p;
import ln.y1;
import org.jetbrains.annotations.NotNull;
import sk.u;

@Metadata(bv = {}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0013\u0010\u0005\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\b\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\u0006J\u001b\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0007H@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002J\u0006\u0010\u0012\u001a\u00020\u000bR\u001a\u0010\u0014\u001a\u00020\u00138\u0000X\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00188\u0000X\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u001e\u001a\u00020\u001d8\u0016X\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!\u0002\u0004\n\u0002\b\u0019¨\u0006*"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/o;", "Lcom/google/common/util/concurrent/ListenableFuture;", "Landroidx/work/o$a;", "startWork", "doWork", "(Lkotlin/coroutines/d;)Ljava/lang/Object;", "Landroidx/work/h;", "getForegroundInfo", "Landroidx/work/e;", "data", "", "setProgress", "(Landroidx/work/e;Lkotlin/coroutines/d;)Ljava/lang/Object;", "foregroundInfo", "setForeground", "(Landroidx/work/h;Lkotlin/coroutines/d;)Ljava/lang/Object;", "getForegroundInfoAsync", "onStopped", "Lln/a0;", "job", "Lln/a0;", "getJob$work_runtime_ktx_release", "()Lln/a0;", "Landroidx/work/impl/utils/futures/c;", "future", "Landroidx/work/impl/utils/futures/c;", "getFuture$work_runtime_ktx_release", "()Landroidx/work/impl/utils/futures/c;", "Lln/j0;", "coroutineContext", "Lln/j0;", "getCoroutineContext", "()Lln/j0;", "getCoroutineContext$annotations", "()V", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 7, 1})
public abstract class CoroutineWorker extends o {
    @NotNull
    private final j0 coroutineContext;
    @NotNull
    private final c<o.a> future;
    @NotNull
    private final a0 job = e2.b((y1) null, 1, (Object) null);

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "androidx.work.CoroutineWorker$getForegroundInfoAsync$1", f = "CoroutineWorker.kt", l = {134}, m = "invokeSuspend")
    static final class a extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        Object f7314q;

        /* renamed from: r  reason: collision with root package name */
        int f7315r;

        /* renamed from: s  reason: collision with root package name */
        final /* synthetic */ l<h> f7316s;

        /* renamed from: t  reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f7317t;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(l<h> lVar, CoroutineWorker coroutineWorker, d<? super a> dVar) {
            super(2, dVar);
            this.f7316s = lVar;
            this.f7317t = coroutineWorker;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new a(this.f7316s, this.f7317t, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((a) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            l<h> lVar;
            Object f10 = d.f();
            int i10 = this.f7315r;
            if (i10 == 0) {
                u.b(obj);
                l<h> lVar2 = this.f7316s;
                CoroutineWorker coroutineWorker = this.f7317t;
                this.f7314q = lVar2;
                this.f7315r = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == f10) {
                    return f10;
                }
                lVar = lVar2;
                obj = foregroundInfo;
            } else if (i10 == 1) {
                lVar = (l) this.f7314q;
                u.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar.b(obj);
            return Unit.f39065a;
        }
    }

    @Metadata(bv = {}, d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H@"}, d2 = {"Lln/m0;", "", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    @f(c = "androidx.work.CoroutineWorker$startWork$1", f = "CoroutineWorker.kt", l = {68}, m = "invokeSuspend")
    static final class b extends l implements Function2<m0, d<? super Unit>, Object> {

        /* renamed from: q  reason: collision with root package name */
        int f7318q;

        /* renamed from: r  reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f7319r;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        b(CoroutineWorker coroutineWorker, d<? super b> dVar) {
            super(2, dVar);
            this.f7319r = coroutineWorker;
        }

        @NotNull
        public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
            return new b(this.f7319r, dVar);
        }

        public final Object invoke(@NotNull m0 m0Var, d<? super Unit> dVar) {
            return ((b) create(m0Var, dVar)).invokeSuspend(Unit.f39065a);
        }

        public final Object invokeSuspend(@NotNull Object obj) {
            Object f10 = d.f();
            int i10 = this.f7318q;
            if (i10 == 0) {
                u.b(obj);
                CoroutineWorker coroutineWorker = this.f7319r;
                this.f7318q = 1;
                obj = coroutineWorker.doWork(this);
                if (obj == f10) {
                    return f10;
                }
            } else if (i10 == 1) {
                try {
                    u.b(obj);
                } catch (Throwable th2) {
                    this.f7319r.getFuture$work_runtime_ktx_release().p(th2);
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this.f7319r.getFuture$work_runtime_ktx_release().o((o.a) obj);
            return Unit.f39065a;
        }
    }

    public CoroutineWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        c<o.a> s10 = c.s();
        this.future = s10;
        s10.addListener(new d(this), getTaskExecutor().b());
        this.coroutineContext = c1.a();
    }

    /* access modifiers changed from: private */
    public static final void _init_$lambda$0(CoroutineWorker coroutineWorker) {
        if (coroutineWorker.future.isCancelled()) {
            y1.a.a(coroutineWorker.job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }

    static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, d<? super h> dVar) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(@NotNull d<? super o.a> dVar);

    @NotNull
    public j0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(@NotNull d<? super h> dVar) {
        return getForegroundInfo$suspendImpl(this, dVar);
    }

    @NotNull
    public final ListenableFuture<h> getForegroundInfoAsync() {
        a0 b10 = e2.b((y1) null, 1, (Object) null);
        m0 a10 = n0.a(getCoroutineContext().plus(b10));
        l lVar = new l(b10, (c) null, 2, (DefaultConstructorMarker) null);
        y1 unused = k.d(a10, (CoroutineContext) null, (o0) null, new a(lVar, this, (d<? super a>) null), 3, (Object) null);
        return lVar;
    }

    @NotNull
    public final c<o.a> getFuture$work_runtime_ktx_release() {
        return this.future;
    }

    @NotNull
    public final a0 getJob$work_runtime_ktx_release() {
        return this.job;
    }

    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(@NotNull h hVar, @NotNull d<? super Unit> dVar) {
        ListenableFuture<Void> foregroundAsync = setForegroundAsync(hVar);
        if (foregroundAsync.isDone()) {
            try {
                foregroundAsync.get();
            } catch (ExecutionException e10) {
                e = e10;
                Throwable cause = e.getCause();
                if (cause != null) {
                    e = cause;
                }
                throw e;
            }
        } else {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            foregroundAsync.addListener(new m(pVar, foregroundAsync), f.INSTANCE);
            pVar.e(new n(foregroundAsync));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
        }
        return Unit.f39065a;
    }

    public final Object setProgress(@NotNull e eVar, @NotNull d<? super Unit> dVar) {
        ListenableFuture<Void> progressAsync = setProgressAsync(eVar);
        if (progressAsync.isDone()) {
            try {
                progressAsync.get();
            } catch (ExecutionException e10) {
                e = e10;
                Throwable cause = e.getCause();
                if (cause != null) {
                    e = cause;
                }
                throw e;
            }
        } else {
            p pVar = new p(c.d(dVar), 1);
            pVar.C();
            progressAsync.addListener(new m(pVar, progressAsync), f.INSTANCE);
            pVar.e(new n(progressAsync));
            Object z10 = pVar.z();
            if (z10 == d.f()) {
                h.c(dVar);
            }
            if (z10 == d.f()) {
                return z10;
            }
        }
        return Unit.f39065a;
    }

    @NotNull
    public final ListenableFuture<o.a> startWork() {
        y1 unused = k.d(n0.a(getCoroutineContext().plus(this.job)), (CoroutineContext) null, (o0) null, new b(this, (d<? super b>) null), 3, (Object) null);
        return this.future;
    }
}
