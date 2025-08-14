package rj;

import ik.f;
import java.util.concurrent.TimeUnit;
import lk.e;

public abstract class m {

    /* renamed from: a  reason: collision with root package name */
    static final long f39673a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    static final class a implements uj.b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f39674a;

        /* renamed from: b  reason: collision with root package name */
        final c f39675b;

        /* renamed from: c  reason: collision with root package name */
        Thread f39676c;

        a(Runnable runnable, c cVar) {
            this.f39674a = runnable;
            this.f39675b = cVar;
        }

        public void dispose() {
            if (this.f39676c == Thread.currentThread()) {
                c cVar = this.f39675b;
                if (cVar instanceof f) {
                    ((f) cVar).h();
                    return;
                }
            }
            this.f39675b.dispose();
        }

        public boolean isDisposed() {
            return this.f39675b.isDisposed();
        }

        public void run() {
            this.f39676c = Thread.currentThread();
            try {
                this.f39674a.run();
            } finally {
                dispose();
                this.f39676c = null;
            }
        }
    }

    static final class b implements uj.b, Runnable {

        /* renamed from: a  reason: collision with root package name */
        final Runnable f39677a;

        /* renamed from: b  reason: collision with root package name */
        final c f39678b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f39679c;

        b(Runnable runnable, c cVar) {
            this.f39677a = runnable;
            this.f39678b = cVar;
        }

        public void dispose() {
            this.f39679c = true;
            this.f39678b.dispose();
        }

        public boolean isDisposed() {
            return this.f39679c;
        }

        public void run() {
            if (!this.f39679c) {
                try {
                    this.f39677a.run();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    this.f39678b.dispose();
                    throw e.c(th2);
                }
            }
        }
    }

    public static abstract class c implements uj.b {

        final class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final Runnable f39680a;

            /* renamed from: b  reason: collision with root package name */
            final yj.f f39681b;

            /* renamed from: c  reason: collision with root package name */
            final long f39682c;

            /* renamed from: d  reason: collision with root package name */
            long f39683d;

            /* renamed from: e  reason: collision with root package name */
            long f39684e;

            /* renamed from: f  reason: collision with root package name */
            long f39685f;

            a(long j10, Runnable runnable, long j11, yj.f fVar, long j12) {
                this.f39680a = runnable;
                this.f39681b = fVar;
                this.f39682c = j12;
                this.f39684e = j11;
                this.f39685f = j10;
            }

            public void run() {
                long j10;
                this.f39680a.run();
                if (!this.f39681b.isDisposed()) {
                    c cVar = c.this;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long a10 = cVar.a(timeUnit);
                    long j11 = m.f39673a;
                    long j12 = this.f39684e;
                    if (a10 + j11 >= j12) {
                        long j13 = this.f39682c;
                        if (a10 < j12 + j13 + j11) {
                            long j14 = this.f39685f;
                            long j15 = this.f39683d + 1;
                            this.f39683d = j15;
                            j10 = j14 + (j15 * j13);
                            this.f39684e = a10;
                            this.f39681b.a(c.this.c(this, j10 - a10, timeUnit));
                        }
                    }
                    long j16 = this.f39682c;
                    long j17 = a10 + j16;
                    long j18 = this.f39683d + 1;
                    this.f39683d = j18;
                    this.f39685f = j17 - (j16 * j18);
                    j10 = j17;
                    this.f39684e = a10;
                    this.f39681b.a(c.this.c(this, j10 - a10, timeUnit));
                }
            }
        }

        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }

        public uj.b b(Runnable runnable) {
            return c(runnable, 0, TimeUnit.NANOSECONDS);
        }

        public abstract uj.b c(Runnable runnable, long j10, TimeUnit timeUnit);

        public uj.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            long j12 = j10;
            TimeUnit timeUnit2 = timeUnit;
            yj.f fVar = new yj.f();
            yj.f fVar2 = new yj.f(fVar);
            Runnable r10 = nk.a.r(runnable);
            long nanos = timeUnit2.toNanos(j11);
            long a10 = a(TimeUnit.NANOSECONDS);
            yj.f fVar3 = fVar;
            a aVar = r0;
            a aVar2 = new a(a10 + timeUnit2.toNanos(j12), r10, a10, fVar2, nanos);
            uj.b c10 = c(aVar, j12, timeUnit2);
            if (c10 == yj.c.INSTANCE) {
                return c10;
            }
            fVar3.a(c10);
            return fVar2;
        }
    }

    public abstract c a();

    public uj.b b(Runnable runnable) {
        return c(runnable, 0, TimeUnit.NANOSECONDS);
    }

    public uj.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        c a10 = a();
        a aVar = new a(nk.a.r(runnable), a10);
        a10.c(aVar, j10, timeUnit);
        return aVar;
    }

    public uj.b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        c a10 = a();
        b bVar = new b(nk.a.r(runnable), a10);
        uj.b d10 = a10.d(bVar, j10, j11, timeUnit);
        if (d10 == yj.c.INSTANCE) {
            return d10;
        }
        return bVar;
    }
}
