package gk;

import ak.c;
import ak.g;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import lk.d;
import rj.k;
import rj.l;
import xj.e;

public final class b<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final e<? super T, ? extends k<? extends U>> f38471b;

    /* renamed from: c  reason: collision with root package name */
    final int f38472c;

    /* renamed from: d  reason: collision with root package name */
    final d f38473d;

    static final class a<T, R> extends AtomicInteger implements l<T>, uj.b {
        private static final long serialVersionUID = -6951100001833242599L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super R> f38474a;

        /* renamed from: b  reason: collision with root package name */
        final e<? super T, ? extends k<? extends R>> f38475b;

        /* renamed from: c  reason: collision with root package name */
        final int f38476c;

        /* renamed from: d  reason: collision with root package name */
        final lk.b f38477d = new lk.b();

        /* renamed from: e  reason: collision with root package name */
        final C0667a<R> f38478e;

        /* renamed from: f  reason: collision with root package name */
        final boolean f38479f;

        /* renamed from: g  reason: collision with root package name */
        g<T> f38480g;

        /* renamed from: h  reason: collision with root package name */
        uj.b f38481h;

        /* renamed from: i  reason: collision with root package name */
        volatile boolean f38482i;

        /* renamed from: j  reason: collision with root package name */
        volatile boolean f38483j;

        /* renamed from: k  reason: collision with root package name */
        volatile boolean f38484k;

        /* renamed from: l  reason: collision with root package name */
        int f38485l;

        /* renamed from: gk.b$a$a  reason: collision with other inner class name */
        static final class C0667a<R> extends AtomicReference<uj.b> implements l<R> {
            private static final long serialVersionUID = 2620149119579502636L;

            /* renamed from: a  reason: collision with root package name */
            final l<? super R> f38486a;

            /* renamed from: b  reason: collision with root package name */
            final a<?, R> f38487b;

            C0667a(l<? super R> lVar, a<?, R> aVar) {
                this.f38486a = lVar;
                this.f38487b = aVar;
            }

            public void a(uj.b bVar) {
                yj.b.replace(this, bVar);
            }

            /* access modifiers changed from: package-private */
            public void b() {
                yj.b.dispose(this);
            }

            public void onComplete() {
                a<?, R> aVar = this.f38487b;
                aVar.f38482i = false;
                aVar.b();
            }

            public void onError(Throwable th2) {
                a<?, R> aVar = this.f38487b;
                if (aVar.f38477d.a(th2)) {
                    if (!aVar.f38479f) {
                        aVar.f38481h.dispose();
                    }
                    aVar.f38482i = false;
                    aVar.b();
                    return;
                }
                nk.a.p(th2);
            }

            public void onNext(R r10) {
                this.f38486a.onNext(r10);
            }
        }

        a(l<? super R> lVar, e<? super T, ? extends k<? extends R>> eVar, int i10, boolean z10) {
            this.f38474a = lVar;
            this.f38475b = eVar;
            this.f38476c = i10;
            this.f38479f = z10;
            this.f38478e = new C0667a<>(lVar, this);
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38481h, bVar)) {
                this.f38481h = bVar;
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int requestFusion = cVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f38485l = requestFusion;
                        this.f38480g = cVar;
                        this.f38483j = true;
                        this.f38474a.a(this);
                        b();
                        return;
                    } else if (requestFusion == 2) {
                        this.f38485l = requestFusion;
                        this.f38480g = cVar;
                        this.f38474a.a(this);
                        return;
                    }
                }
                this.f38480g = new hk.b(this.f38476c);
                this.f38474a.a(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            boolean z10;
            if (getAndIncrement() == 0) {
                l<? super R> lVar = this.f38474a;
                g<T> gVar = this.f38480g;
                lk.b bVar = this.f38477d;
                while (true) {
                    if (!this.f38482i) {
                        if (this.f38484k) {
                            gVar.clear();
                            return;
                        } else if (this.f38479f || ((Throwable) bVar.get()) == null) {
                            boolean z11 = this.f38483j;
                            try {
                                T poll = gVar.poll();
                                if (poll == null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z11 && z10) {
                                    this.f38484k = true;
                                    Throwable b10 = bVar.b();
                                    if (b10 != null) {
                                        lVar.onError(b10);
                                        return;
                                    } else {
                                        lVar.onComplete();
                                        return;
                                    }
                                } else if (!z10) {
                                    try {
                                        k kVar = (k) zj.b.d(this.f38475b.apply(poll), "The mapper returned a null ObservableSource");
                                        if (kVar instanceof Callable) {
                                            try {
                                                Object call = ((Callable) kVar).call();
                                                if (call != null && !this.f38484k) {
                                                    lVar.onNext(call);
                                                }
                                            } catch (Throwable th2) {
                                                vj.b.b(th2);
                                                bVar.a(th2);
                                            }
                                        } else {
                                            this.f38482i = true;
                                            kVar.b(this.f38478e);
                                        }
                                    } catch (Throwable th3) {
                                        vj.b.b(th3);
                                        this.f38484k = true;
                                        this.f38481h.dispose();
                                        gVar.clear();
                                        bVar.a(th3);
                                        lVar.onError(bVar.b());
                                        return;
                                    }
                                }
                            } catch (Throwable th4) {
                                vj.b.b(th4);
                                this.f38484k = true;
                                this.f38481h.dispose();
                                bVar.a(th4);
                                lVar.onError(bVar.b());
                                return;
                            }
                        } else {
                            gVar.clear();
                            this.f38484k = true;
                            lVar.onError(bVar.b());
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        public void dispose() {
            this.f38484k = true;
            this.f38481h.dispose();
            this.f38478e.b();
        }

        public boolean isDisposed() {
            return this.f38484k;
        }

        public void onComplete() {
            this.f38483j = true;
            b();
        }

        public void onError(Throwable th2) {
            if (this.f38477d.a(th2)) {
                this.f38483j = true;
                b();
                return;
            }
            nk.a.p(th2);
        }

        public void onNext(T t10) {
            if (this.f38485l == 0) {
                this.f38480g.offer(t10);
            }
            b();
        }
    }

    /* renamed from: gk.b$b  reason: collision with other inner class name */
    static final class C0668b<T, U> extends AtomicInteger implements l<T>, uj.b {
        private static final long serialVersionUID = 8828587559905699186L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super U> f38488a;

        /* renamed from: b  reason: collision with root package name */
        final e<? super T, ? extends k<? extends U>> f38489b;

        /* renamed from: c  reason: collision with root package name */
        final a<U> f38490c;

        /* renamed from: d  reason: collision with root package name */
        final int f38491d;

        /* renamed from: e  reason: collision with root package name */
        g<T> f38492e;

        /* renamed from: f  reason: collision with root package name */
        uj.b f38493f;

        /* renamed from: g  reason: collision with root package name */
        volatile boolean f38494g;

        /* renamed from: h  reason: collision with root package name */
        volatile boolean f38495h;

        /* renamed from: i  reason: collision with root package name */
        volatile boolean f38496i;

        /* renamed from: j  reason: collision with root package name */
        int f38497j;

        /* renamed from: gk.b$b$a */
        static final class a<U> extends AtomicReference<uj.b> implements l<U> {
            private static final long serialVersionUID = -7449079488798789337L;

            /* renamed from: a  reason: collision with root package name */
            final l<? super U> f38498a;

            /* renamed from: b  reason: collision with root package name */
            final C0668b<?, ?> f38499b;

            a(l<? super U> lVar, C0668b<?, ?> bVar) {
                this.f38498a = lVar;
                this.f38499b = bVar;
            }

            public void a(uj.b bVar) {
                yj.b.replace(this, bVar);
            }

            /* access modifiers changed from: package-private */
            public void b() {
                yj.b.dispose(this);
            }

            public void onComplete() {
                this.f38499b.c();
            }

            public void onError(Throwable th2) {
                this.f38499b.dispose();
                this.f38498a.onError(th2);
            }

            public void onNext(U u10) {
                this.f38498a.onNext(u10);
            }
        }

        C0668b(l<? super U> lVar, e<? super T, ? extends k<? extends U>> eVar, int i10) {
            this.f38488a = lVar;
            this.f38489b = eVar;
            this.f38491d = i10;
            this.f38490c = new a<>(lVar, this);
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38493f, bVar)) {
                this.f38493f = bVar;
                if (bVar instanceof c) {
                    c cVar = (c) bVar;
                    int requestFusion = cVar.requestFusion(3);
                    if (requestFusion == 1) {
                        this.f38497j = requestFusion;
                        this.f38492e = cVar;
                        this.f38496i = true;
                        this.f38488a.a(this);
                        b();
                        return;
                    } else if (requestFusion == 2) {
                        this.f38497j = requestFusion;
                        this.f38492e = cVar;
                        this.f38488a.a(this);
                        return;
                    }
                }
                this.f38492e = new hk.b(this.f38491d);
                this.f38488a.a(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            boolean z10;
            if (getAndIncrement() == 0) {
                while (!this.f38495h) {
                    if (!this.f38494g) {
                        boolean z11 = this.f38496i;
                        try {
                            T poll = this.f38492e.poll();
                            if (poll == null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z11 && z10) {
                                this.f38495h = true;
                                this.f38488a.onComplete();
                                return;
                            } else if (!z10) {
                                try {
                                    k kVar = (k) zj.b.d(this.f38489b.apply(poll), "The mapper returned a null ObservableSource");
                                    this.f38494g = true;
                                    kVar.b(this.f38490c);
                                } catch (Throwable th2) {
                                    vj.b.b(th2);
                                    dispose();
                                    this.f38492e.clear();
                                    this.f38488a.onError(th2);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            vj.b.b(th3);
                            dispose();
                            this.f38492e.clear();
                            this.f38488a.onError(th3);
                            return;
                        }
                    }
                    if (decrementAndGet() == 0) {
                        return;
                    }
                }
                this.f38492e.clear();
            }
        }

        /* access modifiers changed from: package-private */
        public void c() {
            this.f38494g = false;
            b();
        }

        public void dispose() {
            this.f38495h = true;
            this.f38490c.b();
            this.f38493f.dispose();
            if (getAndIncrement() == 0) {
                this.f38492e.clear();
            }
        }

        public boolean isDisposed() {
            return this.f38495h;
        }

        public void onComplete() {
            if (!this.f38496i) {
                this.f38496i = true;
                b();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38496i) {
                nk.a.p(th2);
                return;
            }
            this.f38496i = true;
            dispose();
            this.f38488a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f38496i) {
                if (this.f38497j == 0) {
                    this.f38492e.offer(t10);
                }
                b();
            }
        }
    }

    public b(k<T> kVar, e<? super T, ? extends k<? extends U>> eVar, int i10, d dVar) {
        super(kVar);
        this.f38471b = eVar;
        this.f38473d = dVar;
        this.f38472c = Math.max(8, i10);
    }

    public void w(l<? super U> lVar) {
        boolean z10;
        if (!n.a(this.f38470a, lVar, this.f38471b)) {
            if (this.f38473d == d.IMMEDIATE) {
                this.f38470a.b(new C0668b(new mk.a(lVar), this.f38471b, this.f38472c));
                return;
            }
            k<T> kVar = this.f38470a;
            e<? super T, ? extends k<? extends U>> eVar = this.f38471b;
            int i10 = this.f38472c;
            if (this.f38473d == d.END) {
                z10 = true;
            } else {
                z10 = false;
            }
            kVar.b(new a(lVar, eVar, i10, z10));
        }
    }
}
