package gk;

import ak.c;
import ak.g;
import bk.b;
import rj.k;
import rj.l;
import rj.m;

public final class m<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final rj.m f38547b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f38548c;

    /* renamed from: d  reason: collision with root package name */
    final int f38549d;

    static final class a<T> extends b<T> implements l<T>, Runnable {
        private static final long serialVersionUID = 6576896619930983584L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38550a;

        /* renamed from: b  reason: collision with root package name */
        final m.c f38551b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f38552c;

        /* renamed from: d  reason: collision with root package name */
        final int f38553d;

        /* renamed from: e  reason: collision with root package name */
        g<T> f38554e;

        /* renamed from: f  reason: collision with root package name */
        uj.b f38555f;

        /* renamed from: g  reason: collision with root package name */
        Throwable f38556g;

        /* renamed from: h  reason: collision with root package name */
        volatile boolean f38557h;

        /* renamed from: i  reason: collision with root package name */
        volatile boolean f38558i;

        /* renamed from: j  reason: collision with root package name */
        int f38559j;

        /* renamed from: k  reason: collision with root package name */
        boolean f38560k;

        a(l<? super T> lVar, m.c cVar, boolean z10, int i10) {
            this.f38550a = lVar;
            this.f38551b = cVar;
            this.f38552c = z10;
            this.f38553d = i10;
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38555f, bVar)) {
                this.f38555f = bVar;
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int requestFusion = cVar.requestFusion(7);
                    if (requestFusion == 1) {
                        this.f38559j = requestFusion;
                        this.f38554e = cVar;
                        this.f38557h = true;
                        this.f38550a.a(this);
                        e();
                        return;
                    } else if (requestFusion == 2) {
                        this.f38559j = requestFusion;
                        this.f38554e = cVar;
                        this.f38550a.a(this);
                        return;
                    }
                }
                this.f38554e = new hk.b(this.f38553d);
                this.f38550a.a(this);
            }
        }

        /* access modifiers changed from: package-private */
        public boolean b(boolean z10, boolean z11, l<? super T> lVar) {
            if (this.f38558i) {
                this.f38554e.clear();
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th2 = this.f38556g;
                if (this.f38552c) {
                    if (!z11) {
                        return false;
                    }
                    this.f38558i = true;
                    if (th2 != null) {
                        lVar.onError(th2);
                    } else {
                        lVar.onComplete();
                    }
                    this.f38551b.dispose();
                    return true;
                } else if (th2 != null) {
                    this.f38558i = true;
                    this.f38554e.clear();
                    lVar.onError(th2);
                    this.f38551b.dispose();
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    this.f38558i = true;
                    lVar.onComplete();
                    this.f38551b.dispose();
                    return true;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            int i10 = 1;
            while (!this.f38558i) {
                boolean z10 = this.f38557h;
                Throwable th2 = this.f38556g;
                if (this.f38552c || !z10 || th2 == null) {
                    this.f38550a.onNext(null);
                    if (z10) {
                        this.f38558i = true;
                        Throwable th3 = this.f38556g;
                        if (th3 != null) {
                            this.f38550a.onError(th3);
                        } else {
                            this.f38550a.onComplete();
                        }
                        this.f38551b.dispose();
                        return;
                    }
                    i10 = addAndGet(-i10);
                    if (i10 == 0) {
                        return;
                    }
                } else {
                    this.f38558i = true;
                    this.f38550a.onError(this.f38556g);
                    this.f38551b.dispose();
                    return;
                }
            }
        }

        public void clear() {
            this.f38554e.clear();
        }

        /* access modifiers changed from: package-private */
        public void d() {
            boolean z10;
            g<T> gVar = this.f38554e;
            l<? super T> lVar = this.f38550a;
            int i10 = 1;
            while (!b(this.f38557h, gVar.isEmpty(), lVar)) {
                while (true) {
                    boolean z11 = this.f38557h;
                    try {
                        T poll = gVar.poll();
                        if (poll == null) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!b(z11, z10, lVar)) {
                            if (z10) {
                                i10 = addAndGet(-i10);
                                if (i10 == 0) {
                                    return;
                                }
                            } else {
                                lVar.onNext(poll);
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        this.f38558i = true;
                        this.f38555f.dispose();
                        gVar.clear();
                        lVar.onError(th2);
                        this.f38551b.dispose();
                        return;
                    }
                }
            }
        }

        public void dispose() {
            if (!this.f38558i) {
                this.f38558i = true;
                this.f38555f.dispose();
                this.f38551b.dispose();
                if (getAndIncrement() == 0) {
                    this.f38554e.clear();
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void e() {
            if (getAndIncrement() == 0) {
                this.f38551b.b(this);
            }
        }

        public boolean isDisposed() {
            return this.f38558i;
        }

        public boolean isEmpty() {
            return this.f38554e.isEmpty();
        }

        public void onComplete() {
            if (!this.f38557h) {
                this.f38557h = true;
                e();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38557h) {
                nk.a.p(th2);
                return;
            }
            this.f38556g = th2;
            this.f38557h = true;
            e();
        }

        public void onNext(T t10) {
            if (!this.f38557h) {
                if (this.f38559j != 2) {
                    this.f38554e.offer(t10);
                }
                e();
            }
        }

        public T poll() throws Exception {
            return this.f38554e.poll();
        }

        public int requestFusion(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f38560k = true;
            return 2;
        }

        public void run() {
            if (this.f38560k) {
                c();
            } else {
                d();
            }
        }
    }

    public m(k<T> kVar, rj.m mVar, boolean z10, int i10) {
        super(kVar);
        this.f38547b = mVar;
        this.f38548c = z10;
        this.f38549d = i10;
    }

    /* access modifiers changed from: protected */
    public void w(l<? super T> lVar) {
        rj.m mVar = this.f38547b;
        if (mVar instanceof ik.m) {
            this.f38470a.b(lVar);
            return;
        }
        this.f38470a.b(new a(lVar, mVar.a(), this.f38548c, this.f38549d));
    }
}
