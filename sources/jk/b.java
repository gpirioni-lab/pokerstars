package jk;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rj.f;
import to.c;

public class b<T> extends AtomicInteger implements f<T>, c {
    private static final long serialVersionUID = -4945028590049415624L;

    /* renamed from: a  reason: collision with root package name */
    final to.b<? super T> f39022a;

    /* renamed from: b  reason: collision with root package name */
    final lk.b f39023b = new lk.b();

    /* renamed from: c  reason: collision with root package name */
    final AtomicLong f39024c = new AtomicLong();

    /* renamed from: d  reason: collision with root package name */
    final AtomicReference<c> f39025d = new AtomicReference<>();

    /* renamed from: e  reason: collision with root package name */
    final AtomicBoolean f39026e = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    volatile boolean f39027f;

    public b(to.b<? super T> bVar) {
        this.f39022a = bVar;
    }

    public void b(c cVar) {
        if (this.f39026e.compareAndSet(false, true)) {
            this.f39022a.b(this);
            kk.c.deferredSetOnce(this.f39025d, this.f39024c, cVar);
            return;
        }
        cVar.cancel();
        cancel();
        onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
    }

    public void cancel() {
        if (!this.f39027f) {
            kk.c.cancel(this.f39025d);
        }
    }

    public void onComplete() {
        this.f39027f = true;
        lk.f.a(this.f39022a, this, this.f39023b);
    }

    public void onError(Throwable th2) {
        this.f39027f = true;
        lk.f.b(this.f39022a, th2, this, this.f39023b);
    }

    public void onNext(T t10) {
        lk.f.c(this.f39022a, t10, this, this.f39023b);
    }

    public void request(long j10) {
        if (j10 <= 0) {
            cancel();
            onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j10));
            return;
        }
        kk.c.deferredRequest(this.f39025d, this.f39024c, j10);
    }
}
