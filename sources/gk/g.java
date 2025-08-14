package gk;

import rj.k;
import rj.l;

public final class g<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final xj.g<? super T> f38529b;

    static final class a<T> extends bk.a<T, T> {

        /* renamed from: f  reason: collision with root package name */
        final xj.g<? super T> f38530f;

        a(l<? super T> lVar, xj.g<? super T> gVar) {
            super(lVar);
            this.f38530f = gVar;
        }

        public void onNext(T t10) {
            if (this.f29322e == 0) {
                try {
                    if (this.f38530f.test(t10)) {
                        this.f29318a.onNext(t10);
                    }
                } catch (Throwable th2) {
                    d(th2);
                }
            } else {
                this.f29318a.onNext(null);
            }
        }

        /*  JADX ERROR: StackOverflow in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: 
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
            	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
            */
        public T poll() throws java.lang.Exception {
            /*
                r2 = this;
            L_0x0000:
                ak.c<T> r0 = r2.f29320c
                java.lang.Object r0 = r0.poll()
                if (r0 == 0) goto L_0x0010
                xj.g<? super T> r1 = r2.f38530f
                boolean r1 = r1.test(r0)
                if (r1 == 0) goto L_0x0000
            L_0x0010:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: gk.g.a.poll():java.lang.Object");
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public g(k<T> kVar, xj.g<? super T> gVar) {
        super(kVar);
        this.f38529b = gVar;
    }

    public void w(l<? super T> lVar) {
        this.f38470a.b(new a(lVar, this.f38529b));
    }
}
