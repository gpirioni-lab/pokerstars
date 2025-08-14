package dk;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rj.e;
import rj.f;
import rj.m;
import to.c;
import xj.d;

public final class l<T> extends e<T> {

    /* renamed from: b  reason: collision with root package name */
    final wj.a<T> f38259b;

    /* renamed from: c  reason: collision with root package name */
    final int f38260c;

    /* renamed from: d  reason: collision with root package name */
    final long f38261d;

    /* renamed from: e  reason: collision with root package name */
    final TimeUnit f38262e;

    /* renamed from: f  reason: collision with root package name */
    final m f38263f;

    /* renamed from: g  reason: collision with root package name */
    a f38264g;

    static final class a extends AtomicReference<uj.b> implements Runnable, d<uj.b> {
        private static final long serialVersionUID = -4552101107598366241L;

        /* renamed from: a  reason: collision with root package name */
        final l<?> f38265a;

        /* renamed from: b  reason: collision with root package name */
        uj.b f38266b;

        /* renamed from: c  reason: collision with root package name */
        long f38267c;

        /* renamed from: d  reason: collision with root package name */
        boolean f38268d;

        /* renamed from: e  reason: collision with root package name */
        boolean f38269e;

        a(l<?> lVar) {
            this.f38265a = lVar;
        }

        /* renamed from: a */
        public void accept(uj.b bVar) throws Exception {
            yj.b.replace(this, bVar);
            synchronized (this.f38265a) {
                if (this.f38269e) {
                    ((yj.e) this.f38265a.f38259b).a(bVar);
                }
            }
        }

        public void run() {
            this.f38265a.w(this);
        }
    }

    static final class b<T> extends AtomicBoolean implements f<T>, c {
        private static final long serialVersionUID = -7419642935409022375L;

        /* renamed from: a  reason: collision with root package name */
        final to.b<? super T> f38270a;

        /* renamed from: b  reason: collision with root package name */
        final l<T> f38271b;

        /* renamed from: c  reason: collision with root package name */
        final a f38272c;

        /* renamed from: d  reason: collision with root package name */
        c f38273d;

        b(to.b<? super T> bVar, l<T> lVar, a aVar) {
            this.f38270a = bVar;
            this.f38271b = lVar;
            this.f38272c = aVar;
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38273d, cVar)) {
                this.f38273d = cVar;
                this.f38270a.b(this);
            }
        }

        public void cancel() {
            this.f38273d.cancel();
            if (compareAndSet(false, true)) {
                this.f38271b.u(this.f38272c);
            }
        }

        public void onComplete() {
            if (compareAndSet(false, true)) {
                this.f38271b.v(this.f38272c);
                this.f38270a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (compareAndSet(false, true)) {
                this.f38271b.v(this.f38272c);
                this.f38270a.onError(th2);
                return;
            }
            nk.a.p(th2);
        }

        public void onNext(T t10) {
            this.f38270a.onNext(t10);
        }

        public void request(long j10) {
            this.f38273d.request(j10);
        }
    }

    public l(wj.a<T> aVar) {
        this(aVar, 1, 0, TimeUnit.NANOSECONDS, ok.a.c());
    }

    /* access modifiers changed from: protected */
    public void r(to.b<? super T> bVar) {
        a aVar;
        boolean z10;
        uj.b bVar2;
        synchronized (this) {
            aVar = this.f38264g;
            if (aVar == null) {
                aVar = new a(this);
                this.f38264g = aVar;
            }
            long j10 = aVar.f38267c;
            if (j10 == 0 && (bVar2 = aVar.f38266b) != null) {
                bVar2.dispose();
            }
            long j11 = j10 + 1;
            aVar.f38267c = j11;
            z10 = true;
            if (aVar.f38268d || j11 != ((long) this.f38260c)) {
                z10 = false;
            } else {
                aVar.f38268d = true;
            }
        }
        this.f38259b.q(new b(bVar, this, aVar));
        if (z10) {
            this.f38259b.u(aVar);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003e, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u(dk.l.a r6) {
        /*
            r5 = this;
            monitor-enter(r5)
            dk.l$a r0 = r5.f38264g     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x003d
            if (r0 == r6) goto L_0x0008
            goto L_0x003d
        L_0x0008:
            long r0 = r6.f38267c     // Catch:{ all -> 0x003f }
            r2 = 1
            long r0 = r0 - r2
            r6.f38267c = r0     // Catch:{ all -> 0x003f }
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x003b
            boolean r0 = r6.f38268d     // Catch:{ all -> 0x003f }
            if (r0 != 0) goto L_0x001a
            goto L_0x003b
        L_0x001a:
            long r0 = r5.f38261d     // Catch:{ all -> 0x003f }
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 != 0) goto L_0x0025
            r5.w(r6)     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x0025:
            yj.f r0 = new yj.f     // Catch:{ all -> 0x003f }
            r0.<init>()     // Catch:{ all -> 0x003f }
            r6.f38266b = r0     // Catch:{ all -> 0x003f }
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            rj.m r1 = r5.f38263f
            long r2 = r5.f38261d
            java.util.concurrent.TimeUnit r4 = r5.f38262e
            uj.b r6 = r1.c(r6, r2, r4)
            r0.a(r6)
            return
        L_0x003b:
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x003d:
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            return
        L_0x003f:
            r6 = move-exception
            monitor-exit(r5)     // Catch:{ all -> 0x003f }
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: dk.l.u(dk.l$a):void");
    }

    /* access modifiers changed from: package-private */
    public void v(a aVar) {
        synchronized (this) {
            a aVar2 = this.f38264g;
            if (aVar2 != null && aVar2 == aVar) {
                this.f38264g = null;
                uj.b bVar = aVar.f38266b;
                if (bVar != null) {
                    bVar.dispose();
                }
            }
            long j10 = aVar.f38267c - 1;
            aVar.f38267c = j10;
            if (j10 == 0) {
                wj.a<T> aVar3 = this.f38259b;
                if (aVar3 instanceof uj.b) {
                    ((uj.b) aVar3).dispose();
                } else if (aVar3 instanceof yj.e) {
                    ((yj.e) aVar3).a((uj.b) aVar.get());
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void w(a aVar) {
        synchronized (this) {
            if (aVar.f38267c == 0 && aVar == this.f38264g) {
                this.f38264g = null;
                uj.b bVar = (uj.b) aVar.get();
                yj.b.dispose(aVar);
                wj.a<T> aVar2 = this.f38259b;
                if (aVar2 instanceof uj.b) {
                    ((uj.b) aVar2).dispose();
                } else if (aVar2 instanceof yj.e) {
                    if (bVar == null) {
                        aVar.f38269e = true;
                    } else {
                        ((yj.e) aVar2).a(bVar);
                    }
                }
            }
        }
    }

    public l(wj.a<T> aVar, int i10, long j10, TimeUnit timeUnit, m mVar) {
        this.f38259b = aVar;
        this.f38260c = i10;
        this.f38261d = j10;
        this.f38262e = timeUnit;
        this.f38263f = mVar;
    }
}
