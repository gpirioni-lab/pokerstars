package ik;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import rj.m;

public final class m extends rj.m {

    /* renamed from: b  reason: collision with root package name */
    private static final m f38837b = new m();

    static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final Runnable f38838a;

        /* renamed from: b  reason: collision with root package name */
        private final c f38839b;

        /* renamed from: c  reason: collision with root package name */
        private final long f38840c;

        a(Runnable runnable, c cVar, long j10) {
            this.f38838a = runnable;
            this.f38839b = cVar;
            this.f38840c = j10;
        }

        public void run() {
            if (!this.f38839b.f38848d) {
                long a10 = this.f38839b.a(TimeUnit.MILLISECONDS);
                long j10 = this.f38840c;
                if (j10 > a10) {
                    try {
                        Thread.sleep(j10 - a10);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        nk.a.p(e10);
                        return;
                    }
                }
                if (!this.f38839b.f38848d) {
                    this.f38838a.run();
                }
            }
        }
    }

    static final class b implements Comparable<b> {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f38841a;

        /* renamed from: b  reason: collision with root package name */
        final long f38842b;

        /* renamed from: c  reason: collision with root package name */
        final int f38843c;

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f38844d;

        b(Runnable runnable, Long l10, int i10) {
            this.f38841a = runnable;
            this.f38842b = l10.longValue();
            this.f38843c = i10;
        }

        /* renamed from: a */
        public int compareTo(b bVar) {
            int b10 = zj.b.b(this.f38842b, bVar.f38842b);
            if (b10 == 0) {
                return zj.b.a(this.f38843c, bVar.f38843c);
            }
            return b10;
        }
    }

    static final class c extends m.c {

        /* renamed from: a  reason: collision with root package name */
        final PriorityBlockingQueue<b> f38845a = new PriorityBlockingQueue<>();

        /* renamed from: b  reason: collision with root package name */
        private final AtomicInteger f38846b = new AtomicInteger();

        /* renamed from: c  reason: collision with root package name */
        final AtomicInteger f38847c = new AtomicInteger();

        /* renamed from: d  reason: collision with root package name */
        volatile boolean f38848d;

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final b f38849a;

            a(b bVar) {
                this.f38849a = bVar;
            }

            public void run() {
                this.f38849a.f38844d = true;
                c.this.f38845a.remove(this.f38849a);
            }
        }

        c() {
        }

        public uj.b b(Runnable runnable) {
            return e(runnable, a(TimeUnit.MILLISECONDS));
        }

        public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            long a10 = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j10);
            return e(new a(runnable, this, a10), a10);
        }

        public void dispose() {
            this.f38848d = true;
        }

        /* access modifiers changed from: package-private */
        public uj.b e(Runnable runnable, long j10) {
            if (this.f38848d) {
                return yj.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j10), this.f38847c.incrementAndGet());
            this.f38845a.add(bVar);
            if (this.f38846b.getAndIncrement() != 0) {
                return uj.c.c(new a(bVar));
            }
            int i10 = 1;
            while (!this.f38848d) {
                b poll = this.f38845a.poll();
                if (poll == null) {
                    i10 = this.f38846b.addAndGet(-i10);
                    if (i10 == 0) {
                        return yj.c.INSTANCE;
                    }
                } else if (!poll.f38844d) {
                    poll.f38841a.run();
                }
            }
            this.f38845a.clear();
            return yj.c.INSTANCE;
        }

        public boolean isDisposed() {
            return this.f38848d;
        }
    }

    m() {
    }

    public static m e() {
        return f38837b;
    }

    public m.c a() {
        return new c();
    }

    public uj.b b(Runnable runnable) {
        nk.a.r(runnable).run();
        return yj.c.INSTANCE;
    }

    public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j10);
            nk.a.r(runnable).run();
        } catch (InterruptedException e10) {
            Thread.currentThread().interrupt();
            nk.a.p(e10);
        }
        return yj.c.INSTANCE;
    }
}
