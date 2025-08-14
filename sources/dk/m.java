package dk;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rj.e;
import rj.f;
import rj.m;
import to.b;
import to.c;

public final class m<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final rj.m f38274c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f38275d;

    static final class a<T> extends AtomicReference<Thread> implements f<T>, c, Runnable {
        private static final long serialVersionUID = 8094547886072529208L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38276a;

        /* renamed from: b  reason: collision with root package name */
        final m.c f38277b;

        /* renamed from: c  reason: collision with root package name */
        final AtomicReference<c> f38278c = new AtomicReference<>();

        /* renamed from: d  reason: collision with root package name */
        final AtomicLong f38279d = new AtomicLong();

        /* renamed from: e  reason: collision with root package name */
        final boolean f38280e;

        /* renamed from: f  reason: collision with root package name */
        to.a<T> f38281f;

        /* renamed from: dk.m$a$a  reason: collision with other inner class name */
        static final class C0661a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final c f38282a;

            /* renamed from: b  reason: collision with root package name */
            final long f38283b;

            C0661a(c cVar, long j10) {
                this.f38282a = cVar;
                this.f38283b = j10;
            }

            public void run() {
                this.f38282a.request(this.f38283b);
            }
        }

        a(b<? super T> bVar, m.c cVar, to.a<T> aVar, boolean z10) {
            this.f38276a = bVar;
            this.f38277b = cVar;
            this.f38281f = aVar;
            this.f38280e = !z10;
        }

        /* access modifiers changed from: package-private */
        public void a(long j10, c cVar) {
            if (this.f38280e || Thread.currentThread() == get()) {
                cVar.request(j10);
            } else {
                this.f38277b.b(new C0661a(cVar, j10));
            }
        }

        public void b(c cVar) {
            if (kk.c.setOnce(this.f38278c, cVar)) {
                long andSet = this.f38279d.getAndSet(0);
                if (andSet != 0) {
                    a(andSet, cVar);
                }
            }
        }

        public void cancel() {
            kk.c.cancel(this.f38278c);
            this.f38277b.dispose();
        }

        public void onComplete() {
            this.f38276a.onComplete();
            this.f38277b.dispose();
        }

        public void onError(Throwable th2) {
            this.f38276a.onError(th2);
            this.f38277b.dispose();
        }

        public void onNext(T t10) {
            this.f38276a.onNext(t10);
        }

        public void request(long j10) {
            if (kk.c.validate(j10)) {
                c cVar = this.f38278c.get();
                if (cVar != null) {
                    a(j10, cVar);
                    return;
                }
                lk.c.a(this.f38279d, j10);
                c cVar2 = this.f38278c.get();
                if (cVar2 != null) {
                    long andSet = this.f38279d.getAndSet(0);
                    if (andSet != 0) {
                        a(andSet, cVar2);
                    }
                }
            }
        }

        public void run() {
            lazySet(Thread.currentThread());
            to.a<T> aVar = this.f38281f;
            this.f38281f = null;
            aVar.a(this);
        }
    }

    public m(e<T> eVar, rj.m mVar, boolean z10) {
        super(eVar);
        this.f38274c = mVar;
        this.f38275d = z10;
    }

    public void r(b<? super T> bVar) {
        m.c a10 = this.f38274c.a();
        a aVar = new a(bVar, a10, this.f38176b, this.f38275d);
        bVar.b(aVar);
        a10.b(aVar);
    }
}
