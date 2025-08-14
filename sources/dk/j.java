package dk;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rj.e;
import rj.f;
import to.b;
import to.c;

public final class j<T> extends a<T, T> {

    static final class a<T> extends AtomicInteger implements f<T>, c {
        private static final long serialVersionUID = 163080509307634843L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38233a;

        /* renamed from: b  reason: collision with root package name */
        c f38234b;

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f38235c;

        /* renamed from: d  reason: collision with root package name */
        Throwable f38236d;

        /* renamed from: e  reason: collision with root package name */
        volatile boolean f38237e;

        /* renamed from: f  reason: collision with root package name */
        final AtomicLong f38238f = new AtomicLong();

        /* renamed from: g  reason: collision with root package name */
        final AtomicReference<T> f38239g = new AtomicReference<>();

        a(b<? super T> bVar) {
            this.f38233a = bVar;
        }

        /* access modifiers changed from: package-private */
        public boolean a(boolean z10, boolean z11, b<?> bVar, AtomicReference<T> atomicReference) {
            if (this.f38237e) {
                atomicReference.lazySet((Object) null);
                return true;
            } else if (!z10) {
                return false;
            } else {
                Throwable th2 = this.f38236d;
                if (th2 != null) {
                    atomicReference.lazySet((Object) null);
                    bVar.onError(th2);
                    return true;
                } else if (!z11) {
                    return false;
                } else {
                    bVar.onComplete();
                    return true;
                }
            }
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38234b, cVar)) {
                this.f38234b = cVar;
                this.f38233a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public void cancel() {
            if (!this.f38237e) {
                this.f38237e = true;
                this.f38234b.cancel();
                if (getAndIncrement() == 0) {
                    this.f38239g.lazySet((Object) null);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            boolean z10;
            boolean z11;
            if (getAndIncrement() == 0) {
                b<? super T> bVar = this.f38233a;
                AtomicLong atomicLong = this.f38238f;
                AtomicReference<T> atomicReference = this.f38239g;
                int i10 = 1;
                do {
                    long j10 = 0;
                    while (true) {
                        z10 = false;
                        if (j10 == atomicLong.get()) {
                            break;
                        }
                        boolean z12 = this.f38235c;
                        T andSet = atomicReference.getAndSet((Object) null);
                        if (andSet == null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (!a(z12, z11, bVar, atomicReference)) {
                            if (z11) {
                                break;
                            }
                            bVar.onNext(andSet);
                            j10++;
                        } else {
                            return;
                        }
                    }
                    if (j10 == atomicLong.get()) {
                        boolean z13 = this.f38235c;
                        if (atomicReference.get() == null) {
                            z10 = true;
                        }
                        if (a(z13, z10, bVar, atomicReference)) {
                            return;
                        }
                    }
                    if (j10 != 0) {
                        lk.c.d(atomicLong, j10);
                    }
                    i10 = addAndGet(-i10);
                } while (i10 != 0);
            }
        }

        public void onComplete() {
            this.f38235c = true;
            d();
        }

        public void onError(Throwable th2) {
            this.f38236d = th2;
            this.f38235c = true;
            d();
        }

        public void onNext(T t10) {
            this.f38239g.lazySet(t10);
            d();
        }

        public void request(long j10) {
            if (kk.c.validate(j10)) {
                lk.c.a(this.f38238f, j10);
                d();
            }
        }
    }

    public j(e<T> eVar) {
        super(eVar);
    }

    /* access modifiers changed from: protected */
    public void r(b<? super T> bVar) {
        this.f38176b.q(new a(bVar));
    }
}
