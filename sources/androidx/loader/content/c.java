package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

abstract class c<Params, Progress, Result> {

    /* renamed from: f  reason: collision with root package name */
    private static final ThreadFactory f6043f;

    /* renamed from: g  reason: collision with root package name */
    private static final BlockingQueue<Runnable> f6044g;

    /* renamed from: h  reason: collision with root package name */
    public static final Executor f6045h;

    /* renamed from: i  reason: collision with root package name */
    private static f f6046i;

    /* renamed from: j  reason: collision with root package name */
    private static volatile Executor f6047j;

    /* renamed from: a  reason: collision with root package name */
    private final h<Params, Result> f6048a;

    /* renamed from: b  reason: collision with root package name */
    private final FutureTask<Result> f6049b;

    /* renamed from: c  reason: collision with root package name */
    private volatile g f6050c = g.PENDING;

    /* renamed from: d  reason: collision with root package name */
    final AtomicBoolean f6051d = new AtomicBoolean();

    /* renamed from: e  reason: collision with root package name */
    final AtomicBoolean f6052e = new AtomicBoolean();

    static class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        private final AtomicInteger f6053a = new AtomicInteger(1);

        a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f6053a.getAndIncrement());
        }
    }

    class b extends h<Params, Result> {
        b() {
        }

        public Result call() throws Exception {
            c.this.f6052e.set(true);
            Result result = null;
            try {
                Process.setThreadPriority(10);
                result = c.this.b(this.f6059a);
                Binder.flushPendingCommands();
                c.this.l(result);
                return result;
            } catch (Throwable th2) {
                c.this.l(result);
                throw th2;
            }
        }
    }

    /* renamed from: androidx.loader.content.c$c  reason: collision with other inner class name */
    class C0088c extends FutureTask<Result> {
        C0088c(Callable callable) {
            super(callable);
        }

        /* access modifiers changed from: protected */
        public void done() {
            try {
                c.this.m(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (CancellationException unused) {
                c.this.m(null);
            } catch (Throwable th2) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th2);
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6056a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                androidx.loader.content.c$g[] r0 = androidx.loader.content.c.g.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6056a = r0
                androidx.loader.content.c$g r1 = androidx.loader.content.c.g.RUNNING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6056a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.loader.content.c$g r1 = androidx.loader.content.c.g.FINISHED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.loader.content.c.d.<clinit>():void");
        }
    }

    private static class e<Data> {

        /* renamed from: a  reason: collision with root package name */
        final c f6057a;

        /* renamed from: b  reason: collision with root package name */
        final Data[] f6058b;

        e(c cVar, Data... dataArr) {
            this.f6057a = cVar;
            this.f6058b = dataArr;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                eVar.f6057a.d(eVar.f6058b[0]);
            } else if (i10 == 2) {
                eVar.f6057a.k(eVar.f6058b);
            }
        }
    }

    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    private static abstract class h<Params, Result> implements Callable<Result> {

        /* renamed from: a  reason: collision with root package name */
        Params[] f6059a;

        h() {
        }
    }

    static {
        a aVar = new a();
        f6043f = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f6044g = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f6045h = threadPoolExecutor;
        f6047j = threadPoolExecutor;
    }

    c() {
        b bVar = new b();
        this.f6048a = bVar;
        this.f6049b = new C0088c(bVar);
    }

    private static Handler e() {
        f fVar;
        synchronized (c.class) {
            if (f6046i == null) {
                f6046i = new f();
            }
            fVar = f6046i;
        }
        return fVar;
    }

    public final boolean a(boolean z10) {
        this.f6051d.set(true);
        return this.f6049b.cancel(z10);
    }

    /* access modifiers changed from: protected */
    public abstract Result b(Params... paramsArr);

    public final c<Params, Progress, Result> c(Executor executor, Params... paramsArr) {
        if (this.f6050c != g.PENDING) {
            int i10 = d.f6056a[this.f6050c.ordinal()];
            if (i10 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            } else if (i10 != 2) {
                throw new IllegalStateException("We should never reach this state");
            } else {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        } else {
            this.f6050c = g.RUNNING;
            j();
            this.f6048a.f6059a = paramsArr;
            executor.execute(this.f6049b);
            return this;
        }
    }

    /* access modifiers changed from: package-private */
    public void d(Result result) {
        if (f()) {
            h(result);
        } else {
            i(result);
        }
        this.f6050c = g.FINISHED;
    }

    public final boolean f() {
        return this.f6051d.get();
    }

    /* access modifiers changed from: protected */
    public void g() {
    }

    /* access modifiers changed from: protected */
    public void h(Result result) {
        g();
    }

    /* access modifiers changed from: protected */
    public void i(Result result) {
    }

    /* access modifiers changed from: protected */
    public void j() {
    }

    /* access modifiers changed from: protected */
    public void k(Progress... progressArr) {
    }

    /* access modifiers changed from: package-private */
    public Result l(Result result) {
        e().obtainMessage(1, new e(this, result)).sendToTarget();
        return result;
    }

    /* access modifiers changed from: package-private */
    public void m(Result result) {
        if (!this.f6052e.get()) {
            l(result);
        }
    }
}
