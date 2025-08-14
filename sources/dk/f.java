package dk;

import ak.e;
import ak.g;
import java.util.concurrent.atomic.AtomicLong;
import rj.m;

public final class f<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final m f38192c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f38193d;

    /* renamed from: e  reason: collision with root package name */
    final int f38194e;

    static abstract class a<T> extends kk.a<T> implements rj.f<T>, Runnable {
        private static final long serialVersionUID = -8241002408341274697L;

        /* renamed from: a  reason: collision with root package name */
        final m.c f38195a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f38196b;

        /* renamed from: c  reason: collision with root package name */
        final int f38197c;

        /* renamed from: d  reason: collision with root package name */
        final int f38198d;

        /* renamed from: e  reason: collision with root package name */
        final AtomicLong f38199e = new AtomicLong();

        /* renamed from: f  reason: collision with root package name */
        to.c f38200f;

        /* renamed from: g  reason: collision with root package name */
        g<T> f38201g;

        /* renamed from: h  reason: collision with root package name */
        volatile boolean f38202h;

        /* renamed from: i  reason: collision with root package name */
        volatile boolean f38203i;

        /* renamed from: j  reason: collision with root package name */
        Throwable f38204j;

        /* renamed from: k  reason: collision with root package name */
        int f38205k;

        /* renamed from: l  reason: collision with root package name */
        long f38206l;

        /* renamed from: m  reason: collision with root package name */
        boolean f38207m;

        a(m.c cVar, boolean z10, int i10) {
            this.f38195a = cVar;
            this.f38196b = z10;
            this.f38197c = i10;
            this.f38198d = i10 - (i10 >> 2);
        }

        /* access modifiers changed from: package-private */
        public final boolean a(boolean z10, boolean z11, to.b<?> bVar) {
            if (this.f38202h) {
                clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!this.f38196b) {
                    Throwable th2 = this.f38204j;
                    if (th2 != null) {
                        this.f38202h = true;
                        clear();
                        bVar.onError(th2);
                        this.f38195a.dispose();
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        this.f38202h = true;
                        bVar.onComplete();
                        this.f38195a.dispose();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    this.f38202h = true;
                    Throwable th3 = this.f38204j;
                    if (th3 != null) {
                        bVar.onError(th3);
                    } else {
                        bVar.onComplete();
                    }
                    this.f38195a.dispose();
                    return true;
                }
            }
        }

        public final void cancel() {
            if (!this.f38202h) {
                this.f38202h = true;
                this.f38200f.cancel();
                this.f38195a.dispose();
                if (getAndIncrement() == 0) {
                    this.f38201g.clear();
                }
            }
        }

        public final void clear() {
            this.f38201g.clear();
        }

        /* access modifiers changed from: package-private */
        public abstract void d();

        /* access modifiers changed from: package-private */
        public abstract void e();

        /* access modifiers changed from: package-private */
        public abstract void f();

        /* access modifiers changed from: package-private */
        public final void g() {
            if (getAndIncrement() == 0) {
                this.f38195a.b(this);
            }
        }

        public final boolean isEmpty() {
            return this.f38201g.isEmpty();
        }

        public final void onComplete() {
            if (!this.f38203i) {
                this.f38203i = true;
                g();
            }
        }

        public final void onError(Throwable th2) {
            if (this.f38203i) {
                nk.a.p(th2);
                return;
            }
            this.f38204j = th2;
            this.f38203i = true;
            g();
        }

        public final void onNext(T t10) {
            if (!this.f38203i) {
                if (this.f38205k == 2) {
                    g();
                    return;
                }
                if (!this.f38201g.offer(t10)) {
                    this.f38200f.cancel();
                    this.f38204j = new vj.c("Queue is full?!");
                    this.f38203i = true;
                }
                g();
            }
        }

        public final void request(long j10) {
            if (kk.c.validate(j10)) {
                lk.c.a(this.f38199e, j10);
                g();
            }
        }

        public final int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f38207m = true;
            return 2;
        }

        public final void run() {
            if (this.f38207m) {
                e();
            } else if (this.f38205k == 1) {
                f();
            } else {
                d();
            }
        }
    }

    static final class b<T> extends a<T> {
        private static final long serialVersionUID = 644624475404284533L;

        /* renamed from: n  reason: collision with root package name */
        final ak.a<? super T> f38208n;

        /* renamed from: o  reason: collision with root package name */
        long f38209o;

        b(ak.a<? super T> aVar, m.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.f38208n = aVar;
        }

        public void b(to.c cVar) {
            if (kk.c.validate(this.f38200f, cVar)) {
                this.f38200f = cVar;
                if (cVar instanceof e) {
                    e eVar = (e) cVar;
                    int requestFusion = eVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f38205k = 1;
                        this.f38201g = eVar;
                        this.f38203i = true;
                        this.f38208n.b(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.f38205k = 2;
                        this.f38201g = eVar;
                        this.f38208n.b(this);
                        cVar.request((long) this.f38197c);
                        return;
                    }
                }
                this.f38201g = new hk.a(this.f38197c);
                this.f38208n.b(this);
                cVar.request((long) this.f38197c);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            boolean z10;
            ak.a<? super T> aVar = this.f38208n;
            g<T> gVar = this.f38201g;
            long j10 = this.f38206l;
            long j11 = this.f38209o;
            int i11 = 1;
            while (true) {
                long j12 = this.f38199e.get();
                while (true) {
                    i10 = (j10 > j12 ? 1 : (j10 == j12 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z11 = this.f38203i;
                    try {
                        T poll = gVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!a(z11, z10, aVar)) {
                            if (z10) {
                                break;
                            }
                            if (aVar.c(poll)) {
                                j10++;
                            }
                            j11++;
                            if (j11 == ((long) this.f38198d)) {
                                this.f38200f.request(j11);
                                j11 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        this.f38202h = true;
                        this.f38200f.cancel();
                        gVar.clear();
                        aVar.onError(th2);
                        this.f38195a.dispose();
                        return;
                    }
                }
                if (i10 != 0 || !a(this.f38203i, gVar.isEmpty(), aVar)) {
                    int i12 = get();
                    if (i11 == i12) {
                        this.f38206l = j10;
                        this.f38209o = j11;
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        i11 = i12;
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = 1;
            while (!this.f38202h) {
                boolean z10 = this.f38203i;
                this.f38208n.onNext(null);
                if (z10) {
                    this.f38202h = true;
                    Throwable th2 = this.f38204j;
                    if (th2 != null) {
                        this.f38208n.onError(th2);
                    } else {
                        this.f38208n.onComplete();
                    }
                    this.f38195a.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void f() {
            ak.a<? super T> aVar = this.f38208n;
            g<T> gVar = this.f38201g;
            long j10 = this.f38206l;
            int i10 = 1;
            while (true) {
                long j11 = this.f38199e.get();
                while (j10 != j11) {
                    try {
                        T poll = gVar.poll();
                        if (!this.f38202h) {
                            if (poll == null) {
                                this.f38202h = true;
                                aVar.onComplete();
                                this.f38195a.dispose();
                                return;
                            } else if (aVar.c(poll)) {
                                j10++;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        this.f38202h = true;
                        this.f38200f.cancel();
                        aVar.onError(th2);
                        this.f38195a.dispose();
                        return;
                    }
                }
                if (!this.f38202h) {
                    if (gVar.isEmpty()) {
                        this.f38202h = true;
                        aVar.onComplete();
                        this.f38195a.dispose();
                        return;
                    }
                    int i11 = get();
                    if (i10 == i11) {
                        this.f38206l = j10;
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        i10 = i11;
                    }
                } else {
                    return;
                }
            }
        }

        public T poll() throws Exception {
            T poll = this.f38201g.poll();
            if (!(poll == null || this.f38205k == 1)) {
                long j10 = this.f38209o + 1;
                if (j10 == ((long) this.f38198d)) {
                    this.f38209o = 0;
                    this.f38200f.request(j10);
                } else {
                    this.f38209o = j10;
                }
            }
            return poll;
        }
    }

    static final class c<T> extends a<T> {
        private static final long serialVersionUID = -4547113800637756442L;

        /* renamed from: n  reason: collision with root package name */
        final to.b<? super T> f38210n;

        c(to.b<? super T> bVar, m.c cVar, boolean z10, int i10) {
            super(cVar, z10, i10);
            this.f38210n = bVar;
        }

        public void b(to.c cVar) {
            if (kk.c.validate(this.f38200f, cVar)) {
                this.f38200f = cVar;
                if (cVar instanceof e) {
                    e eVar = (e) cVar;
                    int requestFusion = eVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f38205k = 1;
                        this.f38201g = eVar;
                        this.f38203i = true;
                        this.f38210n.b(this);
                        return;
                    } else if (requestFusion == 2) {
                        this.f38205k = 2;
                        this.f38201g = eVar;
                        this.f38210n.b(this);
                        cVar.request((long) this.f38197c);
                        return;
                    }
                }
                this.f38201g = new hk.a(this.f38197c);
                this.f38210n.b(this);
                cVar.request((long) this.f38197c);
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            boolean z10;
            to.b<? super T> bVar = this.f38210n;
            g<T> gVar = this.f38201g;
            long j10 = this.f38206l;
            int i11 = 1;
            while (true) {
                long j11 = this.f38199e.get();
                while (true) {
                    i10 = (j10 > j11 ? 1 : (j10 == j11 ? 0 : -1));
                    if (i10 == 0) {
                        break;
                    }
                    boolean z11 = this.f38203i;
                    try {
                        T poll = gVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!a(z11, z10, bVar)) {
                            if (z10) {
                                break;
                            }
                            bVar.onNext(poll);
                            j10++;
                            if (j10 == ((long) this.f38198d)) {
                                if (j11 != Long.MAX_VALUE) {
                                    j11 = this.f38199e.addAndGet(-j10);
                                }
                                this.f38200f.request(j10);
                                j10 = 0;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        this.f38202h = true;
                        this.f38200f.cancel();
                        gVar.clear();
                        bVar.onError(th2);
                        this.f38195a.dispose();
                        return;
                    }
                }
                if (i10 != 0 || !a(this.f38203i, gVar.isEmpty(), bVar)) {
                    int i12 = get();
                    if (i11 == i12) {
                        this.f38206l = j10;
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        i11 = i12;
                    }
                } else {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            int i10 = 1;
            while (!this.f38202h) {
                boolean z10 = this.f38203i;
                this.f38210n.onNext(null);
                if (z10) {
                    this.f38202h = true;
                    Throwable th2 = this.f38204j;
                    if (th2 != null) {
                        this.f38210n.onError(th2);
                    } else {
                        this.f38210n.onComplete();
                    }
                    this.f38195a.dispose();
                    return;
                }
                i10 = addAndGet(-i10);
                if (i10 == 0) {
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void f() {
            to.b<? super T> bVar = this.f38210n;
            g<T> gVar = this.f38201g;
            long j10 = this.f38206l;
            int i10 = 1;
            while (true) {
                long j11 = this.f38199e.get();
                while (j10 != j11) {
                    try {
                        T poll = gVar.poll();
                        if (!this.f38202h) {
                            if (poll == null) {
                                this.f38202h = true;
                                bVar.onComplete();
                                this.f38195a.dispose();
                                return;
                            }
                            bVar.onNext(poll);
                            j10++;
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        this.f38202h = true;
                        this.f38200f.cancel();
                        bVar.onError(th2);
                        this.f38195a.dispose();
                        return;
                    }
                }
                if (!this.f38202h) {
                    if (gVar.isEmpty()) {
                        this.f38202h = true;
                        bVar.onComplete();
                        this.f38195a.dispose();
                        return;
                    }
                    int i11 = get();
                    if (i10 == i11) {
                        this.f38206l = j10;
                        i10 = addAndGet(-i10);
                        if (i10 == 0) {
                            return;
                        }
                    } else {
                        i10 = i11;
                    }
                } else {
                    return;
                }
            }
        }

        public T poll() throws Exception {
            T poll = this.f38201g.poll();
            if (!(poll == null || this.f38205k == 1)) {
                long j10 = this.f38206l + 1;
                if (j10 == ((long) this.f38198d)) {
                    this.f38206l = 0;
                    this.f38200f.request(j10);
                } else {
                    this.f38206l = j10;
                }
            }
            return poll;
        }
    }

    public f(rj.e<T> eVar, m mVar, boolean z10, int i10) {
        super(eVar);
        this.f38192c = mVar;
        this.f38193d = z10;
        this.f38194e = i10;
    }

    public void r(to.b<? super T> bVar) {
        m.c a10 = this.f38192c.a();
        if (bVar instanceof ak.a) {
            this.f38176b.q(new b((ak.a) bVar, a10, this.f38193d, this.f38194e));
        } else {
            this.f38176b.q(new c(bVar, a10, this.f38193d, this.f38194e));
        }
    }
}
