package gk;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rj.l;
import rj.m;
import uj.b;

public final class j extends rj.j<Long> {

    /* renamed from: a  reason: collision with root package name */
    final m f38538a;

    /* renamed from: b  reason: collision with root package name */
    final long f38539b;

    /* renamed from: c  reason: collision with root package name */
    final long f38540c;

    /* renamed from: d  reason: collision with root package name */
    final TimeUnit f38541d;

    static final class a extends AtomicReference<b> implements b, Runnable {
        private static final long serialVersionUID = 346773832286157679L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super Long> f38542a;

        /* renamed from: b  reason: collision with root package name */
        long f38543b;

        a(l<? super Long> lVar) {
            this.f38542a = lVar;
        }

        public void a(b bVar) {
            yj.b.setOnce(this, bVar);
        }

        public void dispose() {
            yj.b.dispose(this);
        }

        public boolean isDisposed() {
            return get() == yj.b.DISPOSED;
        }

        public void run() {
            if (get() != yj.b.DISPOSED) {
                l<? super Long> lVar = this.f38542a;
                long j10 = this.f38543b;
                this.f38543b = 1 + j10;
                lVar.onNext(Long.valueOf(j10));
            }
        }
    }

    public j(long j10, long j11, TimeUnit timeUnit, m mVar) {
        this.f38539b = j10;
        this.f38540c = j11;
        this.f38541d = timeUnit;
        this.f38538a = mVar;
    }

    public void w(l<? super Long> lVar) {
        a aVar = new a(lVar);
        lVar.a(aVar);
        m mVar = this.f38538a;
        if (mVar instanceof ik.m) {
            m.c a10 = mVar.a();
            aVar.a(a10);
            a10.d(aVar, this.f38539b, this.f38540c, this.f38541d);
            return;
        }
        aVar.a(mVar.d(aVar, this.f38539b, this.f38540c, this.f38541d));
    }
}
