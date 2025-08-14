package fk;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rj.d;
import rj.e;
import rj.f;
import to.b;
import to.c;

public final class a<R> extends e<R> {

    /* renamed from: b  reason: collision with root package name */
    final d f38454b;

    /* renamed from: c  reason: collision with root package name */
    final to.a<? extends R> f38455c;

    /* renamed from: fk.a$a  reason: collision with other inner class name */
    static final class C0666a<R> extends AtomicReference<c> implements f<R>, rj.c, c {
        private static final long serialVersionUID = -8948264376121066672L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super R> f38456a;

        /* renamed from: b  reason: collision with root package name */
        to.a<? extends R> f38457b;

        /* renamed from: c  reason: collision with root package name */
        uj.b f38458c;

        /* renamed from: d  reason: collision with root package name */
        final AtomicLong f38459d = new AtomicLong();

        C0666a(b<? super R> bVar, to.a<? extends R> aVar) {
            this.f38456a = bVar;
            this.f38457b = aVar;
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38458c, bVar)) {
                this.f38458c = bVar;
                this.f38456a.b(this);
            }
        }

        public void b(c cVar) {
            kk.c.deferredSetOnce(this, this.f38459d, cVar);
        }

        public void cancel() {
            this.f38458c.dispose();
            kk.c.cancel(this);
        }

        public void onComplete() {
            to.a<? extends R> aVar = this.f38457b;
            if (aVar == null) {
                this.f38456a.onComplete();
                return;
            }
            this.f38457b = null;
            aVar.a(this);
        }

        public void onError(Throwable th2) {
            this.f38456a.onError(th2);
        }

        public void onNext(R r10) {
            this.f38456a.onNext(r10);
        }

        public void request(long j10) {
            kk.c.deferredRequest(this, this.f38459d, j10);
        }
    }

    public a(d dVar, to.a<? extends R> aVar) {
        this.f38454b = dVar;
        this.f38455c = aVar;
    }

    /* access modifiers changed from: protected */
    public void r(b<? super R> bVar) {
        this.f38454b.a(new C0666a(bVar, this.f38455c));
    }
}
