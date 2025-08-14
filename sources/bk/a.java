package bk;

import ak.c;
import rj.l;
import uj.b;

public abstract class a<T, R> implements l<T>, c<R> {

    /* renamed from: a  reason: collision with root package name */
    protected final l<? super R> f29318a;

    /* renamed from: b  reason: collision with root package name */
    protected b f29319b;

    /* renamed from: c  reason: collision with root package name */
    protected c<T> f29320c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f29321d;

    /* renamed from: e  reason: collision with root package name */
    protected int f29322e;

    public a(l<? super R> lVar) {
        this.f29318a = lVar;
    }

    public final void a(b bVar) {
        if (yj.b.validate(this.f29319b, bVar)) {
            this.f29319b = bVar;
            if (bVar instanceof c) {
                this.f29320c = (c) bVar;
            }
            if (c()) {
                this.f29318a.a(this);
                b();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void b() {
    }

    /* access modifiers changed from: protected */
    public boolean c() {
        return true;
    }

    public void clear() {
        this.f29320c.clear();
    }

    /* access modifiers changed from: protected */
    public final void d(Throwable th2) {
        vj.b.b(th2);
        this.f29319b.dispose();
        onError(th2);
    }

    public void dispose() {
        this.f29319b.dispose();
    }

    /* access modifiers changed from: protected */
    public final int e(int i10) {
        c<T> cVar = this.f29320c;
        if (cVar == null || (i10 & 4) != 0) {
            return 0;
        }
        int requestFusion = cVar.requestFusion(i10);
        if (requestFusion != 0) {
            this.f29322e = requestFusion;
        }
        return requestFusion;
    }

    public boolean isDisposed() {
        return this.f29319b.isDisposed();
    }

    public boolean isEmpty() {
        return this.f29320c.isEmpty();
    }

    public final boolean offer(R r10) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public void onComplete() {
        if (!this.f29321d) {
            this.f29321d = true;
            this.f29318a.onComplete();
        }
    }

    public void onError(Throwable th2) {
        if (this.f29321d) {
            nk.a.p(th2);
            return;
        }
        this.f29321d = true;
        this.f29318a.onError(th2);
    }
}
