package dk;

import ak.e;
import rj.f;
import to.c;

public final class b<T> extends a<T, T> {

    /* renamed from: c  reason: collision with root package name */
    final xj.a f38177c;

    static final class a<T> extends kk.a<T> implements ak.a<T> {
        private static final long serialVersionUID = 4109457741734051389L;

        /* renamed from: a  reason: collision with root package name */
        final ak.a<? super T> f38178a;

        /* renamed from: b  reason: collision with root package name */
        final xj.a f38179b;

        /* renamed from: c  reason: collision with root package name */
        c f38180c;

        /* renamed from: d  reason: collision with root package name */
        e<T> f38181d;

        /* renamed from: e  reason: collision with root package name */
        boolean f38182e;

        a(ak.a<? super T> aVar, xj.a aVar2) {
            this.f38178a = aVar;
            this.f38179b = aVar2;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f38179b.run();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    nk.a.p(th2);
                }
            }
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38180c, cVar)) {
                this.f38180c = cVar;
                if (cVar instanceof e) {
                    this.f38181d = (e) cVar;
                }
                this.f38178a.b(this);
            }
        }

        public boolean c(T t10) {
            return this.f38178a.c(t10);
        }

        public void cancel() {
            this.f38180c.cancel();
            a();
        }

        public void clear() {
            this.f38181d.clear();
        }

        public boolean isEmpty() {
            return this.f38181d.isEmpty();
        }

        public void onComplete() {
            this.f38178a.onComplete();
            a();
        }

        public void onError(Throwable th2) {
            this.f38178a.onError(th2);
            a();
        }

        public void onNext(T t10) {
            this.f38178a.onNext(t10);
        }

        public T poll() throws Exception {
            T poll = this.f38181d.poll();
            if (poll == null && this.f38182e) {
                a();
            }
            return poll;
        }

        public void request(long j10) {
            this.f38180c.request(j10);
        }

        public int requestFusion(int i10) {
            e<T> eVar = this.f38181d;
            boolean z10 = false;
            if (eVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int requestFusion = eVar.requestFusion(i10);
            if (requestFusion != 0) {
                if (requestFusion == 1) {
                    z10 = true;
                }
                this.f38182e = z10;
            }
            return requestFusion;
        }
    }

    /* renamed from: dk.b$b  reason: collision with other inner class name */
    static final class C0660b<T> extends kk.a<T> implements f<T> {
        private static final long serialVersionUID = 4109457741734051389L;

        /* renamed from: a  reason: collision with root package name */
        final to.b<? super T> f38183a;

        /* renamed from: b  reason: collision with root package name */
        final xj.a f38184b;

        /* renamed from: c  reason: collision with root package name */
        c f38185c;

        /* renamed from: d  reason: collision with root package name */
        e<T> f38186d;

        /* renamed from: e  reason: collision with root package name */
        boolean f38187e;

        C0660b(to.b<? super T> bVar, xj.a aVar) {
            this.f38183a = bVar;
            this.f38184b = aVar;
        }

        /* access modifiers changed from: package-private */
        public void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f38184b.run();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    nk.a.p(th2);
                }
            }
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38185c, cVar)) {
                this.f38185c = cVar;
                if (cVar instanceof e) {
                    this.f38186d = (e) cVar;
                }
                this.f38183a.b(this);
            }
        }

        public void cancel() {
            this.f38185c.cancel();
            a();
        }

        public void clear() {
            this.f38186d.clear();
        }

        public boolean isEmpty() {
            return this.f38186d.isEmpty();
        }

        public void onComplete() {
            this.f38183a.onComplete();
            a();
        }

        public void onError(Throwable th2) {
            this.f38183a.onError(th2);
            a();
        }

        public void onNext(T t10) {
            this.f38183a.onNext(t10);
        }

        public T poll() throws Exception {
            T poll = this.f38186d.poll();
            if (poll == null && this.f38187e) {
                a();
            }
            return poll;
        }

        public void request(long j10) {
            this.f38185c.request(j10);
        }

        public int requestFusion(int i10) {
            e<T> eVar = this.f38186d;
            boolean z10 = false;
            if (eVar == null || (i10 & 4) != 0) {
                return 0;
            }
            int requestFusion = eVar.requestFusion(i10);
            if (requestFusion != 0) {
                if (requestFusion == 1) {
                    z10 = true;
                }
                this.f38187e = z10;
            }
            return requestFusion;
        }
    }

    public b(rj.e<T> eVar, xj.a aVar) {
        super(eVar);
        this.f38177c = aVar;
    }

    /* access modifiers changed from: protected */
    public void r(to.b<? super T> bVar) {
        if (bVar instanceof ak.a) {
            this.f38176b.q(new a((ak.a) bVar, this.f38177c));
        } else {
            this.f38176b.q(new C0660b(bVar, this.f38177c));
        }
    }
}
