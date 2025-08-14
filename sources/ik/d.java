package ik;

import androidx.camera.view.h;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rj.m;

public final class d extends m {

    /* renamed from: d  reason: collision with root package name */
    static final g f38793d;

    /* renamed from: e  reason: collision with root package name */
    static final g f38794e;

    /* renamed from: f  reason: collision with root package name */
    private static final long f38795f = Long.getLong("rx2.io-keep-alive-time", 60).longValue();

    /* renamed from: g  reason: collision with root package name */
    private static final TimeUnit f38796g = TimeUnit.SECONDS;

    /* renamed from: h  reason: collision with root package name */
    static final c f38797h;

    /* renamed from: i  reason: collision with root package name */
    static final a f38798i;

    /* renamed from: b  reason: collision with root package name */
    final ThreadFactory f38799b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<a> f38800c;

    static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final long f38801a;

        /* renamed from: b  reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f38802b;

        /* renamed from: c  reason: collision with root package name */
        final uj.a f38803c;

        /* renamed from: d  reason: collision with root package name */
        private final ScheduledExecutorService f38804d;

        /* renamed from: e  reason: collision with root package name */
        private final Future<?> f38805e;

        /* renamed from: f  reason: collision with root package name */
        private final ThreadFactory f38806f;

        a(long j10, TimeUnit timeUnit, ThreadFactory threadFactory) {
            long j11;
            ScheduledFuture<?> scheduledFuture;
            if (timeUnit != null) {
                j11 = timeUnit.toNanos(j10);
            } else {
                j11 = 0;
            }
            long j12 = j11;
            this.f38801a = j12;
            this.f38802b = new ConcurrentLinkedQueue<>();
            this.f38803c = new uj.a();
            this.f38806f = threadFactory;
            ScheduledExecutorService scheduledExecutorService = null;
            if (timeUnit != null) {
                scheduledExecutorService = Executors.newScheduledThreadPool(1, d.f38794e);
                scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(this, j12, j12, TimeUnit.NANOSECONDS);
            } else {
                scheduledFuture = null;
            }
            this.f38804d = scheduledExecutorService;
            this.f38805e = scheduledFuture;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (!this.f38802b.isEmpty()) {
                long c10 = c();
                Iterator<c> it = this.f38802b.iterator();
                while (it.hasNext()) {
                    c next = it.next();
                    if (next.i() > c10) {
                        return;
                    }
                    if (this.f38802b.remove(next)) {
                        this.f38803c.c(next);
                    }
                }
            }
        }

        /* access modifiers changed from: package-private */
        public c b() {
            if (this.f38803c.isDisposed()) {
                return d.f38797h;
            }
            while (!this.f38802b.isEmpty()) {
                c poll = this.f38802b.poll();
                if (poll != null) {
                    return poll;
                }
            }
            c cVar = new c(this.f38806f);
            this.f38803c.b(cVar);
            return cVar;
        }

        /* access modifiers changed from: package-private */
        public long c() {
            return System.nanoTime();
        }

        /* access modifiers changed from: package-private */
        public void d(c cVar) {
            cVar.j(c() + this.f38801a);
            this.f38802b.offer(cVar);
        }

        /* access modifiers changed from: package-private */
        public void e() {
            this.f38803c.dispose();
            Future<?> future = this.f38805e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f38804d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }

        public void run() {
            a();
        }
    }

    static final class b extends m.c {

        /* renamed from: a  reason: collision with root package name */
        private final uj.a f38807a;

        /* renamed from: b  reason: collision with root package name */
        private final a f38808b;

        /* renamed from: c  reason: collision with root package name */
        private final c f38809c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicBoolean f38810d = new AtomicBoolean();

        b(a aVar) {
            this.f38808b = aVar;
            this.f38807a = new uj.a();
            this.f38809c = aVar.b();
        }

        public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (this.f38807a.isDisposed()) {
                return yj.c.INSTANCE;
            }
            return this.f38809c.e(runnable, j10, timeUnit, this.f38807a);
        }

        public void dispose() {
            if (this.f38810d.compareAndSet(false, true)) {
                this.f38807a.dispose();
                this.f38808b.d(this.f38809c);
            }
        }

        public boolean isDisposed() {
            return this.f38810d.get();
        }
    }

    static final class c extends f {

        /* renamed from: c  reason: collision with root package name */
        private long f38811c = 0;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }

        public long i() {
            return this.f38811c;
        }

        public void j(long j10) {
            this.f38811c = j10;
        }
    }

    static {
        c cVar = new c(new g("RxCachedThreadSchedulerShutdown"));
        f38797h = cVar;
        cVar.dispose();
        int max = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        g gVar = new g("RxCachedThreadScheduler", max);
        f38793d = gVar;
        f38794e = new g("RxCachedWorkerPoolEvictor", max);
        a aVar = new a(0, (TimeUnit) null, gVar);
        f38798i = aVar;
        aVar.e();
    }

    public d() {
        this(f38793d);
    }

    public m.c a() {
        return new b(this.f38800c.get());
    }

    public void e() {
        a aVar = new a(f38795f, f38796g, this.f38799b);
        if (!h.a(this.f38800c, f38798i, aVar)) {
            aVar.e();
        }
    }

    public d(ThreadFactory threadFactory) {
        this.f38799b = threadFactory;
        this.f38800c = new AtomicReference<>(f38798i);
        e();
    }
}
