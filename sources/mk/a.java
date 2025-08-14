package mk;

import lk.g;
import rj.l;
import uj.b;

public final class a<T> implements l<T>, b {

    /* renamed from: a  reason: collision with root package name */
    final l<? super T> f39361a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f39362b;

    /* renamed from: c  reason: collision with root package name */
    b f39363c;

    /* renamed from: d  reason: collision with root package name */
    boolean f39364d;

    /* renamed from: e  reason: collision with root package name */
    lk.a<Object> f39365e;

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f39366f;

    public a(l<? super T> lVar) {
        this(lVar, false);
    }

    public void a(b bVar) {
        if (yj.b.validate(this.f39363c, bVar)) {
            this.f39363c = bVar;
            this.f39361a.a(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        lk.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.f39365e;
                if (aVar == null) {
                    this.f39364d = false;
                    return;
                }
                this.f39365e = null;
            }
        } while (!aVar.a(this.f39361a));
    }

    public void dispose() {
        this.f39363c.dispose();
    }

    public boolean isDisposed() {
        return this.f39363c.isDisposed();
    }

    public void onComplete() {
        if (!this.f39366f) {
            synchronized (this) {
                if (!this.f39366f) {
                    if (this.f39364d) {
                        lk.a<Object> aVar = this.f39365e;
                        if (aVar == null) {
                            aVar = new lk.a<>(4);
                            this.f39365e = aVar;
                        }
                        aVar.b(g.complete());
                        return;
                    }
                    this.f39366f = true;
                    this.f39364d = true;
                    this.f39361a.onComplete();
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0031, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0038, code lost:
        if (r1 == false) goto L_0x003e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003a, code lost:
        nk.a.p(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x003d, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003e, code lost:
        r2.f39361a.onError(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0043, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onError(java.lang.Throwable r3) {
        /*
            r2 = this;
            boolean r0 = r2.f39366f
            if (r0 == 0) goto L_0x0008
            nk.a.p(r3)
            return
        L_0x0008:
            monitor-enter(r2)
            boolean r0 = r2.f39366f     // Catch:{ all -> 0x0044 }
            r1 = 1
            if (r0 == 0) goto L_0x000f
            goto L_0x0037
        L_0x000f:
            boolean r0 = r2.f39364d     // Catch:{ all -> 0x0044 }
            if (r0 == 0) goto L_0x0032
            r2.f39366f = r1     // Catch:{ all -> 0x0044 }
            lk.a<java.lang.Object> r0 = r2.f39365e     // Catch:{ all -> 0x0044 }
            if (r0 != 0) goto L_0x0021
            lk.a r0 = new lk.a     // Catch:{ all -> 0x0044 }
            r1 = 4
            r0.<init>(r1)     // Catch:{ all -> 0x0044 }
            r2.f39365e = r0     // Catch:{ all -> 0x0044 }
        L_0x0021:
            java.lang.Object r3 = lk.g.error(r3)     // Catch:{ all -> 0x0044 }
            boolean r1 = r2.f39362b     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x002d
            r0.b(r3)     // Catch:{ all -> 0x0044 }
            goto L_0x0030
        L_0x002d:
            r0.d(r3)     // Catch:{ all -> 0x0044 }
        L_0x0030:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            return
        L_0x0032:
            r2.f39366f = r1     // Catch:{ all -> 0x0044 }
            r2.f39364d = r1     // Catch:{ all -> 0x0044 }
            r1 = 0
        L_0x0037:
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            if (r1 == 0) goto L_0x003e
            nk.a.p(r3)
            return
        L_0x003e:
            rj.l<? super T> r0 = r2.f39361a
            r0.onError(r3)
            return
        L_0x0044:
            r3 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0044 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: mk.a.onError(java.lang.Throwable):void");
    }

    public void onNext(T t10) {
        if (!this.f39366f) {
            if (t10 == null) {
                this.f39363c.dispose();
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            synchronized (this) {
                if (!this.f39366f) {
                    if (this.f39364d) {
                        lk.a<Object> aVar = this.f39365e;
                        if (aVar == null) {
                            aVar = new lk.a<>(4);
                            this.f39365e = aVar;
                        }
                        aVar.b(g.next(t10));
                        return;
                    }
                    this.f39364d = true;
                    this.f39361a.onNext(t10);
                    b();
                }
            }
        }
    }

    public a(l<? super T> lVar, boolean z10) {
        this.f39361a = lVar;
        this.f39362b = z10;
    }
}
