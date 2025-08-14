package gk;

import ak.b;
import rj.g;
import rj.h;
import rj.j;
import rj.k;
import rj.l;

public final class e<T> extends g<T> implements b<T> {

    /* renamed from: a  reason: collision with root package name */
    final k<T> f38521a;

    /* renamed from: b  reason: collision with root package name */
    final long f38522b;

    static final class a<T> implements l<T>, uj.b {

        /* renamed from: a  reason: collision with root package name */
        final h<? super T> f38523a;

        /* renamed from: b  reason: collision with root package name */
        final long f38524b;

        /* renamed from: c  reason: collision with root package name */
        uj.b f38525c;

        /* renamed from: d  reason: collision with root package name */
        long f38526d;

        /* renamed from: e  reason: collision with root package name */
        boolean f38527e;

        a(h<? super T> hVar, long j10) {
            this.f38523a = hVar;
            this.f38524b = j10;
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38525c, bVar)) {
                this.f38525c = bVar;
                this.f38523a.a(this);
            }
        }

        public void dispose() {
            this.f38525c.dispose();
        }

        public boolean isDisposed() {
            return this.f38525c.isDisposed();
        }

        public void onComplete() {
            if (!this.f38527e) {
                this.f38527e = true;
                this.f38523a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38527e) {
                nk.a.p(th2);
                return;
            }
            this.f38527e = true;
            this.f38523a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f38527e) {
                long j10 = this.f38526d;
                if (j10 == this.f38524b) {
                    this.f38527e = true;
                    this.f38525c.dispose();
                    this.f38523a.onSuccess(t10);
                    return;
                }
                this.f38526d = j10 + 1;
            }
        }
    }

    public e(k<T> kVar, long j10) {
        this.f38521a = kVar;
        this.f38522b = j10;
    }

    public j<T> a() {
        return nk.a.m(new d(this.f38521a, this.f38522b, null, false));
    }

    public void d(h<? super T> hVar) {
        this.f38521a.b(new a(hVar, this.f38522b));
    }
}
