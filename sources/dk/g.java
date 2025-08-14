package dk;

import java.util.concurrent.atomic.AtomicLong;
import rj.e;
import rj.f;
import to.b;
import to.c;

public final class g<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final int f38211c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f38212d;

    /* renamed from: e  reason: collision with root package name */
    final boolean f38213e;

    /* renamed from: f  reason: collision with root package name */
    final xj.a f38214f;

    static final class a<T> extends kk.a<T> implements f<T> {
        private static final long serialVersionUID = -2514538129242366402L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38215a;

        /* renamed from: b  reason: collision with root package name */
        final ak.f<T> f38216b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f38217c;

        /* renamed from: d  reason: collision with root package name */
        final xj.a f38218d;

        /* renamed from: e  reason: collision with root package name */
        c f38219e;

        /* renamed from: f  reason: collision with root package name */
        volatile boolean f38220f;

        /* renamed from: g  reason: collision with root package name */
        volatile boolean f38221g;

        /* renamed from: h  reason: collision with root package name */
        Throwable f38222h;

        /* renamed from: i  reason: collision with root package name */
        final AtomicLong f38223i = new AtomicLong();

        /* renamed from: j  reason: collision with root package name */
        boolean f38224j;

        a(b<? super T> bVar, int i10, boolean z10, boolean z11, xj.a aVar) {
            ak.f<T> fVar;
            this.f38215a = bVar;
            this.f38218d = aVar;
            this.f38217c = z11;
            if (z10) {
                fVar = new hk.b<>(i10);
            } else {
                fVar = new hk.a<>(i10);
            }
            this.f38216b = fVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, b<? super T> bVar) {
            if (this.f38220f) {
                this.f38216b.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                if (!this.f38217c) {
                    Throwable th2 = this.f38222h;
                    if (th2 != null) {
                        this.f38216b.clear();
                        bVar.onError(th2);
                        return true;
                    } else if (!z11) {
                        return false;
                    } else {
                        bVar.onComplete();
                        return true;
                    }
                } else if (!z11) {
                    return false;
                } else {
                    Throwable th3 = this.f38222h;
                    if (th3 != null) {
                        bVar.onError(th3);
                    } else {
                        bVar.onComplete();
                    }
                    return true;
                }
            }
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38219e, cVar)) {
                this.f38219e = cVar;
                this.f38215a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public void cancel() {
            if (!this.f38220f) {
                this.f38220f = true;
                this.f38219e.cancel();
                if (getAndIncrement() == 0) {
                    this.f38216b.clear();
                }
            }
        }

        public void clear() {
            this.f38216b.clear();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            int i10;
            boolean z10;
            if (getAndIncrement() == 0) {
                ak.f<T> fVar = this.f38216b;
                b<? super T> bVar = this.f38215a;
                int i11 = 1;
                while (!a(this.f38221g, fVar.isEmpty(), bVar)) {
                    long j10 = this.f38223i.get();
                    long j11 = 0;
                    while (true) {
                        i10 = (j11 > j10 ? 1 : (j11 == j10 ? 0 : -1));
                        if (i10 == 0) {
                            break;
                        }
                        boolean z11 = this.f38221g;
                        T poll = fVar.poll();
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
                            j11++;
                        } else {
                            return;
                        }
                    }
                    if (i10 != 0 || !a(this.f38221g, fVar.isEmpty(), bVar)) {
                        if (!(j11 == 0 || j10 == Long.MAX_VALUE)) {
                            this.f38223i.addAndGet(-j11);
                        }
                        i11 = addAndGet(-i11);
                        if (i11 == 0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        public boolean isEmpty() {
            return this.f38216b.isEmpty();
        }

        public void onComplete() {
            this.f38221g = true;
            if (this.f38224j) {
                this.f38215a.onComplete();
            } else {
                d();
            }
        }

        public void onError(Throwable th2) {
            this.f38222h = th2;
            this.f38221g = true;
            if (this.f38224j) {
                this.f38215a.onError(th2);
            } else {
                d();
            }
        }

        public void onNext(T t10) {
            if (!this.f38216b.offer(t10)) {
                this.f38219e.cancel();
                vj.c cVar = new vj.c("Buffer is full");
                try {
                    this.f38218d.run();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    cVar.initCause(th2);
                }
                onError(cVar);
            } else if (this.f38224j) {
                this.f38215a.onNext(null);
            } else {
                d();
            }
        }

        public T poll() throws Exception {
            return this.f38216b.poll();
        }

        public void request(long j10) {
            if (!this.f38224j && kk.c.validate(j10)) {
                lk.c.a(this.f38223i, j10);
                d();
            }
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f38224j = true;
            return 2;
        }
    }

    public g(e<T> eVar, int i10, boolean z10, boolean z11, xj.a aVar) {
        super(eVar);
        this.f38211c = i10;
        this.f38212d = z10;
        this.f38213e = z11;
        this.f38214f = aVar;
    }

    /* access modifiers changed from: protected */
    public void r(b<? super T> bVar) {
        this.f38176b.q(new a(bVar, this.f38211c, this.f38212d, this.f38213e, this.f38214f));
    }
}
