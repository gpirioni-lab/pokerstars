package gk;

import java.util.NoSuchElementException;
import rj.k;
import rj.l;
import uj.b;

public final class d<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final long f38511b;

    /* renamed from: c  reason: collision with root package name */
    final T f38512c;

    /* renamed from: d  reason: collision with root package name */
    final boolean f38513d;

    static final class a<T> implements l<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38514a;

        /* renamed from: b  reason: collision with root package name */
        final long f38515b;

        /* renamed from: c  reason: collision with root package name */
        final T f38516c;

        /* renamed from: d  reason: collision with root package name */
        final boolean f38517d;

        /* renamed from: e  reason: collision with root package name */
        b f38518e;

        /* renamed from: f  reason: collision with root package name */
        long f38519f;

        /* renamed from: g  reason: collision with root package name */
        boolean f38520g;

        a(l<? super T> lVar, long j10, T t10, boolean z10) {
            this.f38514a = lVar;
            this.f38515b = j10;
            this.f38516c = t10;
            this.f38517d = z10;
        }

        public void a(b bVar) {
            if (yj.b.validate(this.f38518e, bVar)) {
                this.f38518e = bVar;
                this.f38514a.a(this);
            }
        }

        public void dispose() {
            this.f38518e.dispose();
        }

        public boolean isDisposed() {
            return this.f38518e.isDisposed();
        }

        public void onComplete() {
            if (!this.f38520g) {
                this.f38520g = true;
                T t10 = this.f38516c;
                if (t10 != null || !this.f38517d) {
                    if (t10 != null) {
                        this.f38514a.onNext(t10);
                    }
                    this.f38514a.onComplete();
                    return;
                }
                this.f38514a.onError(new NoSuchElementException());
            }
        }

        public void onError(Throwable th2) {
            if (this.f38520g) {
                nk.a.p(th2);
                return;
            }
            this.f38520g = true;
            this.f38514a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f38520g) {
                long j10 = this.f38519f;
                if (j10 == this.f38515b) {
                    this.f38520g = true;
                    this.f38518e.dispose();
                    this.f38514a.onNext(t10);
                    this.f38514a.onComplete();
                    return;
                }
                this.f38519f = j10 + 1;
            }
        }
    }

    public d(k<T> kVar, long j10, T t10, boolean z10) {
        super(kVar);
        this.f38511b = j10;
        this.f38512c = t10;
        this.f38513d = z10;
    }

    public void w(l<? super T> lVar) {
        this.f38470a.b(new a(lVar, this.f38511b, this.f38512c, this.f38513d));
    }
}
